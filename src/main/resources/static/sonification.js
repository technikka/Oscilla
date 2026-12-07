const soundButton = document.getElementById('sound-control');
const soundLabel = document.getElementById('sound-label');
const soundIndicator = document.getElementById('sound-indicator');

soundButton.addEventListener('click', toggleSound);

let audioContext = null;
let oscillator = null;
let gainNode = null;
const maxGain = 0.4;

function updateAmplitude(transitionDensityDelta) {
    if (gainNode === null) return;

    if (transitionDensityDelta === null) {
        silenceAudio();
        return;
    }

    gainNode.gain.value = Math.min(
        Math.abs(transitionDensityDelta) * 5,
        maxGain
    );
}

async function toggleSound() {
    if (audioContext === null) {
        await initializeAudio();
    } else if (audioContext.state === 'running') {
        await audioContext.suspend();
    } else {
        await audioContext.resume();
    }

    updateSoundButton();
}

function silenceAudio() {
    if (gainNode === null) return;

    gainNode.gain.value = 0;
}

async function initializeAudio() {
    if (audioContext !== null) return;

    audioContext = new AudioContext();

    oscillator = audioContext.createOscillator();
    gainNode = audioContext.createGain();

    oscillator.type = 'sine';
    oscillator.frequency.value = 220;
    gainNode.gain.value = 0;

    oscillator.connect(gainNode);
    gainNode.connect(audioContext.destination);

    await audioContext.resume();
    oscillator.start();
}

function updateSoundButton() {
    const enabled = audioContext.state === 'running';

    soundButton.setAttribute('aria-pressed', enabled);
    soundLabel.textContent = enabled ? 'Disable Sound' : 'Enable Sound';

    soundIndicator.setAttribute('d', enabled
        ? 'M15.54 8.46a5 5 0 0 1 0 7.07 M19.07 4.93a10 10 0 0 1 0 14.14'
        : 'm16 9 6 6m0-6-6 6'
    );
}





