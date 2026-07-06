package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class g0 {
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private int f4652b;

    public g0(ViewGroup viewGroup) {
    }

    public int a() {
        return this.a | this.f4652b;
    }

    public void b(View view, View view2, int i4) {
        c(view, view2, i4, 0);
    }

    public void c(View view, View view2, int i4, int i5) {
        if (i5 == 1) {
            this.f4652b = i4;
        } else {
            this.a = i4;
        }
    }

    public void d(View view, int i4) {
        if (i4 == 1) {
            this.f4652b = 0;
        } else {
            this.a = 0;
        }
    }
}
