package com.google.android.play.core.common;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class Application$Application$LocalTestingException {
    public static Annotation[] Fdo(Class cls, Class cls2) {
        return i(cls, cls.getAnnotationsByType(cls2));
    }

    public static Annotation[] G(Class cls) {
        return i(cls, cls.getDeclaredAnnotations());
    }

    public static Annotation auo(Class cls, final Annotation annotation) {
        return (annotation == null || annotation.annotationType().getAnnotation(Application$Application$Application$ProtectedAppComponentFactory.class) == null) ? annotation : (Annotation) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{annotation.annotationType()}, new InvocationHandler(annotation) { // from class: com.google.android.play.core.common.Application$Application$Application$Application$A
            private Class G;
            private final Object vF;

            /* renamed from: f, reason: collision with root package name */
            private final Map f8858f = new HashMap();
            private final Map zeE = new HashMap();
            private final List CzzB = new ArrayList();

            {
                this.vF = annotation;
                this.G = annotation.getClass();
                for (Method method : annotation.getClass().getDeclaredMethods()) {
                    String name = method.getName();
                    if (method.getParameterTypes().length <= 0 && !name.equals("toString") && !name.equals("hashCode")) {
                        try {
                            Object invoke = method.invoke(annotation, new Object[0]);
                            if (name.equals("annotationType") && (invoke instanceof Class) && ((Class) invoke).isAnnotation()) {
                                this.G = (Class) invoke;
                            } else {
                                this.zeE.put(name, Application$Application$Application$Application$Application$A.wE(invoke));
                                this.f8858f.put(name, method);
                                this.CzzB.add(name);
                            }
                        } catch (IllegalAccessException | InvocationTargetException unused) {
                        }
                    }
                }
            }

            public boolean equals(Object obj) {
                if (!obj.getClass().isAnnotation() || ((Annotation) obj).annotationType() != this.G) {
                    return false;
                }
                try {
                    for (String str : this.CzzB) {
                        if (!Application$Application$Application$Application$Application$A.fCmb(this.zeE.get(str), ((Method) this.f8858f.get(str)).invoke(obj, new Object[0]))) {
                            return false;
                        }
                    }
                    return true;
                } catch (IllegalAccessException | InvocationTargetException unused) {
                    return false;
                }
            }

            public int hashCode() {
                int i4 = 0;
                for (String str : this.CzzB) {
                    i4 += (str.hashCode() * 127) ^ Application$Application$Application$Application$Application$A.zr(this.zeE.get(str));
                }
                return i4;
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                String name = method.getName();
                if (name.equals("annotationType")) {
                    return this.G;
                }
                if (name.equals("toString")) {
                    return toString();
                }
                if (name.equals("hashCode")) {
                    return Integer.valueOf(hashCode());
                }
                if (name.equals("equals") && objArr.length == 1) {
                    return Boolean.valueOf(equals(objArr[0]));
                }
                if (this.zeE.containsKey(name)) {
                    return this.zeE.get(name);
                }
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i4 = 0; i4 < objArr.length; i4++) {
                    clsArr[i4] = objArr[i4].getClass();
                }
                return this.vF.getClass().getMethod(name, clsArr).invoke(this.vF, objArr);
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("@");
                sb.append(this.G.getCanonicalName());
                sb.append("(");
                boolean z4 = true;
                for (String str : this.CzzB) {
                    if (!z4) {
                        sb.append(", ");
                    }
                    z4 = false;
                    sb.append(str);
                    sb.append("=");
                    sb.append(Application$Application$Application$Application$Application$A.bcyf(this.zeE.get(str), true));
                }
                sb.append(")");
                return sb.toString();
            }
        });
    }

    public static Annotation[] fs(Class cls) {
        return i(cls, cls.getAnnotations());
    }

    public static Annotation g(Class cls, Class cls2) {
        return auo(cls, cls.getDeclaredAnnotation(cls2));
    }

    public static Annotation[] i(Class cls, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (int i4 = 0; i4 < annotationArr.length; i4++) {
                annotationArr[i4] = auo(cls, annotationArr[i4]);
            }
        }
        return annotationArr;
    }

    public static Annotation vbpA(Class cls, Class cls2) {
        return auo(cls, cls.getAnnotation(cls2));
    }

    public static Annotation[] xxxj(Class cls, Class cls2) {
        return i(cls, cls.getDeclaredAnnotationsByType(cls2));
    }
}
