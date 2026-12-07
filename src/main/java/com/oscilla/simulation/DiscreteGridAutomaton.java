package com.oscilla.simulation;

import java.util.Arrays;
import java.util.Random;

public abstract class DiscreteGridAutomaton {
    protected final Random rand = new Random();
    protected int[][] grid;
    private int[][] initialGrid;

    protected abstract void initializeGrid();
    public abstract void step();

    public void newGrid() {
        initializeGrid();
        initialGrid = copyGrid(grid);
    }

    public int[][] getGrid() {
        return grid;
    }

    public int[][] getInitialGrid() {
        return initialGrid;
    }

    public void restoreGrid() {
        grid = copyGrid(initialGrid);
    }

    private int[][] copyGrid(int[][] source) {
        int[][] copy = new int[source.length][];

        for (int i = 0; i < source.length; i++) {
            copy[i] = Arrays.copyOf(source[i], source[i].length);
        }

        return copy;
    }
}
