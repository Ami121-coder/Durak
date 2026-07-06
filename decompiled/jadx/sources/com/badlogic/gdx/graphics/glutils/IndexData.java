package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.utils.Disposable;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public interface IndexData extends Disposable {
    void bind();

    @Override // com.badlogic.gdx.utils.Disposable
    void dispose();

    @Deprecated
    ShortBuffer getBuffer();

    ShortBuffer getBuffer(boolean z4);

    int getNumIndices();

    int getNumMaxIndices();

    void invalidate();

    void setIndices(ShortBuffer shortBuffer);

    void setIndices(short[] sArr, int i4, int i5);

    void unbind();

    void updateIndices(int i4, short[] sArr, int i5, int i6);
}
