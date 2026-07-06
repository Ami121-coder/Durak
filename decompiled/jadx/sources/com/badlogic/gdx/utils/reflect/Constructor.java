package com.badlogic.gdx.utils.reflect;

import com.google.android.play.core.common.Application;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class Constructor {
    private final java.lang.reflect.Constructor constructor;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Constructor(java.lang.reflect.Constructor constructor) {
        this.constructor = constructor;
    }

    public Class getDeclaringClass() {
        return this.constructor.getDeclaringClass();
    }

    public Class[] getParameterTypes() {
        return this.constructor.getParameterTypes();
    }

    public boolean isAccessible() {
        return this.constructor.isAccessible();
    }

    public Object newInstance(Object... objArr) {
        String s4 = Application.s("໒");
        try {
            return this.constructor.newInstance(objArr);
        } catch (IllegalAccessException e4) {
            throw new ReflectionException(s4 + getDeclaringClass().getName(), e4);
        } catch (IllegalArgumentException e5) {
            throw new ReflectionException(Application.s("໔") + getDeclaringClass().getName(), e5);
        } catch (InstantiationException e6) {
            throw new ReflectionException(s4 + getDeclaringClass().getName(), e6);
        } catch (InvocationTargetException e7) {
            throw new ReflectionException(Application.s("໓") + getDeclaringClass().getName(), e7);
        }
    }

    public void setAccessible(boolean z4) {
        this.constructor.setAccessible(z4);
    }
}
