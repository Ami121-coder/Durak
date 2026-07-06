package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Polygon implements Shape2D {
    private Rectangle bounds;
    private boolean dirty;
    private float[] localVertices;
    private float originX;
    private float originY;
    private float rotation;
    private float scaleX;
    private float scaleY;
    private float[] worldVertices;

    /* renamed from: x, reason: collision with root package name */
    private float f8828x;

    /* renamed from: y, reason: collision with root package name */
    private float f8829y;

    public Polygon() {
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        this.localVertices = new float[0];
    }

    public Polygon(float[] fArr) {
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        if (fArr.length < 6) {
            throw new IllegalArgumentException(Application.s("ଢ"));
        }
        this.localVertices = fArr;
    }

    public float area() {
        float[] transformedVertices = getTransformedVertices();
        return GeometryUtils.polygonArea(transformedVertices, 0, transformedVertices.length);
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(float f4, float f5) {
        float[] transformedVertices = getTransformedVertices();
        int length = transformedVertices.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            float f6 = transformedVertices[i4];
            float f7 = transformedVertices[i4 + 1];
            int i6 = i4 + 2;
            float f8 = transformedVertices[i6 % length];
            float f9 = transformedVertices[(i4 + 3) % length];
            if (((f7 <= f5 && f5 < f9) || (f9 <= f5 && f5 < f7)) && f4 < (((f8 - f6) / (f9 - f7)) * (f5 - f7)) + f6) {
                i5++;
            }
            i4 = i6;
        }
        return (i5 & 1) == 1;
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(Vector2 vector2) {
        return contains(vector2.f8838x, vector2.f8839y);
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

    public Vector2 getCentroid(Vector2 vector2) {
        float[] transformedVertices = getTransformedVertices();
        return GeometryUtils.polygonCentroid(transformedVertices, 0, transformedVertices.length, vector2);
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

    public float[] getTransformedVertices() {
        if (!this.dirty) {
            return this.worldVertices;
        }
        this.dirty = false;
        float[] fArr = this.localVertices;
        float[] fArr2 = this.worldVertices;
        if (fArr2 == null || fArr2.length != fArr.length) {
            this.worldVertices = new float[fArr.length];
        }
        float[] fArr3 = this.worldVertices;
        float f4 = this.f8828x;
        float f5 = this.f8829y;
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

    public Vector2 getVertex(int i4, Vector2 vector2) {
        if (i4 >= 0 && i4 <= getVertexCount()) {
            float[] transformedVertices = getTransformedVertices();
            int i5 = i4 * 2;
            return vector2.set(transformedVertices[i5], transformedVertices[i5 + 1]);
        }
        throw new IllegalArgumentException(Application.s("ଣ") + i4 + Application.s("ତ"));
    }

    public int getVertexCount() {
        return this.localVertices.length / 2;
    }

    public float[] getVertices() {
        return this.localVertices;
    }

    public float getX() {
        return this.f8828x;
    }

    public float getY() {
        return this.f8829y;
    }

    public void resetTransformations() {
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.originX = 0.0f;
        this.originY = 0.0f;
        this.f8828x = 0.0f;
        this.f8829y = 0.0f;
        this.rotation = 0.0f;
        this.dirty = true;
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

    public void setOrigin(float f4, float f5) {
        this.originX = f4;
        this.originY = f5;
        this.dirty = true;
    }

    public void setPosition(float f4, float f5) {
        this.f8828x = f4;
        this.f8829y = f5;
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
    }

    public void setVertex(int i4, float f4, float f5) {
        if (i4 >= 0) {
            float[] fArr = this.localVertices;
            if (i4 <= (fArr.length / 2) - 1) {
                int i5 = i4 * 2;
                fArr[i5] = f4;
                fArr[i5 + 1] = f5;
                this.dirty = true;
                return;
            }
        }
        throw new IllegalArgumentException(Application.s("ଣ") + i4 + Application.s("ତ"));
    }

    public void setVertices(float[] fArr) {
        if (fArr.length < 6) {
            throw new IllegalArgumentException(Application.s("ଢ"));
        }
        this.localVertices = fArr;
        this.dirty = true;
    }

    public void translate(float f4, float f5) {
        this.f8828x += f4;
        this.f8829y += f5;
        this.dirty = true;
    }
}
