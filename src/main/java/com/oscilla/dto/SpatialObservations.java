package com.oscilla.dto;

import java.util.Map;

public record SpatialObservations(
        double globalFiringProbability,
        Map<Integer, Double> relativeFiringLikelihood
) {}
