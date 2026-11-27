
package hu.rockgenerator.model;

import java.util.ArrayList;
import java.util.List;

public class Rock {

    private final RockSettings settings;
    private final List<double[]> vertices;
    private final List<int[]> faces;

    public Rock(RockSettings settings) {
        this.settings = settings;
        this.vertices = new ArrayList<>();
        this.faces = new ArrayList<>();
    }

    public RockSettings getSettings() {
        return settings;
    }

    public List<double[]> getVertices() {
        return vertices;
    }

    public List<int[]> getFaces() {
        return faces;
    }

    public void addVertex(double x, double y, double z) {
        vertices.add(new double[]{x, y, z});
    }

    public void addFace(int a, int b, int c) {
        faces.add(new int[]{a, b, c});
    }
}
