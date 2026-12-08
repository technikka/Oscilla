package com.oscilla.dto;

public record Observations(
        Double transitionDensity,
        Double transitionDensityDelta,
        SpatialObservations spatialObservations
)
{}
