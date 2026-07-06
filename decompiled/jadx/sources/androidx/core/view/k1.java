package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public class k1 {

    /* renamed from: b, reason: collision with root package name */
    public static final k1 f4661b;
    private final l a;

    /* loaded from: classes.dex */
    static class a {
        private static Field a;

        /* renamed from: b, reason: collision with root package name */
        private static Field f4662b;

        /* renamed from: c, reason: collision with root package name */
        private static Field f4663c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f4664d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f4662b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f4663c = declaredField3;
                declaredField3.setAccessible(true);
                f4664d = true;
            } catch (ReflectiveOperationException e4) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e4.getMessage(), e4);
            }
        }

        public static k1 a(View view) {
            if (f4664d && view.isAttachedToWindow()) {
                try {
                    Object obj = a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f4662b.get(obj);
                        Rect rect2 = (Rect) f4663c.get(obj);
                        if (rect != null && rect2 != null) {
                            k1 a3 = new b().b(androidx.core.graphics.b.c(rect)).c(androidx.core.graphics.b.c(rect2)).a();
                            a3.s(a3);
                            a3.d(view.getRootView());
                            return a3;
                        }
                    }
                } catch (IllegalAccessException e4) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e4.getMessage(), e4);
                }
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private final f a;

        public b() {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                this.a = new e();
            } else if (i4 >= 29) {
                this.a = new d();
            } else {
                this.a = new c();
            }
        }

        public b(k1 k1Var) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                this.a = new e(k1Var);
            } else if (i4 >= 29) {
                this.a = new d(k1Var);
            } else {
                this.a = new c(k1Var);
            }
        }

        public k1 a() {
            return this.a.b();
        }

        public b b(androidx.core.graphics.b bVar) {
            this.a.d(bVar);
            return this;
        }

        public b c(androidx.core.graphics.b bVar) {
            this.a.f(bVar);
            return this;
        }
    }

    /* loaded from: classes.dex */
    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private static Field f4665e;

        /* renamed from: f, reason: collision with root package name */
        private static boolean f4666f;

        /* renamed from: g, reason: collision with root package name */
        private static Constructor f4667g;

        /* renamed from: h, reason: collision with root package name */
        private static boolean f4668h;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsets f4669c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.b f4670d;

        c() {
            this.f4669c = h();
        }

        c(k1 k1Var) {
            super(k1Var);
            this.f4669c = k1Var.u();
        }

        private static WindowInsets h() {
            if (!f4666f) {
                try {
                    f4665e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e4);
                }
                f4666f = true;
            }
            Field field = f4665e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e5);
                }
            }
            if (!f4668h) {
                try {
                    f4667g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e6);
                }
                f4668h = true;
            }
            Constructor constructor = f4667g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e7);
                }
            }
            return null;
        }

        @Override // androidx.core.view.k1.f
        k1 b() {
            a();
            k1 v4 = k1.v(this.f4669c);
            v4.q(this.f4672b);
            v4.t(this.f4670d);
            return v4;
        }

        @Override // androidx.core.view.k1.f
        void d(androidx.core.graphics.b bVar) {
            this.f4670d = bVar;
        }

        @Override // androidx.core.view.k1.f
        void f(androidx.core.graphics.b bVar) {
            WindowInsets windowInsets = this.f4669c;
            if (windowInsets != null) {
                this.f4669c = windowInsets.replaceSystemWindowInsets(bVar.a, bVar.f4575b, bVar.f4576c, bVar.f4577d);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class d extends f {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f4671c;

        d() {
            this.f4671c = s1.a();
        }

        d(k1 k1Var) {
            super(k1Var);
            WindowInsets u2 = k1Var.u();
            this.f4671c = u2 != null ? r1.a(u2) : s1.a();
        }

        @Override // androidx.core.view.k1.f
        k1 b() {
            WindowInsets build;
            a();
            build = this.f4671c.build();
            k1 v4 = k1.v(build);
            v4.q(this.f4672b);
            return v4;
        }

        @Override // androidx.core.view.k1.f
        void c(androidx.core.graphics.b bVar) {
            this.f4671c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.k1.f
        void d(androidx.core.graphics.b bVar) {
            this.f4671c.setStableInsets(bVar.e());
        }

        @Override // androidx.core.view.k1.f
        void e(androidx.core.graphics.b bVar) {
            this.f4671c.setSystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.k1.f
        void f(androidx.core.graphics.b bVar) {
            this.f4671c.setSystemWindowInsets(bVar.e());
        }

        @Override // androidx.core.view.k1.f
        void g(androidx.core.graphics.b bVar) {
            this.f4671c.setTappableElementInsets(bVar.e());
        }
    }

    /* loaded from: classes.dex */
    private static class e extends d {
        e() {
        }

        e(k1 k1Var) {
            super(k1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {
        private final k1 a;

        /* renamed from: b, reason: collision with root package name */
        androidx.core.graphics.b[] f4672b;

        f() {
            this(new k1((k1) null));
        }

        f(k1 k1Var) {
            this.a = k1Var;
        }

        protected final void a() {
            androidx.core.graphics.b[] bVarArr = this.f4672b;
            if (bVarArr != null) {
                androidx.core.graphics.b bVar = bVarArr[m.c(1)];
                androidx.core.graphics.b bVar2 = this.f4672b[m.c(2)];
                if (bVar2 == null) {
                    bVar2 = this.a.f(2);
                }
                if (bVar == null) {
                    bVar = this.a.f(1);
                }
                f(androidx.core.graphics.b.a(bVar, bVar2));
                androidx.core.graphics.b bVar3 = this.f4672b[m.c(16)];
                if (bVar3 != null) {
                    e(bVar3);
                }
                androidx.core.graphics.b bVar4 = this.f4672b[m.c(32)];
                if (bVar4 != null) {
                    c(bVar4);
                }
                androidx.core.graphics.b bVar5 = this.f4672b[m.c(64)];
                if (bVar5 != null) {
                    g(bVar5);
                }
            }
        }

        abstract k1 b();

        void c(androidx.core.graphics.b bVar) {
        }

        abstract void d(androidx.core.graphics.b bVar);

        void e(androidx.core.graphics.b bVar) {
        }

        abstract void f(androidx.core.graphics.b bVar);

        void g(androidx.core.graphics.b bVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g extends l {

        /* renamed from: h, reason: collision with root package name */
        private static boolean f4673h;

        /* renamed from: i, reason: collision with root package name */
        private static Method f4674i;

        /* renamed from: j, reason: collision with root package name */
        private static Class f4675j;

        /* renamed from: k, reason: collision with root package name */
        private static Field f4676k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f4677l;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f4678c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.b[] f4679d;

        /* renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.b f4680e;

        /* renamed from: f, reason: collision with root package name */
        private k1 f4681f;

        /* renamed from: g, reason: collision with root package name */
        androidx.core.graphics.b f4682g;

        g(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var);
            this.f4680e = null;
            this.f4678c = windowInsets;
        }

        g(k1 k1Var, g gVar) {
            this(k1Var, new WindowInsets(gVar.f4678c));
        }

        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.b u(int i4, boolean z4) {
            androidx.core.graphics.b bVar = androidx.core.graphics.b.f4574e;
            for (int i5 = 1; i5 <= 256; i5 <<= 1) {
                if ((i4 & i5) != 0) {
                    bVar = androidx.core.graphics.b.a(bVar, v(i5, z4));
                }
            }
            return bVar;
        }

        private androidx.core.graphics.b w() {
            k1 k1Var = this.f4681f;
            return k1Var != null ? k1Var.g() : androidx.core.graphics.b.f4574e;
        }

        private androidx.core.graphics.b x(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f4673h) {
                z();
            }
            Method method = f4674i;
            if (method != null && f4675j != null && f4676k != null) {
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f4676k.get(f4677l.get(invoke));
                    if (rect != null) {
                        return androidx.core.graphics.b.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e4) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void z() {
            try {
                f4674i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f4675j = cls;
                f4676k = cls.getDeclaredField("mVisibleInsets");
                f4677l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f4676k.setAccessible(true);
                f4677l.setAccessible(true);
            } catch (ReflectiveOperationException e4) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
            }
            f4673h = true;
        }

        @Override // androidx.core.view.k1.l
        void d(View view) {
            androidx.core.graphics.b x4 = x(view);
            if (x4 == null) {
                x4 = androidx.core.graphics.b.f4574e;
            }
            r(x4);
        }

        @Override // androidx.core.view.k1.l
        void e(k1 k1Var) {
            k1Var.s(this.f4681f);
            k1Var.r(this.f4682g);
        }

        @Override // androidx.core.view.k1.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f4682g, ((g) obj).f4682g);
            }
            return false;
        }

        @Override // androidx.core.view.k1.l
        public androidx.core.graphics.b g(int i4) {
            return u(i4, false);
        }

        @Override // androidx.core.view.k1.l
        final androidx.core.graphics.b k() {
            if (this.f4680e == null) {
                this.f4680e = androidx.core.graphics.b.b(this.f4678c.getSystemWindowInsetLeft(), this.f4678c.getSystemWindowInsetTop(), this.f4678c.getSystemWindowInsetRight(), this.f4678c.getSystemWindowInsetBottom());
            }
            return this.f4680e;
        }

        @Override // androidx.core.view.k1.l
        k1 m(int i4, int i5, int i6, int i7) {
            b bVar = new b(k1.v(this.f4678c));
            bVar.c(k1.m(k(), i4, i5, i6, i7));
            bVar.b(k1.m(i(), i4, i5, i6, i7));
            return bVar.a();
        }

        @Override // androidx.core.view.k1.l
        boolean o() {
            return this.f4678c.isRound();
        }

        @Override // androidx.core.view.k1.l
        @SuppressLint({"WrongConstant"})
        boolean p(int i4) {
            for (int i5 = 1; i5 <= 256; i5 <<= 1) {
                if ((i4 & i5) != 0 && !y(i5)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.k1.l
        public void q(androidx.core.graphics.b[] bVarArr) {
            this.f4679d = bVarArr;
        }

        @Override // androidx.core.view.k1.l
        void r(androidx.core.graphics.b bVar) {
            this.f4682g = bVar;
        }

        @Override // androidx.core.view.k1.l
        void s(k1 k1Var) {
            this.f4681f = k1Var;
        }

        protected androidx.core.graphics.b v(int i4, boolean z4) {
            androidx.core.graphics.b g4;
            int i5;
            if (i4 == 1) {
                return z4 ? androidx.core.graphics.b.b(0, Math.max(w().f4575b, k().f4575b), 0, 0) : androidx.core.graphics.b.b(0, k().f4575b, 0, 0);
            }
            if (i4 == 2) {
                if (z4) {
                    androidx.core.graphics.b w2 = w();
                    androidx.core.graphics.b i6 = i();
                    return androidx.core.graphics.b.b(Math.max(w2.a, i6.a), 0, Math.max(w2.f4576c, i6.f4576c), Math.max(w2.f4577d, i6.f4577d));
                }
                androidx.core.graphics.b k4 = k();
                k1 k1Var = this.f4681f;
                g4 = k1Var != null ? k1Var.g() : null;
                int i7 = k4.f4577d;
                if (g4 != null) {
                    i7 = Math.min(i7, g4.f4577d);
                }
                return androidx.core.graphics.b.b(k4.a, 0, k4.f4576c, i7);
            }
            if (i4 != 8) {
                if (i4 == 16) {
                    return j();
                }
                if (i4 == 32) {
                    return h();
                }
                if (i4 == 64) {
                    return l();
                }
                if (i4 != 128) {
                    return androidx.core.graphics.b.f4574e;
                }
                k1 k1Var2 = this.f4681f;
                r e4 = k1Var2 != null ? k1Var2.e() : f();
                return e4 != null ? androidx.core.graphics.b.b(e4.b(), e4.d(), e4.c(), e4.a()) : androidx.core.graphics.b.f4574e;
            }
            androidx.core.graphics.b[] bVarArr = this.f4679d;
            g4 = bVarArr != null ? bVarArr[m.c(8)] : null;
            if (g4 != null) {
                return g4;
            }
            androidx.core.graphics.b k5 = k();
            androidx.core.graphics.b w4 = w();
            int i8 = k5.f4577d;
            if (i8 > w4.f4577d) {
                return androidx.core.graphics.b.b(0, 0, 0, i8);
            }
            androidx.core.graphics.b bVar = this.f4682g;
            return (bVar == null || bVar.equals(androidx.core.graphics.b.f4574e) || (i5 = this.f4682g.f4577d) <= w4.f4577d) ? androidx.core.graphics.b.f4574e : androidx.core.graphics.b.b(0, 0, 0, i5);
        }

        protected boolean y(int i4) {
            if (i4 != 1 && i4 != 2) {
                if (i4 == 4) {
                    return false;
                }
                if (i4 != 8 && i4 != 128) {
                    return true;
                }
            }
            return !v(i4, false).equals(androidx.core.graphics.b.f4574e);
        }
    }

    /* loaded from: classes.dex */
    private static class h extends g {

        /* renamed from: m, reason: collision with root package name */
        private androidx.core.graphics.b f4683m;

        h(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
            this.f4683m = null;
        }

        h(k1 k1Var, h hVar) {
            super(k1Var, hVar);
            this.f4683m = null;
            this.f4683m = hVar.f4683m;
        }

        @Override // androidx.core.view.k1.l
        k1 b() {
            return k1.v(this.f4678c.consumeStableInsets());
        }

        @Override // androidx.core.view.k1.l
        k1 c() {
            return k1.v(this.f4678c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.k1.l
        final androidx.core.graphics.b i() {
            if (this.f4683m == null) {
                this.f4683m = androidx.core.graphics.b.b(this.f4678c.getStableInsetLeft(), this.f4678c.getStableInsetTop(), this.f4678c.getStableInsetRight(), this.f4678c.getStableInsetBottom());
            }
            return this.f4683m;
        }

        @Override // androidx.core.view.k1.l
        boolean n() {
            return this.f4678c.isConsumed();
        }

        @Override // androidx.core.view.k1.l
        public void t(androidx.core.graphics.b bVar) {
            this.f4683m = bVar;
        }
    }

    /* loaded from: classes.dex */
    private static class i extends h {
        i(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
        }

        i(k1 k1Var, i iVar) {
            super(k1Var, iVar);
        }

        @Override // androidx.core.view.k1.l
        k1 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.f4678c.consumeDisplayCutout();
            return k1.v(consumeDisplayCutout);
        }

        @Override // androidx.core.view.k1.g, androidx.core.view.k1.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f4678c, iVar.f4678c) && Objects.equals(this.f4682g, iVar.f4682g);
        }

        @Override // androidx.core.view.k1.l
        r f() {
            DisplayCutout displayCutout;
            displayCutout = this.f4678c.getDisplayCutout();
            return r.e(displayCutout);
        }

        @Override // androidx.core.view.k1.l
        public int hashCode() {
            return this.f4678c.hashCode();
        }
    }

    /* loaded from: classes.dex */
    private static class j extends i {

        /* renamed from: n, reason: collision with root package name */
        private androidx.core.graphics.b f4684n;

        /* renamed from: o, reason: collision with root package name */
        private androidx.core.graphics.b f4685o;

        /* renamed from: p, reason: collision with root package name */
        private androidx.core.graphics.b f4686p;

        j(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
            this.f4684n = null;
            this.f4685o = null;
            this.f4686p = null;
        }

        j(k1 k1Var, j jVar) {
            super(k1Var, jVar);
            this.f4684n = null;
            this.f4685o = null;
            this.f4686p = null;
        }

        @Override // androidx.core.view.k1.l
        androidx.core.graphics.b h() {
            Insets mandatorySystemGestureInsets;
            if (this.f4685o == null) {
                mandatorySystemGestureInsets = this.f4678c.getMandatorySystemGestureInsets();
                this.f4685o = androidx.core.graphics.b.d(mandatorySystemGestureInsets);
            }
            return this.f4685o;
        }

        @Override // androidx.core.view.k1.l
        androidx.core.graphics.b j() {
            Insets systemGestureInsets;
            if (this.f4684n == null) {
                systemGestureInsets = this.f4678c.getSystemGestureInsets();
                this.f4684n = androidx.core.graphics.b.d(systemGestureInsets);
            }
            return this.f4684n;
        }

        @Override // androidx.core.view.k1.l
        androidx.core.graphics.b l() {
            Insets tappableElementInsets;
            if (this.f4686p == null) {
                tappableElementInsets = this.f4678c.getTappableElementInsets();
                this.f4686p = androidx.core.graphics.b.d(tappableElementInsets);
            }
            return this.f4686p;
        }

        @Override // androidx.core.view.k1.g, androidx.core.view.k1.l
        k1 m(int i4, int i5, int i6, int i7) {
            WindowInsets inset;
            inset = this.f4678c.inset(i4, i5, i6, i7);
            return k1.v(inset);
        }

        @Override // androidx.core.view.k1.h, androidx.core.view.k1.l
        public void t(androidx.core.graphics.b bVar) {
        }
    }

    /* loaded from: classes.dex */
    private static class k extends j {

        /* renamed from: q, reason: collision with root package name */
        static final k1 f4687q;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f4687q = k1.v(windowInsets);
        }

        k(k1 k1Var, WindowInsets windowInsets) {
            super(k1Var, windowInsets);
        }

        k(k1 k1Var, k kVar) {
            super(k1Var, kVar);
        }

        @Override // androidx.core.view.k1.g, androidx.core.view.k1.l
        final void d(View view) {
        }

        @Override // androidx.core.view.k1.g, androidx.core.view.k1.l
        public androidx.core.graphics.b g(int i4) {
            Insets insets;
            insets = this.f4678c.getInsets(n.a(i4));
            return androidx.core.graphics.b.d(insets);
        }

        @Override // androidx.core.view.k1.g, androidx.core.view.k1.l
        public boolean p(int i4) {
            boolean isVisible;
            isVisible = this.f4678c.isVisible(n.a(i4));
            return isVisible;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: b, reason: collision with root package name */
        static final k1 f4688b = new b().a().a().b().c();
        final k1 a;

        l(k1 k1Var) {
            this.a = k1Var;
        }

        k1 a() {
            return this.a;
        }

        k1 b() {
            return this.a;
        }

        k1 c() {
            return this.a;
        }

        void d(View view) {
        }

        void e(k1 k1Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && d0.b.a(k(), lVar.k()) && d0.b.a(i(), lVar.i()) && d0.b.a(f(), lVar.f());
        }

        r f() {
            return null;
        }

        androidx.core.graphics.b g(int i4) {
            return androidx.core.graphics.b.f4574e;
        }

        androidx.core.graphics.b h() {
            return k();
        }

        public int hashCode() {
            return d0.b.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        androidx.core.graphics.b i() {
            return androidx.core.graphics.b.f4574e;
        }

        androidx.core.graphics.b j() {
            return k();
        }

        androidx.core.graphics.b k() {
            return androidx.core.graphics.b.f4574e;
        }

        androidx.core.graphics.b l() {
            return k();
        }

        k1 m(int i4, int i5, int i6, int i7) {
            return f4688b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i4) {
            return true;
        }

        public void q(androidx.core.graphics.b[] bVarArr) {
        }

        void r(androidx.core.graphics.b bVar) {
        }

        void s(k1 k1Var) {
        }

        public void t(androidx.core.graphics.b bVar) {
        }
    }

    /* loaded from: classes.dex */
    public static final class m {
        public static int a() {
            return 128;
        }

        public static int b() {
            return 8;
        }

        static int c(int i4) {
            if (i4 == 1) {
                return 0;
            }
            if (i4 == 2) {
                return 1;
            }
            if (i4 == 4) {
                return 2;
            }
            if (i4 == 8) {
                return 3;
            }
            if (i4 == 16) {
                return 4;
            }
            if (i4 == 32) {
                return 5;
            }
            if (i4 == 64) {
                return 6;
            }
            if (i4 == 128) {
                return 7;
            }
            if (i4 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i4);
        }

        public static int d() {
            return 2;
        }

        public static int e() {
            return 7;
        }
    }

    /* loaded from: classes.dex */
    private static final class n {
        static int a(int i4) {
            int statusBars;
            int i5 = 0;
            for (int i6 = 1; i6 <= 256; i6 <<= 1) {
                if ((i4 & i6) != 0) {
                    if (i6 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i6 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i6 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i6 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i6 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i6 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i6 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i6 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i5 |= statusBars;
                }
            }
            return i5;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f4661b = k.f4687q;
        } else {
            f4661b = l.f4688b;
        }
    }

    private k1(WindowInsets windowInsets) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            this.a = new k(this, windowInsets);
            return;
        }
        if (i4 >= 29) {
            this.a = new j(this, windowInsets);
        } else if (i4 >= 28) {
            this.a = new i(this, windowInsets);
        } else {
            this.a = new h(this, windowInsets);
        }
    }

    public k1(k1 k1Var) {
        if (k1Var == null) {
            this.a = new l(this);
            return;
        }
        l lVar = k1Var.a;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30 && (lVar instanceof k)) {
            this.a = new k(this, (k) lVar);
        } else if (i4 >= 29 && (lVar instanceof j)) {
            this.a = new j(this, (j) lVar);
        } else if (i4 >= 28 && (lVar instanceof i)) {
            this.a = new i(this, (i) lVar);
        } else if (lVar instanceof h) {
            this.a = new h(this, (h) lVar);
        } else if (lVar instanceof g) {
            this.a = new g(this, (g) lVar);
        } else {
            this.a = new l(this);
        }
        lVar.e(this);
    }

    static androidx.core.graphics.b m(androidx.core.graphics.b bVar, int i4, int i5, int i6, int i7) {
        int max = Math.max(0, bVar.a - i4);
        int max2 = Math.max(0, bVar.f4575b - i5);
        int max3 = Math.max(0, bVar.f4576c - i6);
        int max4 = Math.max(0, bVar.f4577d - i7);
        return (max == i4 && max2 == i5 && max3 == i6 && max4 == i7) ? bVar : androidx.core.graphics.b.b(max, max2, max3, max4);
    }

    public static k1 v(WindowInsets windowInsets) {
        return w(windowInsets, null);
    }

    public static k1 w(WindowInsets windowInsets, View view) {
        k1 k1Var = new k1((WindowInsets) d0.g.f(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            k1Var.s(x0.F(view));
            k1Var.d(view.getRootView());
        }
        return k1Var;
    }

    public k1 a() {
        return this.a.a();
    }

    public k1 b() {
        return this.a.b();
    }

    public k1 c() {
        return this.a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(View view) {
        this.a.d(view);
    }

    public r e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k1) {
            return d0.b.a(this.a, ((k1) obj).a);
        }
        return false;
    }

    public androidx.core.graphics.b f(int i4) {
        return this.a.g(i4);
    }

    public androidx.core.graphics.b g() {
        return this.a.i();
    }

    public int h() {
        return this.a.k().f4577d;
    }

    public int hashCode() {
        l lVar = this.a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public int i() {
        return this.a.k().a;
    }

    public int j() {
        return this.a.k().f4576c;
    }

    public int k() {
        return this.a.k().f4575b;
    }

    public k1 l(int i4, int i5, int i6, int i7) {
        return this.a.m(i4, i5, i6, i7);
    }

    public boolean n() {
        return this.a.n();
    }

    public boolean o(int i4) {
        return this.a.p(i4);
    }

    public k1 p(int i4, int i5, int i6, int i7) {
        return new b(this).c(androidx.core.graphics.b.b(i4, i5, i6, i7)).a();
    }

    void q(androidx.core.graphics.b[] bVarArr) {
        this.a.q(bVarArr);
    }

    void r(androidx.core.graphics.b bVar) {
        this.a.r(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(k1 k1Var) {
        this.a.s(k1Var);
    }

    void t(androidx.core.graphics.b bVar) {
        this.a.t(bVar);
    }

    public WindowInsets u() {
        l lVar = this.a;
        if (lVar instanceof g) {
            return ((g) lVar).f4678c;
        }
        return null;
    }
}
