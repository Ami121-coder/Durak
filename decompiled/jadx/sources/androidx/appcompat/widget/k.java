package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class k {
    private final ImageView a;

    /* renamed from: b, reason: collision with root package name */
    private n0 f2911b;

    /* renamed from: c, reason: collision with root package name */
    private n0 f2912c;

    /* renamed from: d, reason: collision with root package name */
    private n0 f2913d;

    /* renamed from: e, reason: collision with root package name */
    private int f2914e = 0;

    public k(ImageView imageView) {
        this.a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f2913d == null) {
            this.f2913d = new n0();
        }
        n0 n0Var = this.f2913d;
        n0Var.a();
        ColorStateList a = androidx.core.widget.g.a(this.a);
        if (a != null) {
            n0Var.f2955d = true;
            n0Var.a = a;
        }
        PorterDuff.Mode b2 = androidx.core.widget.g.b(this.a);
        if (b2 != null) {
            n0Var.f2954c = true;
            n0Var.f2953b = b2;
        }
        if (!n0Var.f2955d && !n0Var.f2954c) {
            return false;
        }
        g.i(drawable, n0Var, this.a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f2911b != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.a.getDrawable() != null) {
            this.a.getDrawable().setLevel(this.f2914e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            z.a(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            n0 n0Var = this.f2912c;
            if (n0Var != null) {
                g.i(drawable, n0Var, this.a.getDrawableState());
                return;
            }
            n0 n0Var2 = this.f2911b;
            if (n0Var2 != null) {
                g.i(drawable, n0Var2, this.a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList d() {
        n0 n0Var = this.f2912c;
        if (n0Var != null) {
            return n0Var.a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode e() {
        n0 n0Var = this.f2912c;
        if (n0Var != null) {
            return n0Var.f2953b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return !(this.a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i4) {
        int m4;
        Context context = this.a.getContext();
        int[] iArr = g.j.R;
        p0 u2 = p0.u(context, attributeSet, iArr, i4, 0);
        ImageView imageView = this.a;
        androidx.core.view.x0.g0(imageView, imageView.getContext(), iArr, attributeSet, u2.q(), i4, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (m4 = u2.m(g.j.S, -1)) != -1 && (drawable = h.a.b(this.a.getContext(), m4)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                z.a(drawable);
            }
            int i5 = g.j.T;
            if (u2.r(i5)) {
                androidx.core.widget.g.c(this.a, u2.c(i5));
            }
            int i6 = g.j.U;
            if (u2.r(i6)) {
                androidx.core.widget.g.d(this.a, z.d(u2.j(i6, -1), null));
            }
            u2.w();
        } catch (Throwable th) {
            u2.w();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Drawable drawable) {
        this.f2914e = drawable.getLevel();
    }

    public void i(int i4) {
        if (i4 != 0) {
            Drawable b2 = h.a.b(this.a.getContext(), i4);
            if (b2 != null) {
                z.a(b2);
            }
            this.a.setImageDrawable(b2);
        } else {
            this.a.setImageDrawable(null);
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(ColorStateList colorStateList) {
        if (this.f2912c == null) {
            this.f2912c = new n0();
        }
        n0 n0Var = this.f2912c;
        n0Var.a = colorStateList;
        n0Var.f2955d = true;
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(PorterDuff.Mode mode) {
        if (this.f2912c == null) {
            this.f2912c = new n0();
        }
        n0 n0Var = this.f2912c;
        n0Var.f2953b = mode;
        n0Var.f2954c = true;
        c();
    }
}
