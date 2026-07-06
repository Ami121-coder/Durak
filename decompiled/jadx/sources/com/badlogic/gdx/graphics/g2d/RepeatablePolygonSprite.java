package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.EarClippingTriangulator;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

/* loaded from: classes.dex */
public class RepeatablePolygonSprite {
    private int cols;
    private float density;
    private float gridHeight;
    private float gridWidth;
    private TextureRegion region;
    private int rows;
    private boolean dirty = true;
    private Array<float[]> parts = new Array<>();
    private Array<float[]> vertices = new Array<>();
    private Array<short[]> indices = new Array<>();

    /* renamed from: x, reason: collision with root package name */
    public float f8788x = 0.0f;

    /* renamed from: y, reason: collision with root package name */
    public float f8789y = 0.0f;
    private Color color = Color.WHITE;
    private Vector2 offset = new Vector2();

    private void buildVertices() {
        this.vertices.clear();
        int i4 = 0;
        while (true) {
            Array<float[]> array = this.parts;
            if (i4 >= array.size) {
                this.dirty = false;
                return;
            }
            float[] fArr = array.get(i4);
            if (fArr != null) {
                float[] fArr2 = new float[(fArr.length * 5) / 2];
                int i5 = this.rows;
                int i6 = i4 / i5;
                int i7 = i4 % i5;
                int i8 = 0;
                for (int i9 = 0; i9 < fArr.length; i9 += 2) {
                    float f4 = fArr[i9];
                    Vector2 vector2 = this.offset;
                    fArr2[i8] = f4 + vector2.f8838x + this.f8788x;
                    int i10 = i9 + 1;
                    fArr2[i8 + 1] = fArr[i10] + vector2.f8839y + this.f8789y;
                    int i11 = i8 + 3;
                    fArr2[i8 + 2] = this.color.toFloatBits();
                    float f5 = fArr[i9];
                    float f6 = this.gridWidth;
                    float f7 = (f5 % f6) / f6;
                    float f8 = fArr[i10];
                    float f9 = this.gridHeight;
                    float f10 = (f8 % f9) / f9;
                    if (f5 == i6 * f6) {
                        f7 = 0.0f;
                    }
                    float f11 = 1.0f;
                    if (f5 == (i6 + 1) * f6) {
                        f7 = 1.0f;
                    }
                    if (f8 == i7 * f9) {
                        f10 = 0.0f;
                    }
                    if (f8 != (i7 + 1) * f9) {
                        f11 = f10;
                    }
                    float u2 = this.region.getU() + ((this.region.getU2() - this.region.getU()) * f7);
                    float v4 = this.region.getV() + ((this.region.getV2() - this.region.getV()) * f11);
                    int i12 = i8 + 4;
                    fArr2[i11] = u2;
                    i8 += 5;
                    fArr2[i12] = v4;
                }
                this.vertices.add(fArr2);
            }
            i4++;
        }
    }

    private float[] offset(float[] fArr) {
        this.offset.set(fArr[0], fArr[1]);
        for (int i4 = 0; i4 < fArr.length - 1; i4 += 2) {
            Vector2 vector2 = this.offset;
            float f4 = vector2.f8838x;
            float f5 = fArr[i4];
            if (f4 > f5) {
                vector2.f8838x = f5;
            }
            float f6 = vector2.f8839y;
            float f7 = fArr[i4 + 1];
            if (f6 > f7) {
                vector2.f8839y = f7;
            }
        }
        for (int i5 = 0; i5 < fArr.length; i5 += 2) {
            float f8 = fArr[i5];
            Vector2 vector22 = this.offset;
            fArr[i5] = f8 - vector22.f8838x;
            int i6 = i5 + 1;
            fArr[i6] = fArr[i6] - vector22.f8839y;
        }
        return fArr;
    }

    private float[] snapToGrid(float[] fArr) {
        for (int i4 = 0; i4 < fArr.length; i4 += 2) {
            float f4 = fArr[i4];
            float f5 = this.gridWidth;
            float f6 = (f4 / f5) % 1.0f;
            int i5 = i4 + 1;
            float f7 = (fArr[i5] / this.gridHeight) % 1.0f;
            if (f6 > 0.99f || f6 < 0.01f) {
                fArr[i4] = f5 * Math.round(f4 / f5);
            }
            if (f7 > 0.99f || f7 < 0.01f) {
                fArr[i5] = this.gridHeight * Math.round(fArr[i5] / r1);
            }
        }
        return fArr;
    }

    public void draw(PolygonSpriteBatch polygonSpriteBatch) {
        if (this.dirty) {
            buildVertices();
        }
        for (int i4 = 0; i4 < this.vertices.size; i4++) {
            polygonSpriteBatch.draw(this.region.getTexture(), this.vertices.get(i4), 0, this.vertices.get(i4).length, this.indices.get(i4), 0, this.indices.get(i4).length);
        }
    }

    public void setColor(Color color) {
        this.color = color;
        this.dirty = true;
    }

    public void setPolygon(TextureRegion textureRegion, float[] fArr) {
        setPolygon(textureRegion, fArr, -1.0f);
    }

    public void setPolygon(TextureRegion textureRegion, float[] fArr, float f4) {
        this.region = textureRegion;
        Polygon polygon = new Polygon(offset(fArr));
        Polygon polygon2 = new Polygon();
        Polygon polygon3 = new Polygon();
        EarClippingTriangulator earClippingTriangulator = new EarClippingTriangulator();
        Rectangle boundingRectangle = polygon.getBoundingRectangle();
        if (f4 == -1.0f) {
            f4 = boundingRectangle.getWidth() / textureRegion.getRegionWidth();
        }
        float regionHeight = textureRegion.getRegionHeight() / textureRegion.getRegionWidth();
        this.cols = (int) Math.ceil(f4);
        float width = boundingRectangle.getWidth() / f4;
        this.gridWidth = width;
        this.gridHeight = regionHeight * width;
        this.rows = (int) Math.ceil(boundingRectangle.getHeight() / this.gridHeight);
        for (int i4 = 0; i4 < this.cols; i4++) {
            int i5 = 0;
            while (i5 < this.rows) {
                float f5 = i4;
                float f6 = this.gridWidth;
                float f7 = i5;
                float f8 = this.gridHeight;
                i5++;
                float f9 = i5;
                float f10 = i4 + 1;
                polygon2.setVertices(new float[]{f5 * f6, f7 * f8, f5 * f6, f9 * f8, f10 * f6, f9 * f8, f10 * f6, f7 * f8});
                Intersector.intersectPolygons(polygon, polygon2, polygon3);
                float[] vertices = polygon3.getVertices();
                if (vertices.length > 0) {
                    this.parts.add(snapToGrid(vertices));
                    this.indices.add(earClippingTriangulator.computeTriangles(vertices).toArray());
                } else {
                    this.parts.add(null);
                }
            }
        }
        buildVertices();
    }

    public void setPosition(float f4, float f5) {
        this.f8788x = f4;
        this.f8789y = f5;
        this.dirty = true;
    }
}
