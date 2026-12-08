package com.oscilla.service;

import com.oscilla.dto.Observations;
import com.oscilla.dto.SimulationState;
import com.oscilla.dto.SpatialObservations;
import com.oscilla.observation.SpatialCorrelation;
import com.oscilla.observation.TransitionDensity;
import org.springframework.stereotype.Service;

import com.oscilla.simulation.Synaptic;

import java.util.HashMap;
import java.util.Map;

@Service
public class SynapticService {

    private final Synaptic synaptic = new Synaptic();
    private Double transitionDensity;
    private Double transitionDensityDelta;

    public int[][] getGrid() {
        return synaptic.getGrid();
    }

    public int[][] getInitialGrid() {
        return synaptic.getInitialGrid();
    }

    public void restoreGrid() {
        synaptic.restoreGrid();
        transitionDensity = null;
        transitionDensityDelta = null;
    }

    public void step() {
        int[][] previousGrid = synaptic.getGrid();
        Double previousDensity = transitionDensity;
        synaptic.step();
        int[][] currentGrid = synaptic.getGrid();
        transitionDensity = TransitionDensity.compute(previousGrid, currentGrid);
        if (previousDensity != null) {
            transitionDensityDelta = TransitionDensity.computeDelta(previousDensity, transitionDensity);
        }
    }

    public void newGrid() {
        synaptic.newGrid();
        transitionDensity = null;
        transitionDensityDelta = null;
    }

    public SimulationState getSimulationState() {
        Observations observations = new Observations(
                getTransitionDensity(),
                getTransitionDensityDelta(),
                getSpatialObservations()
        );

        return new SimulationState(
                getGrid(),
                observations
        );
    }

    public Double getTransitionDensity() {
        return transitionDensity;
    }

    public Double getTransitionDensityDelta() {
        return transitionDensityDelta;
    }

    public SpatialObservations getSpatialObservations() {
        double globalProbability = SpatialCorrelation.globalFiringProbability(getGrid());

        Map<Integer, Double> relativeFiringLikelihood = new HashMap<>();

        relativeFiringLikelihood.put(1, computeSpatialCorrelation(1));
        relativeFiringLikelihood.put(2, computeSpatialCorrelation(2));
        relativeFiringLikelihood.put(5, computeSpatialCorrelation(5));

        return new SpatialObservations(
                globalProbability,
                relativeFiringLikelihood
        );
    }

    public Double computeSpatialCorrelation(int distance) {
        int[][] grid = getGrid();
        Double globalFiringProbability = SpatialCorrelation.globalFiringProbability(grid);
        Double conditionalFiringProbability = SpatialCorrelation.conditionalFiringProbability(grid, distance);

        if (conditionalFiringProbability == null) {
            return null;
        }
        return conditionalFiringProbability / globalFiringProbability;
    }
}
