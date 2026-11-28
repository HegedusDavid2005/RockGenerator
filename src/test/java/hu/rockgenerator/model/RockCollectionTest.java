package hu.rockgenerator.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RockCollectionTest {

    @Test
    void shouldAddRockToCollection() {
        RockCollection collection = new RockCollection();
        RockSettings settings = new RockSettings(
                1.0, 0.5, 4, 12345L, 1, RockStyle.ROUNDED
        );
        Rock rock = new Rock(settings);

        collection.addRock(rock);

        assertEquals(1, collection.getSize());
        assertEquals(rock, collection.getRocks().get(0));
    }

    @Test
    void shouldStartWithEmptyCollection() {
        RockCollection collection = new RockCollection();

        assertEquals(0, collection.getSize());
        assertTrue(collection.getRocks().isEmpty());
    }

    @Test
    void shouldRejectNullRock() {
        RockCollection collection = new RockCollection();

        assertThrows(IllegalArgumentException.class, () ->
                collection.addRock(null)
        );
    }

    @Test
    void shouldNotAllowExternalModification() {
        RockCollection collection = new RockCollection();

        assertThrows(UnsupportedOperationException.class, () ->
                collection.getRocks().add(null)
        );
    }

    @Test
    void shouldStoreMultipleRocks() {
        RockCollection collection = new RockCollection();

        RockSettings settings = new RockSettings(
                1.0, 0.5, 4, 12345L, 1, RockStyle.ROUNDED
        );

        Rock firstRock = new Rock(settings);
        Rock secondRock = new Rock(settings);

        collection.addRock(firstRock);
        collection.addRock(secondRock);

        assertEquals(2, collection.getSize());
    }
}