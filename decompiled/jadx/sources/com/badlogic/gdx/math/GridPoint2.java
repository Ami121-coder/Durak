package com.badlogic.gdx.math;

import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class GridPoint2 implements Serializable {
    private static final long serialVersionUID = -4019969926331717380L;

    /* renamed from: x, reason: collision with root package name */
    public int f8815x;

    /* renamed from: y, reason: collision with root package name */
    public int f8816y;

    public GridPoint2() {
    }

    public GridPoint2(int i4, int i5) {
        this.f8815x = i4;
        this.f8816y = i5;
    }

    public GridPoint2(GridPoint2 gridPoint2) {
        this.f8815x = gridPoint2.f8815x;
        this.f8816y = gridPoint2.f8816y;
    }

    public GridPoint2 add(int i4, int i5) {
        this.f8815x += i4;
        this.f8816y += i5;
        return this;
    }

    public GridPoint2 add(GridPoint2 gridPoint2) {
        this.f8815x += gridPoint2.f8815x;
        this.f8816y += gridPoint2.f8816y;
        return this;
    }

    public GridPoint2 cpy() {
        return new GridPoint2(this);
    }

    public float dst(int i4, int i5) {
        int i6 = i4 - this.f8815x;
        int i7 = i5 - this.f8816y;
        return (float) Math.sqrt((i6 * i6) + (i7 * i7));
    }

    public float dst(GridPoint2 gridPoint2) {
        int i4 = gridPoint2.f8815x - this.f8815x;
        int i5 = gridPoint2.f8816y - this.f8816y;
        return (float) Math.sqrt((i4 * i4) + (i5 * i5));
    }

    public float dst2(int i4, int i5) {
        int i6 = i4 - this.f8815x;
        int i7 = i5 - this.f8816y;
        return (i6 * i6) + (i7 * i7);
    }

    public float dst2(GridPoint2 gridPoint2) {
        int i4 = gridPoint2.f8815x - this.f8815x;
        int i5 = gridPoint2.f8816y - this.f8816y;
        return (i4 * i4) + (i5 * i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        GridPoint2 gridPoint2 = (GridPoint2) obj;
        return this.f8815x == gridPoint2.f8815x && this.f8816y == gridPoint2.f8816y;
    }

    public int hashCode() {
        return ((this.f8815x + 53) * 53) + this.f8816y;
    }

    public GridPoint2 set(int i4, int i5) {
        this.f8815x = i4;
        this.f8816y = i5;
        return this;
    }

    public GridPoint2 set(GridPoint2 gridPoint2) {
        this.f8815x = gridPoint2.f8815x;
        this.f8816y = gridPoint2.f8816y;
        return this;
    }

    public GridPoint2 sub(int i4, int i5) {
        this.f8815x -= i4;
        this.f8816y -= i5;
        return this;
    }

    public GridPoint2 sub(GridPoint2 gridPoint2) {
        this.f8815x -= gridPoint2.f8815x;
        this.f8816y -= gridPoint2.f8816y;
        return this;
    }

    public String toString() {
        return Application.s("\u0b04") + this.f8815x + Application.s("ଅ") + this.f8816y + Application.s("ଆ");
    }
}
