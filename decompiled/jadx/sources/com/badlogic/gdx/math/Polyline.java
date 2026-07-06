package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Polyline implements Shape2D {
    private Rectangle bounds;
    private boolean calculateLength;
    private boolean calculateScaledLength;
    private boolean dirty;
    private float length;
    private float[] localVertices;
    private float originX;
    private float originY;
    private float rotation;
    private float scaleX;
    private float scaleY;
    private float scaledLength;
    private float[] worldVertices;

    /* renamed from: x, reason: collision with root package name */
    private float f8830x;

    /* renamed from: y, reason: collision with root package name */
    private float f8831y;

    public Polyline() {
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.calculateScaledLength = true;
        this.calculateLength = true;
        this.dirty = true;
        this.localVertices = new float[0];
    }

    public Polyline(float[] fArr) {
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.calculateScaledLength = true;
        this.calculateLength = true;
        this.dirty = true;
        if (fArr.length < 4) {
            throw new IllegalArgumentException(Application.s("ଥ"));
        }
        this.localVertices = fArr;
    }

    public void calculateLength() {
        this.calculateLength = true;
    }

    public void calculateScaledLength() {
        this.calculateScaledLength = true;
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(float f4, float f5) {
        return false;
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(Vector2 vector2) {
        return false;
    }

    public void dirty() {
        this.dirty = true;
    }

    public Rectangle getBoundingRectangle() {
        float[] transformedVertices = getTransformedVertices();
        float f4 = transformedVertices[0];
        float f5 = transformedVertices[1];
        int length = transformedVertices.length;
        float f6 = f5;
        float f7 = f4;
        float f8 = f6;
        for (int i4 = 2; i4 < length; i4 += 2) {
            float f9 = transformedVertices[i4];
            if (f4 > f9) {
                f4 = f9;
            }
            float f10 = transformedVertices[i4 + 1];
            if (f8 > f10) {
                f8 = f10;
            }
            if (f7 < f9) {
                f7 = f9;
            }
            if (f6 < f10) {
                f6 = f10;
            }
        }
        if (this.bounds == null) {
            this.bounds = new Rectangle();
        }
        Rectangle rectangle = this.bounds;
        rectangle.f8836x = f4;
        rectangle.f8837y = f8;
        rectangle.width = f7 - f4;
        rectangle.height = f6 - f8;
        return rectangle;
    }

    public float getLength() {
        if (!this.calculateLength) {
            return this.length;
        }
        int i4 = 0;
        this.calculateLength = false;
        this.length = 0.0f;
        int length = this.localVertices.length - 2;
        while (i4 < length) {
            float[] fArr = this.localVertices;
            int i5 = i4 + 2;
            float f4 = fArr[i5] - fArr[i4];
            float f5 = fArr[i4 + 1] - fArr[i4 + 3];
            this.length += (float) Math.sqrt((f4 * f4) + (f5 * f5));
            i4 = i5;
        }
        return this.length;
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

    public float getScaledLength() {
        if (!this.calculateScaledLength) {
            return this.scaledLength;
        }
        int i4 = 0;
        this.calculateScaledLength = false;
        this.scaledLength = 0.0f;
        int length = this.localVertices.length - 2;
        while (i4 < length) {
            float[] fArr = this.localVertices;
            int i5 = i4 + 2;
            float f4 = fArr[i5];
            float f5 = this.scaleX;
            float f6 = (f4 * f5) - (fArr[i4] * f5);
            float f7 = fArr[i4 + 1];
            float f8 = this.scaleY;
            float f9 = (f7 * f8) - (fArr[i4 + 3] * f8);
            this.scaledLength += (float) Math.sqrt((f6 * f6) + (f9 * f9));
            i4 = i5;
        }
        return this.scaledLength;
    }

    public float[] getTransformedVertices() {
        if (!this.dirty) {
            return this.worldVertices;
        }
        this.dirty = false;
        float[] fArr = this.localVertices;
        float[] fArr2 = this.worldVertices;
        if (fArr2 == null || fArr2.length < fArr.length) {
            this.worldVertices = new float[fArr.length];
        }
        float[] fArr3 = this.worldVertices;
        float f4 = this.f8830x;
        float f5 = this.f8831y;
        float f6 = this.originX;
        float f7 = this.originY;
        float f8 = this.scaleX;
        float f9 = this.scaleY;
        boolean z4 = (f8 == 1.0f && f9 == 1.0f) ? false : true;
        float f10 = this.rotation;
        float cosDeg = MathUtils.cosDeg(f10);
        float sinDeg = MathUtils.sinDeg(f10);
        int length = fArr.length;
        for (int i4 = 0; i4 < length; i4 += 2) {
            float f11 = fArr[i4] - f6;
            int i5 = i4 + 1;
            float f12 = fArr[i5] - f7;
            if (z4) {
                f11 *= f8;
                f12 *= f9;
            }
            if (f10 != 0.0f) {
                float f13 = (cosDeg * f11) - (sinDeg * f12);
                f12 = (f11 * sinDeg) + (f12 * cosDeg);
                f11 = f13;
            }
            fArr3[i4] = f11 + f4 + f6;
            fArr3[i5] = f5 + f12 + f7;
        }
        return fArr3;
    }

    public float[] getVertices() {
        return this.localVertices;
    }

    public float getX() {
        return this.f8830x;
    }

    public float getY() {
        return this.f8831y;
    }

    public void rotate(float f4) {
        this.rotation += f4;
        this.dirty = true;
    }

    public void scale(float f4) {
        this.scaleX += f4;
        this.scaleY += f4;
        this.dirty = true;
        this.calculateScaledLength = true;
    }

    public void setOrigin(float f4, float f5) {
        this.originX = f4;
        this.originY = f5;
        this.dirty = true;
    }

    public void setPosition(float f4, float f5) {
        this.f8830x = f4;
        this.f8831y = f5;
        this.dirty = true;
    }

    public void setRotation(float f4) {
        this.rotation = f4;
        this.dirty = true;
    }

    public void setScale(float f4, float f5) {
        this.scaleX = f4;
        this.scaleY = f5;
        this.dirty = true;
        this.calculateScaledLength = true;
    }

    public void setVertices(float[] fArr) {
        if (fArr.length < 4) {
            throw new IllegalArgumentException(Application.s("ଥ"));
        }
        this.localVertices = fArr;
        this.dirty = true;
    }

    public void translate(float f4, float f5) {
        this.f8830x += f4;
        this.f8831y += f5;
        this.dirty = true;
    }
}
