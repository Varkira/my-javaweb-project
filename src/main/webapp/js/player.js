class MusicPlayer {
    constructor() {
        this.audio = document.getElementById('audio');
        this.playlist = [];
        this.index = 0;
        this.lyricLines = [];
        this.init();
    }

    init() {
        this.audio.addEventListener('timeupdate', () => this.updateProgress());
        this.audio.addEventListener('ended', () => this.next());
        document.getElementById('progress').addEventListener('change', (e) => {
            this.audio.currentTime = (e.target.value / 100) * this.audio.duration;
        });
        document.getElementById('volume').addEventListener('change', (e) => {
            this.audio.volume = e.target.value / 100;
        });
    }

    play(music) {
        if (typeof music === 'object') {
            this.playlist = [music];
            this.index = 0;
        }
        const m = this.playlist[this.index];
        this.audio.src = m.filePath;
        this.audio.play();
        this.loadLyric(m.lyricPath);
        document.querySelector('#player img')?.setAttribute('src', m.coverPath || 'images/default.jpg');
    }

    loadLyric(path) {
        if (!path) return;
        fetch(path).then(r => r.text()).then(text => this.parseLRC(text));
    }

    parseLRC(lrc) {
        this.lyricLines = [];
        const lines = lrc.split('\n');
        const regex = /\[(\d{2}):(\d{2})\.(\d{2,3})\](.*)/;
        lines.forEach(line => {
            const match = line.match(regex);
            if (match) {
                const time = parseInt(match[1]) * 60 + parseFloat(match[2] + '.' + match[3].padEnd(3, '0'));
                this.lyricLines.push({ time, text: match[4] });
            }
        });
    }

    updateProgress() {
        const percent = (this.audio.currentTime / this.audio.duration) * 100;
        document.getElementById('progress').value = percent || 0;
        this.syncLyric();
    }

    syncLyric() {
        const current = this.audio.currentTime;
        let html = '';
        this.lyricLines.forEach((line, i) => {
            const active = line.time <= current && (this.lyricLines[i+1]?.time > current || !this.lyricLines[i+1]);
            html += `<p ${active ? 'class="active"' : ''}>${line.text}</p>`;
        });
        document.getElementById('lyric').innerHTML = html;
    }

    toggle() {
        this.audio.paused ? this.audio.play() : this.audio.pause();
    }

    prev() { /* 实现 */ }
    next() { /* 实现 */ }
}

const player = new MusicPlayer();