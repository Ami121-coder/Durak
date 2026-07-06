package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Pools {
    private static final ObjectMap<Class, Pool> typePools = new ObjectMap<>();

    private Pools() {
    }

    public static void free(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(Application.s("ม"));
        }
        Pool pool = typePools.get(obj.getClass());
        if (pool == null) {
            return;
        }
        pool.free(obj);
    }

    public static void freeAll(Array array) {
        freeAll(array, false);
    }

    public static void freeAll(Array array, boolean z4) {
        if (array == null) {
            throw new IllegalArgumentException(Application.s("ย"));
        }
        int i4 = array.size;
        Pool pool = null;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = array.get(i5);
            if (obj != null && (pool != null || (pool = typePools.get(obj.getClass())) != null)) {
                pool.free(obj);
                if (!z4) {
                    pool = null;
                }
            }
        }
    }

    public static <T> Pool<T> get(Class<T> cls) {
        return get(cls, 100);
    }

    public static <T> Pool<T> get(Class<T> cls, int i4) {
        ObjectMap<Class, Pool> objectMap = typePools;
        Pool<T> pool = objectMap.get(cls);
        if (pool != null) {
            return pool;
        }
        ReflectionPool reflectionPool = new ReflectionPool(cls, 4, i4);
        objectMap.put(cls, reflectionPool);
        return reflectionPool;
    }

    public static <T> T obtain(Class<T> cls) {
        return (T) get(cls).obtain();
    }

    public static <T> void set(Class<T> cls, Pool<T> pool) {
        typePools.put(cls, pool);
    }
}
