package com.oscilla.service;

import org.springframework.stereotype.Service;

import com.oscilla.simulation.Synaptic;

@Service
public class SynapticService {

    Synaptic synaptic = new Synaptic();

    public int[][] getGrid() {
        return synaptic.getGrid();
    }

    public void restoreGrid() {
        synaptic.restoreGrid();
    }

    public void step() {
        synaptic.step();
    }

    public void newGrid() {
        synaptic.newGrid();
    }
}
