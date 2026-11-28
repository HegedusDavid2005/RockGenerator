package hu.rockgenerator.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
}