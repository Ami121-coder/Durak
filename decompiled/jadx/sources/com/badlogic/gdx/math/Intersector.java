package com.badlogic.gdx.math;

import com.badlogic.gdx.math.Plane;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.math.collision.OrientedBoundingBox;
import com.badlogic.gdx.math.collision.Ray;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.FloatArray;
import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class Intersector {

    /* renamed from: v0, reason: collision with root package name */
    private static final Vector3 f8824v0 = new Vector3();

    /* renamed from: v1, reason: collision with root package name */
    private static final Vector3 f8825v1 = new Vector3();

    /* renamed from: v2, reason: collision with root package name */
    private static final Vector3 f8826v2 = new Vector3();
    private static final FloatArray floatArray = new FloatArray();
    private static final FloatArray floatArray2 = new FloatArray();
    private static final Vector2 ip = new Vector2();
    private static final Vector2 ep1 = new Vector2();
    private static final Vector2 ep2 = new Vector2();

    /* renamed from: s, reason: collision with root package name */
    private static final Vector2 f8823s = new Vector2();

    /* renamed from: e, reason: collision with root package name */
    private static final Vector2 f8820e = new Vector2();
    static Vector2 v2a = new Vector2();
    static Vector2 v2b = new Vector2();
    static Vector2 v2c = new Vector2();
    static Vector2 v2d = new Vector2();

    /* renamed from: p, reason: collision with root package name */
    private static final Plane f8822p = new Plane(new Vector3(), 0.0f);

    /* renamed from: i, reason: collision with root package name */
    private static final Vector3 f8821i = new Vector3();
    private static final Vector3 dir = new Vector3();
    private static final Vector3 start = new Vector3();
    static Vector3 best = new Vector3();
    static Vector3 tmp = new Vector3();
    static Vector3 tmp1 = new Vector3();
    static Vector3 tmp2 = new Vector3();
    static Vector3 tmp3 = new Vector3();
    static Vector3 intersection = new Vector3();

    /* loaded from: classes.dex */
    public static class MinimumTranslationVector {
        public Vector2 normal = new Vector2();
        public float depth = 0.0f;
    }

    /* loaded from: classes.dex */
    public static class SplitTriangle {
        public float[] back;
        float[] edgeSplit;
        public float[] front;
        public int numBack;
        public int numFront;
        public int total;
        boolean frontCurrent = false;
        int frontOffset = 0;
        int backOffset = 0;

        public SplitTriangle(int i4) {
            int i5 = i4 * 6;
            this.front = new float[i5];
            this.back = new float[i5];
            this.edgeSplit = new float[i4];
        }

        void add(float[] fArr, int i4, int i5) {
            if (this.frontCurrent) {
                System.arraycopy(fArr, i4, this.front, this.frontOffset, i5);
                this.frontOffset += i5;
            } else {
                System.arraycopy(fArr, i4, this.back, this.backOffset, i5);
                this.backOffset += i5;
            }
        }

        boolean getSide() {
            return this.frontCurrent;
        }

        void reset() {
            this.frontCurrent = false;
            this.frontOffset = 0;
            this.backOffset = 0;
            this.numFront = 0;
            this.numBack = 0;
            this.total = 0;
        }

        void setSide(boolean z4) {
            this.frontCurrent = z4;
        }

        public String toString() {
            return Application.s("ଌ") + Arrays.toString(this.front) + Application.s("\u0b0d") + Arrays.toString(this.back) + Application.s("\u0b0e") + this.numFront + Application.s("ଏ") + this.numBack + Application.s("ଐ") + this.total + Application.s("\u0b11");
        }
    }

    private Intersector() {
    }

    static float det(float f4, float f5, float f6, float f7) {
        return (f4 * f7) - (f5 * f6);
    }

    static double detd(double d3, double d4, double d5, double d6) {
        return (d3 * d6) - (d4 * d5);
    }

    public static float distanceLinePoint(float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = f6 - f4;
        float f11 = f7 - f5;
        return Math.abs(((f8 - f4) * f11) - ((f9 - f5) * f10)) / Vector2.len(f10, f11);
    }

    public static float distanceSegmentPoint(float f4, float f5, float f6, float f7, float f8, float f9) {
        return nearestSegmentPoint(f4, f5, f6, f7, f8, f9, v2a).dst(f8, f9);
    }

    public static float distanceSegmentPoint(Vector2 vector2, Vector2 vector22, Vector2 vector23) {
        return nearestSegmentPoint(vector2, vector22, vector23, v2a).dst(vector23);
    }

    public static boolean hasOverlap(Vector3[] vector3Arr, Vector3[] vector3Arr2, Vector3[] vector3Arr3) {
        for (Vector3 vector3 : vector3Arr) {
            float f4 = -3.4028235E38f;
            float f5 = Float.MAX_VALUE;
            float f6 = -3.4028235E38f;
            float f7 = Float.MAX_VALUE;
            for (Vector3 vector32 : vector3Arr2) {
                float dot = vector32.dot(vector3);
                f7 = Math.min(f7, dot);
                f6 = Math.max(f6, dot);
            }
            for (Vector3 vector33 : vector3Arr3) {
                float dot2 = vector33.dot(vector3);
                f5 = Math.min(f5, dot2);
                f4 = Math.max(f4, dot2);
            }
            if (f6 < f5 || f4 < f7) {
                return false;
            }
        }
        return true;
    }

    public static boolean intersectBoundsPlaneFast(Vector3 vector3, Vector3 vector32, Vector3 vector33, float f4) {
        return Math.abs(vector33.dot(vector3) - f4) <= ((vector32.f8840x * Math.abs(vector33.f8840x)) + (vector32.f8841y * Math.abs(vector33.f8841y))) + (vector32.f8842z * Math.abs(vector33.f8842z));
    }

    public static boolean intersectBoundsPlaneFast(BoundingBox boundingBox, Plane plane) {
        return intersectBoundsPlaneFast(boundingBox.getCenter(tmp1), boundingBox.getDimensions(tmp2).scl(0.5f), plane.normal, plane.f8827d);
    }

    public static boolean intersectFrustumBounds(Frustum frustum, BoundingBox boundingBox) {
        if (frustum.pointInFrustum(boundingBox.getCorner000(tmp)) || frustum.pointInFrustum(boundingBox.getCorner001(tmp)) || frustum.pointInFrustum(boundingBox.getCorner010(tmp)) || frustum.pointInFrustum(boundingBox.getCorner011(tmp)) || frustum.pointInFrustum(boundingBox.getCorner100(tmp)) || frustum.pointInFrustum(boundingBox.getCorner101(tmp)) || frustum.pointInFrustum(boundingBox.getCorner110(tmp)) || frustum.pointInFrustum(boundingBox.getCorner111(tmp))) {
            return true;
        }
        boolean z4 = false;
        for (Vector3 vector3 : frustum.planePoints) {
            z4 |= boundingBox.contains(vector3);
        }
        return z4;
    }

    public static boolean intersectFrustumBounds(Frustum frustum, OrientedBoundingBox orientedBoundingBox) {
        boolean z4 = false;
        for (Vector3 vector3 : orientedBoundingBox.getVertices()) {
            z4 |= frustum.pointInFrustum(vector3);
        }
        if (z4) {
            return true;
        }
        boolean z5 = false;
        for (Vector3 vector32 : frustum.planePoints) {
            z5 |= orientedBoundingBox.contains(vector32);
        }
        return z5;
    }

    public static float intersectLinePlane(float f4, float f5, float f6, float f7, float f8, float f9, Plane plane, Vector3 vector3) {
        Vector3 sub = tmp.set(f7, f8, f9).sub(f4, f5, f6);
        Vector3 vector32 = tmp2.set(f4, f5, f6);
        float dot = sub.dot(plane.getNormal());
        if (dot != 0.0f) {
            float f10 = (-(vector32.dot(plane.getNormal()) + plane.getD())) / dot;
            if (vector3 != null) {
                vector3.set(vector32).add(sub.scl(f10));
            }
            return f10;
        }
        if (plane.testPoint(vector32) != Plane.PlaneSide.OnPlane) {
            return -1.0f;
        }
        if (vector3 != null) {
            vector3.set(vector32);
        }
        return 0.0f;
    }

    public static boolean intersectLinePolygon(Vector2 vector2, Vector2 vector22, Polygon polygon) {
        float[] transformedVertices = polygon.getTransformedVertices();
        float f4 = vector2.f8838x;
        float f5 = vector2.f8839y;
        float f6 = vector22.f8838x;
        float f7 = vector22.f8839y;
        int length = transformedVertices.length;
        float f8 = transformedVertices[length - 2];
        float f9 = transformedVertices[length - 1];
        int i4 = 0;
        while (i4 < length) {
            float f10 = transformedVertices[i4];
            float f11 = transformedVertices[i4 + 1];
            float f12 = f11 - f9;
            float f13 = f10 - f8;
            float f14 = ((f6 - f4) * f12) - ((f7 - f5) * f13);
            if (f14 != 0.0f) {
                float f15 = ((f13 * (f5 - f9)) - (f12 * (f4 - f8))) / f14;
                if (f15 >= 0.0f && f15 <= 1.0f) {
                    return true;
                }
            }
            i4 += 2;
            f8 = f10;
            f9 = f11;
        }
        return false;
    }

    public static boolean intersectLines(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, Vector2 vector2) {
        float f12 = f11 - f9;
        float f13 = f6 - f4;
        float f14 = f10 - f8;
        float f15 = f7 - f5;
        float f16 = (f12 * f13) - (f14 * f15);
        if (f16 == 0.0f) {
            return false;
        }
        if (vector2 == null) {
            return true;
        }
        float f17 = ((f14 * (f5 - f9)) - (f12 * (f4 - f8))) / f16;
        vector2.set(f4 + (f13 * f17), f5 + (f15 * f17));
        return true;
    }

    public static boolean intersectLines(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24, Vector2 vector25) {
        return intersectLines(vector2.f8838x, vector2.f8839y, vector22.f8838x, vector22.f8839y, vector23.f8838x, vector23.f8839y, vector24.f8838x, vector24.f8839y, vector25);
    }

    public static boolean intersectPlanes(Plane plane, Plane plane2, Plane plane3, Vector3 vector3) {
        tmp1.set(plane.normal).crs(plane2.normal);
        tmp2.set(plane2.normal).crs(plane3.normal);
        tmp3.set(plane3.normal).crs(plane.normal);
        float f4 = -plane.normal.dot(tmp2);
        if (Math.abs(f4) < 1.0E-6f) {
            return false;
        }
        tmp1.scl(plane3.f8827d);
        tmp2.scl(plane.f8827d);
        tmp3.scl(plane2.f8827d);
        Vector3 vector32 = tmp1;
        float f5 = vector32.f8840x;
        Vector3 vector33 = tmp2;
        float f6 = f5 + vector33.f8840x;
        Vector3 vector34 = tmp3;
        vector3.set(f6 + vector34.f8840x, vector32.f8841y + vector33.f8841y + vector34.f8841y, vector32.f8842z + vector33.f8842z + vector34.f8842z);
        vector3.scl(1.0f / f4);
        return true;
    }

    public static boolean intersectPolygonEdges(FloatArray floatArray3, FloatArray floatArray4) {
        int i4 = floatArray3.size;
        int i5 = i4 - 2;
        int i6 = floatArray4.size;
        int i7 = i6 - 2;
        float[] fArr = floatArray3.items;
        float[] fArr2 = floatArray4.items;
        float f4 = fArr[i5];
        float f5 = fArr[i4 - 1];
        int i8 = 0;
        while (i8 <= i5) {
            float f6 = fArr[i8];
            float f7 = fArr[i8 + 1];
            int i9 = 0;
            float f8 = fArr2[i7];
            float f9 = fArr2[i6 - 1];
            while (i9 <= i7) {
                float f10 = fArr2[i9];
                float f11 = fArr2[i9 + 1];
                int i10 = i9;
                int i11 = i8;
                if (intersectSegments(f4, f5, f6, f7, f8, f9, f10, f11, null)) {
                    return true;
                }
                i9 = i10 + 2;
                f8 = f10;
                f9 = f11;
                i8 = i11;
            }
            i8 += 2;
            f4 = f6;
            f5 = f7;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static boolean intersectPolygons(Polygon polygon, Polygon polygon2, Polygon polygon3) {
        ?? r22 = 0;
        if (polygon.getVertices().length == 0 || polygon2.getVertices().length == 0) {
            return false;
        }
        Vector2 vector2 = ip;
        Vector2 vector22 = ep1;
        Vector2 vector23 = ep2;
        Vector2 vector24 = f8823s;
        Vector2 vector25 = f8820e;
        FloatArray floatArray3 = floatArray;
        FloatArray floatArray4 = floatArray2;
        floatArray3.clear();
        floatArray4.clear();
        floatArray4.addAll(polygon.getTransformedVertices());
        float[] transformedVertices = polygon2.getTransformedVertices();
        int length = transformedVertices.length - 2;
        int i4 = 0;
        while (i4 <= length) {
            vector22.set(transformedVertices[i4], transformedVertices[i4 + 1]);
            if (i4 < length) {
                vector23.set(transformedVertices[i4 + 2], transformedVertices[i4 + 3]);
            } else {
                vector23.set(transformedVertices[r22], transformedVertices[1]);
            }
            int i5 = floatArray4.size;
            if (i5 == 0) {
                return r22;
            }
            vector24.set(floatArray4.get(i5 - 2), floatArray4.get(floatArray4.size - 1));
            for (int i6 = r22; i6 < floatArray4.size; i6 += 2) {
                vector25.set(floatArray4.get(i6), floatArray4.get(i6 + 1));
                boolean z4 = pointLineSide(vector23, vector22, vector24) > 0;
                if (pointLineSide(vector23, vector22, vector25) > 0) {
                    if (!z4) {
                        intersectLines(vector24, vector25, vector22, vector23, vector2);
                        int i7 = floatArray3.size;
                        if (i7 < 2 || floatArray3.get(i7 - 2) != vector2.f8838x || floatArray3.get(floatArray3.size - 1) != vector2.f8839y) {
                            floatArray3.add(vector2.f8838x);
                            floatArray3.add(vector2.f8839y);
                        }
                    }
                    floatArray3.add(vector25.f8838x);
                    floatArray3.add(vector25.f8839y);
                } else if (z4) {
                    intersectLines(vector24, vector25, vector22, vector23, vector2);
                    floatArray3.add(vector2.f8838x);
                    floatArray3.add(vector2.f8839y);
                }
                vector24.set(vector25.f8838x, vector25.f8839y);
            }
            floatArray4.clear();
            floatArray4.addAll(floatArray3);
            floatArray3.clear();
            i4 += 2;
            r22 = 0;
        }
        if (floatArray4.size >= 6 && floatArray4.get(0) == floatArray4.get(floatArray4.size - 2) && floatArray4.get(1) == floatArray4.get(floatArray4.size - 1)) {
            floatArray4.setSize(floatArray4.size - 2);
        }
        if (floatArray4.size < 6) {
            return false;
        }
        if (polygon3 != null) {
            polygon3.resetTransformations();
            if (polygon3.getVertices().length == floatArray4.size) {
                System.arraycopy(floatArray4.items, 0, polygon3.getVertices(), 0, floatArray4.size);
            } else {
                polygon3.setVertices(floatArray4.toArray());
            }
        }
        return true;
    }

    public static boolean intersectPolygons(FloatArray floatArray3, FloatArray floatArray4) {
        float[] fArr = floatArray3.items;
        int i4 = floatArray3.size;
        float[] fArr2 = floatArray4.items;
        if (isPointInPolygon(fArr, 0, i4, fArr2[0], fArr2[1])) {
            return true;
        }
        float[] fArr3 = floatArray4.items;
        int i5 = floatArray4.size;
        float[] fArr4 = floatArray3.items;
        if (isPointInPolygon(fArr3, 0, i5, fArr4[0], fArr4[1])) {
            return true;
        }
        return intersectPolygonEdges(floatArray3, floatArray4);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean intersectRayBounds(com.badlogic.gdx.math.collision.Ray r10, com.badlogic.gdx.math.collision.BoundingBox r11, com.badlogic.gdx.math.Vector3 r12) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.math.Intersector.intersectRayBounds(com.badlogic.gdx.math.collision.Ray, com.badlogic.gdx.math.collision.BoundingBox, com.badlogic.gdx.math.Vector3):boolean");
    }

    public static boolean intersectRayBoundsFast(Ray ray, Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = ray.direction;
        float f4 = 1.0f / vector33.f8840x;
        float f5 = 1.0f / vector33.f8841y;
        float f6 = 1.0f / vector33.f8842z;
        float f7 = vector3.f8840x;
        float f8 = vector32.f8840x;
        Vector3 vector34 = ray.origin;
        float f9 = vector34.f8840x;
        float f10 = ((f7 - (f8 * 0.5f)) - f9) * f4;
        float f11 = ((f7 + (f8 * 0.5f)) - f9) * f4;
        if (f10 > f11) {
            f10 = f11;
            f11 = f10;
        }
        float f12 = vector3.f8841y;
        float f13 = vector32.f8841y;
        float f14 = vector34.f8841y;
        float f15 = ((f12 - (f13 * 0.5f)) - f14) * f5;
        float f16 = ((f12 + (f13 * 0.5f)) - f14) * f5;
        if (f15 > f16) {
            f15 = f16;
            f16 = f15;
        }
        float f17 = vector3.f8842z;
        float f18 = vector32.f8842z;
        float f19 = vector34.f8842z;
        float f20 = ((f17 - (f18 * 0.5f)) - f19) * f6;
        float f21 = ((f17 + (f18 * 0.5f)) - f19) * f6;
        if (f20 > f21) {
            f20 = f21;
            f21 = f20;
        }
        float max = Math.max(Math.max(f10, f15), f20);
        float min = Math.min(Math.min(f11, f16), f21);
        return min >= 0.0f && min >= max;
    }

    public static boolean intersectRayBoundsFast(Ray ray, BoundingBox boundingBox) {
        return intersectRayBoundsFast(ray, boundingBox.getCenter(tmp1), boundingBox.getDimensions(tmp2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x012f, code lost:
    
        if ((r2 + r18.max.f8842z) >= 0.0f) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d1, code lost:
    
        if ((r5 + r18.max.f8841y) >= 0.0f) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean intersectRayOrientedBounds(com.badlogic.gdx.math.collision.Ray r17, com.badlogic.gdx.math.collision.BoundingBox r18, com.badlogic.gdx.math.Matrix4 r19, com.badlogic.gdx.math.Vector3 r20) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.math.Intersector.intersectRayOrientedBounds(com.badlogic.gdx.math.collision.Ray, com.badlogic.gdx.math.collision.BoundingBox, com.badlogic.gdx.math.Matrix4, com.badlogic.gdx.math.Vector3):boolean");
    }

    public static boolean intersectRayOrientedBounds(Ray ray, OrientedBoundingBox orientedBoundingBox, Vector3 vector3) {
        return intersectRayOrientedBounds(ray, orientedBoundingBox.getBounds(), orientedBoundingBox.getTransform(), vector3);
    }

    public static boolean intersectRayOrientedBoundsFast(Ray ray, BoundingBox boundingBox, Matrix4 matrix4) {
        return intersectRayOrientedBounds(ray, boundingBox, matrix4, null);
    }

    public static boolean intersectRayOrientedBoundsFast(Ray ray, OrientedBoundingBox orientedBoundingBox) {
        return intersectRayOrientedBounds(ray, orientedBoundingBox, null);
    }

    public static boolean intersectRayPlane(Ray ray, Plane plane, Vector3 vector3) {
        float dot = ray.direction.dot(plane.getNormal());
        if (dot == 0.0f) {
            if (plane.testPoint(ray.origin) != Plane.PlaneSide.OnPlane) {
                return false;
            }
            if (vector3 != null) {
                vector3.set(ray.origin);
            }
            return true;
        }
        float f4 = (-(ray.origin.dot(plane.getNormal()) + plane.getD())) / dot;
        if (f4 < 0.0f) {
            return false;
        }
        if (vector3 != null) {
            vector3.set(ray.origin).add(f8824v0.set(ray.direction).scl(f4));
        }
        return true;
    }

    public static float intersectRayRay(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24) {
        float f4 = vector23.f8838x - vector2.f8838x;
        float f5 = vector23.f8839y - vector2.f8839y;
        float f6 = vector22.f8838x;
        float f7 = vector24.f8839y;
        float f8 = vector22.f8839y;
        float f9 = vector24.f8838x;
        float f10 = (f6 * f7) - (f8 * f9);
        if (f10 == 0.0f) {
            return Float.POSITIVE_INFINITY;
        }
        return (f4 * (f7 / f10)) - (f5 * (f9 / f10));
    }

    public static boolean intersectRaySphere(Ray ray, Vector3 vector3, float f4, Vector3 vector32) {
        Vector3 vector33 = ray.direction;
        float f5 = vector3.f8840x;
        Vector3 vector34 = ray.origin;
        float dot = vector33.dot(f5 - vector34.f8840x, vector3.f8841y - vector34.f8841y, vector3.f8842z - vector34.f8842z);
        if (dot < 0.0f) {
            return false;
        }
        Vector3 vector35 = ray.origin;
        float f6 = vector35.f8840x;
        Vector3 vector36 = ray.direction;
        if (vector3.dst2(f6 + (vector36.f8840x * dot), vector35.f8841y + (vector36.f8841y * dot), vector35.f8842z + (vector36.f8842z * dot)) > f4 * f4) {
            return false;
        }
        if (vector32 == null) {
            return true;
        }
        vector32.set(ray.direction).scl(dot - ((float) Math.sqrt(r9 - r8))).add(ray.origin);
        return true;
    }

    public static boolean intersectRayTriangle(Ray ray, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34) {
        Vector3 sub = f8824v0.set(vector32).sub(vector3);
        Vector3 sub2 = f8825v1.set(vector33).sub(vector3);
        Vector3 crs = f8826v2.set(ray.direction).crs(sub2);
        float dot = sub.dot(crs);
        if (MathUtils.isZero(dot)) {
            Plane plane = f8822p;
            plane.set(vector3, vector32, vector33);
            if (plane.testPoint(ray.origin) != Plane.PlaneSide.OnPlane || !isPointInTriangle(ray.origin, vector3, vector32, vector33)) {
                return false;
            }
            if (vector34 != null) {
                vector34.set(ray.origin);
            }
            return true;
        }
        float f4 = 1.0f / dot;
        Vector3 sub3 = f8821i.set(ray.origin).sub(vector3);
        float dot2 = sub3.dot(crs) * f4;
        if (dot2 >= 0.0f && dot2 <= 1.0f) {
            Vector3 crs2 = sub3.crs(sub);
            float dot3 = ray.direction.dot(crs2) * f4;
            if (dot3 >= 0.0f && dot2 + dot3 <= 1.0f) {
                float dot4 = sub2.dot(crs2) * f4;
                if (dot4 < 0.0f) {
                    return false;
                }
                if (vector34 != null) {
                    if (dot4 <= 1.0E-6f) {
                        vector34.set(ray.origin);
                    } else {
                        ray.getEndPoint(vector34, dot4);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean intersectRayTriangles(Ray ray, List<Vector3> list, Vector3 vector3) {
        if (list.size() % 3 != 0) {
            throw new RuntimeException(Application.s("\u0b12"));
        }
        float f4 = Float.MAX_VALUE;
        boolean z4 = false;
        for (int i4 = 0; i4 < list.size(); i4 += 3) {
            if (intersectRayTriangle(ray, list.get(i4), list.get(i4 + 1), list.get(i4 + 2), tmp)) {
                float dst2 = ray.origin.dst2(tmp);
                if (dst2 < f4) {
                    best.set(tmp);
                    f4 = dst2;
                    z4 = true;
                }
            }
        }
        if (!z4) {
            return false;
        }
        if (vector3 != null) {
            vector3.set(best);
        }
        return true;
    }

    public static boolean intersectRayTriangles(Ray ray, float[] fArr, Vector3 vector3) {
        if (fArr.length % 9 != 0) {
            throw new RuntimeException(Application.s("ଓ"));
        }
        float f4 = Float.MAX_VALUE;
        boolean z4 = false;
        for (int i4 = 0; i4 < fArr.length; i4 += 9) {
            if (intersectRayTriangle(ray, tmp1.set(fArr[i4], fArr[i4 + 1], fArr[i4 + 2]), tmp2.set(fArr[i4 + 3], fArr[i4 + 4], fArr[i4 + 5]), tmp3.set(fArr[i4 + 6], fArr[i4 + 7], fArr[i4 + 8]), tmp)) {
                float dst2 = ray.origin.dst2(tmp);
                if (dst2 < f4) {
                    best.set(tmp);
                    f4 = dst2;
                    z4 = true;
                }
            }
        }
        if (!z4) {
            return false;
        }
        if (vector3 != null) {
            vector3.set(best);
        }
        return true;
    }

    public static boolean intersectRayTriangles(Ray ray, float[] fArr, short[] sArr, int i4, Vector3 vector3) {
        if (sArr.length % 3 != 0) {
            throw new RuntimeException(Application.s("\u0b12"));
        }
        float f4 = Float.MAX_VALUE;
        boolean z4 = false;
        for (int i5 = 0; i5 < sArr.length; i5 += 3) {
            int i6 = sArr[i5] * i4;
            int i7 = sArr[i5 + 1] * i4;
            int i8 = sArr[i5 + 2] * i4;
            if (intersectRayTriangle(ray, tmp1.set(fArr[i6], fArr[i6 + 1], fArr[i6 + 2]), tmp2.set(fArr[i7], fArr[i7 + 1], fArr[i7 + 2]), tmp3.set(fArr[i8], fArr[i8 + 1], fArr[i8 + 2]), tmp)) {
                float dst2 = ray.origin.dst2(tmp);
                if (dst2 < f4) {
                    best.set(tmp);
                    f4 = dst2;
                    z4 = true;
                }
            }
        }
        if (!z4) {
            return false;
        }
        if (vector3 != null) {
            vector3.set(best);
        }
        return true;
    }

    public static boolean intersectRectangles(Rectangle rectangle, Rectangle rectangle2, Rectangle rectangle3) {
        if (!rectangle.overlaps(rectangle2)) {
            return false;
        }
        rectangle3.f8836x = Math.max(rectangle.f8836x, rectangle2.f8836x);
        rectangle3.width = Math.min(rectangle.f8836x + rectangle.width, rectangle2.f8836x + rectangle2.width) - rectangle3.f8836x;
        rectangle3.f8837y = Math.max(rectangle.f8837y, rectangle2.f8837y);
        rectangle3.height = Math.min(rectangle.f8837y + rectangle.height, rectangle2.f8837y + rectangle2.height) - rectangle3.f8837y;
        return true;
    }

    public static boolean intersectSegmentCircle(Vector2 vector2, Vector2 vector22, Circle circle, MinimumTranslationVector minimumTranslationVector) {
        v2a.set(vector22).sub(vector2);
        v2b.set(circle.f8811x - vector2.f8838x, circle.f8812y - vector2.f8839y);
        float len = v2a.len();
        float dot = v2b.dot(v2a.nor());
        if (dot <= 0.0f) {
            v2c.set(vector2);
        } else if (dot >= len) {
            v2c.set(vector22);
        } else {
            v2d.set(v2a.scl(dot));
            v2c.set(v2d).add(vector2);
        }
        Vector2 vector23 = v2a;
        Vector2 vector24 = v2c;
        vector23.set(vector24.f8838x - circle.f8811x, vector24.f8839y - circle.f8812y);
        if (minimumTranslationVector != null) {
            if (v2a.equals(Vector2.Zero)) {
                v2d.set(vector22.f8839y - vector2.f8839y, vector2.f8838x - vector22.f8838x);
                minimumTranslationVector.normal.set(v2d).nor();
                minimumTranslationVector.depth = circle.radius;
            } else {
                minimumTranslationVector.normal.set(v2a).nor();
                minimumTranslationVector.depth = circle.radius - v2a.len();
            }
        }
        float len2 = v2a.len2();
        float f4 = circle.radius;
        return len2 <= f4 * f4;
    }

    public static boolean intersectSegmentCircle(Vector2 vector2, Vector2 vector22, Vector2 vector23, float f4) {
        tmp.set(vector22.f8838x - vector2.f8838x, vector22.f8839y - vector2.f8839y, 0.0f);
        tmp1.set(vector23.f8838x - vector2.f8838x, vector23.f8839y - vector2.f8839y, 0.0f);
        float len = tmp.len();
        float dot = tmp1.dot(tmp.nor());
        if (dot <= 0.0f) {
            tmp2.set(vector2.f8838x, vector2.f8839y, 0.0f);
        } else if (dot >= len) {
            tmp2.set(vector22.f8838x, vector22.f8839y, 0.0f);
        } else {
            tmp3.set(tmp.scl(dot));
            Vector3 vector3 = tmp2;
            Vector3 vector32 = tmp3;
            vector3.set(vector32.f8840x + vector2.f8838x, vector32.f8841y + vector2.f8839y, 0.0f);
        }
        float f5 = vector23.f8838x;
        Vector3 vector33 = tmp2;
        float f6 = f5 - vector33.f8840x;
        float f7 = vector23.f8839y - vector33.f8841y;
        return (f6 * f6) + (f7 * f7) <= f4;
    }

    public static boolean intersectSegmentPlane(Vector3 vector3, Vector3 vector32, Plane plane, Vector3 vector33) {
        Vector3 sub = f8824v0.set(vector32).sub(vector3);
        float dot = sub.dot(plane.getNormal());
        if (dot == 0.0f) {
            return false;
        }
        float f4 = (-(vector3.dot(plane.getNormal()) + plane.getD())) / dot;
        if (f4 < 0.0f || f4 > 1.0f) {
            return false;
        }
        vector33.set(vector3).add(sub.scl(f4));
        return true;
    }

    public static boolean intersectSegmentPolygon(Vector2 vector2, Vector2 vector22, Polygon polygon) {
        float[] transformedVertices = polygon.getTransformedVertices();
        float f4 = vector2.f8838x;
        float f5 = vector2.f8839y;
        float f6 = vector22.f8838x;
        float f7 = vector22.f8839y;
        int length = transformedVertices.length;
        float f8 = transformedVertices[length - 2];
        float f9 = transformedVertices[length - 1];
        int i4 = 0;
        while (i4 < length) {
            float f10 = transformedVertices[i4];
            float f11 = transformedVertices[i4 + 1];
            float f12 = f11 - f9;
            float f13 = f6 - f4;
            float f14 = f10 - f8;
            float f15 = f7 - f5;
            float f16 = (f12 * f13) - (f14 * f15);
            if (f16 != 0.0f) {
                float f17 = f5 - f9;
                float f18 = f4 - f8;
                float f19 = ((f14 * f17) - (f12 * f18)) / f16;
                if (f19 >= 0.0f && f19 <= 1.0f) {
                    float f20 = ((f13 * f17) - (f15 * f18)) / f16;
                    if (f20 >= 0.0f && f20 <= 1.0f) {
                        return true;
                    }
                }
            }
            i4 += 2;
            f8 = f10;
            f9 = f11;
        }
        return false;
    }

    public static boolean intersectSegmentRectangle(float f4, float f5, float f6, float f7, Rectangle rectangle) {
        float f8 = rectangle.f8836x;
        float f9 = f8 + rectangle.width;
        float f10 = rectangle.f8837y;
        float f11 = f10 + rectangle.height;
        if (intersectSegments(f4, f5, f6, f7, f8, f10, f8, f11, null)) {
            return true;
        }
        float f12 = rectangle.f8836x;
        float f13 = rectangle.f8837y;
        if (intersectSegments(f4, f5, f6, f7, f12, f13, f9, f13, null) || intersectSegments(f4, f5, f6, f7, f9, rectangle.f8837y, f9, f11, null) || intersectSegments(f4, f5, f6, f7, rectangle.f8836x, f11, f9, f11, null)) {
            return true;
        }
        return rectangle.contains(f4, f5);
    }

    public static boolean intersectSegmentRectangle(Vector2 vector2, Vector2 vector22, Rectangle rectangle) {
        return intersectSegmentRectangle(vector2.f8838x, vector2.f8839y, vector22.f8838x, vector22.f8839y, rectangle);
    }

    public static boolean intersectSegments(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, Vector2 vector2) {
        float f12 = f11 - f9;
        float f13 = f6 - f4;
        float f14 = f10 - f8;
        float f15 = f7 - f5;
        float f16 = (f12 * f13) - (f14 * f15);
        if (f16 == 0.0f) {
            return false;
        }
        float f17 = f5 - f9;
        float f18 = f4 - f8;
        float f19 = ((f14 * f17) - (f12 * f18)) / f16;
        if (f19 >= 0.0f && f19 <= 1.0f) {
            float f20 = ((f17 * f13) - (f18 * f15)) / f16;
            if (f20 >= 0.0f && f20 <= 1.0f) {
                if (vector2 == null) {
                    return true;
                }
                vector2.set(f4 + (f13 * f19), f5 + (f15 * f19));
                return true;
            }
        }
        return false;
    }

    public static boolean intersectSegments(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24, Vector2 vector25) {
        return intersectSegments(vector2.f8838x, vector2.f8839y, vector22.f8838x, vector22.f8839y, vector23.f8838x, vector23.f8839y, vector24.f8838x, vector24.f8839y, vector25);
    }

    public static boolean isPointInPolygon(Array<Vector2> array, Vector2 vector2) {
        Vector2 peek = array.peek();
        float f4 = vector2.f8838x;
        float f5 = vector2.f8839y;
        int i4 = 0;
        boolean z4 = false;
        while (i4 < array.size) {
            Vector2 vector22 = array.get(i4);
            float f6 = vector22.f8839y;
            if ((f6 < f5 && peek.f8839y >= f5) || (peek.f8839y < f5 && f6 >= f5)) {
                float f7 = vector22.f8838x;
                if (f7 + (((f5 - f6) / (peek.f8839y - f6)) * (peek.f8838x - f7)) < f4) {
                    z4 = !z4;
                }
            }
            i4++;
            peek = vector22;
        }
        return z4;
    }

    public static boolean isPointInPolygon(float[] fArr, int i4, int i5, float f4, float f5) {
        float f6 = fArr[i4];
        float f7 = fArr[i4 + 1];
        int i6 = i4 + 3;
        int i7 = i4 + i5;
        boolean z4 = false;
        float f8 = f7;
        while (i6 < i7) {
            float f9 = fArr[i6];
            if ((f9 < f5 && f8 >= f5) || (f8 < f5 && f9 >= f5)) {
                float f10 = fArr[i6 - 1];
                if (f10 + (((f5 - f9) / (f8 - f9)) * (fArr[i6 - 3] - f10)) < f4) {
                    z4 = !z4;
                }
            }
            i6 += 2;
            f8 = f9;
        }
        return (((f7 >= f5 || f8 < f5) && (f8 >= f5 || f7 < f5)) || f6 + (((f5 - f7) / (f8 - f7)) * (fArr[i6 + (-3)] - f6)) >= f4) ? z4 : !z4;
    }

    public static boolean isPointInTriangle(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = f4 - f6;
        float f13 = f5 - f7;
        boolean z4 = ((f8 - f6) * f13) - ((f9 - f7) * f12) > 0.0f;
        if ((((f10 - f6) * f13) - ((f11 - f7) * f12) > 0.0f) == z4) {
            return false;
        }
        return (((((f10 - f8) * (f5 - f9)) - ((f11 - f9) * (f4 - f8))) > 0.0f ? 1 : ((((f10 - f8) * (f5 - f9)) - ((f11 - f9) * (f4 - f8))) == 0.0f ? 0 : -1)) > 0) == z4;
    }

    public static boolean isPointInTriangle(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24) {
        return isPointInTriangle(vector2.f8838x, vector2.f8839y, vector22.f8838x, vector22.f8839y, vector23.f8838x, vector23.f8839y, vector24.f8838x, vector24.f8839y);
    }

    public static boolean isPointInTriangle(Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34) {
        Vector3 vector35 = f8824v0;
        vector35.set(vector32).sub(vector3);
        Vector3 vector36 = f8825v1;
        vector36.set(vector33).sub(vector3);
        Vector3 vector37 = f8826v2;
        vector37.set(vector34).sub(vector3);
        vector36.crs(vector37);
        vector37.crs(vector35);
        if (vector36.dot(vector37) < 0.0f) {
            return false;
        }
        vector35.crs(vector37.set(vector33).sub(vector3));
        return vector36.dot(vector35) >= 0.0f;
    }

    public static Vector2 nearestSegmentPoint(float f4, float f5, float f6, float f7, float f8, float f9, Vector2 vector2) {
        float f10 = f6 - f4;
        float f11 = f7 - f5;
        float f12 = (f10 * f10) + (f11 * f11);
        if (f12 == 0.0f) {
            return vector2.set(f4, f5);
        }
        float f13 = (((f8 - f4) * f10) + ((f9 - f5) * f11)) / f12;
        return f13 <= 0.0f ? vector2.set(f4, f5) : f13 >= 1.0f ? vector2.set(f6, f7) : vector2.set(f4 + (f10 * f13), f5 + (f13 * f11));
    }

    public static Vector2 nearestSegmentPoint(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24) {
        float dst2 = vector2.dst2(vector22);
        if (dst2 == 0.0f) {
            return vector24.set(vector2);
        }
        float f4 = vector23.f8838x;
        float f5 = vector2.f8838x;
        float f6 = vector22.f8838x;
        float f7 = vector23.f8839y;
        float f8 = vector2.f8839y;
        float f9 = vector22.f8839y;
        float f10 = (((f4 - f5) * (f6 - f5)) + ((f7 - f8) * (f9 - f8))) / dst2;
        return f10 <= 0.0f ? vector24.set(vector2) : f10 >= 1.0f ? vector24.set(vector22) : vector24.set(f5 + ((f6 - f5) * f10), f8 + (f10 * (f9 - f8)));
    }

    public static boolean overlapConvexPolygons(Polygon polygon, Polygon polygon2) {
        return overlapConvexPolygons(polygon, polygon2, (MinimumTranslationVector) null);
    }

    public static boolean overlapConvexPolygons(Polygon polygon, Polygon polygon2, MinimumTranslationVector minimumTranslationVector) {
        return overlapConvexPolygons(polygon.getTransformedVertices(), polygon2.getTransformedVertices(), minimumTranslationVector);
    }

    public static boolean overlapConvexPolygons(float[] fArr, int i4, int i5, float[] fArr2, int i6, int i7, MinimumTranslationVector minimumTranslationVector) {
        if (minimumTranslationVector != null) {
            minimumTranslationVector.depth = Float.MAX_VALUE;
            minimumTranslationVector.normal.setZero();
        }
        boolean overlapsOnAxisOfShape = overlapsOnAxisOfShape(fArr2, i6, i7, fArr, i4, i5, minimumTranslationVector, true);
        if (overlapsOnAxisOfShape) {
            overlapsOnAxisOfShape = overlapsOnAxisOfShape(fArr, i4, i5, fArr2, i6, i7, minimumTranslationVector, false);
        }
        if (overlapsOnAxisOfShape) {
            return true;
        }
        if (minimumTranslationVector == null) {
            return false;
        }
        minimumTranslationVector.depth = 0.0f;
        minimumTranslationVector.normal.setZero();
        return false;
    }

    public static boolean overlapConvexPolygons(float[] fArr, float[] fArr2, MinimumTranslationVector minimumTranslationVector) {
        return overlapConvexPolygons(fArr, 0, fArr.length, fArr2, 0, fArr2.length, minimumTranslationVector);
    }

    public static boolean overlaps(Circle circle, Circle circle2) {
        return circle.overlaps(circle2);
    }

    public static boolean overlaps(Circle circle, Rectangle rectangle) {
        float f4 = circle.f8811x;
        float f5 = circle.f8812y;
        float f6 = rectangle.f8836x;
        if (f4 >= f6) {
            float f7 = rectangle.width;
            f6 = f4 > f6 + f7 ? f6 + f7 : f4;
        }
        float f8 = rectangle.f8837y;
        if (f5 >= f8) {
            float f9 = rectangle.height;
            f8 = f5 > f8 + f9 ? f8 + f9 : f5;
        }
        float f10 = f6 - f4;
        float f11 = f8 - f5;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = circle.radius;
        return f12 < f13 * f13;
    }

    public static boolean overlaps(Rectangle rectangle, Rectangle rectangle2) {
        return rectangle.overlaps(rectangle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
    
        if (r8 != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bc, code lost:
    
        r3 = -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        if (r14 != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
    
        if (r15 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00de, code lost:
    
        r24.normal.set(r6, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d1, code lost:
    
        if (r5 <= r4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d3, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d6, code lost:
    
        if (r4 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d9, code lost:
    
        r6 = -r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        if (r4 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dd, code lost:
    
        r3 = -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c9, code lost:
    
        if (r8 != false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean overlapsOnAxisOfShape(float[] r18, int r19, int r20, float[] r21, int r22, int r23, com.badlogic.gdx.math.Intersector.MinimumTranslationVector r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.math.Intersector.overlapsOnAxisOfShape(float[], int, int, float[], int, int, com.badlogic.gdx.math.Intersector$MinimumTranslationVector, boolean):boolean");
    }

    public static int pointLineSide(float f4, float f5, float f6, float f7, float f8, float f9) {
        return (int) Math.signum(((f6 - f4) * (f9 - f5)) - ((f7 - f5) * (f8 - f4)));
    }

    public static int pointLineSide(Vector2 vector2, Vector2 vector22, Vector2 vector23) {
        float f4 = vector22.f8838x;
        float f5 = vector2.f8838x;
        float f6 = vector23.f8839y;
        float f7 = vector2.f8839y;
        return (int) Math.signum(((f4 - f5) * (f6 - f7)) - ((vector22.f8839y - f7) * (vector23.f8838x - f5)));
    }

    private static void splitEdge(float[] fArr, int i4, int i5, int i6, Plane plane, float[] fArr2, int i7) {
        float intersectLinePlane = intersectLinePlane(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i5], fArr[i5 + 1], fArr[i5 + 2], plane, intersection);
        Vector3 vector3 = intersection;
        fArr2[i7] = vector3.f8840x;
        fArr2[i7 + 1] = vector3.f8841y;
        fArr2[i7 + 2] = vector3.f8842z;
        for (int i8 = 3; i8 < i6; i8++) {
            float f4 = fArr[i4 + i8];
            fArr2[i7 + i8] = f4 + ((fArr[i5 + i8] - f4) * intersectLinePlane);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void splitTriangle(float[] fArr, Plane plane, SplitTriangle splitTriangle) {
        int i4;
        int i5;
        int i6;
        int length = fArr.length / 3;
        Plane.PlaneSide testPoint = plane.testPoint(fArr[0], fArr[1], fArr[2]);
        Plane.PlaneSide planeSide = Plane.PlaneSide.Back;
        int i7 = testPoint == planeSide ? 1 : 0;
        int i8 = plane.testPoint(fArr[length], fArr[length + 1], fArr[length + 2]) == planeSide ? 1 : 0;
        int i9 = length * 2;
        int i10 = plane.testPoint(fArr[i9], fArr[i9 + 1], fArr[i9 + 2]) == planeSide ? 1 : 0;
        splitTriangle.reset();
        if (i7 == i8 && i8 == i10) {
            splitTriangle.total = 1;
            if (i7 != 0) {
                splitTriangle.numBack = 1;
                System.arraycopy(fArr, 0, splitTriangle.back, 0, fArr.length);
                return;
            } else {
                splitTriangle.numFront = 1;
                System.arraycopy(fArr, 0, splitTriangle.front, 0, fArr.length);
                return;
            }
        }
        splitTriangle.total = 3;
        int i11 = (i7 ^ 1) + (i8 ^ 1) + (i10 ^ 1);
        splitTriangle.numFront = i11;
        splitTriangle.numBack = 3 - i11;
        splitTriangle.setSide(i7 ^ 1);
        if (i7 != i8) {
            i4 = i10;
            i5 = i9;
            splitEdge(fArr, 0, length, length, plane, splitTriangle.edgeSplit, 0);
            splitTriangle.add(fArr, 0, length);
            splitTriangle.add(splitTriangle.edgeSplit, 0, length);
            splitTriangle.setSide(!splitTriangle.getSide());
            splitTriangle.add(splitTriangle.edgeSplit, 0, length);
        } else {
            i4 = i10;
            i5 = i9;
            splitTriangle.add(fArr, 0, length);
        }
        int i12 = length + length;
        int i13 = i4;
        if (i8 != i13) {
            i6 = i13;
            splitEdge(fArr, length, i12, length, plane, splitTriangle.edgeSplit, 0);
            splitTriangle.add(fArr, length, length);
            splitTriangle.add(splitTriangle.edgeSplit, 0, length);
            splitTriangle.setSide(!splitTriangle.getSide());
            splitTriangle.add(splitTriangle.edgeSplit, 0, length);
        } else {
            i6 = i13;
            splitTriangle.add(fArr, length, length);
        }
        if (i6 != i7) {
            splitEdge(fArr, i12, 0, length, plane, splitTriangle.edgeSplit, 0);
            splitTriangle.add(fArr, i12, length);
            splitTriangle.add(splitTriangle.edgeSplit, 0, length);
            splitTriangle.setSide(!splitTriangle.getSide());
            splitTriangle.add(splitTriangle.edgeSplit, 0, length);
        } else {
            splitTriangle.add(fArr, i12, length);
        }
        if (splitTriangle.numFront == 2) {
            float[] fArr2 = splitTriangle.front;
            int i14 = i5;
            System.arraycopy(fArr2, i14, fArr2, length * 3, i14);
            float[] fArr3 = splitTriangle.front;
            System.arraycopy(fArr3, 0, fArr3, length * 5, length);
            return;
        }
        int i15 = i5;
        float[] fArr4 = splitTriangle.back;
        System.arraycopy(fArr4, i15, fArr4, length * 3, i15);
        float[] fArr5 = splitTriangle.back;
        System.arraycopy(fArr5, 0, fArr5, length * 5, length);
    }
}
