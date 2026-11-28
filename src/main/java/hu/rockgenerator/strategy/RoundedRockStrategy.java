package hu.rockgenerator.strategy;

public class RoundedRockStrategy implements RockShapeStrategy {

    @Override
    public double calculateVariation(
            double largeNoise,
            double mediumNoise,
            double smallNoise,
            double roughness
    ) {
        return 1.0 + roughness * (
                largeNoise * 0.65
                        + mediumNoise * 0.30
                        + smallNoise * 0.12
        );
    }
}