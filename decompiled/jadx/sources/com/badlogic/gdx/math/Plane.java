package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Plane implements Serializable {
    private static final long serialVersionUID = -1240652082930747866L;

    /* renamed from: d, reason: collision with root package name */
    public float f8827d;
    public final Vector3 normal;

    /* loaded from: classes.dex */
    public enum PlaneSide {
        OnPlane,
        Back,
        Front
    }

    public Plane() {
        this.normal = new Vector3();
        this.f8827d = 0.0f;
    }

    public Plane(Vector3 vector3, float f4) {
        Vector3 vector32 = new Vector3();
        this.normal = vector32;
        this.f8827d = 0.0f;
        vector32.set(vector3).nor();
        this.f8827d = f4;
    }

    public Plane(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = new Vector3();
        this.normal = vector33;
        this.f8827d = 0.0f;
        vector33.set(vector3).nor();
        this.f8827d = -vector33.dot(vector32);
    }

    public Plane(Vector3 vector3, Vector3 vector32, Vector3 vector33) {
        this.normal = new Vector3();
        this.f8827d = 0.0f;
        set(vector3, vector32, vector33);
    }

    public float distance(Vector3 vector3) {
        return this.normal.dot(vector3) + this.f8827d;
    }

    public float getD() {
        return this.f8827d;
    }

    public Vector3 getNormal() {
        return this.normal;
    }

    public boolean isFrontFacing(Vector3 vector3) {
        return this.normal.dot(vector3) <= 0.0f;
    }

    public void set(float f4, float f5, float f6, float f7) {
        this.normal.set(f4, f5, f6);
        this.f8827d = f7;
    }

    public void set(float f4, float f5, float f6, float f7, float f8, float f9) {
        this.normal.set(f7, f8, f9);
        this.f8827d = -((f4 * f7) + (f5 * f8) + (f6 * f9));
    }

    public void set(Plane plane) {
        this.normal.set(plane.normal);
        this.f8827d = plane.f8827d;
    }

    public void set(Vector3 vector3, Vector3 vector32) {
        this.normal.set(vector32);
        this.f8827d = -vector3.dot(vector32);
    }

    public void set(Vector3 vector3, Vector3 vector32, Vector3 vector33) {
        this.normal.set(vector3).sub(vector32).crs(vector32.f8840x - vector33.f8840x, vector32.f8841y - vector33.f8841y, vector32.f8842z - vector33.f8842z).nor();
        this.f8827d = -vector3.dot(this.normal);
    }

    public PlaneSide testPoint(float f4, float f5, float f6) {
        float dot = this.normal.dot(f4, f5, f6) + this.f8827d;
        return dot == 0.0f ? PlaneSide.OnPlane : dot < 0.0f ? PlaneSide.Back : PlaneSide.Front;
    }

    public PlaneSide testPoint(Vector3 vector3) {
        float dot = this.normal.dot(vector3) + this.f8827d;
        return dot == 0.0f ? PlaneSide.OnPlane : dot < 0.0f ? PlaneSide.Back : PlaneSide.Front;
    }

    public String toString() {
        return this.normal.toString() + Application.s("ଡ") + this.f8827d;
    }
}
