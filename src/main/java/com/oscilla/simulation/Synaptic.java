package com.oscilla.simulation;

public class Synaptic extends DiscreteGridAutomaton {

    public Synaptic() {
        newGrid();
    }

    @Override
    protected void initializeGrid() {
        grid = new int[100][100];

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                int state = rand.nextDouble() < 0.15 ? 1 : 0;
                grid[row][col] = state;
            }
        }
    }

    @Override
    public void step() {
        int[][] nextGrid = new int[grid.length][grid[0].length];

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                int state = grid[row][col];

                // Off cells become firing if exactly two neighbors are firing.
                int neighborsFiring = 0;

                if (state == 0) {
                    // Check neighbors
                    for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
                        for (int colOffset = -1; colOffset <= 1; colOffset++) {

                            // Skip self
                            if (rowOffset == 0 && colOffset == 0) {
                                continue;
                            }

                            int neighborRow = row + rowOffset;
                            int neighborCol = col + colOffset;

                            // Skip neighbors outside grid boundaries
                            if (neighborRow < 0 || neighborRow >= grid.length ||
                                    neighborCol < 0 || neighborCol >= grid[neighborRow].length) {
                                continue;
                            }

                            // Count firing neighbors
                            if (grid[neighborRow][neighborCol] == 1) {
                                neighborsFiring++;
                            }
                        }
                    }

                    // Apply Brian's Brain rule
                    if (neighborsFiring == 2) {
                        nextGrid[row][col] = 1;
                    }
                    // Firing Cells become refractory
                } else if (state == 1) {
                    nextGrid[row][col] = 2;
                    // Refractory cells become off
                } else {
                    nextGrid[row][col] = 0;
                }
            }
        }

        grid = nextGrid;
    }
}