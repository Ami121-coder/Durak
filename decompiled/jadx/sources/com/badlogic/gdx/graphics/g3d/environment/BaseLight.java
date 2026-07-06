package com.badlogic.gdx.graphics.g3d.environment;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.environment.BaseLight;

/* loaded from: classes.dex */
public abstract class BaseLight<T extends BaseLight<T>> {
    public final Color color = new Color(0.0f, 0.0f, 0.0f, 1.0f);

    public T setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
        return this;
    }

    public T setColor(Color color) {
        this.color.set(color);
        return this;
    }
}
