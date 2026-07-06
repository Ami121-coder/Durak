package com.badlogic.gdx.backends.android;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import com.badlogic.gdx.audio.AudioRecorder;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class AndroidAudioRecorder implements AudioRecorder {
    private AudioRecord recorder;

    @SuppressLint({"MissingPermission"})
    public AndroidAudioRecorder(int i4, boolean z4) {
        int i5 = z4 ? 16 : 12;
        AudioRecord audioRecord = new AudioRecord(1, i4, i5, 2, AudioRecord.getMinBufferSize(i4, i5, 2));
        this.recorder = audioRecord;
        if (audioRecord.getState() != 1) {
            throw new GdxRuntimeException(Application.s("і"));
        }
        this.recorder.startRecording();
    }

    @Override // com.badlogic.gdx.audio.AudioRecorder, com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.recorder.stop();
        this.recorder.release();
    }

    @Override // com.badlogic.gdx.audio.AudioRecorder
    public void read(short[] sArr, int i4, int i5) {
        int i6 = 0;
        while (i6 != i5) {
            i6 += this.recorder.read(sArr, i4 + i6, i5 - i6);
        }
    }
}
