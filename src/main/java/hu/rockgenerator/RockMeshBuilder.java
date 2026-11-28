
package hu.rockgenerator;

import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockSettings;
import hu.rockgenerator.model.RockStyle;

import java.util.Random;

public class RockMeshBuilder {

    public void build(Rock rock, RockSettings settings) {

        Random random = new Random(settings.getSeed());

        int detail = settings.getDetail();
        double size = settings.getSize();
        double roughness = settings.getRoughness();
        RockStyle style = settings.getStyle();
        long seed = settings.getSeed();

        int rings = detail * 3;
        int segments = detail * 6;

        // Overall proportions of the rock
        double xScale = 1.0 + random.nextDouble() * 0.4;
        double yScale = 0.7 + random.nextDouble() * 0.3;
        double zScale = 0.8 + random.nextDouble() * 0.4;

        // Top pole
        rock.addVertex(0, size * yScale, 0);

        // Middle rings
        for (int i = 1; i < rings; i++) {

            double phi = Math.PI * i / rings;

            for (int j = 0; j < segments; j++) {

                double theta = 2.0 * Math.PI * j / segments;

                // Normalized spherical coordinates
                double nx = Math.sin(phi) * Math.cos(theta);
                double ny = Math.cos(phi);
                double nz = Math.sin(phi) * Math.sin(theta);

                // Three layers of coherent 3D noise
                double largeNoise = noise3D(
                        nx * 2.0, ny * 2.0, nz * 2.0, seed);

                double mediumNoise = noise3D(
                        nx * 4.0, ny * 4.0, nz * 4.0, seed + 1);

                double smallNoise = noise3D(
                        nx * 8.0, ny * 8.0, nz * 8.0, seed + 2);


                double variation;

                if (style == RockStyle.ROUNDED) {

                    // Lágy, természetes felületi deformáció
                    variation = 1.0 + roughness * (
                            largeNoise * 0.65
                                    + mediumNoise * 0.30
                                    + smallNoise * 0.12
                    );

                } else if (style == RockStyle.FACETED) {

                    // Erőteljesebb, szögletesebb forma
                    double angularLarge = Math.copySign(
                            Math.pow(Math.abs(largeNoise), 0.7),
                            largeNoise
                    );

                    double angularMedium = Math.copySign(
                            Math.pow(Math.abs(mediumNoise), 0.7),
                            mediumNoise
                    );

                    variation = 1.0 + roughness * (
                            angularLarge * 0.85
                                    + angularMedium * 0.40
                                    + smallNoise * 0.08
                    );

                } else {
                    variation = 1.0;
                }


                double x = size * nx * variation * xScale;
                double y = size * ny * variation * yScale;
                double z = size * nz * variation * zScale;

                rock.addVertex(x, y, z);
            }
        }

        // Bottom pole
        int bottomPole = (rings - 1) * segments + 1;
        rock.addVertex(0, -size * yScale, 0);

        // Top triangle fan
        for (int j = 0; j < segments; j++) {

            int current = 1 + j;
            int next = 1 + (j + 1) % segments;

            rock.addFace(0, next, current);
        }

        // Connect middle rings
        for (int i = 0; i < rings - 2; i++) {

            for (int j = 0; j < segments; j++) {

                int current = 1 + i * segments + j;
                int next = 1 + i * segments + (j + 1) % segments;

                int below = current + segments;
                int belowNext = next + segments;

                rock.addFace(current, next, below);
                rock.addFace(next, belowNext, below);
            }
        }

        // Bottom triangle fan
        int lastRingStart = 1 + (rings - 2) * segments;

        for (int j = 0; j < segments; j++) {

            int current = lastRingStart + j;
            int next = lastRingStart + (j + 1) % segments;

            rock.addFace(bottomPole, current, next);
        }
    }

    // 3D value noise with smooth interpolation
    private double noise3D(
            double x, double y, double z, long seed) {

        int x0 = (int) Math.floor(x);
        int y0 = (int) Math.floor(y);
        int z0 = (int) Math.floor(z);

        double tx = smooth(x - x0);
        double ty = smooth(y - y0);
        double tz = smooth(z - z0);

        double c000 = hash(x0,     y0,     z0,     seed);
        double c100 = hash(x0 + 1, y0,     z0,     seed);
        double c010 = hash(x0,     y0 + 1, z0,     seed);
        double c110 = hash(x0 + 1, y0 + 1, z0,     seed);

        double c001 = hash(x0,     y0,     z0 + 1, seed);
        double c101 = hash(x0 + 1, y0,     z0 + 1, seed);
        double c011 = hash(x0,     y0 + 1, z0 + 1, seed);
        double c111 = hash(x0 + 1, y0 + 1, z0 + 1, seed);

        double x00 = lerp(c000, c100, tx);
        double x10 = lerp(c010, c110, tx);
        double x01 = lerp(c001, c101, tx);
        double x11 = lerp(c011, c111, tx);

        double y0Value = lerp(x00, x10, ty);
        double y1Value = lerp(x01, x11, ty);

        return lerp(y0Value, y1Value, tz);
    }

    // Smooth interpolation curve
    private double smooth(double t) {
        return t * t * (3.0 - 2.0 * t);
    }

    // Linear interpolation
    private double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    // Deterministic pseudo-random value for a grid point
    private double hash(int x, int y, int z, long seed) {

        long n = seed;

        n += (long) x * 0x9E3779B97F4A7C15L;
        n += (long) y * 0xC2B2AE3D27D4EB4FL;
        n += (long) z * 0x165667B19E3779F9L;

        n = (n ^ (n >>> 30)) * 0xBF58476D1CE4E5B9L;
        n = (n ^ (n >>> 27)) * 0x94D049BB133111EBL;
        n = n ^ (n >>> 31);

        return (n >>> 11) * 0x1.0p-52 - 1.0;
    }
}
