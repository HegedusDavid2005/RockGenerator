
package hu.rockgenerator.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RockSettings {

    private final double size;
    private final double roughness;
    private final int detail;
    private final long seed;
    private final int count;
    private final RockStyle style;

    @JsonCreator
    public RockSettings(
            @JsonProperty("size") double size,
            @JsonProperty("roughness") double roughness,
            @JsonProperty("detail") int detail,
            @JsonProperty("seed") long seed,
            @JsonProperty("count") int count,
            @JsonProperty("style") RockStyle style
    ) {
        if (size <= 0 || !Double.isFinite(size)) {
            throw new IllegalArgumentException("Size must be positive and finite.");
        }

        if (roughness < 0 || roughness > 1 || !Double.isFinite(roughness)) {
            throw new IllegalArgumentException("Roughness must be between 0 and 1.");
        }

        if (detail < 1 || detail > 6) {
            throw new IllegalArgumentException("Detail must be between 1 and 6.");
        }

        if (count < 1) {
            throw new IllegalArgumentException("Count must be at least 1.");
        }

        this.size = size;
        this.roughness = roughness;
        this.detail = detail;
        this.seed = seed;
        this.count = count;
        this.style = Objects.requireNonNull(style, "Style cannot be null.");
    }

    public double getSize() {
        return size;
    }

    public double getRoughness() {
        return roughness;
    }

    public int getDetail() {
        return detail;
    }

    public long getSeed() {
        return seed;
    }

    public int getCount() {
        return count;
    }

    public RockStyle getStyle() {
        return style;
    }
}
