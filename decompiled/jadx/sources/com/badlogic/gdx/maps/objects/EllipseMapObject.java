package com.badlogic.gdx.maps.objects;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.math.Ellipse;

/* loaded from: classes.dex */
public class EllipseMapObject extends MapObject {
    private Ellipse ellipse;

    public EllipseMapObject() {
        this(0.0f, 0.0f, 1.0f, 1.0f);
    }

    public EllipseMapObject(float f4, float f5, float f6, float f7) {
        this.ellipse = new Ellipse(f4, f5, f6, f7);
    }

    public Ellipse getEllipse() {
        return this.ellipse;
    }
}
