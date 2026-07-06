package com.badlogic.gdx.maps;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class MapLayer {
    private MapObjects objects;
    private float offsetX;
    private float offsetY;
    private float parallaxX;
    private float parallaxY;
    private MapLayer parent;
    private MapProperties properties;
    private boolean renderOffsetDirty;
    private float renderOffsetX;
    private float renderOffsetY;
    private Color tempColor;
    private Color tintColor;
    private boolean visible;
    private String name = "";
    private float opacity = 1.0f;

    public MapLayer() {
        Color color = Color.WHITE;
        this.tintColor = new Color(color);
        this.tempColor = new Color(color);
        this.visible = true;
        this.parallaxX = 1.0f;
        this.parallaxY = 1.0f;
        this.renderOffsetDirty = true;
        this.objects = new MapObjects();
        this.properties = new MapProperties();
    }

    protected void calculateRenderOffsets() {
        MapLayer mapLayer = this.parent;
        if (mapLayer != null) {
            mapLayer.calculateRenderOffsets();
            this.renderOffsetX = this.parent.getRenderOffsetX() + this.offsetX;
            this.renderOffsetY = this.parent.getRenderOffsetY() + this.offsetY;
        } else {
            this.renderOffsetX = this.offsetX;
            this.renderOffsetY = this.offsetY;
        }
        this.renderOffsetDirty = false;
    }

    public Color getCombinedTintColor() {
        return this.parent != null ? this.tempColor.set(this.tintColor).mul(this.parent.getCombinedTintColor()) : this.tempColor.set(this.tintColor);
    }

    public String getName() {
        return this.name;
    }

    public MapObjects getObjects() {
        return this.objects;
    }

    public float getOffsetX() {
        return this.offsetX;
    }

    public float getOffsetY() {
        return this.offsetY;
    }

    public float getOpacity() {
        MapLayer mapLayer = this.parent;
        return mapLayer != null ? this.opacity * mapLayer.getOpacity() : this.opacity;
    }

    public float getParallaxX() {
        return this.parallaxX;
    }

    public float getParallaxY() {
        return this.parallaxY;
    }

    public MapLayer getParent() {
        return this.parent;
    }

    public MapProperties getProperties() {
        return this.properties;
    }

    public float getRenderOffsetX() {
        if (this.renderOffsetDirty) {
            calculateRenderOffsets();
        }
        return this.renderOffsetX;
    }

    public float getRenderOffsetY() {
        if (this.renderOffsetDirty) {
            calculateRenderOffsets();
        }
        return this.renderOffsetY;
    }

    public Color getTintColor() {
        return this.tintColor;
    }

    public void invalidateRenderOffset() {
        this.renderOffsetDirty = true;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOffsetX(float f4) {
        this.offsetX = f4;
        invalidateRenderOffset();
    }

    public void setOffsetY(float f4) {
        this.offsetY = f4;
        invalidateRenderOffset();
    }

    public void setOpacity(float f4) {
        this.opacity = f4;
    }

    public void setParallaxX(float f4) {
        this.parallaxX = f4;
    }

    public void setParallaxY(float f4) {
        this.parallaxY = f4;
    }

    public void setParent(MapLayer mapLayer) {
        if (mapLayer == this) {
            throw new GdxRuntimeException(Application.s("\u09d3"));
        }
        this.parent = mapLayer;
    }

    public void setTintColor(Color color) {
        this.tintColor.set(color);
    }

    public void setVisible(boolean z4) {
        this.visible = z4;
    }
}
