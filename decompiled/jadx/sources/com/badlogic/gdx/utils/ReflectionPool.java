package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.badlogic.gdx.utils.reflect.Constructor;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ReflectionPool<T> extends Pool<T> {
    private final Constructor constructor;

    public ReflectionPool(Class<T> cls) {
        this(cls, 16, Integer.MAX_VALUE);
    }

    public ReflectionPool(Class<T> cls, int i4) {
        this(cls, i4, Integer.MAX_VALUE);
    }

    public ReflectionPool(Class<T> cls, int i4, int i5) {
        super(i4, i5);
        Constructor findConstructor = findConstructor(cls);
        this.constructor = findConstructor;
        if (findConstructor != null) {
            return;
        }
        throw new RuntimeException(Application.s("ฺ") + cls.getName());
    }

    @Null
    private Constructor findConstructor(Class<T> cls) {
        try {
            try {
                return ClassReflection.getConstructor(cls, null);
            } catch (Exception unused) {
                Constructor declaredConstructor = ClassReflection.getDeclaredConstructor(cls, null);
                declaredConstructor.setAccessible(true);
                return declaredConstructor;
            }
        } catch (ReflectionException unused2) {
            return null;
        }
    }

    @Override // com.badlogic.gdx.utils.Pool
    protected T newObject() {
        try {
            return (T) this.constructor.newInstance(null);
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("\u0e3b") + this.constructor.getDeclaringClass().getName(), e4);
        }
    }
}
