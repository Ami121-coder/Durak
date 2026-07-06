package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.f1;
import androidx.core.view.g1;
import androidx.core.view.h1;
import androidx.core.view.i1;
import androidx.core.view.x0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c0 extends ActionBar implements ActionBarOverlayLayout.d {
    private static final Interpolator D = new AccelerateInterpolator();
    private static final Interpolator E = new DecelerateInterpolator();
    Context a;

    /* renamed from: b, reason: collision with root package name */
    private Context f2192b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f2193c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f2194d;

    /* renamed from: e, reason: collision with root package name */
    ActionBarContainer f2195e;

    /* renamed from: f, reason: collision with root package name */
    androidx.appcompat.widget.u f2196f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContextView f2197g;

    /* renamed from: h, reason: collision with root package name */
    View f2198h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2201k;

    /* renamed from: l, reason: collision with root package name */
    d f2202l;

    /* renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f2203m;

    /* renamed from: n, reason: collision with root package name */
    b.a f2204n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2205o;

    /* renamed from: q, reason: collision with root package name */
    private boolean f2207q;

    /* renamed from: t, reason: collision with root package name */
    boolean f2210t;

    /* renamed from: u, reason: collision with root package name */
    boolean f2211u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f2212v;

    /* renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.h f2214x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f2215y;

    /* renamed from: z, reason: collision with root package name */
    boolean f2216z;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f2199i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private int f2200j = -1;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList f2206p = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    private int f2208r = 0;

    /* renamed from: s, reason: collision with root package name */
    boolean f2209s = true;

    /* renamed from: w, reason: collision with root package name */
    private boolean f2213w = true;
    final g1 A = new a();
    final g1 B = new b();
    final i1 C = new c();

    /* loaded from: classes.dex */
    class a extends h1 {
        a() {
        }

        @Override // androidx.core.view.g1
        public void b(View view) {
            View view2;
            c0 c0Var = c0.this;
            if (c0Var.f2209s && (view2 = c0Var.f2198h) != null) {
                view2.setTranslationY(0.0f);
                c0.this.f2195e.setTranslationY(0.0f);
            }
            c0.this.f2195e.setVisibility(8);
            c0.this.f2195e.setTransitioning(false);
            c0 c0Var2 = c0.this;
            c0Var2.f2214x = null;
            c0Var2.w();
            ActionBarOverlayLayout actionBarOverlayLayout = c0.this.f2194d;
            if (actionBarOverlayLayout != null) {
                x0.f0(actionBarOverlayLayout);
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends h1 {
        b() {
        }

        @Override // androidx.core.view.g1
        public void b(View view) {
            c0 c0Var = c0.this;
            c0Var.f2214x = null;
            c0Var.f2195e.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    class c implements i1 {
        c() {
        }

        @Override // androidx.core.view.i1
        public void a(View view) {
            ((View) c0.this.f2195e.getParent()).invalidate();
        }
    }

    /* loaded from: classes.dex */
    public class d extends androidx.appcompat.view.b implements e.a {

        /* renamed from: d, reason: collision with root package name */
        private final Context f2217d;

        /* renamed from: e, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f2218e;

        /* renamed from: f, reason: collision with root package name */
        private b.a f2219f;

        /* renamed from: g, reason: collision with root package name */
        private WeakReference f2220g;

        public d(Context context, b.a aVar) {
            this.f2217d = context;
            this.f2219f = aVar;
            androidx.appcompat.view.menu.e T = new androidx.appcompat.view.menu.e(context).T(1);
            this.f2218e = T;
            T.S(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            b.a aVar = this.f2219f;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f2219f == null) {
                return;
            }
            k();
            c0.this.f2197g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            c0 c0Var = c0.this;
            if (c0Var.f2202l != this) {
                return;
            }
            if (c0.v(c0Var.f2210t, c0Var.f2211u, false)) {
                this.f2219f.a(this);
            } else {
                c0 c0Var2 = c0.this;
                c0Var2.f2203m = this;
                c0Var2.f2204n = this.f2219f;
            }
            this.f2219f = null;
            c0.this.u(false);
            c0.this.f2197g.g();
            c0 c0Var3 = c0.this;
            c0Var3.f2194d.setHideOnContentScrollEnabled(c0Var3.f2216z);
            c0.this.f2202l = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f2220g;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f2218e;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f2217d);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return c0.this.f2197g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return c0.this.f2197g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (c0.this.f2202l != this) {
                return;
            }
            this.f2218e.e0();
            try {
                this.f2219f.d(this, this.f2218e);
            } finally {
                this.f2218e.d0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return c0.this.f2197g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            c0.this.f2197g.setCustomView(view);
            this.f2220g = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i4) {
            o(c0.this.a.getResources().getString(i4));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            c0.this.f2197g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i4) {
            r(c0.this.a.getResources().getString(i4));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            c0.this.f2197g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z4) {
            super.s(z4);
            c0.this.f2197g.setTitleOptional(z4);
        }

        public boolean t() {
            this.f2218e.e0();
            try {
                return this.f2219f.b(this, this.f2218e);
            } finally {
                this.f2218e.d0();
            }
        }
    }

    public c0(Activity activity, boolean z4) {
        this.f2193c = activity;
        View decorView = activity.getWindow().getDecorView();
        C(decorView);
        if (z4) {
            return;
        }
        this.f2198h = decorView.findViewById(R.id.content);
    }

    public c0(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }

    private void B() {
        if (this.f2212v) {
            this.f2212v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f2194d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            L(false);
        }
    }

    private void C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(g.f.f9133q);
        this.f2194d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f2196f = z(view.findViewById(g.f.a));
        this.f2197g = (ActionBarContextView) view.findViewById(g.f.f9122f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(g.f.f9119c);
        this.f2195e = actionBarContainer;
        androidx.appcompat.widget.u uVar = this.f2196f;
        if (uVar == null || this.f2197g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = uVar.getContext();
        boolean z4 = (this.f2196f.r() & 4) != 0;
        if (z4) {
            this.f2201k = true;
        }
        androidx.appcompat.view.a b2 = androidx.appcompat.view.a.b(this.a);
        I(b2.a() || z4);
        G(b2.e());
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, g.j.a, g.a.f9050c, 0);
        if (obtainStyledAttributes.getBoolean(g.j.f9225k, false)) {
            H(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(g.j.f9216i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void G(boolean z4) {
        this.f2207q = z4;
        if (z4) {
            this.f2195e.setTabContainer(null);
            this.f2196f.p(null);
        } else {
            this.f2196f.p(null);
            this.f2195e.setTabContainer(null);
        }
        boolean z5 = false;
        boolean z6 = A() == 2;
        this.f2196f.n(!this.f2207q && z6);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2194d;
        if (!this.f2207q && z6) {
            z5 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z5);
    }

    private boolean J() {
        return this.f2195e.isLaidOut();
    }

    private void K() {
        if (this.f2212v) {
            return;
        }
        this.f2212v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2194d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        L(false);
    }

    private void L(boolean z4) {
        if (v(this.f2210t, this.f2211u, this.f2212v)) {
            if (this.f2213w) {
                return;
            }
            this.f2213w = true;
            y(z4);
            return;
        }
        if (this.f2213w) {
            this.f2213w = false;
            x(z4);
        }
    }

    static boolean v(boolean z4, boolean z5, boolean z6) {
        if (z6) {
            return true;
        }
        return (z4 || z5) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private androidx.appcompat.widget.u z(View view) {
        if (view instanceof androidx.appcompat.widget.u) {
            return (androidx.appcompat.widget.u) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    public int A() {
        return this.f2196f.j();
    }

    public void D(boolean z4) {
        E(z4 ? 4 : 0, 4);
    }

    public void E(int i4, int i5) {
        int r4 = this.f2196f.r();
        if ((i5 & 4) != 0) {
            this.f2201k = true;
        }
        this.f2196f.i((i4 & i5) | ((~i5) & r4));
    }

    public void F(float f4) {
        x0.p0(this.f2195e, f4);
    }

    public void H(boolean z4) {
        if (z4 && !this.f2194d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f2216z = z4;
        this.f2194d.setHideOnContentScrollEnabled(z4);
    }

    public void I(boolean z4) {
        this.f2196f.l(z4);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f2211u) {
            this.f2211u = false;
            L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z4) {
        this.f2209s = z4;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f2211u) {
            return;
        }
        this.f2211u = true;
        L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f2214x;
        if (hVar != null) {
            hVar.a();
            this.f2214x = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        androidx.appcompat.widget.u uVar = this.f2196f;
        if (uVar == null || !uVar.h()) {
            return false;
        }
        this.f2196f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z4) {
        if (z4 == this.f2205o) {
            return;
        }
        this.f2205o = z4;
        if (this.f2206p.size() <= 0) {
            return;
        }
        b0.a(this.f2206p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f2196f.r();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        if (this.f2192b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(g.a.f9052e, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                this.f2192b = new ContextThemeWrapper(this.a, i4);
            } else {
                this.f2192b = this.a;
            }
        }
        return this.f2192b;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l(Configuration configuration) {
        G(androidx.appcompat.view.a.b(this.a).e());
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean n(int i4, KeyEvent keyEvent) {
        Menu e4;
        d dVar = this.f2202l;
        if (dVar == null || (e4 = dVar.e()) == null) {
            return false;
        }
        e4.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return e4.performShortcut(i4, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i4) {
        this.f2208r = i4;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void q(boolean z4) {
        if (this.f2201k) {
            return;
        }
        D(z4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r(boolean z4) {
        androidx.appcompat.view.h hVar;
        this.f2215y = z4;
        if (z4 || (hVar = this.f2214x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(CharSequence charSequence) {
        this.f2196f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public androidx.appcompat.view.b t(b.a aVar) {
        d dVar = this.f2202l;
        if (dVar != null) {
            dVar.c();
        }
        this.f2194d.setHideOnContentScrollEnabled(false);
        this.f2197g.k();
        d dVar2 = new d(this.f2197g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f2202l = dVar2;
        dVar2.k();
        this.f2197g.h(dVar2);
        u(true);
        return dVar2;
    }

    public void u(boolean z4) {
        f1 k4;
        f1 f4;
        if (z4) {
            K();
        } else {
            B();
        }
        if (!J()) {
            if (z4) {
                this.f2196f.setVisibility(4);
                this.f2197g.setVisibility(0);
                return;
            } else {
                this.f2196f.setVisibility(0);
                this.f2197g.setVisibility(8);
                return;
            }
        }
        if (z4) {
            f4 = this.f2196f.k(4, 100L);
            k4 = this.f2197g.f(0, 200L);
        } else {
            k4 = this.f2196f.k(0, 200L);
            f4 = this.f2197g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(f4, k4);
        hVar.h();
    }

    void w() {
        b.a aVar = this.f2204n;
        if (aVar != null) {
            aVar.a(this.f2203m);
            this.f2203m = null;
            this.f2204n = null;
        }
    }

    public void x(boolean z4) {
        View view;
        androidx.appcompat.view.h hVar = this.f2214x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f2208r != 0 || (!this.f2215y && !z4)) {
            this.A.b(null);
            return;
        }
        this.f2195e.setAlpha(1.0f);
        this.f2195e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f4 = -this.f2195e.getHeight();
        if (z4) {
            this.f2195e.getLocationInWindow(new int[]{0, 0});
            f4 -= r5[1];
        }
        f1 m4 = x0.d(this.f2195e).m(f4);
        m4.k(this.C);
        hVar2.c(m4);
        if (this.f2209s && (view = this.f2198h) != null) {
            hVar2.c(x0.d(view).m(f4));
        }
        hVar2.f(D);
        hVar2.e(250L);
        hVar2.g(this.A);
        this.f2214x = hVar2;
        hVar2.h();
    }

    public void y(boolean z4) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f2214x;
        if (hVar != null) {
            hVar.a();
        }
        this.f2195e.setVisibility(0);
        if (this.f2208r == 0 && (this.f2215y || z4)) {
            this.f2195e.setTranslationY(0.0f);
            float f4 = -this.f2195e.getHeight();
            if (z4) {
                this.f2195e.getLocationInWindow(new int[]{0, 0});
                f4 -= r5[1];
            }
            this.f2195e.setTranslationY(f4);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            f1 m4 = x0.d(this.f2195e).m(0.0f);
            m4.k(this.C);
            hVar2.c(m4);
            if (this.f2209s && (view2 = this.f2198h) != null) {
                view2.setTranslationY(f4);
                hVar2.c(x0.d(this.f2198h).m(0.0f));
            }
            hVar2.f(E);
            hVar2.e(250L);
            hVar2.g(this.B);
            this.f2214x = hVar2;
            hVar2.h();
        } else {
            this.f2195e.setAlpha(1.0f);
            this.f2195e.setTranslationY(0.0f);
            if (this.f2209s && (view = this.f2198h) != null) {
                view.setTranslationY(0.0f);
            }
            this.B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2194d;
        if (actionBarOverlayLayout != null) {
            x0.f0(actionBarOverlayLayout);
        }
    }
}
