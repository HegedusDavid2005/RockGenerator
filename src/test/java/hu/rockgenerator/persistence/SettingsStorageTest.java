package hu.rockgenerator.persistence;

import hu.rockgenerator.model.RockSettings;
import hu.rockgenerator.model.RockStyle;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SettingsStorageTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldSaveAndLoadSettings() throws Exception {
        SettingsStorage storage = new SettingsStorage();

        RockSettings original = new RockSettings(
                2.5,
                0.7,
                3,
                12345L,
                4,
                RockStyle.ROUNDED
        );

        Path file = tempDir.resolve("settings.json");

        storage.save(original, file);

        assertTrue(Files.exists(file));

        RockSettings loaded = storage.load(file);

        assertEquals(original.getSize(), loaded.getSize());
        assertEquals(original.getRoughness(), loaded.getRoughness());
        assertEquals(original.getDetail(), loaded.getDetail());
        assertEquals(original.getSeed(), loaded.getSeed());
        assertEquals(original.getCount(), loaded.getCount());
        assertEquals(original.getStyle(), loaded.getStyle());
    }
}