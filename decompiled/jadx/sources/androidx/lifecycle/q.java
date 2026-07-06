package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class q {
    public static final q a = new q();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f5626b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f5627c = new HashMap();

    private q() {
    }

    private final f a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            kotlin.jvm.internal.p.h(newInstance, "{\n            constructo…tance(`object`)\n        }");
            androidx.appcompat.app.b0.a(newInstance);
            return null;
        } catch (IllegalAccessException e4) {
            throw new RuntimeException(e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException(e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Constructor b(Class cls) {
        try {
            Package r12 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r12 != null ? r12.getName() : "";
            kotlin.jvm.internal.p.h(name, "fullPackage");
            if (name.length() != 0) {
                kotlin.jvm.internal.p.h(canonicalName, "name");
                canonicalName = canonicalName.substring(name.length() + 1);
                kotlin.jvm.internal.p.h(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            kotlin.jvm.internal.p.h(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String c2 = c(canonicalName);
            if (name.length() != 0) {
                c2 = name + '.' + c2;
            }
            Class<?> cls2 = Class.forName(c2);
            kotlin.jvm.internal.p.g(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static final String c(String str) {
        kotlin.jvm.internal.p.i(str, "className");
        return kotlin.text.g.J(str, ".", "_", false, 4, (Object) null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = f5626b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g4 = g(cls);
        map.put(cls, Integer.valueOf(g4));
        return g4;
    }

    private final boolean e(Class cls) {
        return cls != null && m.class.isAssignableFrom(cls);
    }

    public static final j f(Object obj) {
        kotlin.jvm.internal.p.i(obj, "object");
        boolean z4 = obj instanceof j;
        boolean z5 = obj instanceof d;
        if (z4 && z5) {
            return new DefaultLifecycleObserverAdapter((d) obj, (j) obj);
        }
        if (z5) {
            return new DefaultLifecycleObserverAdapter((d) obj, null);
        }
        if (z4) {
            return (j) obj;
        }
        Class<?> cls = obj.getClass();
        q qVar = a;
        if (qVar.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        Object obj2 = f5627c.get(cls);
        kotlin.jvm.internal.p.f(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            qVar.a((Constructor) list.get(0), obj);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        f[] fVarArr = new f[size];
        for (int i4 = 0; i4 < size; i4++) {
            a.a((Constructor) list.get(i4), obj);
            fVarArr[i4] = null;
        }
        return new CompositeGeneratedAdaptersObserver(fVarArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor b2 = b(cls);
        if (b2 != null) {
            f5627c.put(cls, a7.r.e(b2));
            return 2;
        }
        if (b.f5590c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            kotlin.jvm.internal.p.h(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f5627c.get(superclass);
            kotlin.jvm.internal.p.f(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.p.h(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                kotlin.jvm.internal.p.h(cls2, "intrface");
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f5627c.get(cls2);
                kotlin.jvm.internal.p.f(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f5627c.put(cls, arrayList);
        return 2;
    }
}
