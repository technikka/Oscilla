package com.oscilla.service;

import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import com.oscilla.simulation.Synaptic;

@Service
public class SynapticService {

    private final Synaptic synaptic = new Synaptic();

    public int[][] getGrid() {
        return synaptic.getGrid();
    }

    public void step() {
        synaptic.step();
    }

    @PreDestroy
    public void shutdown() {
        synaptic.shutdown();
    }
}
