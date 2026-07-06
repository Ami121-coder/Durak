package i;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import com.badlogic.gdx.Input;

/* loaded from: classes.dex */
public abstract class b extends Drawable implements Drawable.Callback {

    /* renamed from: b, reason: collision with root package name */
    private d f9423b;

    /* renamed from: c, reason: collision with root package name */
    private Rect f9424c;

    /* renamed from: d, reason: collision with root package name */
    private Drawable f9425d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f9426e;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9428g;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9430i;

    /* renamed from: j, reason: collision with root package name */
    private Runnable f9431j;

    /* renamed from: k, reason: collision with root package name */
    private long f9432k;

    /* renamed from: l, reason: collision with root package name */
    private long f9433l;

    /* renamed from: m, reason: collision with root package name */
    private c f9434m;

    /* renamed from: f, reason: collision with root package name */
    private int f9427f = 255;

    /* renamed from: h, reason: collision with root package name */
    private int f9429h = -1;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0103b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c implements Drawable.Callback {

        /* renamed from: b, reason: collision with root package name */
        private Drawable.Callback f9436b;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f9436b;
            this.f9436b = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f9436b = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
            Drawable.Callback callback = this.f9436b;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j2);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f9436b;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;
        final b a;

        /* renamed from: b, reason: collision with root package name */
        Resources f9437b;

        /* renamed from: c, reason: collision with root package name */
        int f9438c;

        /* renamed from: d, reason: collision with root package name */
        int f9439d;

        /* renamed from: e, reason: collision with root package name */
        int f9440e;

        /* renamed from: f, reason: collision with root package name */
        SparseArray f9441f;

        /* renamed from: g, reason: collision with root package name */
        Drawable[] f9442g;

        /* renamed from: h, reason: collision with root package name */
        int f9443h;

        /* renamed from: i, reason: collision with root package name */
        boolean f9444i;

        /* renamed from: j, reason: collision with root package name */
        boolean f9445j;

        /* renamed from: k, reason: collision with root package name */
        Rect f9446k;

        /* renamed from: l, reason: collision with root package name */
        boolean f9447l;

        /* renamed from: m, reason: collision with root package name */
        boolean f9448m;

        /* renamed from: n, reason: collision with root package name */
        int f9449n;

        /* renamed from: o, reason: collision with root package name */
        int f9450o;

        /* renamed from: p, reason: collision with root package name */
        int f9451p;

        /* renamed from: q, reason: collision with root package name */
        int f9452q;

        /* renamed from: r, reason: collision with root package name */
        boolean f9453r;

        /* renamed from: s, reason: collision with root package name */
        int f9454s;

        /* renamed from: t, reason: collision with root package name */
        boolean f9455t;

        /* renamed from: u, reason: collision with root package name */
        boolean f9456u;

        /* renamed from: v, reason: collision with root package name */
        boolean f9457v;

        /* renamed from: w, reason: collision with root package name */
        boolean f9458w;

        /* renamed from: x, reason: collision with root package name */
        boolean f9459x;

        /* renamed from: y, reason: collision with root package name */
        boolean f9460y;

        /* renamed from: z, reason: collision with root package name */
        int f9461z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(d dVar, b bVar, Resources resources) {
            this.f9444i = false;
            this.f9447l = false;
            this.f9459x = true;
            this.A = 0;
            this.B = 0;
            this.a = bVar;
            this.f9437b = resources != null ? resources : dVar != null ? dVar.f9437b : null;
            int f4 = b.f(resources, dVar != null ? dVar.f9438c : 0);
            this.f9438c = f4;
            if (dVar == null) {
                this.f9442g = new Drawable[10];
                this.f9443h = 0;
                return;
            }
            this.f9439d = dVar.f9439d;
            this.f9440e = dVar.f9440e;
            this.f9457v = true;
            this.f9458w = true;
            this.f9444i = dVar.f9444i;
            this.f9447l = dVar.f9447l;
            this.f9459x = dVar.f9459x;
            this.f9460y = dVar.f9460y;
            this.f9461z = dVar.f9461z;
            this.A = dVar.A;
            this.B = dVar.B;
            this.C = dVar.C;
            this.D = dVar.D;
            this.E = dVar.E;
            this.F = dVar.F;
            this.G = dVar.G;
            this.H = dVar.H;
            this.I = dVar.I;
            if (dVar.f9438c == f4) {
                if (dVar.f9445j) {
                    this.f9446k = dVar.f9446k != null ? new Rect(dVar.f9446k) : null;
                    this.f9445j = true;
                }
                if (dVar.f9448m) {
                    this.f9449n = dVar.f9449n;
                    this.f9450o = dVar.f9450o;
                    this.f9451p = dVar.f9451p;
                    this.f9452q = dVar.f9452q;
                    this.f9448m = true;
                }
            }
            if (dVar.f9453r) {
                this.f9454s = dVar.f9454s;
                this.f9453r = true;
            }
            if (dVar.f9455t) {
                this.f9456u = dVar.f9456u;
                this.f9455t = true;
            }
            Drawable[] drawableArr = dVar.f9442g;
            this.f9442g = new Drawable[drawableArr.length];
            this.f9443h = dVar.f9443h;
            SparseArray sparseArray = dVar.f9441f;
            if (sparseArray != null) {
                this.f9441f = sparseArray.clone();
            } else {
                this.f9441f = new SparseArray(this.f9443h);
            }
            int i4 = this.f9443h;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f9441f.put(i5, constantState);
                    } else {
                        this.f9442g[i5] = drawableArr[i5];
                    }
                }
            }
        }

        private void e() {
            SparseArray sparseArray = this.f9441f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    this.f9442g[this.f9441f.keyAt(i4)] = s(((Drawable.ConstantState) this.f9441f.valueAt(i4)).newDrawable(this.f9437b));
                }
                this.f9441f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            androidx.core.graphics.drawable.a.l(drawable, this.f9461z);
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i4 = this.f9443h;
            if (i4 >= this.f9442g.length) {
                o(i4, i4 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.a);
            this.f9442g[i4] = drawable;
            this.f9443h++;
            this.f9440e = drawable.getChangingConfigurations() | this.f9440e;
            p();
            this.f9446k = null;
            this.f9445j = false;
            this.f9448m = false;
            this.f9457v = false;
            return i4;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i4 = this.f9443h;
                Drawable[] drawableArr = this.f9442g;
                for (int i5 = 0; i5 < i4; i5++) {
                    Drawable drawable = drawableArr[i5];
                    if (drawable != null && androidx.core.graphics.drawable.a.b(drawable)) {
                        androidx.core.graphics.drawable.a.a(drawableArr[i5], theme);
                        this.f9440e |= drawableArr[i5].getChangingConfigurations();
                    }
                }
                y(C0103b.c(theme));
            }
        }

        public boolean c() {
            if (this.f9457v) {
                return this.f9458w;
            }
            e();
            this.f9457v = true;
            int i4 = this.f9443h;
            Drawable[] drawableArr = this.f9442g;
            for (int i5 = 0; i5 < i4; i5++) {
                if (drawableArr[i5].getConstantState() == null) {
                    this.f9458w = false;
                    return false;
                }
            }
            this.f9458w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i4 = this.f9443h;
            Drawable[] drawableArr = this.f9442g;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f9441f.get(i5);
                    if (constantState != null && C0103b.a(constantState)) {
                        return true;
                    }
                } else if (androidx.core.graphics.drawable.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f9448m = true;
            e();
            int i4 = this.f9443h;
            Drawable[] drawableArr = this.f9442g;
            this.f9450o = -1;
            this.f9449n = -1;
            this.f9452q = 0;
            this.f9451p = 0;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f9449n) {
                    this.f9449n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f9450o) {
                    this.f9450o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f9451p) {
                    this.f9451p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f9452q) {
                    this.f9452q = minimumHeight;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int f() {
            return this.f9442g.length;
        }

        public final Drawable g(int i4) {
            int indexOfKey;
            Drawable drawable = this.f9442g[i4];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f9441f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i4)) < 0) {
                return null;
            }
            Drawable s4 = s(((Drawable.ConstantState) this.f9441f.valueAt(indexOfKey)).newDrawable(this.f9437b));
            this.f9442g[i4] = s4;
            this.f9441f.removeAt(indexOfKey);
            if (this.f9441f.size() == 0) {
                this.f9441f = null;
            }
            return s4;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f9439d | this.f9440e;
        }

        public final int h() {
            return this.f9443h;
        }

        public final int i() {
            if (!this.f9448m) {
                d();
            }
            return this.f9450o;
        }

        public final int j() {
            if (!this.f9448m) {
                d();
            }
            return this.f9452q;
        }

        public final int k() {
            if (!this.f9448m) {
                d();
            }
            return this.f9451p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f9444i) {
                return null;
            }
            Rect rect2 = this.f9446k;
            if (rect2 != null || this.f9445j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i4 = this.f9443h;
            Drawable[] drawableArr = this.f9442g;
            for (int i5 = 0; i5 < i4; i5++) {
                if (drawableArr[i5].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i6 = rect3.left;
                    if (i6 > rect.left) {
                        rect.left = i6;
                    }
                    int i7 = rect3.top;
                    if (i7 > rect.top) {
                        rect.top = i7;
                    }
                    int i8 = rect3.right;
                    if (i8 > rect.right) {
                        rect.right = i8;
                    }
                    int i9 = rect3.bottom;
                    if (i9 > rect.bottom) {
                        rect.bottom = i9;
                    }
                }
            }
            this.f9445j = true;
            this.f9446k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f9448m) {
                d();
            }
            return this.f9449n;
        }

        public final int n() {
            if (this.f9453r) {
                return this.f9454s;
            }
            e();
            int i4 = this.f9443h;
            Drawable[] drawableArr = this.f9442g;
            int opacity = i4 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i5 = 1; i5 < i4; i5++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i5].getOpacity());
            }
            this.f9454s = opacity;
            this.f9453r = true;
            return opacity;
        }

        public void o(int i4, int i5) {
            Drawable[] drawableArr = new Drawable[i5];
            Drawable[] drawableArr2 = this.f9442g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i4);
            }
            this.f9442g = drawableArr;
        }

        void p() {
            this.f9453r = false;
            this.f9455t = false;
        }

        public final boolean q() {
            return this.f9447l;
        }

        abstract void r();

        public final void t(boolean z4) {
            this.f9447l = z4;
        }

        public final void u(int i4) {
            this.A = i4;
        }

        public final void v(int i4) {
            this.B = i4;
        }

        final boolean w(int i4, int i5) {
            int i6 = this.f9443h;
            Drawable[] drawableArr = this.f9442g;
            boolean z4 = false;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable != null) {
                    boolean l4 = androidx.core.graphics.drawable.a.l(drawable, i4);
                    if (i7 == i5) {
                        z4 = l4;
                    }
                }
            }
            this.f9461z = i4;
            return z4;
        }

        public final void x(boolean z4) {
            this.f9444i = z4;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f9437b = resources;
                int f4 = b.f(resources, this.f9438c);
                int i4 = this.f9438c;
                this.f9438c = f4;
                if (i4 != f4) {
                    this.f9448m = false;
                    this.f9445j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f9434m == null) {
            this.f9434m = new c();
        }
        drawable.setCallback(this.f9434m.b(drawable.getCallback()));
        try {
            if (this.f9423b.A <= 0 && this.f9428g) {
                drawable.setAlpha(this.f9427f);
            }
            d dVar = this.f9423b;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    androidx.core.graphics.drawable.a.n(drawable, dVar.F);
                }
                d dVar2 = this.f9423b;
                if (dVar2.I) {
                    androidx.core.graphics.drawable.a.o(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f9423b.f9459x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            androidx.core.graphics.drawable.a.l(drawable, androidx.core.graphics.drawable.a.e(this));
            androidx.core.graphics.drawable.a.i(drawable, this.f9423b.C);
            Rect rect = this.f9424c;
            if (rect != null) {
                androidx.core.graphics.drawable.a.k(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f9434m.a());
        } catch (Throwable th) {
            drawable.setCallback(this.f9434m.a());
            throw th;
        }
    }

    private boolean e() {
        return isAutoMirrored() && androidx.core.graphics.drawable.a.e(this) == 1;
    }

    static int f(Resources resources, int i4) {
        if (resources != null) {
            i4 = resources.getDisplayMetrics().densityDpi;
        }
        return i4 == 0 ? Input.Keys.NUMPAD_ENTER : i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f9428g = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f9425d
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L36
            long r9 = r13.f9432k
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L38
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f9427f
            r3.setAlpha(r9)
            r13.f9432k = r6
            goto L38
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r9 = (int) r9
            i.b$d r10 = r13.f9423b
            int r10 = r10.A
            int r9 = r9 / r10
            int r9 = 255 - r9
            int r10 = r13.f9427f
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = r0
            goto L39
        L36:
            r13.f9432k = r6
        L38:
            r3 = r8
        L39:
            android.graphics.drawable.Drawable r9 = r13.f9426e
            if (r9 == 0) goto L61
            long r10 = r13.f9433l
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L63
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L50
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f9426e = r0
            r13.f9433l = r6
            goto L63
        L50:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            i.b$d r4 = r13.f9423b
            int r4 = r4.B
            int r3 = r3 / r4
            int r4 = r13.f9427f
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L64
        L61:
            r13.f9433l = r6
        L63:
            r0 = r3
        L64:
            if (r14 == 0) goto L70
            if (r0 == 0) goto L70
            java.lang.Runnable r14 = r13.f9431j
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.b.a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f9423b.b(theme);
    }

    abstract d b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f9429h;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f9423b.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f9426e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean g(int r10) {
        /*
            r9 = this;
            int r0 = r9.f9429h
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            i.b$d r0 = r9.f9423b
            int r0 = r0.B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f9426e
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f9425d
            if (r0 == 0) goto L29
            r9.f9426e = r0
            i.b$d r0 = r9.f9423b
            int r0 = r0.B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f9433l = r0
            goto L35
        L29:
            r9.f9426e = r4
            r9.f9433l = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f9425d
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            i.b$d r0 = r9.f9423b
            int r1 = r0.f9443h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.g(r10)
            r9.f9425d = r0
            r9.f9429h = r10
            if (r0 == 0) goto L5a
            i.b$d r10 = r9.f9423b
            int r10 = r10.A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f9432k = r2
        L51:
            r9.d(r0)
            goto L5a
        L55:
            r9.f9425d = r4
            r10 = -1
            r9.f9429h = r10
        L5a:
            long r0 = r9.f9432k
            int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r0 = 1
            if (r10 != 0) goto L67
            long r1 = r9.f9433l
            int r10 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r10 == 0) goto L79
        L67:
            java.lang.Runnable r10 = r9.f9431j
            if (r10 != 0) goto L73
            i.b$a r10 = new i.b$a
            r10.<init>()
            r9.f9431j = r10
            goto L76
        L73:
            r9.unscheduleSelf(r10)
        L76:
            r9.a(r0)
        L79:
            r9.invalidateSelf()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i.b.g(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9427f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f9423b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f9423b.c()) {
            return null;
        }
        this.f9423b.f9439d = getChangingConfigurations();
        return this.f9423b;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f9425d;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f9424c;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f9423b.q()) {
            return this.f9423b.i();
        }
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f9423b.q()) {
            return this.f9423b.m();
        }
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f9423b.q()) {
            return this.f9423b.j();
        }
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f9423b.q()) {
            return this.f9423b.k();
        }
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f9425d;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f9423b.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            C0103b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect l4 = this.f9423b.l();
        if (l4 != null) {
            rect.set(l4);
            padding = (l4.right | ((l4.left | l4.top) | l4.bottom)) != 0;
        } else {
            Drawable drawable = this.f9425d;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i4 = rect.left;
            rect.left = rect.right;
            rect.right = i4;
        }
        return padding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(d dVar) {
        this.f9423b = dVar;
        int i4 = this.f9429h;
        if (i4 >= 0) {
            Drawable g4 = dVar.g(i4);
            this.f9425d = g4;
            if (g4 != null) {
                d(g4);
            }
        }
        this.f9426e = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(Resources resources) {
        this.f9423b.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f9423b;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable != this.f9425d || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f9423b.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z4;
        Drawable drawable = this.f9426e;
        boolean z5 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f9426e = null;
            z4 = true;
        } else {
            z4 = false;
        }
        Drawable drawable2 = this.f9425d;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f9428g) {
                this.f9425d.setAlpha(this.f9427f);
            }
        }
        if (this.f9433l != 0) {
            this.f9433l = 0L;
            z4 = true;
        }
        if (this.f9432k != 0) {
            this.f9432k = 0L;
        } else {
            z5 = z4;
        }
        if (z5) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f9430i && super.mutate() == this) {
            d b2 = b();
            b2.r();
            h(b2);
            this.f9430i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f9426e;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f9425d;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i4) {
        return this.f9423b.w(i4, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i4) {
        Drawable drawable = this.f9426e;
        if (drawable != null) {
            return drawable.setLevel(i4);
        }
        Drawable drawable2 = this.f9425d;
        if (drawable2 != null) {
            return drawable2.setLevel(i4);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        if (drawable != this.f9425d || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i4) {
        if (this.f9428g && this.f9427f == i4) {
            return;
        }
        this.f9428g = true;
        this.f9427f = i4;
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            if (this.f9432k == 0) {
                drawable.setAlpha(i4);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z4) {
        d dVar = this.f9423b;
        if (dVar.C != z4) {
            dVar.C = z4;
            Drawable drawable = this.f9425d;
            if (drawable != null) {
                androidx.core.graphics.drawable.a.i(drawable, z4);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f9423b;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f9425d;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z4) {
        d dVar = this.f9423b;
        if (dVar.f9459x != z4) {
            dVar.f9459x = z4;
            Drawable drawable = this.f9425d;
            if (drawable != null) {
                drawable.setDither(z4);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f4, float f5) {
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, f4, f5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i4, int i5, int i6, int i7) {
        Rect rect = this.f9424c;
        if (rect == null) {
            this.f9424c = new Rect(i4, i5, i6, i7);
        } else {
            rect.set(i4, i5, i6, i7);
        }
        Drawable drawable = this.f9425d;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.k(drawable, i4, i5, i6, i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i4) {
        setTintList(ColorStateList.valueOf(i4));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f9423b;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.a.n(this.f9425d, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f9423b;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.a.o(this.f9425d, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        boolean visible = super.setVisible(z4, z5);
        Drawable drawable = this.f9426e;
        if (drawable != null) {
            drawable.setVisible(z4, z5);
        }
        Drawable drawable2 = this.f9425d;
        if (drawable2 != null) {
            drawable2.setVisible(z4, z5);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f9425d || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
