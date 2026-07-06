package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Gdx;

/* loaded from: classes.dex */
public class HdpiUtils {
    private static HdpiMode mode = HdpiMode.Logical;

    public static void glScissor(int i4, int i5, int i6, int i7) {
        if (mode != HdpiMode.Logical || (Gdx.graphics.getWidth() == Gdx.graphics.getBackBufferWidth() && Gdx.graphics.getHeight() == Gdx.graphics.getBackBufferHeight())) {
            Gdx.gl.glScissor(i4, i5, i6, i7);
        } else {
            Gdx.gl.glScissor(toBackBufferX(i4), toBackBufferY(i5), toBackBufferX(i6), toBackBufferY(i7));
        }
    }

    public static void glViewport(int i4, int i5, int i6, int i7) {
        if (mode != HdpiMode.Logical || (Gdx.graphics.getWidth() == Gdx.graphics.getBackBufferWidth() && Gdx.graphics.getHeight() == Gdx.graphics.getBackBufferHeight())) {
            Gdx.gl.glViewport(i4, i5, i6, i7);
        } else {
            Gdx.gl.glViewport(toBackBufferX(i4), toBackBufferY(i5), toBackBufferX(i6), toBackBufferY(i7));
        }
    }

    public static void setMode(HdpiMode hdpiMode) {
        mode = hdpiMode;
    }

    public static int toBackBufferX(int i4) {
        return (int) ((i4 * Gdx.graphics.getBackBufferWidth()) / Gdx.graphics.getWidth());
    }

    public static int toBackBufferY(int i4) {
        return (int) ((i4 * Gdx.graphics.getBackBufferHeight()) / Gdx.graphics.getHeight());
    }

    public static int toLogicalX(int i4) {
        return (int) ((i4 * Gdx.graphics.getWidth()) / Gdx.graphics.getBackBufferWidth());
    }

    public static int toLogicalY(int i4) {
        return (int) ((i4 * Gdx.graphics.getHeight()) / Gdx.graphics.getBackBufferHeight());
    }
}
