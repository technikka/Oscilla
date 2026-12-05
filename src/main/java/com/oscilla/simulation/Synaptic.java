package com.oscilla.simulation;

import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Synaptic implements CellularAutomaton {

    private int[][] grid;
    // Persistent thread pool whose workers are reused across generations.
    private final ExecutorService executor;

    public Synaptic() {
        Random rand = new Random(2485);
        initializeGrid(rand);

        // creates a thread pool with two worker threads
        executor = Executors.newFixedThreadPool(2);
    }

    private void initializeGrid(Random rand) {
        grid = new int[500][500];

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                int state = rand.nextDouble() < 0.15 ? 1 : 0;
                grid[row][col] = state;
            }
        }
    }

    @Override
    public int[][] getGrid() {
        return grid;
    }

    private void computeNextRows(int startRow, int endRow, int[][] nextGrid) {
        for (int row = startRow; row < endRow; row++) {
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
                    // Firing Cells become refactory
                } else if (state == 1) {
                    nextGrid[row][col] = 2;
                    // Refactory cells become off
                } else {
                    nextGrid[row][col] = 0;
                }
            }
        }

    }

    // Future<?> is what is returned by ExecutorService.submit()
    private Future<?>  submitTask(int startRow, int endRow, int[][] nextGrid) {
        Runnable task = new Runnable() {
            @Override
            public void run() {
                computeNextRows(startRow, endRow, nextGrid);
            }
        };

        /* Schedules the Runnable for execution by an available
         worker thread and returns a Future representing the task. */
        return executor.submit(task);
    }

    @Override
    /* "Synchronized" prevent concurrent callers from computing overlapping generations.
       Worker tasks within a generation can still execute in parallel. */
    public synchronized void  step() {
        int[][] nextGrid = new int[grid.length][grid[0].length];

        int midPoint = grid.length / 2;

        // Future<?> is like receipt of submitted task, it gives us isDone(), get(), cancel(), etc.
        // Submit both tasks before waiting so they can execute concurrently.
        Future<?> taskA = submitTask(0, midPoint, nextGrid);
        Future<?> taskB = submitTask(midPoint, grid.length, nextGrid);

        try {
            /* Blocks the calling thread until each task completes.
               Runnable has no return value, so Future.get() returns null.
               Unlike join(), get() does not require the worker thread to terminate. */
            taskA.get();
            taskB.get();
        } catch (InterruptedException e) {
            // The calling thread was interrupted while waiting.
            Thread.currentThread().interrupt();
            return;
        } catch (ExecutionException e) {
            // An exception occurred during execution of a worker task.
            throw new RuntimeException("Simulation task failed", e.getCause());
        }

        grid = nextGrid;
    }

    public void shutdown() {
        executor.shutdown();
    }

    @Override
    public void reset() {
        // some code
    }

}