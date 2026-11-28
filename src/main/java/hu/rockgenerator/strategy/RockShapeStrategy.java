package hu.rockgenerator.strategy;

public interface RockShapeStrategy {

    double calculateVariation(
            double largeNoise,
            double mediumNoise,
            double smallNoise,
            double roughness
    );
}