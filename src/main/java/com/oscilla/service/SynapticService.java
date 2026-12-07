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

    public int[][] getGrid() {
        return synaptic.getGrid();
    }

    public void restoreGrid() {
        synaptic.restoreGrid();
        transitionDensity = null;
    }

    public void step() {
        int[][] previousGrid = synaptic.getGrid();
        synaptic.step();
        int[][] currentGrid = synaptic.getGrid();
        transitionDensity = TransitionDensity.compute(previousGrid, currentGrid);
    }

    public void newGrid() {
        synaptic.newGrid();
        transitionDensity = null;
    }

    public SimulationState getSimulationState() {
        Observations observations = new Observations(
                getTransitionDensity()
        );

        return new SimulationState(
                getGrid(),
                observations
        );
    }

    public Double getTransitionDensity() {
        return transitionDensity;
    }
}
