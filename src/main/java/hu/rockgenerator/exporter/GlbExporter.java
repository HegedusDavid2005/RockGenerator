
package hu.rockgenerator.exporter;

import hu.rockgenerator.model.Rock;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GlbExporter {

    public void export(Rock rock, Path output) throws IOException {

        List<double[]> vertices = rock.getVertices();
        List<int[]> faces = rock.getFaces();

        if (vertices.isEmpty() || faces.isEmpty()) {
            throw new IllegalArgumentException(
                    "Rock has no geometry to export."
            );
        }

        int vertexCount = vertices.size();
        int indexCount = faces.size() * 3;

        float[] normals = new float[vertexCount * 3];

        // Calculate vertex normals
        for (int[] face : faces) {

            double[] a = vertices.get(face[0]);
            double[] b = vertices.get(face[1]);
            double[] c = vertices.get(face[2]);

            double ux = b[0] - a[0];
            double uy = b[1] - a[1];
            double uz = b[2] - a[2];

            double vx = c[0] - a[0];
            double vy = c[1] - a[1];
            double vz = c[2] - a[2];

            double nx = uy * vz - uz * vy;
            double ny = uz * vx - ux * vz;
            double nz = ux * vy - uy * vx;

            for (int index : face) {
                normals[index * 3] += (float) nx;
                normals[index * 3 + 1] += (float) ny;
                normals[index * 3 + 2] += (float) nz;
            }
        }

        for (int i = 0; i < vertexCount; i++) {

            float nx = normals[i * 3];
            float ny = normals[i * 3 + 1];
            float nz = normals[i * 3 + 2];

            float length = (float) Math.sqrt(
                    nx * nx + ny * ny + nz * nz
            );

            if (length > 0) {
                normals[i * 3] /= length;
                normals[i * 3 + 1] /= length;
                normals[i * 3 + 2] /= length;
            } else {
                normals[i * 3 + 2] = 1;
            }
        }

        int positionBytes = vertexCount * 12;
        int normalBytes = vertexCount * 12;
        int indexBytes = indexCount * 4;

        int normalOffset = positionBytes;
        int indexOffset = positionBytes + normalBytes;

        ByteBuffer binary = ByteBuffer.allocate(
                positionBytes + normalBytes + indexBytes
        ).order(ByteOrder.LITTLE_ENDIAN);

        double minX = Double.POSITIVE_INFINITY;
        double minY = Double.POSITIVE_INFINITY;
        double minZ = Double.POSITIVE_INFINITY;

        double maxX = Double.NEGATIVE_INFINITY;
        double maxY = Double.NEGATIVE_INFINITY;
        double maxZ = Double.NEGATIVE_INFINITY;

        // Write positions
        for (double[] vertex : vertices) {

            binary.putFloat((float) vertex[0]);
            binary.putFloat((float) vertex[1]);
            binary.putFloat((float) vertex[2]);

            minX = Math.min(minX, vertex[0]);
            minY = Math.min(minY, vertex[1]);
            minZ = Math.min(minZ, vertex[2]);

            maxX = Math.max(maxX, vertex[0]);
            maxY = Math.max(maxY, vertex[1]);
            maxZ = Math.max(maxZ, vertex[2]);
        }

        // Write normals
        for (float normal : normals) {
            binary.putFloat(normal);
        }

        // Write triangle indices
        for (int[] face : faces) {
            for (int index : face) {
                binary.putInt(index);
            }
        }

        int binaryLength = binary.position();

        String json = """
        {
          "asset": {
            "version": "2.0",
            "generator": "RockGenerator"
          },
          "scene": 0,
          "scenes": [
            {
              "nodes": [0]
            }
          ],
          "nodes": [
            {
              "mesh": 0
            }
          ],
          "meshes": [
            {
              "primitives": [
                {
                  "attributes": {
                    "POSITION": 0,
                    "NORMAL": 1
                  },
                  "indices": 2,
                  "mode": 4
                }
              ]
            }
          ],
          "buffers": [
            {
              "byteLength": %d
            }
          ],
          "bufferViews": [
            {
              "buffer": 0,
              "byteOffset": 0,
              "byteLength": %d,
              "target": 34962
            },
            {
              "buffer": 0,
              "byteOffset": %d,
              "byteLength": %d,
              "target": 34962
            },
            {
              "buffer": 0,
              "byteOffset": %d,
              "byteLength": %d,
              "target": 34963
            }
          ],
          "accessors": [
            {
              "bufferView": 0,
              "componentType": 5126,
              "count": %d,
              "type": "VEC3",
              "min": [%f, %f, %f],
              "max": [%f, %f, %f]
            },
            {
              "bufferView": 1,
              "componentType": 5126,
              "count": %d,
              "type": "VEC3"
            },
            {
              "bufferView": 2,
              "componentType": 5125,
              "count": %d,
              "type": "SCALAR"
            }
          ]
        }
        """.formatted(
                binaryLength,
                positionBytes,
                normalOffset, normalBytes,
                indexOffset, indexBytes,
                vertexCount,
                minX, minY, minZ,
                maxX, maxY, maxZ,
                vertexCount,
                indexCount
        );

        byte[] jsonBytes = json.getBytes(
                java.nio.charset.StandardCharsets.UTF_8
        );

        int jsonPadding = (4 - jsonBytes.length % 4) % 4;
        int binaryPadding = (4 - binaryLength % 4) % 4;

        int totalLength = 12
                + 8 + jsonBytes.length + jsonPadding
                + 8 + binaryLength + binaryPadding;

        ByteBuffer glb = ByteBuffer.allocate(totalLength)
                .order(ByteOrder.LITTLE_ENDIAN);

        // GLB header
        glb.putInt(0x46546C67);
        glb.putInt(2);
        glb.putInt(totalLength);

        // JSON chunk
        glb.putInt(jsonBytes.length + jsonPadding);
        glb.putInt(0x4E4F534A);
        glb.put(jsonBytes);

        for (int i = 0; i < jsonPadding; i++) {
            glb.put((byte) 0x20);
        }

        // Binary chunk
        glb.putInt(binaryLength + binaryPadding);
        glb.putInt(0x004E4942);
        binary.flip();

        byte[] binaryData = new byte[binaryLength];
        binary.get(binaryData);

        glb.put(binaryData);

        for (int i = 0; i < binaryPadding; i++) {
            glb.put((byte) 0);
        }

        Path parent = output.toAbsolutePath().getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        Files.write(output, glb.array());

        System.out.println("GLB exported: " + output);
    }
}
