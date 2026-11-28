
package hu.rockgenerator;

import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockSettings;
import hu.rockgenerator.model.RockCollection;
import hu.rockgenerator.exception.RockGenerationException;

public class RockGenerator {

    private final RockMeshBuilder meshBuilder;

    public RockGenerator() {
        this.meshBuilder = new RockMeshBuilder();
    }

    public Rock generate(RockSettings settings) {

        if (settings == null) {
            throw new RockGenerationException("Rock settings cannot be null.");
        }

        try {
            Rock rock = new Rock(settings);
            meshBuilder.build(rock, settings);
            return rock;

        } catch (RuntimeException e) {
            throw new RockGenerationException(
                    "Failed to generate rock with seed: " + settings.getSeed(),
                    e
            );
        }
    }

    public RockCollection generateAll(RockSettings settings) {

        RockCollection collection = new RockCollection();

        for (int i = 0; i < settings.getCount(); i++) {

            RockSettings individualSettings = new RockSettings(
                    settings.getSize(),
                    settings.getRoughness(),
                    settings.getDetail(),
                    settings.getSeed() + i,
                    1,
                    settings.getStyle()
            );

            Rock rock = generate(individualSettings);

            collection.addRock(rock);
        }

        return collection;
    }
}
