package hu.rockgenerator.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RockSettingsTest {

    @Test
    void shouldCreateSettingsWithValidValues() {
        RockSettings settings = new RockSettings(
                1.0,
                0.5,
                4,
                12345L,
                5,
                RockStyle.ROUNDED
        );

        assertEquals(1.0, settings.getSize());
        assertEquals(0.5, settings.getRoughness());
        assertEquals(4, settings.getDetail());
        assertEquals(12345L, settings.getSeed());
        assertEquals(5, settings.getCount());
        assertEquals(RockStyle.ROUNDED, settings.getStyle());
    }

    @Test
    void shouldRejectNegativeSize() {
        assertThrows(IllegalArgumentException.class, () ->
                new RockSettings(-1.0, 0.5, 4, 12345L, 5, RockStyle.ROUNDED)
        );
    }

    @Test
    void shouldRejectInvalidRoughness() {
        assertThrows(IllegalArgumentException.class, () ->
                new RockSettings(1.0, 1.5, 4, 12345L, 5, RockStyle.ROUNDED)
        );
    }

    @Test
    void shouldRejectInvalidDetail() {
        assertThrows(IllegalArgumentException.class, () ->
                new RockSettings(1.0, 0.5, 0, 12345L, 5, RockStyle.ROUNDED)
        );
    }

    @Test
    void shouldRejectInvalidCount() {
        assertThrows(IllegalArgumentException.class, () ->
                new RockSettings(1.0, 0.5, 4, 12345L, 0, RockStyle.ROUNDED)
        );
    }

    @Test
    void shouldRejectNullStyle() {
        assertThrows(NullPointerException.class, () ->
                new RockSettings(1.0, 0.5, 4, 12345L, 5, null)
        );
    }
}