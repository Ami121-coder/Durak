package androidx.transition;

import android.view.View;

/* loaded from: classes.dex */
abstract class c0 extends h0 {

    /* renamed from: c, reason: collision with root package name */
    private static boolean f8188c = true;

    @Override // androidx.transition.h0
    public void a(View view) {
    }

    @Override // androidx.transition.h0
    public float b(View view) {
        if (f8188c) {
            try {
                return n3.l.a(view);
            } catch (NoSuchMethodError unused) {
                f8188c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.h0
    public void c(View view) {
    }

    @Override // androidx.transition.h0
    public void f(View view, float f4) {
        if (f8188c) {
            try {
                n3.k.a(view, f4);
                return;
            } catch (NoSuchMethodError unused) {
                f8188c = false;
            }
        }
        view.setAlpha(f4);
    }
}
