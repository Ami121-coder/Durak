package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
class d {
    private final View a;

    /* renamed from: d, reason: collision with root package name */
    private n0 f2862d;

    /* renamed from: e, reason: collision with root package name */
    private n0 f2863e;

    /* renamed from: f, reason: collision with root package name */
    private n0 f2864f;

    /* renamed from: c, reason: collision with root package name */
    private int f2861c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final g f2860b = g.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(View view) {
        this.a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f2864f == null) {
            this.f2864f = new n0();
        }
        n0 n0Var = this.f2864f;
        n0Var.a();
        ColorStateList r4 = androidx.core.view.x0.r(this.a);
        if (r4 != null) {
            n0Var.f2955d = true;
            n0Var.a = r4;
        }
        PorterDuff.Mode s4 = androidx.core.view.x0.s(this.a);
        if (s4 != null) {
            n0Var.f2954c = true;
            n0Var.f2953b = s4;
        }
        if (!n0Var.f2955d && !n0Var.f2954c) {
            return false;
        }
        g.i(drawable, n0Var, this.a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f2862d != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            n0 n0Var = this.f2863e;
            if (n0Var != null) {
                g.i(background, n0Var, this.a.getDrawableState());
                return;
            }
            n0 n0Var2 = this.f2862d;
            if (n0Var2 != null) {
                g.i(background, n0Var2, this.a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        n0 n0Var = this.f2863e;
        if (n0Var != null) {
            return n0Var.a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        n0 n0Var = this.f2863e;
        if (n0Var != null) {
            return n0Var.f2953b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(AttributeSet attributeSet, int i4) {
        Context context = this.a.getContext();
        int[] iArr = g.j.M3;
        p0 u2 = p0.u(context, attributeSet, iArr, i4, 0);
        View view = this.a;
        androidx.core.view.x0.g0(view, view.getContext(), iArr, attributeSet, u2.q(), i4, 0);
        try {
            int i5 = g.j.N3;
            if (u2.r(i5)) {
                this.f2861c = u2.m(i5, -1);
                ColorStateList f4 = this.f2860b.f(this.a.getContext(), this.f2861c);
                if (f4 != null) {
                    h(f4);
                }
            }
            int i6 = g.j.O3;
            if (u2.r(i6)) {
                androidx.core.view.x0.m0(this.a, u2.c(i6));
            }
            int i7 = g.j.P3;
            if (u2.r(i7)) {
                androidx.core.view.x0.n0(this.a, z.d(u2.j(i7, -1), null));
            }
            u2.w();
        } catch (Throwable th) {
            u2.w();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Drawable drawable) {
        this.f2861c = -1;
        h(null);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(int i4) {
        this.f2861c = i4;
        g gVar = this.f2860b;
        h(gVar != null ? gVar.f(this.a.getContext(), i4) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2862d == null) {
                this.f2862d = new n0();
            }
            n0 n0Var = this.f2862d;
            n0Var.a = colorStateList;
            n0Var.f2955d = true;
        } else {
            this.f2862d = null;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(ColorStateList colorStateList) {
        if (this.f2863e == null) {
            this.f2863e = new n0();
        }
        n0 n0Var = this.f2863e;
        n0Var.a = colorStateList;
        n0Var.f2955d = true;
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(PorterDuff.Mode mode) {
        if (this.f2863e == null) {
            this.f2863e = new n0();
        }
        n0 n0Var = this.f2863e;
        n0Var.f2953b = mode;
        n0Var.f2954c = true;
        b();
    }
}
