package com.badlogic.gdx.maps.objects;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapObject;

/* loaded from: classes.dex */
public class TextureMapObject extends MapObject {
    private float originX;
    private float originY;
    private float rotation;
    private float scaleX;
    private float scaleY;
    private TextureRegion textureRegion;

    /* renamed from: x, reason: collision with root package name */
    private float f8807x;

    /* renamed from: y, reason: collision with root package name */
    private float f8808y;

    public TextureMapObject() {
        this(null);
    }

    public TextureMapObject(TextureRegion textureRegion) {
        this.f8807x = 0.0f;
        this.f8808y = 0.0f;
        this.originX = 0.0f;
        this.originY = 0.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.rotation = 0.0f;
        this.textureRegion = textureRegion;
    }

    public float getOriginX() {
        return this.originX;
    }

    public float getOriginY() {
        return this.originY;
    }

    public float getRotation() {
        return this.rotation;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public TextureRegion getTextureRegion() {
        return this.textureRegion;
    }

    public float getX() {
        return this.f8807x;
    }

    public float getY() {
        return this.f8808y;
    }

    public void setOriginX(float f4) {
        this.originX = f4;
    }

    public void setOriginY(float f4) {
        this.originY = f4;
    }

    public void setRotation(float f4) {
        this.rotation = f4;
    }

    public void setScaleX(float f4) {
        this.scaleX = f4;
    }

    public void setScaleY(float f4) {
        this.scaleY = f4;
    }

    public void setTextureRegion(TextureRegion textureRegion) {
        this.textureRegion = textureRegion;
    }

    public void setX(float f4) {
        this.f8807x = f4;
    }

    public void setY(float f4) {
        this.f8808y = f4;
    }
}
