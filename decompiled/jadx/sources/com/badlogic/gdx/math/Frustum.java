package com.badlogic.gdx.math;

import com.badlogic.gdx.math.Plane;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.math.collision.OrientedBoundingBox;

/* loaded from: classes.dex */
public class Frustum {
    protected static final Vector3[] clipSpacePlanePoints;
    protected static final float[] clipSpacePlanePointsArray;
    private static final Vector3 tmpV;
    public final Plane[] planes = new Plane[6];
    public final Vector3[] planePoints = {new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3(), new Vector3()};
    protected final float[] planePointsArray = new float[24];

    static {
        Vector3[] vector3Arr = {new Vector3(-1.0f, -1.0f, -1.0f), new Vector3(1.0f, -1.0f, -1.0f), new Vector3(1.0f, 1.0f, -1.0f), new Vector3(-1.0f, 1.0f, -1.0f), new Vector3(-1.0f, -1.0f, 1.0f), new Vector3(1.0f, -1.0f, 1.0f), new Vector3(1.0f, 1.0f, 1.0f), new Vector3(-1.0f, 1.0f, 1.0f)};
        clipSpacePlanePoints = vector3Arr;
        clipSpacePlanePointsArray = new float[24];
        int i4 = 0;
        for (Vector3 vector3 : vector3Arr) {
            float[] fArr = clipSpacePlanePointsArray;
            fArr[i4] = vector3.f8840x;
            int i5 = i4 + 2;
            fArr[i4 + 1] = vector3.f8841y;
            i4 += 3;
            fArr[i5] = vector3.f8842z;
        }
        tmpV = new Vector3();
    }

    public Frustum() {
        for (int i4 = 0; i4 < 6; i4++) {
            this.planes[i4] = new Plane(new Vector3(), 0.0f);
        }
    }

    public boolean boundsInFrustum(float f4, float f5, float f6, float f7, float f8, float f9) {
        int length = this.planes.length;
        for (int i4 = 0; i4 < length; i4++) {
            float f10 = f4 + f7;
            float f11 = f5 + f8;
            float f12 = f6 + f9;
            Plane.PlaneSide testPoint = this.planes[i4].testPoint(f10, f11, f12);
            Plane.PlaneSide planeSide = Plane.PlaneSide.Back;
            if (testPoint == planeSide) {
                float f13 = f6 - f9;
                if (this.planes[i4].testPoint(f10, f11, f13) != planeSide) {
                    continue;
                } else {
                    float f14 = f5 - f8;
                    if (this.planes[i4].testPoint(f10, f14, f12) == planeSide && this.planes[i4].testPoint(f10, f14, f13) == planeSide) {
                        float f15 = f4 - f7;
                        if (this.planes[i4].testPoint(f15, f11, f12) == planeSide && this.planes[i4].testPoint(f15, f11, f13) == planeSide && this.planes[i4].testPoint(f15, f14, f12) == planeSide && this.planes[i4].testPoint(f15, f14, f13) == planeSide) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean boundsInFrustum(Vector3 vector3, Vector3 vector32) {
        return boundsInFrustum(vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x / 2.0f, vector32.f8841y / 2.0f, vector32.f8842z / 2.0f);
    }

    public boolean boundsInFrustum(BoundingBox boundingBox) {
        int length = this.planes.length;
        for (int i4 = 0; i4 < length; i4++) {
            Plane plane = this.planes[i4];
            Vector3 vector3 = tmpV;
            Plane.PlaneSide testPoint = plane.testPoint(boundingBox.getCorner000(vector3));
            Plane.PlaneSide planeSide = Plane.PlaneSide.Back;
            if (testPoint == planeSide && this.planes[i4].testPoint(boundingBox.getCorner001(vector3)) == planeSide && this.planes[i4].testPoint(boundingBox.getCorner010(vector3)) == planeSide && this.planes[i4].testPoint(boundingBox.getCorner011(vector3)) == planeSide && this.planes[i4].testPoint(boundingBox.getCorner100(vector3)) == planeSide && this.planes[i4].testPoint(boundingBox.getCorner101(vector3)) == planeSide && this.planes[i4].testPoint(boundingBox.getCorner110(vector3)) == planeSide && this.planes[i4].testPoint(boundingBox.getCorner111(vector3)) == planeSide) {
                return false;
            }
        }
        return true;
    }

    public boolean boundsInFrustum(OrientedBoundingBox orientedBoundingBox) {
        int length = this.planes.length;
        for (int i4 = 0; i4 < length; i4++) {
            Plane plane = this.planes[i4];
            Vector3 vector3 = tmpV;
            Plane.PlaneSide testPoint = plane.testPoint(orientedBoundingBox.getCorner000(vector3));
            Plane.PlaneSide planeSide = Plane.PlaneSide.Back;
            if (testPoint == planeSide && this.planes[i4].testPoint(orientedBoundingBox.getCorner001(vector3)) == planeSide && this.planes[i4].testPoint(orientedBoundingBox.getCorner010(vector3)) == planeSide && this.planes[i4].testPoint(orientedBoundingBox.getCorner011(vector3)) == planeSide && this.planes[i4].testPoint(orientedBoundingBox.getCorner100(vector3)) == planeSide && this.planes[i4].testPoint(orientedBoundingBox.getCorner101(vector3)) == planeSide && this.planes[i4].testPoint(orientedBoundingBox.getCorner110(vector3)) == planeSide && this.planes[i4].testPoint(orientedBoundingBox.getCorner111(vector3)) == planeSide) {
                return false;
            }
        }
        return true;
    }

    public boolean pointInFrustum(float f4, float f5, float f6) {
        int i4 = 0;
        while (true) {
            Plane[] planeArr = this.planes;
            if (i4 >= planeArr.length) {
                return true;
            }
            if (planeArr[i4].testPoint(f4, f5, f6) == Plane.PlaneSide.Back) {
                return false;
            }
            i4++;
        }
    }

    public boolean pointInFrustum(Vector3 vector3) {
        int i4 = 0;
        while (true) {
            Plane[] planeArr = this.planes;
            if (i4 >= planeArr.length) {
                return true;
            }
            if (planeArr[i4].testPoint(vector3) == Plane.PlaneSide.Back) {
                return false;
            }
            i4++;
        }
    }

    public boolean sphereInFrustum(float f4, float f5, float f6, float f7) {
        for (int i4 = 0; i4 < 6; i4++) {
            Plane plane = this.planes[i4];
            Vector3 vector3 = plane.normal;
            if ((vector3.f8840x * f4) + (vector3.f8841y * f5) + (vector3.f8842z * f6) < (-f7) - plane.f8827d) {
                return false;
            }
        }
        return true;
    }

    public boolean sphereInFrustum(Vector3 vector3, float f4) {
        for (int i4 = 0; i4 < 6; i4++) {
            Plane plane = this.planes[i4];
            Vector3 vector32 = plane.normal;
            if ((vector32.f8840x * vector3.f8840x) + (vector32.f8841y * vector3.f8841y) + (vector32.f8842z * vector3.f8842z) < (-f4) - plane.f8827d) {
                return false;
            }
        }
        return true;
    }

    public boolean sphereInFrustumWithoutNearFar(float f4, float f5, float f6, float f7) {
        for (int i4 = 2; i4 < 6; i4++) {
            Plane plane = this.planes[i4];
            Vector3 vector3 = plane.normal;
            if ((vector3.f8840x * f4) + (vector3.f8841y * f5) + (vector3.f8842z * f6) < (-f7) - plane.f8827d) {
                return false;
            }
        }
        return true;
    }

    public boolean sphereInFrustumWithoutNearFar(Vector3 vector3, float f4) {
        for (int i4 = 2; i4 < 6; i4++) {
            Plane plane = this.planes[i4];
            Vector3 vector32 = plane.normal;
            if ((vector32.f8840x * vector3.f8840x) + (vector32.f8841y * vector3.f8841y) + (vector32.f8842z * vector3.f8842z) < (-f4) - plane.f8827d) {
                return false;
            }
        }
        return true;
    }

    public void update(Matrix4 matrix4) {
        float[] fArr = clipSpacePlanePointsArray;
        System.arraycopy(fArr, 0, this.planePointsArray, 0, fArr.length);
        Matrix4.prj(matrix4.val, this.planePointsArray, 0, 8, 3);
        int i4 = 0;
        for (int i5 = 0; i5 < 8; i5++) {
            Vector3 vector3 = this.planePoints[i5];
            float[] fArr2 = this.planePointsArray;
            vector3.f8840x = fArr2[i4];
            int i6 = i4 + 2;
            vector3.f8841y = fArr2[i4 + 1];
            i4 += 3;
            vector3.f8842z = fArr2[i6];
        }
        Plane plane = this.planes[0];
        Vector3[] vector3Arr = this.planePoints;
        plane.set(vector3Arr[1], vector3Arr[0], vector3Arr[2]);
        Plane plane2 = this.planes[1];
        Vector3[] vector3Arr2 = this.planePoints;
        plane2.set(vector3Arr2[4], vector3Arr2[5], vector3Arr2[7]);
        Plane plane3 = this.planes[2];
        Vector3[] vector3Arr3 = this.planePoints;
        plane3.set(vector3Arr3[0], vector3Arr3[4], vector3Arr3[3]);
        Plane plane4 = this.planes[3];
        Vector3[] vector3Arr4 = this.planePoints;
        plane4.set(vector3Arr4[5], vector3Arr4[1], vector3Arr4[6]);
        Plane plane5 = this.planes[4];
        Vector3[] vector3Arr5 = this.planePoints;
        plane5.set(vector3Arr5[2], vector3Arr5[3], vector3Arr5[6]);
        Plane plane6 = this.planes[5];
        Vector3[] vector3Arr6 = this.planePoints;
        plane6.set(vector3Arr6[4], vector3Arr6[0], vector3Arr6[1]);
    }
}
