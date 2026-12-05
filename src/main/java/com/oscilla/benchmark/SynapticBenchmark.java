package com.oscilla.benchmark;

import com.oscilla.simulation.Synaptic;

import java.util.Arrays;

public class SynapticBenchmark {

    public static void main(String[] args) {

        Synaptic synapticWarmUp = new Synaptic();
        for (int i = 0; i < 1000; ++i) {
            synapticWarmUp.step();
        }

        Synaptic synaptic = new Synaptic();

        long startTime = System.nanoTime();

        for (int i = 0; i < 1000; ++i) {
            synaptic.step();
        }

        long endTime = System.nanoTime();

        synapticWarmUp.shutdown();
        synaptic.shutdown();

        long duration = endTime - startTime;
        double milliseconds = duration / 1_000_000.0;

        System.out.printf("Total: %.2f ms%n", milliseconds);
        System.out.printf("Per generation: %.4f ms%n", milliseconds / 1000);
    }
}
