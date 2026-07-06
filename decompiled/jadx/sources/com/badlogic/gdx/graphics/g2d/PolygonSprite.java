package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class PolygonSprite {
    private boolean dirty;
    private float height;
    private float originX;
    private float originY;
    PolygonRegion region;
    private float rotation;
    private float[] vertices;
    private float width;

    /* renamed from: x, reason: collision with root package name */
    private float f8786x;

    /* renamed from: y, reason: collision with root package name */
    private float f8787y;
    private float scaleX = 1.0f;
    private float scaleY = 1.0f;
    private Rectangle bounds = new Rectangle();
    private final Color color = new Color(1.0f, 1.0f, 1.0f, 1.0f);

    public PolygonSprite(PolygonRegion polygonRegion) {
        setRegion(polygonRegion);
        TextureRegion textureRegion = polygonRegion.region;
        setSize(textureRegion.regionWidth, textureRegion.regionHeight);
        setOrigin(this.width / 2.0f, this.height / 2.0f);
    }

    public PolygonSprite(PolygonSprite polygonSprite) {
        set(polygonSprite);
    }

    public void draw(PolygonSpriteBatch polygonSpriteBatch) {
        PolygonRegion polygonRegion = this.region;
        Texture texture = polygonRegion.region.texture;
        float[] vertices = getVertices();
        int length = this.vertices.length;
        short[] sArr = polygonRegion.triangles;
        polygonSpriteBatch.draw(texture, vertices, 0, length, sArr, 0, sArr.length);
    }

    public void draw(PolygonSpriteBatch polygonSpriteBatch, float f4) {
        Color color = getColor();
        float f5 = color.a;
        color.a = f4 * f5;
        setColor(color);
        draw(polygonSpriteBatch);
        color.a = f5;
        setColor(color);
    }

    public Rectangle getBoundingRectangle() {
        float[] vertices = getVertices();
        float f4 = vertices[0];
        float f5 = vertices[1];
        float f6 = f4;
        float f7 = f5;
        for (int i4 = 5; i4 < vertices.length; i4 += 5) {
            float f8 = vertices[i4];
            float f9 = vertices[i4 + 1];
            if (f4 > f8) {
                f4 = f8;
            }
            if (f6 < f8) {
                f6 = f8;
            }
            if (f7 > f9) {
                f7 = f9;
            }
            if (f5 < f9) {
                f5 = f9;
            }
        }
        Rectangle rectangle = this.bounds;
        rectangle.f8836x = f4;
        rectangle.f8837y = f7;
        rectangle.width = f6 - f4;
        rectangle.height = f5 - f7;
        return rectangle;
    }

    public Color getColor() {
        return this.color;
    }

    public float getHeight() {
        return this.height;
    }

    public float getOriginX() {
        return this.originX;
    }

    public float getOriginY() {
        return this.originY;
    }

    public Color getPackedColor() {
        Color.abgr8888ToColor(this.color, this.vertices[2]);
        return this.color;
    }

    public PolygonRegion getRegion() {
        return this.region;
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

    public float[] getVertices() {
        if (!this.dirty) {
            return this.vertices;
        }
        int i4 = 0;
        this.dirty = false;
        float f4 = this.originX;
        float f5 = this.originY;
        float f6 = this.scaleX;
        float f7 = this.scaleY;
        PolygonRegion polygonRegion = this.region;
        float[] fArr = this.vertices;
        float[] fArr2 = polygonRegion.vertices;
        float f8 = this.f8786x + f4;
        float f9 = this.f8787y + f5;
        float regionWidth = this.width / polygonRegion.region.getRegionWidth();
        float regionHeight = this.height / polygonRegion.region.getRegionHeight();
        float cosDeg = MathUtils.cosDeg(this.rotation);
        float sinDeg = MathUtils.sinDeg(this.rotation);
        int length = fArr2.length;
        int i5 = 0;
        while (i4 < length) {
            float f10 = ((fArr2[i4] * regionWidth) - f4) * f6;
            float f11 = ((fArr2[i4 + 1] * regionHeight) - f5) * f7;
            fArr[i5] = ((cosDeg * f10) - (sinDeg * f11)) + f8;
            fArr[i5 + 1] = (f10 * sinDeg) + (f11 * cosDeg) + f9;
            i4 += 2;
            i5 += 5;
        }
        return fArr;
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f8786x;
    }

    public float getY() {
        return this.f8787y;
    }

    public void rotate(float f4) {
        this.rotation += f4;
        this.dirty = true;
    }

    public void scale(float f4) {
        this.scaleX += f4;
        this.scaleY += f4;
        this.dirty = true;
    }

    public void set(PolygonSprite polygonSprite) {
        if (polygonSprite == null) {
            throw new IllegalArgumentException(Application.s("ܓ"));
        }
        setRegion(polygonSprite.region);
        this.f8786x = polygonSprite.f8786x;
        this.f8787y = polygonSprite.f8787y;
        this.width = polygonSprite.width;
        this.height = polygonSprite.height;
        this.originX = polygonSprite.originX;
        this.originY = polygonSprite.originY;
        this.rotation = polygonSprite.rotation;
        this.scaleX = polygonSprite.scaleX;
        this.scaleY = polygonSprite.scaleY;
        this.color.set(polygonSprite.color);
    }

    public void setBounds(float f4, float f5, float f6, float f7) {
        this.f8786x = f4;
        this.f8787y = f5;
        this.width = f6;
        this.height = f7;
        this.dirty = true;
    }

    public void setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
        float floatBits = this.color.toFloatBits();
        float[] fArr = this.vertices;
        for (int i4 = 2; i4 < fArr.length; i4 += 5) {
            fArr[i4] = floatBits;
        }
    }

    public void setColor(Color color) {
        this.color.set(color);
        float floatBits = color.toFloatBits();
        float[] fArr = this.vertices;
        for (int i4 = 2; i4 < fArr.length; i4 += 5) {
            fArr[i4] = floatBits;
        }
    }

    public void setOrigin(float f4, float f5) {
        this.originX = f4;
        this.originY = f5;
        this.dirty = true;
    }

    public void setPosition(float f4, float f5) {
        translate(f4 - this.f8786x, f5 - this.f8787y);
    }

    public void setRegion(PolygonRegion polygonRegion) {
        this.region = polygonRegion;
        float[] fArr = polygonRegion.vertices;
        float[] fArr2 = polygonRegion.textureCoords;
        int length = (fArr.length / 2) * 5;
        float[] fArr3 = this.vertices;
        if (fArr3 == null || fArr3.length != length) {
            this.vertices = new float[length];
        }
        float floatBits = this.color.toFloatBits();
        float[] fArr4 = this.vertices;
        int i4 = 0;
        for (int i5 = 2; i5 < length; i5 += 5) {
            fArr4[i5] = floatBits;
            fArr4[i5 + 1] = fArr2[i4];
            fArr4[i5 + 2] = fArr2[i4 + 1];
            i4 += 2;
        }
        this.dirty = true;
    }

    public void setRotation(float f4) {
        this.rotation = f4;
        this.dirty = true;
    }

    public void setScale(float f4) {
        this.scaleX = f4;
        this.scaleY = f4;
        this.dirty = true;
    }

    public void setScale(float f4, float f5) {
        this.scaleX = f4;
        this.scaleY = f5;
        this.dirty = true;
    }

    public void setSize(float f4, float f5) {
        this.width = f4;
        this.height = f5;
        this.dirty = true;
    }

    public void setX(float f4) {
        translateX(f4 - this.f8786x);
    }

    public void setY(float f4) {
        translateY(f4 - this.f8787y);
    }

    public void translate(float f4, float f5) {
        this.f8786x += f4;
        this.f8787y += f5;
        if (this.dirty) {
            return;
        }
        float[] fArr = this.vertices;
        for (int i4 = 0; i4 < fArr.length; i4 += 5) {
            fArr[i4] = fArr[i4] + f4;
            int i5 = i4 + 1;
            fArr[i5] = fArr[i5] + f5;
        }
    }

    public void translateX(float f4) {
        this.f8786x += f4;
        if (this.dirty) {
            return;
        }
        float[] fArr = this.vertices;
        for (int i4 = 0; i4 < fArr.length; i4 += 5) {
            fArr[i4] = fArr[i4] + f4;
        }
    }

    public void translateY(float f4) {
        this.f8787y += f4;
        if (this.dirty) {
            return;
        }
        float[] fArr = this.vertices;
        for (int i4 = 1; i4 < fArr.length; i4 += 5) {
            fArr[i4] = fArr[i4] + f4;
        }
    }
}
