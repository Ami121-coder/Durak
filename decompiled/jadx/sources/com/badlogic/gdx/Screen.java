package com.badlogic.gdx;

import com.badlogic.gdx.utils.Disposable;

/* loaded from: classes.dex */
public interface Screen extends Disposable {
    @Override // com.badlogic.gdx.utils.Disposable
    void dispose();

    void hide();

    void pause();

    void render(float f4);

    void resize(int i4, int i5);

    void resume();

    void show();
}
