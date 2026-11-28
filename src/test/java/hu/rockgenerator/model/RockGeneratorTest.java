package hu.rockgenerator;

import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockCollection;
import hu.rockgenerator.model.RockSettings;
import hu.rockgenerator.model.RockStyle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RockGeneratorTest {

    @Test
    void shouldGenerateSingleRock() {
        RockGenerator generator = new RockGenerator();

        RockSettings settings = new RockSettings(
                1.0, 0.5, 4, 12345L, 1, RockStyle.ROUNDED
        );

        Rock rock = generator.generate(settings);

        assertNotNull(rock);
        assertFalse(rock.getVertices().isEmpty());
        assertFalse(rock.getFaces().isEmpty());
    }

    @Test
    void shouldGenerateRequestedNumberOfRocks() {
        RockGenerator generator = new RockGenerator();

        RockSettings settings = new RockSettings(
                1.0, 0.5, 4, 12345L, 5, RockStyle.ROUNDED
        );

        RockCollection collection = generator.generateAll(settings);

        assertEquals(5, collection.getSize());
    }

    @Test
    void shouldGenerateRocksWithDifferentSeeds() {
        RockGenerator generator = new RockGenerator();

        RockSettings settings = new RockSettings(
                1.0, 0.5, 4, 12345L, 3, RockStyle.ROUNDED
        );

        RockCollection collection = generator.generateAll(settings);

        assertEquals(12345L, collection.getRocks().get(0).getSettings().getSeed());
        assertEquals(12346L, collection.getRocks().get(1).getSettings().getSeed());
        assertEquals(12347L, collection.getRocks().get(2).getSettings().getSeed());
    }
}