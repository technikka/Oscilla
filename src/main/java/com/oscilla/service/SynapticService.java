package com.oscilla.service;

import com.oscilla.dto.Observations;
import com.oscilla.dto.SimulationState;
import com.oscilla.observation.TransitionDensity;
import org.springframework.stereotype.Service;

import com.oscilla.simulation.Synaptic;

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
                getTransitionDensityDelta()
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
}
