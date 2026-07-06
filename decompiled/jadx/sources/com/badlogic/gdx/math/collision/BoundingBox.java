package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.google.android.play.core.common.Application;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class BoundingBox implements Serializable {
    private static final long serialVersionUID = -1286036817192127343L;
    private static final Vector3 tmpVector = new Vector3();
    public final Vector3 min = new Vector3();
    public final Vector3 max = new Vector3();
    private final Vector3 cnt = new Vector3();
    private final Vector3 dim = new Vector3();

    public BoundingBox() {
        clr();
    }

    public BoundingBox(Vector3 vector3, Vector3 vector32) {
        set(vector3, vector32);
    }

    public BoundingBox(BoundingBox boundingBox) {
        set(boundingBox);
    }

    static final float max(float f4, float f5) {
        return f4 > f5 ? f4 : f5;
    }

    static final float min(float f4, float f5) {
        return f4 > f5 ? f5 : f4;
    }

    public BoundingBox clr() {
        return set(this.min.set(0.0f, 0.0f, 0.0f), this.max.set(0.0f, 0.0f, 0.0f));
    }

    public boolean contains(Vector3 vector3) {
        Vector3 vector32 = this.min;
        float f4 = vector32.f8840x;
        float f5 = vector3.f8840x;
        if (f4 <= f5) {
            Vector3 vector33 = this.max;
            if (vector33.f8840x >= f5) {
                float f6 = vector32.f8841y;
                float f7 = vector3.f8841y;
                if (f6 <= f7 && vector33.f8841y >= f7) {
                    float f8 = vector32.f8842z;
                    float f9 = vector3.f8842z;
                    if (f8 <= f9 && vector33.f8842z >= f9) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean contains(BoundingBox boundingBox) {
        if (isValid()) {
            Vector3 vector3 = this.min;
            float f4 = vector3.f8840x;
            Vector3 vector32 = boundingBox.min;
            if (f4 <= vector32.f8840x && vector3.f8841y <= vector32.f8841y && vector3.f8842z <= vector32.f8842z) {
                Vector3 vector33 = this.max;
                float f5 = vector33.f8840x;
                Vector3 vector34 = boundingBox.max;
                if (f5 < vector34.f8840x || vector33.f8841y < vector34.f8841y || vector33.f8842z < vector34.f8842z) {
                }
            }
            return false;
        }
        return true;
    }

    public boolean contains(OrientedBoundingBox orientedBoundingBox) {
        Vector3 vector3 = tmpVector;
        return contains(orientedBoundingBox.getCorner000(vector3)) && contains(orientedBoundingBox.getCorner001(vector3)) && contains(orientedBoundingBox.getCorner010(vector3)) && contains(orientedBoundingBox.getCorner011(vector3)) && contains(orientedBoundingBox.getCorner100(vector3)) && contains(orientedBoundingBox.getCorner101(vector3)) && contains(orientedBoundingBox.getCorner110(vector3)) && contains(orientedBoundingBox.getCorner111(vector3));
    }

    public BoundingBox ext(float f4, float f5, float f6) {
        Vector3 vector3 = this.min;
        Vector3 vector32 = vector3.set(min(vector3.f8840x, f4), min(this.min.f8841y, f5), min(this.min.f8842z, f6));
        Vector3 vector33 = this.max;
        return set(vector32, vector33.set(max(vector33.f8840x, f4), max(this.max.f8841y, f5), max(this.max.f8842z, f6)));
    }

    public BoundingBox ext(Vector3 vector3) {
        Vector3 vector32 = this.min;
        Vector3 vector33 = vector32.set(min(vector32.f8840x, vector3.f8840x), min(this.min.f8841y, vector3.f8841y), min(this.min.f8842z, vector3.f8842z));
        Vector3 vector34 = this.max;
        return set(vector33, vector34.set(Math.max(vector34.f8840x, vector3.f8840x), Math.max(this.max.f8841y, vector3.f8841y), Math.max(this.max.f8842z, vector3.f8842z)));
    }

    public BoundingBox ext(Vector3 vector3, float f4) {
        Vector3 vector32 = this.min;
        Vector3 vector33 = vector32.set(min(vector32.f8840x, vector3.f8840x - f4), min(this.min.f8841y, vector3.f8841y - f4), min(this.min.f8842z, vector3.f8842z - f4));
        Vector3 vector34 = this.max;
        return set(vector33, vector34.set(max(vector34.f8840x, vector3.f8840x + f4), max(this.max.f8841y, vector3.f8841y + f4), max(this.max.f8842z, vector3.f8842z + f4)));
    }

    public BoundingBox ext(BoundingBox boundingBox) {
        Vector3 vector3 = this.min;
        Vector3 vector32 = vector3.set(min(vector3.f8840x, boundingBox.min.f8840x), min(this.min.f8841y, boundingBox.min.f8841y), min(this.min.f8842z, boundingBox.min.f8842z));
        Vector3 vector33 = this.max;
        return set(vector32, vector33.set(max(vector33.f8840x, boundingBox.max.f8840x), max(this.max.f8841y, boundingBox.max.f8841y), max(this.max.f8842z, boundingBox.max.f8842z)));
    }

    public BoundingBox ext(BoundingBox boundingBox, Matrix4 matrix4) {
        Vector3 vector3 = tmpVector;
        Vector3 vector32 = boundingBox.min;
        ext(vector3.set(vector32.f8840x, vector32.f8841y, vector32.f8842z).mul(matrix4));
        Vector3 vector33 = boundingBox.min;
        ext(vector3.set(vector33.f8840x, vector33.f8841y, boundingBox.max.f8842z).mul(matrix4));
        Vector3 vector34 = boundingBox.min;
        ext(vector3.set(vector34.f8840x, boundingBox.max.f8841y, vector34.f8842z).mul(matrix4));
        float f4 = boundingBox.min.f8840x;
        Vector3 vector35 = boundingBox.max;
        ext(vector3.set(f4, vector35.f8841y, vector35.f8842z).mul(matrix4));
        float f5 = boundingBox.max.f8840x;
        Vector3 vector36 = boundingBox.min;
        ext(vector3.set(f5, vector36.f8841y, vector36.f8842z).mul(matrix4));
        Vector3 vector37 = boundingBox.max;
        ext(vector3.set(vector37.f8840x, boundingBox.min.f8841y, vector37.f8842z).mul(matrix4));
        Vector3 vector38 = boundingBox.max;
        ext(vector3.set(vector38.f8840x, vector38.f8841y, boundingBox.min.f8842z).mul(matrix4));
        Vector3 vector39 = boundingBox.max;
        ext(vector3.set(vector39.f8840x, vector39.f8841y, vector39.f8842z).mul(matrix4));
        return this;
    }

    public Vector3 getCenter(Vector3 vector3) {
        return vector3.set(this.cnt);
    }

    public float getCenterX() {
        return this.cnt.f8840x;
    }

    public float getCenterY() {
        return this.cnt.f8841y;
    }

    public float getCenterZ() {
        return this.cnt.f8842z;
    }

    public Vector3 getCorner000(Vector3 vector3) {
        Vector3 vector32 = this.min;
        return vector3.set(vector32.f8840x, vector32.f8841y, vector32.f8842z);
    }

    public Vector3 getCorner001(Vector3 vector3) {
        Vector3 vector32 = this.min;
        return vector3.set(vector32.f8840x, vector32.f8841y, this.max.f8842z);
    }

    public Vector3 getCorner010(Vector3 vector3) {
        Vector3 vector32 = this.min;
        return vector3.set(vector32.f8840x, this.max.f8841y, vector32.f8842z);
    }

    public Vector3 getCorner011(Vector3 vector3) {
        float f4 = this.min.f8840x;
        Vector3 vector32 = this.max;
        return vector3.set(f4, vector32.f8841y, vector32.f8842z);
    }

    public Vector3 getCorner100(Vector3 vector3) {
        float f4 = this.max.f8840x;
        Vector3 vector32 = this.min;
        return vector3.set(f4, vector32.f8841y, vector32.f8842z);
    }

    public Vector3 getCorner101(Vector3 vector3) {
        Vector3 vector32 = this.max;
        return vector3.set(vector32.f8840x, this.min.f8841y, vector32.f8842z);
    }

    public Vector3 getCorner110(Vector3 vector3) {
        Vector3 vector32 = this.max;
        return vector3.set(vector32.f8840x, vector32.f8841y, this.min.f8842z);
    }

    public Vector3 getCorner111(Vector3 vector3) {
        Vector3 vector32 = this.max;
        return vector3.set(vector32.f8840x, vector32.f8841y, vector32.f8842z);
    }

    public float getDepth() {
        return this.dim.f8842z;
    }

    public Vector3 getDimensions(Vector3 vector3) {
        return vector3.set(this.dim);
    }

    public float getHeight() {
        return this.dim.f8841y;
    }

    public Vector3 getMax(Vector3 vector3) {
        return vector3.set(this.max);
    }

    public Vector3 getMin(Vector3 vector3) {
        return vector3.set(this.min);
    }

    public float getWidth() {
        return this.dim.f8840x;
    }

    public BoundingBox inf() {
        this.min.set(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        this.max.set(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        this.cnt.set(0.0f, 0.0f, 0.0f);
        this.dim.set(0.0f, 0.0f, 0.0f);
        return this;
    }

    public boolean intersects(BoundingBox boundingBox) {
        if (isValid()) {
            return Math.abs(this.cnt.f8840x - boundingBox.cnt.f8840x) <= (this.dim.f8840x / 2.0f) + (boundingBox.dim.f8840x / 2.0f) && Math.abs(this.cnt.f8841y - boundingBox.cnt.f8841y) <= (this.dim.f8841y / 2.0f) + (boundingBox.dim.f8841y / 2.0f) && Math.abs(this.cnt.f8842z - boundingBox.cnt.f8842z) <= (this.dim.f8842z / 2.0f) + (boundingBox.dim.f8842z / 2.0f);
        }
        return false;
    }

    public boolean isValid() {
        Vector3 vector3 = this.min;
        float f4 = vector3.f8840x;
        Vector3 vector32 = this.max;
        return f4 <= vector32.f8840x && vector3.f8841y <= vector32.f8841y && vector3.f8842z <= vector32.f8842z;
    }

    public BoundingBox mul(Matrix4 matrix4) {
        Vector3 vector3 = this.min;
        float f4 = vector3.f8840x;
        float f5 = vector3.f8841y;
        float f6 = vector3.f8842z;
        Vector3 vector32 = this.max;
        float f7 = vector32.f8840x;
        float f8 = vector32.f8841y;
        float f9 = vector32.f8842z;
        inf();
        Vector3 vector33 = tmpVector;
        ext(vector33.set(f4, f5, f6).mul(matrix4));
        ext(vector33.set(f4, f5, f9).mul(matrix4));
        ext(vector33.set(f4, f8, f6).mul(matrix4));
        ext(vector33.set(f4, f8, f9).mul(matrix4));
        ext(vector33.set(f7, f5, f6).mul(matrix4));
        ext(vector33.set(f7, f5, f9).mul(matrix4));
        ext(vector33.set(f7, f8, f6).mul(matrix4));
        ext(vector33.set(f7, f8, f9).mul(matrix4));
        return this;
    }

    public BoundingBox set(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = this.min;
        float f4 = vector3.f8840x;
        float f5 = vector32.f8840x;
        if (f4 >= f5) {
            f4 = f5;
        }
        float f6 = vector3.f8841y;
        float f7 = vector32.f8841y;
        if (f6 >= f7) {
            f6 = f7;
        }
        float f8 = vector3.f8842z;
        float f9 = vector32.f8842z;
        if (f8 >= f9) {
            f8 = f9;
        }
        vector33.set(f4, f6, f8);
        Vector3 vector34 = this.max;
        float f10 = vector3.f8840x;
        float f11 = vector32.f8840x;
        if (f10 <= f11) {
            f10 = f11;
        }
        float f12 = vector3.f8841y;
        float f13 = vector32.f8841y;
        if (f12 <= f13) {
            f12 = f13;
        }
        float f14 = vector3.f8842z;
        float f15 = vector32.f8842z;
        if (f14 <= f15) {
            f14 = f15;
        }
        vector34.set(f10, f12, f14);
        update();
        return this;
    }

    public BoundingBox set(BoundingBox boundingBox) {
        return set(boundingBox.min, boundingBox.max);
    }

    public BoundingBox set(List<Vector3> list) {
        inf();
        Iterator<Vector3> it = list.iterator();
        while (it.hasNext()) {
            ext(it.next());
        }
        return this;
    }

    public BoundingBox set(Vector3[] vector3Arr) {
        inf();
        for (Vector3 vector3 : vector3Arr) {
            ext(vector3);
        }
        return this;
    }

    public String toString() {
        return Application.s("ଶ") + this.min + Application.s("ଷ") + this.max + Application.s("ସ");
    }

    public void update() {
        this.cnt.set(this.min).add(this.max).scl(0.5f);
        this.dim.set(this.max).sub(this.min);
    }
}
