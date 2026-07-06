package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.j;
import androidx.core.view.f1;
import androidx.core.view.h1;

/* loaded from: classes.dex */
public class t0 implements u {
    Toolbar a;

    /* renamed from: b, reason: collision with root package name */
    private int f2993b;

    /* renamed from: c, reason: collision with root package name */
    private View f2994c;

    /* renamed from: d, reason: collision with root package name */
    private View f2995d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f2996e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f2997f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f2998g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2999h;

    /* renamed from: i, reason: collision with root package name */
    CharSequence f3000i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f3001j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f3002k;

    /* renamed from: l, reason: collision with root package name */
    Window.Callback f3003l;

    /* renamed from: m, reason: collision with root package name */
    boolean f3004m;

    /* renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f3005n;

    /* renamed from: o, reason: collision with root package name */
    private int f3006o;

    /* renamed from: p, reason: collision with root package name */
    private int f3007p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f3008q;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final l.a f3009b;

        a() {
            this.f3009b = new l.a(t0.this.a.getContext(), 0, R.id.home, 0, 0, t0.this.f3000i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t0 t0Var = t0.this;
            Window.Callback callback = t0Var.f3003l;
            if (callback == null || !t0Var.f3004m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f3009b);
        }
    }

    /* loaded from: classes.dex */
    class b extends h1 {
        private boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3011b;

        b(int i4) {
            this.f3011b = i4;
        }

        @Override // androidx.core.view.h1, androidx.core.view.g1
        public void a(View view) {
            this.a = true;
        }

        @Override // androidx.core.view.g1
        public void b(View view) {
            if (this.a) {
                return;
            }
            t0.this.a.setVisibility(this.f3011b);
        }

        @Override // androidx.core.view.h1, androidx.core.view.g1
        public void c(View view) {
            t0.this.a.setVisibility(0);
        }
    }

    public t0(Toolbar toolbar, boolean z4) {
        this(toolbar, z4, g.h.a, g.e.f9105n);
    }

    public t0(Toolbar toolbar, boolean z4, int i4, int i5) {
        Drawable drawable;
        this.f3006o = 0;
        this.f3007p = 0;
        this.a = toolbar;
        this.f3000i = toolbar.getTitle();
        this.f3001j = toolbar.getSubtitle();
        this.f2999h = this.f3000i != null;
        this.f2998g = toolbar.getNavigationIcon();
        p0 u2 = p0.u(toolbar.getContext(), null, g.j.a, g.a.f9050c, 0);
        this.f3008q = u2.f(g.j.f9230l);
        if (z4) {
            CharSequence o2 = u2.o(g.j.f9259r);
            if (!TextUtils.isEmpty(o2)) {
                B(o2);
            }
            CharSequence o4 = u2.o(g.j.f9249p);
            if (!TextUtils.isEmpty(o4)) {
                A(o4);
            }
            Drawable f4 = u2.f(g.j.f9240n);
            if (f4 != null) {
                w(f4);
            }
            Drawable f5 = u2.f(g.j.f9235m);
            if (f5 != null) {
                setIcon(f5);
            }
            if (this.f2998g == null && (drawable = this.f3008q) != null) {
                z(drawable);
            }
            i(u2.j(g.j.f9211h, 0));
            int m4 = u2.m(g.j.f9206g, 0);
            if (m4 != 0) {
                u(LayoutInflater.from(this.a.getContext()).inflate(m4, (ViewGroup) this.a, false));
                i(this.f2993b | 16);
            }
            int l4 = u2.l(g.j.f9221j, 0);
            if (l4 > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = l4;
                this.a.setLayoutParams(layoutParams);
            }
            int d3 = u2.d(g.j.f9201f, -1);
            int d4 = u2.d(g.j.f9196e, -1);
            if (d3 >= 0 || d4 >= 0) {
                this.a.J(Math.max(d3, 0), Math.max(d4, 0));
            }
            int m5 = u2.m(g.j.f9263s, 0);
            if (m5 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.M(toolbar2.getContext(), m5);
            }
            int m6 = u2.m(g.j.f9254q, 0);
            if (m6 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.L(toolbar3.getContext(), m6);
            }
            int m7 = u2.m(g.j.f9245o, 0);
            if (m7 != 0) {
                this.a.setPopupTheme(m7);
            }
        } else {
            this.f2993b = t();
        }
        u2.w();
        v(i4);
        this.f3002k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a());
    }

    private void C(CharSequence charSequence) {
        this.f3000i = charSequence;
        if ((this.f2993b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.f2999h) {
                androidx.core.view.x0.k0(this.a.getRootView(), charSequence);
            }
        }
    }

    private void D() {
        if ((this.f2993b & 4) != 0) {
            if (TextUtils.isEmpty(this.f3002k)) {
                this.a.setNavigationContentDescription(this.f3007p);
            } else {
                this.a.setNavigationContentDescription(this.f3002k);
            }
        }
    }

    private void E() {
        if ((this.f2993b & 4) == 0) {
            this.a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.a;
        Drawable drawable = this.f2998g;
        if (drawable == null) {
            drawable = this.f3008q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void F() {
        Drawable drawable;
        int i4 = this.f2993b;
        if ((i4 & 2) == 0) {
            drawable = null;
        } else if ((i4 & 1) != 0) {
            drawable = this.f2997f;
            if (drawable == null) {
                drawable = this.f2996e;
            }
        } else {
            drawable = this.f2996e;
        }
        this.a.setLogo(drawable);
    }

    private int t() {
        if (this.a.getNavigationIcon() == null) {
            return 11;
        }
        this.f3008q = this.a.getNavigationIcon();
        return 15;
    }

    public void A(CharSequence charSequence) {
        this.f3001j = charSequence;
        if ((this.f2993b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    public void B(CharSequence charSequence) {
        this.f2999h = true;
        C(charSequence);
    }

    @Override // androidx.appcompat.widget.u
    public boolean a() {
        return this.a.d();
    }

    @Override // androidx.appcompat.widget.u
    public boolean b() {
        return this.a.w();
    }

    @Override // androidx.appcompat.widget.u
    public boolean c() {
        return this.a.P();
    }

    @Override // androidx.appcompat.widget.u
    public void collapseActionView() {
        this.a.e();
    }

    @Override // androidx.appcompat.widget.u
    public void d(Menu menu, j.a aVar) {
        if (this.f3005n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.a.getContext());
            this.f3005n = actionMenuPresenter;
            actionMenuPresenter.q(g.f.f9123g);
        }
        this.f3005n.c(aVar);
        this.a.K((androidx.appcompat.view.menu.e) menu, this.f3005n);
    }

    @Override // androidx.appcompat.widget.u
    public boolean e() {
        return this.a.B();
    }

    @Override // androidx.appcompat.widget.u
    public void f() {
        this.f3004m = true;
    }

    @Override // androidx.appcompat.widget.u
    public boolean g() {
        return this.a.A();
    }

    @Override // androidx.appcompat.widget.u
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // androidx.appcompat.widget.u
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // androidx.appcompat.widget.u
    public boolean h() {
        return this.a.v();
    }

    @Override // androidx.appcompat.widget.u
    public void i(int i4) {
        View view;
        int i5 = this.f2993b ^ i4;
        this.f2993b = i4;
        if (i5 != 0) {
            if ((i5 & 4) != 0) {
                if ((i4 & 4) != 0) {
                    D();
                }
                E();
            }
            if ((i5 & 3) != 0) {
                F();
            }
            if ((i5 & 8) != 0) {
                if ((i4 & 8) != 0) {
                    this.a.setTitle(this.f3000i);
                    this.a.setSubtitle(this.f3001j);
                } else {
                    this.a.setTitle((CharSequence) null);
                    this.a.setSubtitle((CharSequence) null);
                }
            }
            if ((i5 & 16) == 0 || (view = this.f2995d) == null) {
                return;
            }
            if ((i4 & 16) != 0) {
                this.a.addView(view);
            } else {
                this.a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.u
    public int j() {
        return this.f3006o;
    }

    @Override // androidx.appcompat.widget.u
    public f1 k(int i4, long j2) {
        return androidx.core.view.x0.d(this.a).b(i4 == 0 ? 1.0f : 0.0f).f(j2).h(new b(i4));
    }

    @Override // androidx.appcompat.widget.u
    public void l(boolean z4) {
    }

    @Override // androidx.appcompat.widget.u
    public void m() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.u
    public void n(boolean z4) {
        this.a.setCollapsible(z4);
    }

    @Override // androidx.appcompat.widget.u
    public void o() {
        this.a.f();
    }

    @Override // androidx.appcompat.widget.u
    public void p(j0 j0Var) {
        View view = this.f2994c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.f2994c);
            }
        }
        this.f2994c = j0Var;
    }

    @Override // androidx.appcompat.widget.u
    public void q(int i4) {
        w(i4 != 0 ? h.a.b(getContext(), i4) : null);
    }

    @Override // androidx.appcompat.widget.u
    public int r() {
        return this.f2993b;
    }

    @Override // androidx.appcompat.widget.u
    public void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.u
    public void setIcon(int i4) {
        setIcon(i4 != 0 ? h.a.b(getContext(), i4) : null);
    }

    @Override // androidx.appcompat.widget.u
    public void setIcon(Drawable drawable) {
        this.f2996e = drawable;
        F();
    }

    @Override // androidx.appcompat.widget.u
    public void setVisibility(int i4) {
        this.a.setVisibility(i4);
    }

    @Override // androidx.appcompat.widget.u
    public void setWindowCallback(Window.Callback callback) {
        this.f3003l = callback;
    }

    @Override // androidx.appcompat.widget.u
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f2999h) {
            return;
        }
        C(charSequence);
    }

    public void u(View view) {
        View view2 = this.f2995d;
        if (view2 != null && (this.f2993b & 16) != 0) {
            this.a.removeView(view2);
        }
        this.f2995d = view;
        if (view == null || (this.f2993b & 16) == 0) {
            return;
        }
        this.a.addView(view);
    }

    public void v(int i4) {
        if (i4 == this.f3007p) {
            return;
        }
        this.f3007p = i4;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            x(this.f3007p);
        }
    }

    public void w(Drawable drawable) {
        this.f2997f = drawable;
        F();
    }

    public void x(int i4) {
        y(i4 == 0 ? null : getContext().getString(i4));
    }

    public void y(CharSequence charSequence) {
        this.f3002k = charSequence;
        D();
    }

    public void z(Drawable drawable) {
        this.f2998g = drawable;
        E();
    }
}
