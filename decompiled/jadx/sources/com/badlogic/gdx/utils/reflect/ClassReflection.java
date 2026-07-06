package com.badlogic.gdx.utils.reflect;

import com.google.android.play.core.common.Application;
import com.google.android.play.core.common.Application$Application$LocalTestingException;
import java.lang.reflect.Modifier;

/* loaded from: classes.dex */
public final class ClassReflection {
    public static Class forName(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e4) {
            throw new ReflectionException(Application.s("\u0ec7") + str, e4);
        }
    }

    public static Annotation getAnnotation(Class cls, Class<? extends java.lang.annotation.Annotation> cls2) {
        java.lang.annotation.Annotation vbpA = Application$Application$LocalTestingException.vbpA(cls, cls2);
        if (vbpA != null) {
            return new Annotation(vbpA);
        }
        return null;
    }

    public static Annotation[] getAnnotations(Class cls) {
        java.lang.annotation.Annotation[] fs = Application$Application$LocalTestingException.fs(cls);
        Annotation[] annotationArr = new Annotation[fs.length];
        for (int i4 = 0; i4 < fs.length; i4++) {
            annotationArr[i4] = new Annotation(fs[i4]);
        }
        return annotationArr;
    }

    public static Class getComponentType(Class cls) {
        return cls.getComponentType();
    }

    public static Constructor getConstructor(Class cls, Class... clsArr) {
        try {
            return new Constructor(cls.getConstructor(clsArr));
        } catch (NoSuchMethodException e4) {
            throw new ReflectionException(Application.s("່") + cls.getName(), e4);
        } catch (SecurityException e5) {
            throw new ReflectionException(Application.s("້") + cls.getName() + Application.s("໊"), e5);
        }
    }

    public static Constructor[] getConstructors(Class cls) {
        java.lang.reflect.Constructor<?>[] constructors = cls.getConstructors();
        Constructor[] constructorArr = new Constructor[constructors.length];
        int length = constructors.length;
        for (int i4 = 0; i4 < length; i4++) {
            constructorArr[i4] = new Constructor(constructors[i4]);
        }
        return constructorArr;
    }

    public static Annotation getDeclaredAnnotation(Class cls, Class<? extends java.lang.annotation.Annotation> cls2) {
        for (java.lang.annotation.Annotation annotation : Application$Application$LocalTestingException.G(cls)) {
            if (annotation.annotationType().equals(cls2)) {
                return new Annotation(annotation);
            }
        }
        return null;
    }

    public static Annotation[] getDeclaredAnnotations(Class cls) {
        java.lang.annotation.Annotation[] G = Application$Application$LocalTestingException.G(cls);
        Annotation[] annotationArr = new Annotation[G.length];
        for (int i4 = 0; i4 < G.length; i4++) {
            annotationArr[i4] = new Annotation(G[i4]);
        }
        return annotationArr;
    }

    public static Constructor getDeclaredConstructor(Class cls, Class... clsArr) {
        try {
            return new Constructor(cls.getDeclaredConstructor(clsArr));
        } catch (NoSuchMethodException e4) {
            throw new ReflectionException(Application.s("່") + cls.getName(), e4);
        } catch (SecurityException e5) {
            throw new ReflectionException(Application.s("໋") + cls.getName(), e5);
        }
    }

    public static Field getDeclaredField(Class cls, String str) {
        String s4 = Application.s("໌");
        try {
            return new Field(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e4) {
            throw new ReflectionException(Application.s("ໍ") + str + s4 + cls.getName(), e4);
        } catch (SecurityException e5) {
            throw new ReflectionException(Application.s("໎") + str + s4 + cls.getName(), e5);
        }
    }

    public static Field[] getDeclaredFields(Class cls) {
        java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
        Field[] fieldArr = new Field[declaredFields.length];
        int length = declaredFields.length;
        for (int i4 = 0; i4 < length; i4++) {
            fieldArr[i4] = new Field(declaredFields[i4]);
        }
        return fieldArr;
    }

    public static Method getDeclaredMethod(Class cls, String str, Class... clsArr) {
        String s4 = Application.s("໌");
        try {
            return new Method(cls.getDeclaredMethod(str, clsArr));
        } catch (NoSuchMethodException e4) {
            throw new ReflectionException(Application.s("\u0ecf") + str + s4 + cls.getName(), e4);
        } catch (SecurityException e5) {
            throw new ReflectionException(Application.s("໐") + str + s4 + cls.getName(), e5);
        }
    }

    public static Method[] getDeclaredMethods(Class cls) {
        java.lang.reflect.Method[] declaredMethods = cls.getDeclaredMethods();
        Method[] methodArr = new Method[declaredMethods.length];
        int length = declaredMethods.length;
        for (int i4 = 0; i4 < length; i4++) {
            methodArr[i4] = new Method(declaredMethods[i4]);
        }
        return methodArr;
    }

    public static Object[] getEnumConstants(Class cls) {
        return cls.getEnumConstants();
    }

    public static Field getField(Class cls, String str) {
        String s4 = Application.s("໌");
        try {
            return new Field(cls.getField(str));
        } catch (NoSuchFieldException e4) {
            throw new ReflectionException(Application.s("ໍ") + str + s4 + cls.getName(), e4);
        } catch (SecurityException e5) {
            throw new ReflectionException(Application.s("໎") + str + s4 + cls.getName(), e5);
        }
    }

    public static Field[] getFields(Class cls) {
        java.lang.reflect.Field[] fields = cls.getFields();
        Field[] fieldArr = new Field[fields.length];
        int length = fields.length;
        for (int i4 = 0; i4 < length; i4++) {
            fieldArr[i4] = new Field(fields[i4]);
        }
        return fieldArr;
    }

    public static Class[] getInterfaces(Class cls) {
        return cls.getInterfaces();
    }

    public static Method getMethod(Class cls, String str, Class... clsArr) {
        String s4 = Application.s("໌");
        try {
            return new Method(cls.getMethod(str, clsArr));
        } catch (NoSuchMethodException e4) {
            throw new ReflectionException(Application.s("\u0ecf") + str + s4 + cls.getName(), e4);
        } catch (SecurityException e5) {
            throw new ReflectionException(Application.s("໐") + str + s4 + cls.getName(), e5);
        }
    }

    public static Method[] getMethods(Class cls) {
        java.lang.reflect.Method[] methods = cls.getMethods();
        Method[] methodArr = new Method[methods.length];
        int length = methods.length;
        for (int i4 = 0; i4 < length; i4++) {
            methodArr[i4] = new Method(methods[i4]);
        }
        return methodArr;
    }

    public static String getSimpleName(Class cls) {
        return cls.getSimpleName();
    }

    public static boolean isAbstract(Class cls) {
        return Modifier.isAbstract(cls.getModifiers());
    }

    public static boolean isAnnotation(Class cls) {
        return cls.isAnnotation();
    }

    public static boolean isAnnotationPresent(Class cls, Class<? extends java.lang.annotation.Annotation> cls2) {
        return cls.isAnnotationPresent(cls2);
    }

    public static boolean isArray(Class cls) {
        return cls.isArray();
    }

    public static boolean isAssignableFrom(Class cls, Class cls2) {
        return cls.isAssignableFrom(cls2);
    }

    public static boolean isEnum(Class cls) {
        return cls.isEnum();
    }

    public static boolean isInstance(Class cls, Object obj) {
        return cls.isInstance(obj);
    }

    public static boolean isInterface(Class cls) {
        return cls.isInterface();
    }

    public static boolean isMemberClass(Class cls) {
        return cls.isMemberClass();
    }

    public static boolean isPrimitive(Class cls) {
        return cls.isPrimitive();
    }

    public static boolean isStaticClass(Class cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    public static <T> T newInstance(Class<T> cls) {
        String s4 = Application.s("໑");
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e4) {
            throw new ReflectionException(s4 + cls.getName(), e4);
        } catch (InstantiationException e5) {
            throw new ReflectionException(s4 + cls.getName(), e5);
        }
    }
}
