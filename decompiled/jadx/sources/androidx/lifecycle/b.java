package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class b {

    /* renamed from: c, reason: collision with root package name */
    static b f5590c = new b();
    private final Map a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f5591b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        final Map a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final Map f5592b;

        a(Map map) {
            this.f5592b = map;
            for (Map.Entry entry : map.entrySet()) {
                Lifecycle.Event event = (Lifecycle.Event) entry.getValue();
                List list = (List) this.a.get(event);
                if (list == null) {
                    list = new ArrayList();
                    this.a.put(event, list);
                }
                list.add((C0038b) entry.getKey());
            }
        }

        private static void b(List list, n nVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((C0038b) list.get(size)).a(nVar, event, obj);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(n nVar, Lifecycle.Event event, Object obj) {
            b((List) this.a.get(event), nVar, event, obj);
            b((List) this.a.get(Lifecycle.Event.ON_ANY), nVar, event, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0038b {
        final int a;

        /* renamed from: b, reason: collision with root package name */
        final Method f5593b;

        C0038b(int i4, Method method) {
            this.a = i4;
            this.f5593b = method;
            method.setAccessible(true);
        }

        void a(n nVar, Lifecycle.Event event, Object obj) {
            try {
                int i4 = this.a;
                if (i4 == 0) {
                    this.f5593b.invoke(obj, new Object[0]);
                } else if (i4 == 1) {
                    this.f5593b.invoke(obj, nVar);
                } else {
                    if (i4 != 2) {
                        return;
                    }
                    this.f5593b.invoke(obj, nVar, event);
                }
            } catch (IllegalAccessException e4) {
                throw new RuntimeException(e4);
            } catch (InvocationTargetException e5) {
                throw new RuntimeException("Failed to call observer method", e5.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0038b)) {
                return false;
            }
            C0038b c0038b = (C0038b) obj;
            return this.a == c0038b.a && this.f5593b.getName().equals(c0038b.f5593b.getName());
        }

        public int hashCode() {
            return (this.a * 31) + this.f5593b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i4;
        a c2;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (c2 = c(superclass)) != null) {
            hashMap.putAll(c2.f5592b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f5592b.entrySet()) {
                e(hashMap, (C0038b) entry.getKey(), (Lifecycle.Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z4 = false;
        for (Method method : methodArr) {
            u uVar = (u) method.getAnnotation(u.class);
            if (uVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i4 = 0;
                } else {
                    if (!n.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i4 = 1;
                }
                Lifecycle.Event value = uVar.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i4 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(hashMap, new C0038b(i4, method), value, cls);
                z4 = true;
            }
        }
        a aVar = new a(hashMap);
        this.a.put(cls, aVar);
        this.f5591b.put(cls, Boolean.valueOf(z4));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e4) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e4);
        }
    }

    private void e(Map map, C0038b c0038b, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = (Lifecycle.Event) map.get(c0038b);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(c0038b, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0038b.f5593b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a c(Class cls) {
        a aVar = (a) this.a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(Class cls) {
        Boolean bool = (Boolean) this.f5591b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b2 = b(cls);
        for (Method method : b2) {
            if (((u) method.getAnnotation(u.class)) != null) {
                a(cls, b2);
                return true;
            }
        }
        this.f5591b.put(cls, Boolean.FALSE);
        return false;
    }
}
