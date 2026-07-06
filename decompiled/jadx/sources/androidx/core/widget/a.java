package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.x0;
import com.badlogic.gdx.net.HttpStatus;

/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: s, reason: collision with root package name */
    private static final int f4764s = ViewConfiguration.getTapTimeout();

    /* renamed from: d, reason: collision with root package name */
    final View f4767d;

    /* renamed from: e, reason: collision with root package name */
    private Runnable f4768e;

    /* renamed from: h, reason: collision with root package name */
    private int f4771h;

    /* renamed from: i, reason: collision with root package name */
    private int f4772i;

    /* renamed from: m, reason: collision with root package name */
    private boolean f4776m;

    /* renamed from: n, reason: collision with root package name */
    boolean f4777n;

    /* renamed from: o, reason: collision with root package name */
    boolean f4778o;

    /* renamed from: p, reason: collision with root package name */
    boolean f4779p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f4780q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f4781r;

    /* renamed from: b, reason: collision with root package name */
    final C0029a f4765b = new C0029a();

    /* renamed from: c, reason: collision with root package name */
    private final Interpolator f4766c = new AccelerateInterpolator();

    /* renamed from: f, reason: collision with root package name */
    private float[] f4769f = {0.0f, 0.0f};

    /* renamed from: g, reason: collision with root package name */
    private float[] f4770g = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: j, reason: collision with root package name */
    private float[] f4773j = {0.0f, 0.0f};

    /* renamed from: k, reason: collision with root package name */
    private float[] f4774k = {0.0f, 0.0f};

    /* renamed from: l, reason: collision with root package name */
    private float[] f4775l = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0029a {
        private int a;

        /* renamed from: b, reason: collision with root package name */
        private int f4782b;

        /* renamed from: c, reason: collision with root package name */
        private float f4783c;

        /* renamed from: d, reason: collision with root package name */
        private float f4784d;

        /* renamed from: j, reason: collision with root package name */
        private float f4790j;

        /* renamed from: k, reason: collision with root package name */
        private int f4791k;

        /* renamed from: e, reason: collision with root package name */
        private long f4785e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f4789i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f4786f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f4787g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f4788h = 0;

        C0029a() {
        }

        private float e(long j2) {
            long j4 = this.f4785e;
            if (j2 < j4) {
                return 0.0f;
            }
            long j5 = this.f4789i;
            if (j5 < 0 || j2 < j5) {
                return a.e(((float) (j2 - j4)) / this.a, 0.0f, 1.0f) * 0.5f;
            }
            float f4 = this.f4790j;
            return (1.0f - f4) + (f4 * a.e(((float) (j2 - j5)) / this.f4791k, 0.0f, 1.0f));
        }

        private float g(float f4) {
            return ((-4.0f) * f4 * f4) + (f4 * 4.0f);
        }

        public void a() {
            if (this.f4786f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float g4 = g(e(currentAnimationTimeMillis));
            long j2 = currentAnimationTimeMillis - this.f4786f;
            this.f4786f = currentAnimationTimeMillis;
            float f4 = ((float) j2) * g4;
            this.f4787g = (int) (this.f4783c * f4);
            this.f4788h = (int) (f4 * this.f4784d);
        }

        public int b() {
            return this.f4787g;
        }

        public int c() {
            return this.f4788h;
        }

        public int d() {
            float f4 = this.f4783c;
            return (int) (f4 / Math.abs(f4));
        }

        public int f() {
            float f4 = this.f4784d;
            return (int) (f4 / Math.abs(f4));
        }

        public boolean h() {
            return this.f4789i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f4789i + ((long) this.f4791k);
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f4791k = a.f((int) (currentAnimationTimeMillis - this.f4785e), 0, this.f4782b);
            this.f4790j = e(currentAnimationTimeMillis);
            this.f4789i = currentAnimationTimeMillis;
        }

        public void j(int i4) {
            this.f4782b = i4;
        }

        public void k(int i4) {
            this.a = i4;
        }

        public void l(float f4, float f5) {
            this.f4783c = f4;
            this.f4784d = f5;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f4785e = currentAnimationTimeMillis;
            this.f4789i = -1L;
            this.f4786f = currentAnimationTimeMillis;
            this.f4790j = 0.5f;
            this.f4787g = 0;
            this.f4788h = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f4779p) {
                if (aVar.f4777n) {
                    aVar.f4777n = false;
                    aVar.f4765b.m();
                }
                C0029a c0029a = a.this.f4765b;
                if (c0029a.h() || !a.this.u()) {
                    a.this.f4779p = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f4778o) {
                    aVar2.f4778o = false;
                    aVar2.c();
                }
                c0029a.a();
                a.this.j(c0029a.b(), c0029a.c());
                x0.a0(a.this.f4767d, this);
            }
        }
    }

    public a(View view) {
        this.f4767d = view;
        float f4 = Resources.getSystem().getDisplayMetrics().density;
        float f5 = (int) ((1575.0f * f4) + 0.5f);
        o(f5, f5);
        float f6 = (int) ((f4 * 315.0f) + 0.5f);
        p(f6, f6);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f4764s);
        r(HttpStatus.SC_INTERNAL_SERVER_ERROR);
        q(HttpStatus.SC_INTERNAL_SERVER_ERROR);
    }

    private float d(int i4, float f4, float f5, float f6) {
        float h4 = h(this.f4769f[i4], f5, this.f4770g[i4], f4);
        if (h4 == 0.0f) {
            return 0.0f;
        }
        float f7 = this.f4773j[i4];
        float f8 = this.f4774k[i4];
        float f9 = this.f4775l[i4];
        float f10 = f7 * f6;
        return h4 > 0.0f ? e(h4 * f10, f8, f9) : -e((-h4) * f10, f8, f9);
    }

    static float e(float f4, float f5, float f6) {
        return f4 > f6 ? f6 : f4 < f5 ? f5 : f4;
    }

    static int f(int i4, int i5, int i6) {
        return i4 > i6 ? i6 : i4 < i5 ? i5 : i4;
    }

    private float g(float f4, float f5) {
        if (f5 == 0.0f) {
            return 0.0f;
        }
        int i4 = this.f4771h;
        if (i4 == 0 || i4 == 1) {
            if (f4 < f5) {
                if (f4 >= 0.0f) {
                    return 1.0f - (f4 / f5);
                }
                if (this.f4779p && i4 == 1) {
                    return 1.0f;
                }
            }
        } else if (i4 == 2 && f4 < 0.0f) {
            return f4 / (-f5);
        }
        return 0.0f;
    }

    private float h(float f4, float f5, float f6, float f7) {
        float interpolation;
        float e4 = e(f4 * f5, 0.0f, f6);
        float g4 = g(f5 - f7, e4) - g(f7, e4);
        if (g4 < 0.0f) {
            interpolation = -this.f4766c.getInterpolation(-g4);
        } else {
            if (g4 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f4766c.getInterpolation(g4);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f4777n) {
            this.f4779p = false;
        } else {
            this.f4765b.i();
        }
    }

    private void v() {
        int i4;
        if (this.f4768e == null) {
            this.f4768e = new b();
        }
        this.f4779p = true;
        this.f4777n = true;
        if (this.f4776m || (i4 = this.f4772i) <= 0) {
            this.f4768e.run();
        } else {
            x0.b0(this.f4767d, this.f4768e, i4);
        }
        this.f4776m = true;
    }

    public abstract boolean a(int i4);

    public abstract boolean b(int i4);

    void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f4767d.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i4, int i5);

    public a k(int i4) {
        this.f4772i = i4;
        return this;
    }

    public a l(int i4) {
        this.f4771h = i4;
        return this;
    }

    public a m(boolean z4) {
        if (this.f4780q && !z4) {
            i();
        }
        this.f4780q = z4;
        return this;
    }

    public a n(float f4, float f5) {
        float[] fArr = this.f4770g;
        fArr[0] = f4;
        fArr[1] = f5;
        return this;
    }

    public a o(float f4, float f5) {
        float[] fArr = this.f4775l;
        fArr[0] = f4 / 1000.0f;
        fArr[1] = f5 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L20;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f4780q
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.i()
            goto L58
        L1a:
            r5.f4778o = r2
            r5.f4776m = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f4767d
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f4767d
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f4765b
            r7.l(r0, r6)
            boolean r6 = r5.f4779p
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f4781r
            if (r6 == 0) goto L61
            boolean r6 = r5.f4779p
            if (r6 == 0) goto L61
            r1 = r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f4, float f5) {
        float[] fArr = this.f4774k;
        fArr[0] = f4 / 1000.0f;
        fArr[1] = f5 / 1000.0f;
        return this;
    }

    public a q(int i4) {
        this.f4765b.j(i4);
        return this;
    }

    public a r(int i4) {
        this.f4765b.k(i4);
        return this;
    }

    public a s(float f4, float f5) {
        float[] fArr = this.f4769f;
        fArr[0] = f4;
        fArr[1] = f5;
        return this;
    }

    public a t(float f4, float f5) {
        float[] fArr = this.f4773j;
        fArr[0] = f4 / 1000.0f;
        fArr[1] = f5 / 1000.0f;
        return this;
    }

    boolean u() {
        C0029a c0029a = this.f4765b;
        int f4 = c0029a.f();
        int d3 = c0029a.d();
        return (f4 != 0 && b(f4)) || (d3 != 0 && a(d3));
    }
}
