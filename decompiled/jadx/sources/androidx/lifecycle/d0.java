package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class d0 {
    private static final List a = a7.r.m(new Class[]{Application.class, a0.class});

    /* renamed from: b, reason: collision with root package name */
    private static final List f5599b = a7.r.e(a0.class);

    public static final Constructor c(Class cls, List list) {
        kotlin.jvm.internal.p.i(cls, "modelClass");
        kotlin.jvm.internal.p.i(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        kotlin.jvm.internal.p.h(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            kotlin.jvm.internal.p.h(parameterTypes, "constructor.parameterTypes");
            List l02 = a7.j.l0(parameterTypes);
            if (kotlin.jvm.internal.p.e(list, l02)) {
                kotlin.jvm.internal.p.g(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == l02.size() && l02.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final f0 d(Class cls, Constructor constructor, Object... objArr) {
        kotlin.jvm.internal.p.i(cls, "modelClass");
        kotlin.jvm.internal.p.i(constructor, "constructor");
        kotlin.jvm.internal.p.i(objArr, "params");
        try {
            return (f0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Failed to access " + cls, e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e6.getCause());
        }
    }
}
