package com.badlogic.gdx;

import com.badlogic.gdx.audio.AudioDevice;
import com.badlogic.gdx.audio.AudioRecorder;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Null;

/* loaded from: classes.dex */
public interface Audio {
    String[] getAvailableOutputDevices();

    AudioDevice newAudioDevice(int i4, boolean z4);

    AudioRecorder newAudioRecorder(int i4, boolean z4);

    Music newMusic(FileHandle fileHandle);

    Sound newSound(FileHandle fileHandle);

    boolean switchOutputDevice(@Null String str);
}
