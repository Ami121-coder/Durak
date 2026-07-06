package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.f1;
import androidx.core.view.g1;
import androidx.core.view.h1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private Interpolator f2307c;

    /* renamed from: d, reason: collision with root package name */
    g1 f2308d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2309e;

    /* renamed from: b, reason: collision with root package name */
    private long f2306b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final h1 f2310f = new a();
    final ArrayList a = new ArrayList();

    /* loaded from: classes.dex */
    class a extends h1 {
        private boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f2311b = 0;

        a() {
        }

        @Override // androidx.core.view.g1
        public void b(View view) {
            int i4 = this.f2311b + 1;
            this.f2311b = i4;
            if (i4 == h.this.a.size()) {
                g1 g1Var = h.this.f2308d;
                if (g1Var != null) {
                    g1Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.h1, androidx.core.view.g1
        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            g1 g1Var = h.this.f2308d;
            if (g1Var != null) {
                g1Var.c(null);
            }
        }

        void d() {
            this.f2311b = 0;
            this.a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f2309e) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((f1) it.next()).c();
            }
            this.f2309e = false;
        }
    }

    void b() {
        this.f2309e = false;
    }

    public h c(f1 f1Var) {
        if (!this.f2309e) {
            this.a.add(f1Var);
        }
        return this;
    }

    public h d(f1 f1Var, f1 f1Var2) {
        this.a.add(f1Var);
        f1Var2.j(f1Var.d());
        this.a.add(f1Var2);
        return this;
    }

    public h e(long j2) {
        if (!this.f2309e) {
            this.f2306b = j2;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f2309e) {
            this.f2307c = interpolator;
        }
        return this;
    }

    public h g(g1 g1Var) {
        if (!this.f2309e) {
            this.f2308d = g1Var;
        }
        return this;
    }

    public void h() {
        if (this.f2309e) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            f1 f1Var = (f1) it.next();
            long j2 = this.f2306b;
            if (j2 >= 0) {
                f1Var.f(j2);
            }
            Interpolator interpolator = this.f2307c;
            if (interpolator != null) {
                f1Var.g(interpolator);
            }
            if (this.f2308d != null) {
                f1Var.h(this.f2310f);
            }
            f1Var.l();
        }
        this.f2309e = true;
    }
}
