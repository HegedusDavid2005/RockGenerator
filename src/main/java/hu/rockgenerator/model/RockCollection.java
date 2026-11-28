package hu.rockgenerator.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

public class RockCollection {

    private final List<Rock> rocks;

    public RockCollection() {
        this.rocks = new ArrayList<>();
    }

    public void addRock(Rock rock) {
        if (rock == null) {
            throw new IllegalArgumentException("Rock cannot be null.");
        }

        rocks.add(rock);
    }

    public List<Rock> getRocks() {
        return Collections.unmodifiableList(rocks);
    }

    public int getSize() {
        return rocks.size();
    }
    public List<Rock> getRocksSortedBySize() {
        List<Rock> sortedRocks = new ArrayList<>(rocks);

        sortedRocks.sort(
                Comparator.comparingDouble(
                        rock -> rock.getSettings().getSize()
                )
        );

        return sortedRocks;
    }
}