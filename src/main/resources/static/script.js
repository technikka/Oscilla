const canvas = document.getElementById('synapticCanvas');
const ctx = canvas.getContext('2d');
const stepButton = document.getElementById('step-control');
const playButton = document.getElementById('play-control');
const resetButton = document.getElementById('reset-control');
const newButton = document.getElementById('new-control');
const playIcon = document.getElementById('play-icon');
const playLabel = document.getElementById('play-label');

const speedButtons = document.querySelectorAll('[data-speed]');

let stepping = false;
let animationInterval = null;
let simulationSpeed = 1;
const baseInterval = 200;

stepButton.addEventListener('click', () => {
    stepGrid();
});

playButton.addEventListener('click', () => {
    if (animationInterval === null) {
        animationInterval = setInterval(
            stepGrid, baseInterval / simulationSpeed
        );

        playLabel.textContent = 'Pause';
        playIcon.setAttribute('d', 'M9 4v16 M15 4v16');

    } else {
        clearInterval(animationInterval);
        animationInterval = null;

        playLabel.textContent = 'Play';
        playIcon.setAttribute('d', 'M6 3 20 12 6 21Z');

        silenceAudio();
    }
});

resetButton.addEventListener('click', resetGrid);

newButton.addEventListener('click', newGrid);

speedButtons.forEach(button => {
    button.addEventListener('click', () => {
        simulationSpeed = Number(button.dataset.speed);

        speedButtons.forEach(option => {
            option.setAttribute('aria-pressed', option === button);
        });

        if (animationInterval !== null) {
            clearInterval(animationInterval);

            animationInterval = setInterval(
                stepGrid, baseInterval / simulationSpeed
            );
        }
    });
});

async function resetGrid() {
    const response = await fetch('/reset', { method: 'POST' });
    const state = await response.json();
    drawGrid(state.grid);
    updateObservations(state.observations);
}

async function newGrid() {
    const response = await fetch('/new', { method: 'POST' });
    const state = await response.json();
    drawGrid(state.grid);
    updateObservations(state.observations);
}

async function stepGrid() {
    if (stepping) return;

    stepping = true;

    try {
        const response = await fetch('/step', { method: 'POST' });
        const state = await response.json();
        drawGrid(state.grid);
        updateObservations(state.observations);
        if (animationInterval !== null) {
            updateAmplitude(state.observations.transitionDensityDelta);
        }
    } finally {
        stepping = false;
    }
}

async function getGrid() {
    const response = await fetch('/grid');
    const state = await response.json();
    drawGrid(state.grid);
    updateObservations(state.observations);
}

function drawGrid(grid) {
    const cellSize = canvas.width / grid[0].length;

    const colors = ['#111827', '#45dfff', '#a66aff'];

    for (let row = 0; row < grid.length; row++) {
        for (let col = 0; col < grid[row].length; col++) {
            ctx.fillStyle = colors[grid[row][col]];
            ctx.fillRect(col * cellSize, row * cellSize, cellSize, cellSize);
        }
    }
}

function updateObservations(observations) {
    const spatial = observations?.spatialObservations;

    const probability = document.getElementById('global-probability');
    const correlations = document.getElementById('spatial-correlations');

    correlations.replaceChildren();

    probability.textContent = spatial
        ? (spatial.globalFiringProbability * 100).toFixed(2) + '%'
        : '—';

    if (!spatial) return;

    for (const [distance, ratio] of Object.entries(spatial.relativeFiringLikelihood)) {
        const row = document.createElement('div');
        row.className = 'observation-row';

        const label = document.createElement('span');
        label.textContent = `Distance ${distance}`;

        const value = document.createElement('span');
        value.textContent = ratio == null ? '—' : ratio.toFixed(2) + '×';

        row.append(label, value);
        correlations.appendChild(row);
    }
}

function downloadGrid(grid, filename) {
    const json = JSON.stringify(grid);
    const blob = new Blob([json], { type: "application/json" });
    const url = URL.createObjectURL(blob);

    const link = document.createElement("a");
    link.href = url;
    link.download = filename;
    link.click();

    URL.revokeObjectURL(url);
}

async function exportInitialGrid() {
    const response = await fetch("/grid/initial");
    const grid = await response.json();

    downloadGrid(grid, "oscilla-initial-grid.json");
}

async function exportCurrentGrid() {
    const response = await fetch("/grid");
    const state = await response.json();

    downloadGrid(state.grid, "oscilla-current-grid.json");
}

getGrid();