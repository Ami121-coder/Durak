package com.badlogic.gdx.math;

import com.badlogic.gdx.math.Vector;

/* loaded from: classes.dex */
public interface Vector<T extends Vector<T>> {
    T add(T t4);

    T clamp(float f4, float f5);

    T cpy();

    float dot(T t4);

    float dst(T t4);

    float dst2(T t4);

    boolean epsilonEquals(T t4, float f4);

    boolean hasOppositeDirection(T t4);

    boolean hasSameDirection(T t4);

    T interpolate(T t4, float f4, Interpolation interpolation);

    boolean isCollinear(T t4);

    boolean isCollinear(T t4, float f4);

    boolean isCollinearOpposite(T t4);

    boolean isCollinearOpposite(T t4, float f4);

    boolean isOnLine(T t4);

    boolean isOnLine(T t4, float f4);

    boolean isPerpendicular(T t4);

    boolean isPerpendicular(T t4, float f4);

    boolean isUnit();

    boolean isUnit(float f4);

    boolean isZero();

    boolean isZero(float f4);

    float len();

    float len2();

    T lerp(T t4, float f4);

    T limit(float f4);

    T limit2(float f4);

    T mulAdd(T t4, float f4);

    T mulAdd(T t4, T t5);

    T nor();

    T scl(float f4);

    T scl(T t4);

    T set(T t4);

    T setLength(float f4);

    T setLength2(float f4);

    T setToRandomDirection();

    T setZero();

    T sub(T t4);
}
