package com.badlogic.gdx.maps.objects;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.math.Rectangle;

/* loaded from: classes.dex */
public class RectangleMapObject extends MapObject {
    private Rectangle rectangle;

    public RectangleMapObject() {
        this(0.0f, 0.0f, 1.0f, 1.0f);
    }

    public RectangleMapObject(float f4, float f5, float f6, float f7) {
        this.rectangle = new Rectangle(f4, f5, f6, f7);
    }

    public Rectangle getRectangle() {
        return this.rectangle;
    }
}
