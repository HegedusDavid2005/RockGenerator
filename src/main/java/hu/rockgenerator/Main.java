package hu.rockgenerator;

import hu.rockgenerator.exporter.GlbExporter;
import hu.rockgenerator.exception.RockGenerationException;
import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockCollection;
import hu.rockgenerator.model.RockSettings;
import hu.rockgenerator.model.RockStyle;
import hu.rockgenerator.persistence.SettingsStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final RockGenerator generator = new RockGenerator();
    private static final GlbExporter exporter = new GlbExporter();
    private static final SettingsStorage storage = new SettingsStorage();

    private static RockSettings currentSettings;

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       ROCK GENERATOR");
        System.out.println("================================");

        boolean running = true;

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Generate rocks");
            System.out.println("2. Save current settings");
            System.out.println("3. Load settings");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> generateRocks();
                case "2" -> saveSettings();
                case "3" -> loadSettings();
                case "4" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
    private static void generateRocks() {
        try {
            System.out.println("\n--- ROCK GENERATION ---");

            System.out.print("Size: ");
            double size = Double.parseDouble(scanner.nextLine());

            System.out.print("Roughness (0.0 - 1.0): ");
            double roughness = Double.parseDouble(scanner.nextLine());

            System.out.print("Detail (1 - 6): ");
            int detail = Integer.parseInt(scanner.nextLine());

            System.out.print("Random seed: ");
            long seed = Long.parseLong(scanner.nextLine());

            System.out.print("Number of rocks: ");
            int count = Integer.parseInt(scanner.nextLine());

            System.out.println("Select style:");
            System.out.println("1. Rounded");
            System.out.println("2. Faceted");
            System.out.print("Choice: ");

            String styleChoice = scanner.nextLine();

            RockStyle style = switch (styleChoice) {
                case "1" -> RockStyle.ROUNDED;
                case "2" -> RockStyle.FACETED;
                default -> throw new IllegalArgumentException("Invalid rock style.");
            };

            currentSettings = new RockSettings(
                    size, roughness, detail, seed, count, style
            );

            RockCollection rocks = generator.generateAll(currentSettings);

            exportRocks(rocks);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } catch (RockGenerationException e) {
            System.out.println("Generation failed: " + e.getMessage());
        }
    }
    private static void exportRocks(RockCollection rocks) {
        try {
            Path outputDirectory = Path.of("output");

            for (int i = 0; i < rocks.getSize(); i++) {
                Rock rock = rocks.getRocks().get(i);

                Path output = outputDirectory.resolve(
                        "rock_" + (i + 1) + ".glb"
                );

                exporter.export(rock, output);

                System.out.println("Exported: " + output.toAbsolutePath());
            }

            System.out.println("All rocks generated successfully!");

        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }
    private static void saveSettings() {
        if (currentSettings == null) {
            System.out.println("No settings available. Generate rocks or load settings first.");
            return;
        }

        try {
            Path file = Path.of("settings.json");

            storage.save(currentSettings, file);

            System.out.println("Settings saved successfully: "
                    + file.toAbsolutePath());

        } catch (RockGenerationException e) {
            System.out.println("Failed to save settings: " + e.getMessage());
        }
    }
    private static void loadSettings() {
        try {
            Path file = Path.of("settings.json");

            currentSettings = storage.load(file);

            System.out.println("Settings loaded successfully!");
            System.out.println("Size: " + currentSettings.getSize());
            System.out.println("Roughness: " + currentSettings.getRoughness());
            System.out.println("Detail: " + currentSettings.getDetail());
            System.out.println("Seed: " + currentSettings.getSeed());
            System.out.println("Count: " + currentSettings.getCount());
            System.out.println("Style: " + currentSettings.getStyle());

        } catch (RockGenerationException e) {
            System.out.println("Failed to load settings: " + e.getMessage());
        }
    }
}