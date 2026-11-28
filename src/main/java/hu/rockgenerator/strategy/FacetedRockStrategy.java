package hu.rockgenerator.strategy;

public class FacetedRockStrategy implements RockShapeStrategy {

    @Override
    public double calculateVariation(
            double largeNoise,
            double mediumNoise,
            double smallNoise,
            double roughness
    ) {
        double angularLarge = Math.copySign(
                Math.pow(Math.abs(largeNoise), 0.7),
                largeNoise
        );

        double angularMedium = Math.copySign(
                Math.pow(Math.abs(mediumNoise), 0.7),
                mediumNoise
        );

        return 1.0 + roughness * (
                angularLarge * 0.85
                        + angularMedium * 0.40
                        + smallNoise * 0.08
        );
    }
}