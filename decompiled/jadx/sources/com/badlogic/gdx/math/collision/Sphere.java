package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.NumberUtils;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Sphere implements Serializable {
    private static final float PI_4_3 = 4.1887903f;
    private static final long serialVersionUID = -6487336868908521596L;
    public final Vector3 center;
    public float radius;

    public Sphere(Vector3 vector3, float f4) {
        this.center = new Vector3(vector3);
        this.radius = f4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        Sphere sphere = (Sphere) obj;
        return this.radius == sphere.radius && this.center.equals(sphere.center);
    }

    public int hashCode() {
        return ((this.center.hashCode() + 71) * 71) + NumberUtils.floatToRawIntBits(this.radius);
    }

    public boolean overlaps(Sphere sphere) {
        float dst2 = this.center.dst2(sphere.center);
        float f4 = this.radius;
        float f5 = sphere.radius;
        return dst2 < (f4 + f5) * (f4 + f5);
    }

    public float surfaceArea() {
        float f4 = this.radius;
        return 12.566371f * f4 * f4;
    }

    public float volume() {
        float f4 = this.radius;
        return PI_4_3 * f4 * f4 * f4;
    }
}
