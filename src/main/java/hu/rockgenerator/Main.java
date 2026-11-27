
package hu.rockgenerator;

import hu.rockgenerator.exporter.GlbExporter;
import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockSettings;
import hu.rockgenerator.model.RockStyle;

import java.io.IOException;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {

        // Generation settings
        RockSettings settings = new RockSettings(
                1.0,          // Size
                0.3,          // Roughness
                4,            // Detail
                12345L,       // Random seed
                1,            // Count
                RockStyle.ROUNDED
        );

        // Generate rock
        RockGenerator generator = new RockGenerator();
        Rock rock = generator.generate(settings);

        // Export generated rock
        GlbExporter exporter = new GlbExporter();

        try {
            Path output = Path.of("output", "rock.glb");

            exporter.export(rock, output);

            System.out.println("Rock generated successfully!");
            System.out.println("Exported to: " + output.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Failed to export rock: " + e.getMessage());
        }
    }
}
