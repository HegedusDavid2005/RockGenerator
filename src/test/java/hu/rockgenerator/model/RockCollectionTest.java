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
    @Test
    void shouldReturnRocksSortedBySize() {
        RockCollection collection = new RockCollection();

        RockSettings largeSettings = new RockSettings(
                3.0, 0.5, 4, 100L, 1, RockStyle.ROUNDED
        );

        RockSettings smallSettings = new RockSettings(
                1.0, 0.5, 4, 200L, 1, RockStyle.ROUNDED
        );

        RockSettings mediumSettings = new RockSettings(
                2.0, 0.5, 4, 300L, 1, RockStyle.ROUNDED
        );

        collection.addRock(new Rock(largeSettings));
        collection.addRock(new Rock(smallSettings));
        collection.addRock(new Rock(mediumSettings));

        List<Rock> sorted = collection.getRocksSortedBySize();

        assertEquals(1.0, sorted.get(0).getSettings().getSize());
        assertEquals(2.0, sorted.get(1).getSettings().getSize());
        assertEquals(3.0, sorted.get(2).getSettings().getSize());

        // Az eredeti sorrend nem változhat meg.
        assertEquals(3.0, collection.getRocks().get(0).getSettings().getSize());
    }
}