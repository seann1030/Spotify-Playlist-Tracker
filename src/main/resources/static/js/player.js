let deviceId;

window.onSpotifyWebPlaybackSDKReady = () => {
    console.log("Initializing Spotify Web Playback SDK...");

    if (!window.accessToken) {
        console.error("No access token found!");
        document.getElementById("player-status").innerText = "Missing access token.";
        return;
    }

    const player = new Spotify.Player({
        name: 'Web Playback SDK Player',
        getOAuthToken: cb => { cb(window.accessToken); },
        volume: 0.4
    });

    player.addListener('ready', ({ device_id }) => {
        deviceId = device_id;
        console.log('Ready with Device ID', device_id);
        document.getElementById('player-status').innerText = "Player ready!";
    });

    player.addListener('not_ready', ({ device_id }) => {
        console.log('Device ID has gone offline', device_id);
    });

    player.connect();
};

function playTrack(button) {
    const trackUri = button.getAttribute('data-uri');
    if (!deviceId) {
        alert("Player not ready yet!");
        return;
    }

    // Activate device and start playback
    fetch('https://api.spotify.com/v1/me/player', {
        method: 'PUT',
        body: JSON.stringify({ device_ids: [deviceId], play: true }),
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${window.accessToken}`
        }
    }).then(() => {
        return fetch(`https://api.spotify.com/v1/me/player/play?device_id=${deviceId}`, {
            method: 'PUT',
            body: JSON.stringify({ uris: [trackUri] }),
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${window.accessToken}`
            }
        });
    }).catch(err => console.error('Error activating or playing track', err));
}
