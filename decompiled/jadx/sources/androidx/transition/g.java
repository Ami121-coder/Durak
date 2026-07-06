package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
class g implements e {

    /* renamed from: c, reason: collision with root package name */
    private static Class f8208c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f8209d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f8210e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f8211f;

    /* renamed from: g, reason: collision with root package name */
    private static Method f8212g;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f8213h;

    /* renamed from: b, reason: collision with root package name */
    private final View f8214b;

    private g(View view) {
        this.f8214b = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e b(View view, ViewGroup viewGroup, Matrix matrix) {
        c();
        Method method = f8210e;
        if (method != null) {
            try {
                return new g((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e4) {
                throw new RuntimeException(e4.getCause());
            }
        }
        return null;
    }

    private static void c() {
        if (f8211f) {
            return;
        }
        try {
            d();
            Method declaredMethod = f8208c.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            f8210e = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e4) {
            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e4);
        }
        f8211f = true;
    }

    private static void d() {
        if (f8209d) {
            return;
        }
        try {
            f8208c = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e4) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e4);
        }
        f8209d = true;
    }

    private static void e() {
        if (f8213h) {
            return;
        }
        try {
            d();
            Method declaredMethod = f8208c.getDeclaredMethod("removeGhost", View.class);
            f8212g = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e4) {
            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e4);
        }
        f8213h = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(View view) {
        e();
        Method method = f8212g;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e4) {
                throw new RuntimeException(e4.getCause());
            }
        }
    }

    @Override // androidx.transition.e
    public void a(ViewGroup viewGroup, View view) {
    }

    @Override // androidx.transition.e
    public void setVisibility(int i4) {
        this.f8214b.setVisibility(i4);
    }
}
