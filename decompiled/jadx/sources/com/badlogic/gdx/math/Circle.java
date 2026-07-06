package com.badlogic.gdx.math;

import com.badlogic.gdx.utils.NumberUtils;
import com.google.android.play.core.common.Application;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Circle implements Serializable, Shape2D {
    public float radius;

    /* renamed from: x, reason: collision with root package name */
    public float f8811x;

    /* renamed from: y, reason: collision with root package name */
    public float f8812y;

    public Circle() {
    }

    public Circle(float f4, float f5, float f6) {
        this.f8811x = f4;
        this.f8812y = f5;
        this.radius = f6;
    }

    public Circle(Circle circle) {
        this.f8811x = circle.f8811x;
        this.f8812y = circle.f8812y;
        this.radius = circle.radius;
    }

    public Circle(Vector2 vector2, float f4) {
        this.f8811x = vector2.f8838x;
        this.f8812y = vector2.f8839y;
        this.radius = f4;
    }

    public Circle(Vector2 vector2, Vector2 vector22) {
        float f4 = vector2.f8838x;
        this.f8811x = f4;
        float f5 = vector2.f8839y;
        this.f8812y = f5;
        this.radius = Vector2.len(f4 - vector22.f8838x, f5 - vector22.f8839y);
    }

    public float area() {
        float f4 = this.radius;
        return f4 * f4 * 3.1415927f;
    }

    public float circumference() {
        return this.radius * 6.2831855f;
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(float f4, float f5) {
        float f6 = this.f8811x - f4;
        float f7 = this.f8812y - f5;
        float f8 = (f6 * f6) + (f7 * f7);
        float f9 = this.radius;
        return f8 <= f9 * f9;
    }

    public boolean contains(Circle circle) {
        float f4 = this.radius;
        float f5 = circle.radius;
        float f6 = f4 - f5;
        if (f6 < 0.0f) {
            return false;
        }
        float f7 = this.f8811x - circle.f8811x;
        float f8 = this.f8812y - circle.f8812y;
        float f9 = (f7 * f7) + (f8 * f8);
        float f10 = f4 + f5;
        return f6 * f6 >= f9 && f9 < f10 * f10;
    }

    @Override // com.badlogic.gdx.math.Shape2D
    public boolean contains(Vector2 vector2) {
        float f4 = this.f8811x - vector2.f8838x;
        float f5 = this.f8812y - vector2.f8839y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.radius;
        return f6 <= f7 * f7;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        Circle circle = (Circle) obj;
        return this.f8811x == circle.f8811x && this.f8812y == circle.f8812y && this.radius == circle.radius;
    }

    public int hashCode() {
        return ((((NumberUtils.floatToRawIntBits(this.radius) + 41) * 41) + NumberUtils.floatToRawIntBits(this.f8811x)) * 41) + NumberUtils.floatToRawIntBits(this.f8812y);
    }

    public boolean overlaps(Circle circle) {
        float f4 = this.f8811x - circle.f8811x;
        float f5 = this.f8812y - circle.f8812y;
        float f6 = (f4 * f4) + (f5 * f5);
        float f7 = this.radius + circle.radius;
        return f6 < f7 * f7;
    }

    public void set(float f4, float f5, float f6) {
        this.f8811x = f4;
        this.f8812y = f5;
        this.radius = f6;
    }

    public void set(Circle circle) {
        this.f8811x = circle.f8811x;
        this.f8812y = circle.f8812y;
        this.radius = circle.radius;
    }

    public void set(Vector2 vector2, float f4) {
        this.f8811x = vector2.f8838x;
        this.f8812y = vector2.f8839y;
        this.radius = f4;
    }

    public void set(Vector2 vector2, Vector2 vector22) {
        float f4 = vector2.f8838x;
        this.f8811x = f4;
        float f5 = vector2.f8839y;
        this.f8812y = f5;
        this.radius = Vector2.len(f4 - vector22.f8838x, f5 - vector22.f8839y);
    }

    public void setPosition(float f4, float f5) {
        this.f8811x = f4;
        this.f8812y = f5;
    }

    public void setPosition(Vector2 vector2) {
        this.f8811x = vector2.f8838x;
        this.f8812y = vector2.f8839y;
    }

    public void setRadius(float f4) {
        this.radius = f4;
    }

    public void setX(float f4) {
        this.f8811x = f4;
    }

    public void setY(float f4) {
        this.f8812y = f4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8811x);
        String s4 = Application.s("\u0af8");
        sb.append(s4);
        sb.append(this.f8812y);
        sb.append(s4);
        sb.append(this.radius);
        return sb.toString();
    }
}
