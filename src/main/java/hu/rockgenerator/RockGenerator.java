
package hu.rockgenerator;

import hu.rockgenerator.model.Rock;
import hu.rockgenerator.model.RockSettings;

public class RockGenerator {

    private final RockMeshBuilder meshBuilder;

    public RockGenerator() {
        this.meshBuilder = new RockMeshBuilder();
    }

    public Rock generate(RockSettings settings) {

        Rock rock = new Rock(settings);

        meshBuilder.build(rock, settings);

        return rock;
    }
}
