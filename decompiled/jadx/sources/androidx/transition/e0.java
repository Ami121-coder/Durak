package androidx.transition;

import android.view.View;

/* loaded from: classes.dex */
abstract class e0 extends d0 {

    /* renamed from: g, reason: collision with root package name */
    private static boolean f8204g = true;

    @Override // androidx.transition.h0
    public void e(View view, int i4, int i5, int i6, int i7) {
        if (f8204g) {
            try {
                n3.p.a(view, i4, i5, i6, i7);
            } catch (NoSuchMethodError unused) {
                f8204g = false;
            }
        }
    }
}
