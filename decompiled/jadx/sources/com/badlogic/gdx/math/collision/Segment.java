package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Vector3;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Segment implements Serializable {
    private static final long serialVersionUID = 2739667069736519602L;
    public final Vector3 a;

    /* renamed from: b, reason: collision with root package name */
    public final Vector3 f8847b;

    public Segment(float f4, float f5, float f6, float f7, float f8, float f9) {
        Vector3 vector3 = new Vector3();
        this.a = vector3;
        Vector3 vector32 = new Vector3();
        this.f8847b = vector32;
        vector3.set(f4, f5, f6);
        vector32.set(f7, f8, f9);
    }

    public Segment(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = new Vector3();
        this.a = vector33;
        Vector3 vector34 = new Vector3();
        this.f8847b = vector34;
        vector33.set(vector3);
        vector34.set(vector32);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        Segment segment = (Segment) obj;
        return this.a.equals(segment.a) && this.f8847b.equals(segment.f8847b);
    }

    public int hashCode() {
        return ((this.a.hashCode() + 71) * 71) + this.f8847b.hashCode();
    }

    public float len() {
        return this.a.dst(this.f8847b);
    }

    public float len2() {
        return this.a.dst2(this.f8847b);
    }
}
