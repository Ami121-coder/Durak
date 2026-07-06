package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
abstract class h0 {
    private static Field a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f8222b;

    public abstract void a(View view);

    public abstract float b(View view);

    public abstract void c(View view);

    public abstract void d(View view, Matrix matrix);

    public abstract void e(View view, int i4, int i5, int i6, int i7);

    public abstract void f(View view, float f4);

    public void g(View view, int i4) {
        if (!f8222b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f8222b = true;
        }
        Field field = a;
        if (field != null) {
            try {
                a.setInt(view, i4 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void h(View view, Matrix matrix);

    public abstract void i(View view, Matrix matrix);
}
