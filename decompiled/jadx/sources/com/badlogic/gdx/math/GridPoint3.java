package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class GridPoint3 implements Serializable {
    private static final long serialVersionUID = 5922187982746752830L;

    /* renamed from: x, reason: collision with root package name */
    public int f8817x;

    /* renamed from: y, reason: collision with root package name */
    public int f8818y;

    /* renamed from: z, reason: collision with root package name */
    public int f8819z;

    public GridPoint3() {
    }

    public GridPoint3(int i4, int i5, int i6) {
        this.f8817x = i4;
        this.f8818y = i5;
        this.f8819z = i6;
    }

    public GridPoint3(GridPoint3 gridPoint3) {
        this.f8817x = gridPoint3.f8817x;
        this.f8818y = gridPoint3.f8818y;
        this.f8819z = gridPoint3.f8819z;
    }

    public GridPoint3 add(int i4, int i5, int i6) {
        this.f8817x += i4;
        this.f8818y += i5;
        this.f8819z += i6;
        return this;
    }

    public GridPoint3 add(GridPoint3 gridPoint3) {
        this.f8817x += gridPoint3.f8817x;
        this.f8818y += gridPoint3.f8818y;
        this.f8819z += gridPoint3.f8819z;
        return this;
    }

    public GridPoint3 cpy() {
        return new GridPoint3(this);
    }

    public float dst(int i4, int i5, int i6) {
        int i7 = i4 - this.f8817x;
        int i8 = i5 - this.f8818y;
        int i9 = i6 - this.f8819z;
        return (float) Math.sqrt((i7 * i7) + (i8 * i8) + (i9 * i9));
    }

    public float dst(GridPoint3 gridPoint3) {
        int i4 = gridPoint3.f8817x - this.f8817x;
        int i5 = gridPoint3.f8818y - this.f8818y;
        int i6 = gridPoint3.f8819z - this.f8819z;
        return (float) Math.sqrt((i4 * i4) + (i5 * i5) + (i6 * i6));
    }

    public float dst2(int i4, int i5, int i6) {
        int i7 = i4 - this.f8817x;
        int i8 = i5 - this.f8818y;
        int i9 = i6 - this.f8819z;
        return (i7 * i7) + (i8 * i8) + (i9 * i9);
    }

    public float dst2(GridPoint3 gridPoint3) {
        int i4 = gridPoint3.f8817x - this.f8817x;
        int i5 = gridPoint3.f8818y - this.f8818y;
        int i6 = gridPoint3.f8819z - this.f8819z;
        return (i4 * i4) + (i5 * i5) + (i6 * i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        GridPoint3 gridPoint3 = (GridPoint3) obj;
        return this.f8817x == gridPoint3.f8817x && this.f8818y == gridPoint3.f8818y && this.f8819z == gridPoint3.f8819z;
    }

    public int hashCode() {
        return ((((this.f8817x + 17) * 17) + this.f8818y) * 17) + this.f8819z;
    }

    public GridPoint3 set(int i4, int i5, int i6) {
        this.f8817x = i4;
        this.f8818y = i5;
        this.f8819z = i6;
        return this;
    }

    public GridPoint3 set(GridPoint3 gridPoint3) {
        this.f8817x = gridPoint3.f8817x;
        this.f8818y = gridPoint3.f8818y;
        this.f8819z = gridPoint3.f8819z;
        return this;
    }

    public GridPoint3 sub(int i4, int i5, int i6) {
        this.f8817x -= i4;
        this.f8818y -= i5;
        this.f8819z -= i6;
        return this;
    }

    public GridPoint3 sub(GridPoint3 gridPoint3) {
        this.f8817x -= gridPoint3.f8817x;
        this.f8818y -= gridPoint3.f8818y;
        this.f8819z -= gridPoint3.f8819z;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ଇ"));
        sb.append(this.f8817x);
        String s4 = Application.s("ଈ");
        sb.append(s4);
        sb.append(this.f8818y);
        sb.append(s4);
        sb.append(this.f8819z);
        sb.append(Application.s("ଉ"));
        return sb.toString();
    }
}
