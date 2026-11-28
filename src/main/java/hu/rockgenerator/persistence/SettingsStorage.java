package hu.rockgenerator.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import hu.rockgenerator.exception.RockGenerationException;
import hu.rockgenerator.model.RockSettings;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SettingsStorage {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void save(RockSettings settings, Path filePath) {
        if (settings == null) {
            throw new RockGenerationException("Cannot save null settings.");
        }

        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(writer, settings);

        } catch (IOException e) {
            throw new RockGenerationException(
                    "Failed to save rock settings.", e
            );
        }
    }

    public RockSettings load(Path filePath) {
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            return objectMapper.readValue(reader, RockSettings.class);

        } catch (IOException e) {
            throw new RockGenerationException(
                    "Failed to load rock settings.", e
            );
        }
    }
}