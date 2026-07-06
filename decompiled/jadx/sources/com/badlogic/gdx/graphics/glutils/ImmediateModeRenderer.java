package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Matrix4;

/* loaded from: classes.dex */
public interface ImmediateModeRenderer {
    void begin(Matrix4 matrix4, int i4);

    void color(float f4);

    void color(float f4, float f5, float f6, float f7);

    void color(Color color);

    void dispose();

    void end();

    void flush();

    int getMaxVertices();

    int getNumVertices();

    void normal(float f4, float f5, float f6);

    void texCoord(float f4, float f5);

    void vertex(float f4, float f5, float f6);
}
