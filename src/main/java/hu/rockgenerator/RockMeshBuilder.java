
package hu.rockgenerator;

import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockSettings;

import java.util.Random;

public class RockMeshBuilder {

    public void build(Rock rock, RockSettings settings) {

        Random random = new Random(settings.getSeed());

        int detail = settings.getDetail();
        double size = settings.getSize();
        double roughness = settings.getRoughness();

        int rings = detail * 3;
        int segments = detail * 6;

        // Enyhe, teljes sziklára érvényes aránybeli eltérés
        double xScale = 1.0 + random.nextDouble() * 0.4;
        double yScale = 0.7 + random.nextDouble() * 0.3;
        double zScale = 0.8 + random.nextDouble() * 0.4;

        // 1. Felső pólus: pontosan egy vertex
        rock.addVertex(0, size * yScale, 0);

        // 2. Köztes gyűrűk létrehozása
        for (int i = 1; i < rings; i++) {

            double phi = Math.PI * i / rings;

            for (int j = 0; j < segments; j++) {

                double theta = 2.0 * Math.PI * j / segments;

                double variation =
                        1.0 + (random.nextDouble() * 2.0 - 1.0)
                                * roughness * 0.35;

                double x = size * Math.sin(phi)
                        * Math.cos(theta) * variation * xScale;

                double y = size * Math.cos(phi)
                        * variation * yScale;

                double z = size * Math.sin(phi)
                        * Math.sin(theta) * variation * zScale;

                rock.addVertex(x, y, z);
            }
        }

        // 3. Alsó pólus: pontosan egy vertex
        int bottomPole = (rings - 1) * segments + 1;

        rock.addVertex(0, -size * yScale, 0);

        // 4. Felső pólus összekötése az első gyűrűvel
        for (int j = 0; j < segments; j++) {

            int current = 1 + j;
            int next = 1 + (j + 1) % segments;

            rock.addFace(0, next, current);
        }

        // 5. Köztes gyűrűk összekötése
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

        // 6. Utolsó gyűrű összekötése az alsó pólussal
        int lastRingStart = 1 + (rings - 2) * segments;

        for (int j = 0; j < segments; j++) {

            int current = lastRingStart + j;
            int next = lastRingStart + (j + 1) % segments;

            rock.addFace(bottomPole, current, next);
        }
    }
}
