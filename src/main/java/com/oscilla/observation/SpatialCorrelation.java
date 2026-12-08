package com.oscilla.observation;

public class SpatialCorrelation {

    // Given that a cell is firing, is another cell at distance D
    // more or less likely to be firing than an arbitrary cell?

    private record CellPosition(int row, int col) {}
    private record NeighborCounts(int numCells, int cellsFiring) {}

    private static NeighborCounts countNeighborsAtDistance(int[][] grid, CellPosition cellPosition, int distance) {

        int numCells = 0;
        int cellsFiring = 0;

        for (int rowOffset = -distance; rowOffset <= distance; rowOffset++) {
            for (int colOffset = -distance; colOffset <= distance; colOffset++) {

                int neighborRow = cellPosition.row + rowOffset;
                int neighborCol = cellPosition.col + colOffset;

                // Skip neighbors outside grid boundaries
                if (neighborRow < 0 || neighborRow >= grid.length ||
                        neighborCol < 0 || neighborCol >= grid[neighborRow].length) {
                    continue;
                }

                // Skip cells not at distance
                if (Math.abs(rowOffset) != distance &&
                        Math.abs(colOffset) != distance) {
                    continue;
                }

                numCells++;

                // Count firing neighbors
                if (grid[neighborRow][neighborCol] == 1) {
                    cellsFiring++;
                }
            }
        }
        return new NeighborCounts(numCells, cellsFiring);
    }


    public static double globalFiringProbability(int[][] grid) {
        int numRows = grid.length;
        int numColumns = grid[0].length;
        double numCells = numRows * numColumns;

        int numFiring = 0;

        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numColumns; col++) {
                if (grid[row][col] == 1) {
                    numFiring++;
                }
            }
        }

        return numFiring / numCells;
    }

    public static Double conditionalFiringProbability(int[][] grid, int distance) {
        int numRows = grid.length;
        int numColumns = grid[0].length;

        int numCells = 0;
        int cellsFiring = 0;

        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numColumns; col++) {
                if (grid[row][col] == 1) {
                    CellPosition cellPosition = new CellPosition(row, col);
                    NeighborCounts counts = countNeighborsAtDistance(grid, cellPosition, distance);
                    numCells += counts.numCells;
                    cellsFiring += counts.cellsFiring;
                }
            }
        }
        if (numCells == 0) {
            return null;
        }
        return (double) cellsFiring / numCells;
    }
}
