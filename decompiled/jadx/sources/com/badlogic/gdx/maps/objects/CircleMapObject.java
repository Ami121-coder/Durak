package com.badlogic.gdx.maps.objects;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.math.Circle;

/* loaded from: classes.dex */
public class CircleMapObject extends MapObject {
    private Circle circle;

    public CircleMapObject() {
        this(0.0f, 0.0f, 1.0f);
    }

    public CircleMapObject(float f4, float f5, float f6) {
        this.circle = new Circle(f4, f5, f6);
    }

    public Circle getCircle() {
        return this.circle;
    }
}
