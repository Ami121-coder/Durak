package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
abstract class y {
    private static boolean a = true;

    /* renamed from: b, reason: collision with root package name */
    private static Method f8260b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f8261c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(ViewGroup viewGroup, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            return n3.i.a(viewGroup, i4);
        }
        if (!f8261c) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", cls, cls);
                f8260b = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f8261c = true;
        }
        Method method = f8260b;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i4))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x b(ViewGroup viewGroup) {
        return new w(viewGroup);
    }

    private static void c(ViewGroup viewGroup, boolean z4) {
        if (a) {
            try {
                n3.j.a(viewGroup, z4);
            } catch (NoSuchMethodError unused) {
                a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(ViewGroup viewGroup, boolean z4) {
        if (Build.VERSION.SDK_INT >= 29) {
            n3.j.a(viewGroup, z4);
        } else {
            c(viewGroup, z4);
        }
    }
}
