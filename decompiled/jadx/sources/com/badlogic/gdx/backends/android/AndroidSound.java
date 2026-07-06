package com.badlogic.gdx.backends.android;

import android.media.AudioManager;
import android.media.SoundPool;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.utils.IntArray;

/* loaded from: classes.dex */
final class AndroidSound implements Sound {
    final AudioManager manager;
    final int soundId;
    final SoundPool soundPool;
    final IntArray streamIds = new IntArray(8);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidSound(SoundPool soundPool, AudioManager audioManager, int i4) {
        this.soundPool = soundPool;
        this.manager = audioManager;
        this.soundId = i4;
    }

    @Override // com.badlogic.gdx.audio.Sound, com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.soundPool.unload(this.soundId);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public long loop() {
        return loop(1.0f);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public long loop(float f4) {
        IntArray intArray = this.streamIds;
        if (intArray.size == 8) {
            intArray.pop();
        }
        int play = this.soundPool.play(this.soundId, f4, f4, 2, -1, 1.0f);
        if (play == 0) {
            return -1L;
        }
        this.streamIds.insert(0, play);
        return play;
    }

    @Override // com.badlogic.gdx.audio.Sound
    public long loop(float f4, float f5, float f6) {
        float f7;
        float f8;
        IntArray intArray = this.streamIds;
        if (intArray.size == 8) {
            intArray.pop();
        }
        if (f6 < 0.0f) {
            f7 = f4;
            f8 = (1.0f - Math.abs(f6)) * f4;
        } else if (f6 > 0.0f) {
            f8 = f4;
            f7 = (1.0f - Math.abs(f6)) * f4;
        } else {
            f7 = f4;
            f8 = f7;
        }
        int play = this.soundPool.play(this.soundId, f7, f8, 2, -1, f5);
        if (play == 0) {
            return -1L;
        }
        this.streamIds.insert(0, play);
        return play;
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void pause() {
        this.soundPool.autoPause();
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void pause(long j2) {
        this.soundPool.pause((int) j2);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public long play() {
        return play(1.0f);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public long play(float f4) {
        IntArray intArray = this.streamIds;
        if (intArray.size == 8) {
            intArray.pop();
        }
        int play = this.soundPool.play(this.soundId, f4, f4, 1, 0, 1.0f);
        if (play == 0) {
            return -1L;
        }
        this.streamIds.insert(0, play);
        return play;
    }

    @Override // com.badlogic.gdx.audio.Sound
    public long play(float f4, float f5, float f6) {
        float f7;
        float f8;
        IntArray intArray = this.streamIds;
        if (intArray.size == 8) {
            intArray.pop();
        }
        if (f6 < 0.0f) {
            f7 = f4;
            f8 = (1.0f - Math.abs(f6)) * f4;
        } else if (f6 > 0.0f) {
            f8 = f4;
            f7 = (1.0f - Math.abs(f6)) * f4;
        } else {
            f7 = f4;
            f8 = f7;
        }
        int play = this.soundPool.play(this.soundId, f7, f8, 1, 0, f5);
        if (play == 0) {
            return -1L;
        }
        this.streamIds.insert(0, play);
        return play;
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void resume() {
        this.soundPool.autoResume();
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void resume(long j2) {
        this.soundPool.resume((int) j2);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void setLooping(long j2, boolean z4) {
        int i4 = (int) j2;
        this.soundPool.pause(i4);
        this.soundPool.setLoop(i4, z4 ? -1 : 0);
        if (z4) {
            this.soundPool.setPriority(i4, 2);
        } else {
            this.soundPool.setPriority(i4, 1);
        }
        this.soundPool.resume(i4);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void setPan(long j2, float f4, float f5) {
        float f6;
        if (f4 < 0.0f) {
            f6 = (1.0f - Math.abs(f4)) * f5;
        } else if (f4 > 0.0f) {
            f6 = f5;
            f5 = (1.0f - Math.abs(f4)) * f5;
        } else {
            f6 = f5;
        }
        this.soundPool.setVolume((int) j2, f5, f6);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void setPitch(long j2, float f4) {
        this.soundPool.setRate((int) j2, f4);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void setVolume(long j2, float f4) {
        this.soundPool.setVolume((int) j2, f4, f4);
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void stop() {
        int i4 = this.streamIds.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.soundPool.stop(this.streamIds.get(i5));
        }
    }

    @Override // com.badlogic.gdx.audio.Sound
    public void stop(long j2) {
        this.soundPool.stop((int) j2);
    }
}
