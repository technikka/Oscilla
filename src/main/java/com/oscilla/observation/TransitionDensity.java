package com.oscilla.observation;

public class TransitionDensity {

    public static double compute(int[][] previousGrid, int[][] currentGrid) {
        if (previousGrid.length == 0 || previousGrid[0].length == 0 ||
                currentGrid.length == 0 || currentGrid[0].length == 0) {
            throw new IllegalArgumentException("Grids must not be empty.");
        }

        if (previousGrid.length != currentGrid.length ||
                previousGrid[0].length != currentGrid[0].length) {
            throw new IllegalArgumentException("Grid dimensions must match.");
        }

        int numRows = previousGrid.length;
        int numColumns = previousGrid[0].length;
        double numCells = numRows * numColumns;

        int transitionCount = 0;

        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numColumns; col++) {
                if (previousGrid[row][col] != currentGrid[row][col]) {
                    transitionCount++;
                }
            }
        }
        return transitionCount / numCells;
    }

    public static Double computeDelta(Double previousDensity, Double currentDensity) {
        return currentDensity - previousDensity;
    }
}
