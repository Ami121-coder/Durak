package com.badlogic.gdx.backends.android;

import android.media.AudioTrack;
import com.badlogic.gdx.audio.AudioDevice;

/* loaded from: classes.dex */
class AndroidAudioDevice implements AudioDevice {
    private short[] buffer = new short[1024];
    private final boolean isMono;
    private final int latency;
    private final AudioTrack track;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidAudioDevice(int i4, boolean z4) {
        this.isMono = z4;
        int minBufferSize = AudioTrack.getMinBufferSize(i4, z4 ? 4 : 12, 2);
        AudioTrack audioTrack = new AudioTrack(3, i4, z4 ? 4 : 12, 2, minBufferSize, 1);
        this.track = audioTrack;
        audioTrack.play();
        this.latency = minBufferSize / (z4 ? 1 : 2);
    }

    @Override // com.badlogic.gdx.audio.AudioDevice, com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.track.stop();
        this.track.release();
    }

    @Override // com.badlogic.gdx.audio.AudioDevice
    public int getLatency() {
        return this.latency;
    }

    @Override // com.badlogic.gdx.audio.AudioDevice
    public boolean isMono() {
        return this.isMono;
    }

    @Override // com.badlogic.gdx.audio.AudioDevice
    public void pause() {
        if (this.track.getPlayState() == 3) {
            this.track.pause();
        }
    }

    @Override // com.badlogic.gdx.audio.AudioDevice
    public void resume() {
        if (this.track.getPlayState() == 2) {
            this.track.play();
        }
    }

    @Override // com.badlogic.gdx.audio.AudioDevice
    public void setVolume(float f4) {
        this.track.setStereoVolume(f4, f4);
    }

    @Override // com.badlogic.gdx.audio.AudioDevice
    public void writeSamples(float[] fArr, int i4, int i5) {
        if (this.buffer.length < fArr.length) {
            this.buffer = new short[fArr.length];
        }
        int i6 = i4 + i5;
        int i7 = 0;
        while (i4 < i6) {
            float f4 = fArr[i4];
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            if (f4 < -1.0f) {
                f4 = -1.0f;
            }
            this.buffer[i7] = (short) (f4 * 32767.0f);
            i4++;
            i7++;
        }
        int write = this.track.write(this.buffer, 0, i5);
        while (write != i5) {
            write += this.track.write(this.buffer, write, i5 - write);
        }
    }

    @Override // com.badlogic.gdx.audio.AudioDevice
    public void writeSamples(short[] sArr, int i4, int i5) {
        int write = this.track.write(sArr, i4, i5);
        while (write != i5) {
            write += this.track.write(sArr, i4 + write, i5 - write);
        }
    }
}
