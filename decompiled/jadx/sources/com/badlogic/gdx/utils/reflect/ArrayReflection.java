package com.badlogic.gdx.utils.reflect;

import java.lang.reflect.Array;

/* loaded from: classes.dex */
public final class ArrayReflection {
    public static Object get(Object obj, int i4) {
        return Array.get(obj, i4);
    }

    public static int getLength(Object obj) {
        return Array.getLength(obj);
    }

    public static Object newInstance(Class cls, int i4) {
        return Array.newInstance((Class<?>) cls, i4);
    }

    public static void set(Object obj, int i4, Object obj2) {
        Array.set(obj, i4, obj2);
    }
}
