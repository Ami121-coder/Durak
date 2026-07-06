package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
abstract class d0 extends c0 {

    /* renamed from: d, reason: collision with root package name */
    private static boolean f8201d = true;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f8202e = true;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f8203f = true;

    @Override // androidx.transition.h0
    public void d(View view, Matrix matrix) {
        if (f8201d) {
            try {
                n3.m.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f8201d = false;
            }
        }
    }

    @Override // androidx.transition.h0
    public void h(View view, Matrix matrix) {
        if (f8202e) {
            try {
                n3.n.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f8202e = false;
            }
        }
    }

    @Override // androidx.transition.h0
    public void i(View view, Matrix matrix) {
        if (f8203f) {
            try {
                n3.o.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f8203f = false;
            }
        }
    }
}
