package androidx.transition;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
class f0 extends e0 {

    /* renamed from: h, reason: collision with root package name */
    private static boolean f8207h = true;

    @Override // androidx.transition.h0
    public void g(View view, int i4) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i4);
        } else if (f8207h) {
            try {
                n3.q.a(view, i4);
            } catch (NoSuchMethodError unused) {
                f8207h = false;
            }
        }
    }
}
