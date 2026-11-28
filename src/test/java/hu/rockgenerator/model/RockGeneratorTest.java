package hu.rockgenerator.model;

import hu.rockgenerator.RockGenerator;
import hu.rockgenerator.exception.RockGenerationException;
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

    @Test
    void shouldThrowRockGenerationExceptionForNullSettings() {
        RockGenerator generator = new RockGenerator();

        assertThrows(RockGenerationException.class, () ->
                generator.generate(null)
        );
    }
    @Test
    void shouldGenerateFacetedRock() {
        RockGenerator generator = new RockGenerator();

        RockSettings settings = new RockSettings(
                1.0, 0.5, 4, 12345L, 1, RockStyle.FACETED
        );

        Rock rock = generator.generate(settings);

        assertNotNull(rock);
        assertFalse(rock.getVertices().isEmpty());
        assertFalse(rock.getFaces().isEmpty());
    }
    @Test
    void shouldGenerateSameGeometryWithSameSeed() {
        RockGenerator generator = new RockGenerator();

        RockSettings settings = new RockSettings(
                1.0, 0.5, 4, 12345L, 1, RockStyle.ROUNDED
        );

        Rock firstRock = generator.generate(settings);
        Rock secondRock = generator.generate(settings);

        assertEquals(
                firstRock.getVertices().size(),
                secondRock.getVertices().size()
        );

        for (int i = 0; i < firstRock.getVertices().size(); i++) {
            assertArrayEquals(
                    firstRock.getVertices().get(i),
                    secondRock.getVertices().get(i)
            );
        }
    }
}
