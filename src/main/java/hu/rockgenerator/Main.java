
package hu.rockgenerator;

import hu.rockgenerator.exporter.GlbExporter;
import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockSettings;
import hu.rockgenerator.model.RockStyle;

import java.io.IOException;
import java.nio.file.Path;
import hu.rockgenerator.model.RockCollection;

public class Main {

    public static void main(String[] args) {

        // Generation settings
        RockSettings settings = new RockSettings(
                1.0,          // Size
                0.3,          // Roughness
                4,            // Detail
                12345L,       // Random seed
                5,            // Count
                RockStyle.ROUNDED
        );

        // Generate rock
        RockGenerator generator = new RockGenerator();
        RockCollection rocks = generator.generateAll(settings);

        // Export generated rock
        GlbExporter exporter = new GlbExporter();

        try {
            for (int i = 0; i < rocks.getSize(); i++) {

                Path output = Path.of("output", "rock_" + (i + 1) + ".glb");

                exporter.export(rocks.getRocks().get(i), output);

                System.out.println("Exported: " + output.toAbsolutePath());
            }

            System.out.println("All rocks generated successfully!");

        } catch (IOException e) {
            System.err.println("Failed to export rocks: " + e.getMessage());
        }
    }
}
