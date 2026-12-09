# Oscilla

**Oscilla** is an experimental laboratory exploring how simple computational rules can give rise to complex patterns, movement, and sound.

Inspired by artificial life, cellular automata, complex systems, and a love of organized sound, Oscilla investigates the relationship between emergent behavior and sonic expression.

Can patterns of cellular activity become rhythms, textures, or something resembling music?

## Experiment 01: Synaptic

The first experiment, **Synaptic**, is based on *Brian's Brain*, a three-state cellular automaton in which cells cycle through firing, refractory, and inactive states.

Synaptic currently operates on a 100 × 100 grid with randomized initial conditions. I've begun experimenting with different ways of measuring cellular activity and mapping those observations to properties of sound.


<p align="center">
  <img src="assets/synaptic.png" alt="Oscilla - Experiment 01: Synaptic" width="70%">
</p>


## Current Features

- Synchronous cellular automaton updates using double buffering
- Sonification through dynamic mapping of simulation measurements to sound
- Extensible simulation architecture with independent observation algorithms
- Experimental spatial observations of firing probability and relative firing likelihood at varying distances
- Experimental temporal observations of transition density and its change between generations
- Performance benchmarking of generation updates
- Real-time visualization and interactive simulation controls
- Preservation, restoration, and JSON export of simulation states


## Experimental Development

A separate experimental branch explores multithreading by parallelizing generation computations. The goal is to benchmark single-threaded and multithreaded implementations under equivalent simulation conditions to evaluate the performance benefits and overhead of parallel execution.

The `main` branch currently retains the single-threaded implementation.



## Technology

- **Java 21:** Simulation logic and quantitative observations
- **Spring Boot:** Application framework and REST API
- **HTML, CSS, JavaScript:** Browser-based interface
- **Canvas API:** Visualization
- **Web Audio API:** Sound synthesis

## Running Locally

Requires Java 21.

```bash
./mvnw spring-boot:run
```

Open `http://localhost:8080` in your browser.

## Status

**Early development / Work in progress**

Oscilla is intended to grow organically as a collection of small experiments in emergent audiovisual behavior. The emphasis is on curiosity, exploration, and discovering what simple systems can create.
