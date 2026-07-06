package com.badlogic.gdx.audio;

import com.badlogic.gdx.utils.Disposable;

/* loaded from: classes.dex */
public interface Sound extends Disposable {
    @Override // com.badlogic.gdx.utils.Disposable
    void dispose();

    long loop();

    long loop(float f4);

    long loop(float f4, float f5, float f6);

    void pause();

    void pause(long j2);

    long play();

    long play(float f4);

    long play(float f4, float f5, float f6);

    void resume();

    void resume(long j2);

    void setLooping(long j2, boolean z4);

    void setPan(long j2, float f4, float f5);

    void setPitch(long j2, float f4);

    void setVolume(long j2, float f4);

    void stop();

    void stop(long j2);
}
