package com.oscilla.controller;

import com.oscilla.dto.Observations;
import com.oscilla.dto.SimulationState;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oscilla.service.SynapticService;

@RestController
public class SynapticController {

    private final SynapticService synapticService;

    public SynapticController(SynapticService synapticService) {
        this.synapticService = synapticService;
    }

    @GetMapping("/grid")
    public SimulationState getGrid() {
        return synapticService.getSimulationState();
    }

    @GetMapping("/grid/initial")
    public int[][] getInitialGrid() {
        return synapticService.getInitialGrid();
    }

    @PostMapping("/step")
    public SimulationState step() {
        synapticService.step();
        return synapticService.getSimulationState();
    }

    @PostMapping("/reset")
    public SimulationState resetGrid() {
        synapticService.restoreGrid();
        return synapticService.getSimulationState();
    }

    @PostMapping("/new")
    public SimulationState newGrid() {
        synapticService.newGrid();
        return synapticService.getSimulationState();
    }
}
