package androidx.transition;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
abstract class b {
    private static Method a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f8184b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f8185c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Canvas canvas, boolean z4) {
        Method method;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            if (z4) {
                n3.a.a(canvas);
                return;
            } else {
                n3.b.a(canvas);
                return;
            }
        }
        if (i4 == 28) {
            throw new IllegalStateException("This method doesn't work on Pie!");
        }
        if (!f8185c) {
            try {
                Method declaredMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                f8184b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f8185c = true;
        }
        if (z4) {
            try {
                Method method2 = a;
                if (method2 != null) {
                    method2.invoke(canvas, new Object[0]);
                }
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e4) {
                throw new RuntimeException(e4.getCause());
            }
        }
        if (z4 || (method = f8184b) == null) {
            return;
        }
        method.invoke(canvas, new Object[0]);
    }
}
