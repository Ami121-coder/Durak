package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.view.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements f0 {

    /* renamed from: e1, reason: collision with root package name */
    public static boolean f3581e1;
    p A;
    boolean A0;
    Interpolator B;
    protected boolean B0;
    Interpolator C;
    int C0;
    float D;
    int D0;
    private int E;
    int E0;
    int F;
    int F0;
    private int G;
    int G0;
    private int H;
    int H0;
    private int I;
    float I0;
    private boolean J;
    private s.d J0;
    HashMap K;
    private boolean K0;
    private long L;
    private h L0;
    private float M;
    private Runnable M0;
    float N;
    private int[] N0;
    float O;
    int O0;
    private long P;
    private boolean P0;
    float Q;
    int Q0;
    private boolean R;
    HashMap R0;
    boolean S;
    private int S0;
    boolean T;
    private int T0;
    private i U;
    private int U0;
    private float V;
    Rect V0;
    private float W;
    private boolean W0;
    TransitionState X0;
    e Y0;
    private boolean Z0;

    /* renamed from: a0, reason: collision with root package name */
    int f3582a0;

    /* renamed from: a1, reason: collision with root package name */
    private RectF f3583a1;

    /* renamed from: b0, reason: collision with root package name */
    d f3584b0;

    /* renamed from: b1, reason: collision with root package name */
    private View f3585b1;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f3586c0;

    /* renamed from: c1, reason: collision with root package name */
    private Matrix f3587c1;

    /* renamed from: d0, reason: collision with root package name */
    private w.b f3588d0;

    /* renamed from: d1, reason: collision with root package name */
    ArrayList f3589d1;

    /* renamed from: e0, reason: collision with root package name */
    private c f3590e0;

    /* renamed from: f0, reason: collision with root package name */
    private androidx.constraintlayout.motion.widget.b f3591f0;

    /* renamed from: g0, reason: collision with root package name */
    boolean f3592g0;

    /* renamed from: h0, reason: collision with root package name */
    int f3593h0;

    /* renamed from: i0, reason: collision with root package name */
    int f3594i0;

    /* renamed from: j0, reason: collision with root package name */
    int f3595j0;

    /* renamed from: k0, reason: collision with root package name */
    int f3596k0;

    /* renamed from: l0, reason: collision with root package name */
    boolean f3597l0;

    /* renamed from: m0, reason: collision with root package name */
    float f3598m0;

    /* renamed from: n0, reason: collision with root package name */
    float f3599n0;

    /* renamed from: o0, reason: collision with root package name */
    long f3600o0;

    /* renamed from: p0, reason: collision with root package name */
    float f3601p0;

    /* renamed from: q0, reason: collision with root package name */
    private boolean f3602q0;
    private ArrayList r0;

    /* renamed from: s0, reason: collision with root package name */
    private ArrayList f3603s0;

    /* renamed from: t0, reason: collision with root package name */
    private ArrayList f3604t0;

    /* renamed from: u0, reason: collision with root package name */
    private CopyOnWriteArrayList f3605u0;

    /* renamed from: v0, reason: collision with root package name */
    private int f3606v0;

    /* renamed from: w0, reason: collision with root package name */
    private long f3607w0;

    /* renamed from: x0, reason: collision with root package name */
    private float f3608x0;

    /* renamed from: y0, reason: collision with root package name */
    private int f3609y0;

    /* renamed from: z0, reason: collision with root package name */
    private float f3610z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3616b;

        a(View view) {
            this.f3616b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3616b.setNestedScrollingEnabled(true);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.L0.a();
        }
    }

    /* loaded from: classes.dex */
    class c extends n {
        float a = 0.0f;

        /* renamed from: b, reason: collision with root package name */
        float f3619b = 0.0f;

        /* renamed from: c, reason: collision with root package name */
        float f3620c;

        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.n
        public float a() {
            return MotionLayout.this.D;
        }

        public void b(float f4, float f5, float f6) {
            this.a = f4;
            this.f3619b = f5;
            this.f3620c = f6;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f4) {
            float f5;
            float f6;
            float f7 = this.a;
            if (f7 > 0.0f) {
                float f8 = this.f3620c;
                if (f7 / f8 < f4) {
                    f4 = f7 / f8;
                }
                MotionLayout.this.D = f7 - (f8 * f4);
                f5 = (f7 * f4) - (((f8 * f4) * f4) / 2.0f);
                f6 = this.f3619b;
            } else {
                float f9 = this.f3620c;
                if ((-f7) / f9 < f4) {
                    f4 = (-f7) / f9;
                }
                MotionLayout.this.D = (f9 * f4) + f7;
                f5 = (f7 * f4) + (((f9 * f4) * f4) / 2.0f);
                f6 = this.f3619b;
            }
            return f5 + f6;
        }
    }

    /* loaded from: classes.dex */
    private class d {
        float[] a;

        /* renamed from: b, reason: collision with root package name */
        int[] f3622b;

        /* renamed from: c, reason: collision with root package name */
        float[] f3623c;

        /* renamed from: d, reason: collision with root package name */
        Path f3624d;

        /* renamed from: e, reason: collision with root package name */
        Paint f3625e;

        /* renamed from: f, reason: collision with root package name */
        Paint f3626f;

        /* renamed from: g, reason: collision with root package name */
        Paint f3627g;

        /* renamed from: h, reason: collision with root package name */
        Paint f3628h;

        /* renamed from: i, reason: collision with root package name */
        Paint f3629i;

        /* renamed from: j, reason: collision with root package name */
        private float[] f3630j;

        /* renamed from: p, reason: collision with root package name */
        DashPathEffect f3636p;

        /* renamed from: q, reason: collision with root package name */
        int f3637q;

        /* renamed from: t, reason: collision with root package name */
        int f3640t;

        /* renamed from: k, reason: collision with root package name */
        final int f3631k = -21965;

        /* renamed from: l, reason: collision with root package name */
        final int f3632l = -2067046;

        /* renamed from: m, reason: collision with root package name */
        final int f3633m = -13391360;

        /* renamed from: n, reason: collision with root package name */
        final int f3634n = 1996488704;

        /* renamed from: o, reason: collision with root package name */
        final int f3635o = 10;

        /* renamed from: r, reason: collision with root package name */
        Rect f3638r = new Rect();

        /* renamed from: s, reason: collision with root package name */
        boolean f3639s = false;

        d() {
            this.f3640t = 1;
            Paint paint = new Paint();
            this.f3625e = paint;
            paint.setAntiAlias(true);
            this.f3625e.setColor(-21965);
            this.f3625e.setStrokeWidth(2.0f);
            Paint paint2 = this.f3625e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f3626f = paint3;
            paint3.setAntiAlias(true);
            this.f3626f.setColor(-2067046);
            this.f3626f.setStrokeWidth(2.0f);
            this.f3626f.setStyle(style);
            Paint paint4 = new Paint();
            this.f3627g = paint4;
            paint4.setAntiAlias(true);
            this.f3627g.setColor(-13391360);
            this.f3627g.setStrokeWidth(2.0f);
            this.f3627g.setStyle(style);
            Paint paint5 = new Paint();
            this.f3628h = paint5;
            paint5.setAntiAlias(true);
            this.f3628h.setColor(-13391360);
            this.f3628h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f3630j = new float[8];
            Paint paint6 = new Paint();
            this.f3629i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f3636p = dashPathEffect;
            this.f3627g.setPathEffect(dashPathEffect);
            this.f3623c = new float[100];
            this.f3622b = new int[50];
            if (this.f3639s) {
                this.f3625e.setStrokeWidth(8.0f);
                this.f3629i.setStrokeWidth(8.0f);
                this.f3626f.setStrokeWidth(8.0f);
                this.f3640t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.a, this.f3625e);
        }

        private void d(Canvas canvas) {
            boolean z4 = false;
            boolean z5 = false;
            for (int i4 = 0; i4 < this.f3637q; i4++) {
                int i5 = this.f3622b[i4];
                if (i5 == 1) {
                    z4 = true;
                }
                if (i5 == 0) {
                    z5 = true;
                }
            }
            if (z4) {
                g(canvas);
            }
            if (z5) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.a;
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = fArr[fArr.length - 2];
            float f7 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f4, f6), Math.max(f5, f7), Math.max(f4, f6), Math.max(f5, f7), this.f3627g);
            canvas.drawLine(Math.min(f4, f6), Math.min(f5, f7), Math.min(f4, f6), Math.max(f5, f7), this.f3627g);
        }

        private void f(Canvas canvas, float f4, float f5) {
            float[] fArr = this.a;
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = fArr[fArr.length - 2];
            float f9 = fArr[fArr.length - 1];
            float min = Math.min(f6, f8);
            float max = Math.max(f7, f9);
            float min2 = f4 - Math.min(f6, f8);
            float max2 = Math.max(f7, f9) - f5;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f8 - f6)) + 0.5d)) / 100.0f);
            l(str, this.f3628h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.f3638r.width() / 2)) + min, f5 - 20.0f, this.f3628h);
            canvas.drawLine(f4, f5, Math.min(f6, f8), f5, this.f3627g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f9 - f7)) + 0.5d)) / 100.0f);
            l(str2, this.f3628h);
            canvas.drawText(str2, f4 + 5.0f, max - ((max2 / 2.0f) - (this.f3638r.height() / 2)), this.f3628h);
            canvas.drawLine(f4, f5, f4, Math.max(f7, f9), this.f3627g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f3627g);
        }

        private void h(Canvas canvas, float f4, float f5) {
            float[] fArr = this.a;
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = fArr[fArr.length - 2];
            float f9 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot(f6 - f8, f7 - f9);
            float f10 = f8 - f6;
            float f11 = f9 - f7;
            float f12 = (((f4 - f6) * f10) + ((f5 - f7) * f11)) / (hypot * hypot);
            float f13 = f6 + (f10 * f12);
            float f14 = f7 + (f12 * f11);
            Path path = new Path();
            path.moveTo(f4, f5);
            path.lineTo(f13, f14);
            float hypot2 = (float) Math.hypot(f13 - f4, f14 - f5);
            String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
            l(str, this.f3628h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.f3638r.width() / 2), -20.0f, this.f3628h);
            canvas.drawLine(f4, f5, f13, f14, this.f3627g);
        }

        private void i(Canvas canvas, float f4, float f5, int i4, int i5) {
            String str = "" + (((int) ((((f4 - (i4 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i4)) + 0.5d)) / 100.0f);
            l(str, this.f3628h);
            canvas.drawText(str, ((f4 / 2.0f) - (this.f3638r.width() / 2)) + 0.0f, f5 - 20.0f, this.f3628h);
            canvas.drawLine(f4, f5, Math.min(0.0f, 1.0f), f5, this.f3627g);
            String str2 = "" + (((int) ((((f5 - (i5 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i5)) + 0.5d)) / 100.0f);
            l(str2, this.f3628h);
            canvas.drawText(str2, f4 + 5.0f, 0.0f - ((f5 / 2.0f) - (this.f3638r.height() / 2)), this.f3628h);
            canvas.drawLine(f4, f5, f4, Math.max(0.0f, 1.0f), this.f3627g);
        }

        private void j(Canvas canvas, m mVar) {
            this.f3624d.reset();
            for (int i4 = 0; i4 <= 50; i4++) {
                mVar.e(i4 / 50, this.f3630j, 0);
                Path path = this.f3624d;
                float[] fArr = this.f3630j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f3624d;
                float[] fArr2 = this.f3630j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f3624d;
                float[] fArr3 = this.f3630j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f3624d;
                float[] fArr4 = this.f3630j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f3624d.close();
            }
            this.f3625e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f3624d, this.f3625e);
            canvas.translate(-2.0f, -2.0f);
            this.f3625e.setColor(-65536);
            canvas.drawPath(this.f3624d, this.f3625e);
        }

        private void k(Canvas canvas, int i4, int i5, m mVar) {
            int i6;
            int i7;
            float f4;
            float f5;
            View view = mVar.f3782b;
            if (view != null) {
                i6 = view.getWidth();
                i7 = mVar.f3782b.getHeight();
            } else {
                i6 = 0;
                i7 = 0;
            }
            for (int i8 = 1; i8 < i5 - 1; i8++) {
                if (i4 != 4 || this.f3622b[i8 - 1] != 0) {
                    float[] fArr = this.f3623c;
                    int i9 = i8 * 2;
                    float f6 = fArr[i9];
                    float f7 = fArr[i9 + 1];
                    this.f3624d.reset();
                    this.f3624d.moveTo(f6, f7 + 10.0f);
                    this.f3624d.lineTo(f6 + 10.0f, f7);
                    this.f3624d.lineTo(f6, f7 - 10.0f);
                    this.f3624d.lineTo(f6 - 10.0f, f7);
                    this.f3624d.close();
                    int i10 = i8 - 1;
                    mVar.q(i10);
                    if (i4 == 4) {
                        int i11 = this.f3622b[i10];
                        if (i11 == 1) {
                            h(canvas, f6 - 0.0f, f7 - 0.0f);
                        } else if (i11 == 0) {
                            f(canvas, f6 - 0.0f, f7 - 0.0f);
                        } else if (i11 == 2) {
                            f4 = f7;
                            f5 = f6;
                            i(canvas, f6 - 0.0f, f7 - 0.0f, i6, i7);
                            canvas.drawPath(this.f3624d, this.f3629i);
                        }
                        f4 = f7;
                        f5 = f6;
                        canvas.drawPath(this.f3624d, this.f3629i);
                    } else {
                        f4 = f7;
                        f5 = f6;
                    }
                    if (i4 == 2) {
                        h(canvas, f5 - 0.0f, f4 - 0.0f);
                    }
                    if (i4 == 3) {
                        f(canvas, f5 - 0.0f, f4 - 0.0f);
                    }
                    if (i4 == 6) {
                        i(canvas, f5 - 0.0f, f4 - 0.0f, i6, i7);
                    }
                    canvas.drawPath(this.f3624d, this.f3629i);
                }
            }
            float[] fArr2 = this.a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f3626f);
                float[] fArr3 = this.a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f3626f);
            }
        }

        public void a(Canvas canvas, HashMap hashMap, int i4, int i5) {
            if (hashMap == null || hashMap.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i5 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.G) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f3628h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f3625e);
            }
            for (m mVar : hashMap.values()) {
                int m4 = mVar.m();
                if (i5 > 0 && m4 == 0) {
                    m4 = 1;
                }
                if (m4 != 0) {
                    this.f3637q = mVar.c(this.f3623c, this.f3622b);
                    if (m4 >= 1) {
                        int i6 = i4 / 16;
                        float[] fArr = this.a;
                        if (fArr == null || fArr.length != i6 * 2) {
                            this.a = new float[i6 * 2];
                            this.f3624d = new Path();
                        }
                        int i7 = this.f3640t;
                        canvas.translate(i7, i7);
                        this.f3625e.setColor(1996488704);
                        this.f3629i.setColor(1996488704);
                        this.f3626f.setColor(1996488704);
                        this.f3627g.setColor(1996488704);
                        mVar.d(this.a, i6);
                        b(canvas, m4, this.f3637q, mVar);
                        this.f3625e.setColor(-21965);
                        this.f3626f.setColor(-2067046);
                        this.f3629i.setColor(-2067046);
                        this.f3627g.setColor(-13391360);
                        int i8 = this.f3640t;
                        canvas.translate(-i8, -i8);
                        b(canvas, m4, this.f3637q, mVar);
                        if (m4 == 5) {
                            j(canvas, mVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void b(Canvas canvas, int i4, int i5, m mVar) {
            if (i4 == 4) {
                d(canvas);
            }
            if (i4 == 2) {
                g(canvas);
            }
            if (i4 == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i4, i5, mVar);
        }

        void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f3638r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e {
        androidx.constraintlayout.core.widgets.d a = new androidx.constraintlayout.core.widgets.d();

        /* renamed from: b, reason: collision with root package name */
        androidx.constraintlayout.core.widgets.d f3642b = new androidx.constraintlayout.core.widgets.d();

        /* renamed from: c, reason: collision with root package name */
        androidx.constraintlayout.widget.b f3643c = null;

        /* renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.b f3644d = null;

        /* renamed from: e, reason: collision with root package name */
        int f3645e;

        /* renamed from: f, reason: collision with root package name */
        int f3646f;

        e() {
        }

        private void b(int i4, int i5) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.F == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar = this.f3642b;
                androidx.constraintlayout.widget.b bVar = this.f3644d;
                motionLayout2.w(dVar, optimizationLevel, (bVar == null || bVar.f4167e == 0) ? i4 : i5, (bVar == null || bVar.f4167e == 0) ? i5 : i4);
                androidx.constraintlayout.widget.b bVar2 = this.f3643c;
                if (bVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                    int i6 = bVar2.f4167e;
                    int i7 = i6 == 0 ? i4 : i5;
                    if (i6 == 0) {
                        i4 = i5;
                    }
                    motionLayout3.w(dVar2, optimizationLevel, i7, i4);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.b bVar3 = this.f3643c;
            if (bVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                int i8 = bVar3.f4167e;
                motionLayout4.w(dVar3, optimizationLevel, i8 == 0 ? i4 : i5, i8 == 0 ? i5 : i4);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            androidx.constraintlayout.core.widgets.d dVar4 = this.f3642b;
            androidx.constraintlayout.widget.b bVar4 = this.f3644d;
            int i9 = (bVar4 == null || bVar4.f4167e == 0) ? i4 : i5;
            if (bVar4 == null || bVar4.f4167e == 0) {
                i4 = i5;
            }
            motionLayout5.w(dVar4, optimizationLevel, i9, i4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void j(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.b bVar) {
            SparseArray sparseArray = new SparseArray();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, dVar);
            sparseArray.put(MotionLayout.this.getId(), dVar);
            if (bVar != null && bVar.f4167e != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.w(this.f3642b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            Iterator it = dVar.w1().iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                constraintWidget.E0(true);
                sparseArray.put(((View) constraintWidget.u()).getId(), constraintWidget);
            }
            Iterator it2 = dVar.w1().iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) it2.next();
                View view = (View) constraintWidget2.u();
                bVar.l(view.getId(), layoutParams);
                constraintWidget2.p1(bVar.A(view.getId()));
                constraintWidget2.Q0(bVar.v(view.getId()));
                if (view instanceof ConstraintHelper) {
                    bVar.j((ConstraintHelper) view, constraintWidget2, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).w();
                    }
                }
                layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.d(false, view, constraintWidget2, layoutParams, sparseArray);
                if (bVar.z(view.getId()) == 1) {
                    constraintWidget2.o1(view.getVisibility());
                } else {
                    constraintWidget2.o1(bVar.y(view.getId()));
                }
            }
            Iterator it3 = dVar.w1().iterator();
            while (it3.hasNext()) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) it3.next();
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget3.u();
                    u.a aVar = (u.a) constraintWidget3;
                    constraintHelper.u(dVar, aVar, sparseArray);
                    ((androidx.constraintlayout.core.widgets.i) aVar).z1();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x00e9  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x013d A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                Method dump skipped, instructions count: 360
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.e.a():void");
        }

        void c(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.core.widgets.d dVar2) {
            ArrayList w1 = dVar.w1();
            HashMap hashMap = new HashMap();
            hashMap.put(dVar, dVar2);
            dVar2.w1().clear();
            dVar2.n(dVar, hashMap);
            Iterator it = w1.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                ConstraintWidget aVar = constraintWidget instanceof androidx.constraintlayout.core.widgets.a ? new androidx.constraintlayout.core.widgets.a() : constraintWidget instanceof androidx.constraintlayout.core.widgets.f ? new androidx.constraintlayout.core.widgets.f() : constraintWidget instanceof androidx.constraintlayout.core.widgets.e ? new androidx.constraintlayout.core.widgets.e() : constraintWidget instanceof androidx.constraintlayout.core.widgets.h ? new androidx.constraintlayout.core.widgets.h() : constraintWidget instanceof u.a ? new u.b() : new ConstraintWidget();
                dVar2.a(aVar);
                hashMap.put(constraintWidget, aVar);
            }
            Iterator it2 = w1.iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) it2.next();
                ((ConstraintWidget) hashMap.get(constraintWidget2)).n(constraintWidget2, hashMap);
            }
        }

        ConstraintWidget d(androidx.constraintlayout.core.widgets.d dVar, View view) {
            if (dVar.u() == view) {
                return dVar;
            }
            ArrayList w1 = dVar.w1();
            int size = w1.size();
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) w1.get(i4);
                if (constraintWidget.u() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        void e(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.b bVar, androidx.constraintlayout.widget.b bVar2) {
            this.f3643c = bVar;
            this.f3644d = bVar2;
            this.a = new androidx.constraintlayout.core.widgets.d();
            this.f3642b = new androidx.constraintlayout.core.widgets.d();
            this.a.b2(((ConstraintLayout) MotionLayout.this).f4058d.O1());
            this.f3642b.b2(((ConstraintLayout) MotionLayout.this).f4058d.O1());
            this.a.z1();
            this.f3642b.z1();
            c(((ConstraintLayout) MotionLayout.this).f4058d, this.a);
            c(((ConstraintLayout) MotionLayout.this).f4058d, this.f3642b);
            if (MotionLayout.this.O > 0.5d) {
                if (bVar != null) {
                    j(this.a, bVar);
                }
                j(this.f3642b, bVar2);
            } else {
                j(this.f3642b, bVar2);
                if (bVar != null) {
                    j(this.a, bVar);
                }
            }
            this.a.e2(MotionLayout.this.s());
            this.a.g2();
            this.f3642b.e2(MotionLayout.this.s());
            this.f3642b.g2();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar2.U0(dimensionBehaviour);
                    this.f3642b.U0(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar3.l1(dimensionBehaviour2);
                    this.f3642b.l1(dimensionBehaviour2);
                }
            }
        }

        public boolean f(int i4, int i5) {
            return (i4 == this.f3645e && i5 == this.f3646f) ? false : true;
        }

        public void g(int i4, int i5) {
            int mode = View.MeasureSpec.getMode(i4);
            int mode2 = View.MeasureSpec.getMode(i5);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.G0 = mode;
            motionLayout.H0 = mode2;
            b(i4, i5);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                b(i4, i5);
                MotionLayout.this.C0 = this.a.Y();
                MotionLayout.this.D0 = this.a.z();
                MotionLayout.this.E0 = this.f3642b.Y();
                MotionLayout.this.F0 = this.f3642b.z();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.B0 = (motionLayout2.C0 == motionLayout2.E0 && motionLayout2.D0 == motionLayout2.F0) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i6 = motionLayout3.C0;
            int i7 = motionLayout3.D0;
            int i8 = motionLayout3.G0;
            if (i8 == Integer.MIN_VALUE || i8 == 0) {
                i6 = (int) (i6 + (motionLayout3.I0 * (motionLayout3.E0 - i6)));
            }
            int i9 = i6;
            int i10 = motionLayout3.H0;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                i7 = (int) (i7 + (motionLayout3.I0 * (motionLayout3.F0 - i7)));
            }
            MotionLayout.this.v(i4, i5, i9, i7, this.a.W1() || this.f3642b.W1(), this.a.U1() || this.f3642b.U1());
        }

        public void h() {
            g(MotionLayout.this.H, MotionLayout.this.I);
            MotionLayout.this.C0();
        }

        public void i(int i4, int i5) {
            this.f3645e = i4;
            this.f3646f = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface f {
        void a(MotionEvent motionEvent);

        float b();

        float c();

        void d();

        void e(int i4);
    }

    /* loaded from: classes.dex */
    private static class g implements f {

        /* renamed from: b, reason: collision with root package name */
        private static g f3648b = new g();
        VelocityTracker a;

        private g() {
        }

        public static g f() {
            f3648b.a = VelocityTracker.obtain();
            return f3648b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void a(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float b() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float c() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void d() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void e(int i4) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h {
        float a = Float.NaN;

        /* renamed from: b, reason: collision with root package name */
        float f3649b = Float.NaN;

        /* renamed from: c, reason: collision with root package name */
        int f3650c = -1;

        /* renamed from: d, reason: collision with root package name */
        int f3651d = -1;

        /* renamed from: e, reason: collision with root package name */
        final String f3652e = "motion.progress";

        /* renamed from: f, reason: collision with root package name */
        final String f3653f = "motion.velocity";

        /* renamed from: g, reason: collision with root package name */
        final String f3654g = "motion.StartState";

        /* renamed from: h, reason: collision with root package name */
        final String f3655h = "motion.EndState";

        h() {
        }

        void a() {
            int i4 = this.f3650c;
            if (i4 != -1 || this.f3651d != -1) {
                if (i4 == -1) {
                    MotionLayout.this.I0(this.f3651d);
                } else {
                    int i5 = this.f3651d;
                    if (i5 == -1) {
                        MotionLayout.this.A0(i4, -1, -1);
                    } else {
                        MotionLayout.this.B0(i4, i5);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f3649b)) {
                if (Float.isNaN(this.a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.a);
            } else {
                MotionLayout.this.z0(this.a, this.f3649b);
                this.a = Float.NaN;
                this.f3649b = Float.NaN;
                this.f3650c = -1;
                this.f3651d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.a);
            bundle.putFloat("motion.velocity", this.f3649b);
            bundle.putInt("motion.StartState", this.f3650c);
            bundle.putInt("motion.EndState", this.f3651d);
            return bundle;
        }

        public void c() {
            this.f3651d = MotionLayout.this.G;
            this.f3650c = MotionLayout.this.E;
            this.f3649b = MotionLayout.this.getVelocity();
            this.a = MotionLayout.this.getProgress();
        }

        public void d(int i4) {
            this.f3651d = i4;
        }

        public void e(float f4) {
            this.a = f4;
        }

        public void f(int i4) {
            this.f3650c = i4;
        }

        public void g(Bundle bundle) {
            this.a = bundle.getFloat("motion.progress");
            this.f3649b = bundle.getFloat("motion.velocity");
            this.f3650c = bundle.getInt("motion.StartState");
            this.f3651d = bundle.getInt("motion.EndState");
        }

        public void h(float f4) {
            this.f3649b = f4;
        }
    }

    /* loaded from: classes.dex */
    public interface i {
        void a(MotionLayout motionLayout, int i4, int i5, float f4);

        void b(MotionLayout motionLayout, int i4);

        void c(MotionLayout motionLayout, int i4, int i5);

        void d(MotionLayout motionLayout, int i4, boolean z4, float f4);
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = null;
        this.D = 0.0f;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.H = 0;
        this.I = 0;
        this.J = true;
        this.K = new HashMap();
        this.L = 0L;
        this.M = 1.0f;
        this.N = 0.0f;
        this.O = 0.0f;
        this.Q = 0.0f;
        this.S = false;
        this.T = false;
        this.f3582a0 = 0;
        this.f3586c0 = false;
        this.f3588d0 = new w.b();
        this.f3590e0 = new c();
        this.f3592g0 = true;
        this.f3597l0 = false;
        this.f3602q0 = false;
        this.r0 = null;
        this.f3603s0 = null;
        this.f3604t0 = null;
        this.f3605u0 = null;
        this.f3606v0 = 0;
        this.f3607w0 = -1L;
        this.f3608x0 = 0.0f;
        this.f3609y0 = 0;
        this.f3610z0 = 0.0f;
        this.A0 = false;
        this.B0 = false;
        this.J0 = new s.d();
        this.K0 = false;
        this.M0 = null;
        this.N0 = null;
        this.O0 = 0;
        this.P0 = false;
        this.Q0 = 0;
        this.R0 = new HashMap();
        this.V0 = new Rect();
        this.W0 = false;
        this.X0 = TransitionState.UNDEFINED;
        this.Y0 = new e();
        this.Z0 = false;
        this.f3583a1 = new RectF();
        this.f3585b1 = null;
        this.f3587c1 = null;
        this.f3589d1 = new ArrayList();
        t0(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.C = null;
        this.D = 0.0f;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.H = 0;
        this.I = 0;
        this.J = true;
        this.K = new HashMap();
        this.L = 0L;
        this.M = 1.0f;
        this.N = 0.0f;
        this.O = 0.0f;
        this.Q = 0.0f;
        this.S = false;
        this.T = false;
        this.f3582a0 = 0;
        this.f3586c0 = false;
        this.f3588d0 = new w.b();
        this.f3590e0 = new c();
        this.f3592g0 = true;
        this.f3597l0 = false;
        this.f3602q0 = false;
        this.r0 = null;
        this.f3603s0 = null;
        this.f3604t0 = null;
        this.f3605u0 = null;
        this.f3606v0 = 0;
        this.f3607w0 = -1L;
        this.f3608x0 = 0.0f;
        this.f3609y0 = 0;
        this.f3610z0 = 0.0f;
        this.A0 = false;
        this.B0 = false;
        this.J0 = new s.d();
        this.K0 = false;
        this.M0 = null;
        this.N0 = null;
        this.O0 = 0;
        this.P0 = false;
        this.Q0 = 0;
        this.R0 = new HashMap();
        this.V0 = new Rect();
        this.W0 = false;
        this.X0 = TransitionState.UNDEFINED;
        this.Y0 = new e();
        this.Z0 = false;
        this.f3583a1 = new RectF();
        this.f3585b1 = null;
        this.f3587c1 = null;
        this.f3589d1 = new ArrayList();
        t0(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        int childCount = getChildCount();
        this.Y0.a();
        this.S = true;
        SparseArray sparseArray = new SparseArray();
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            sparseArray.put(childAt.getId(), (m) this.K.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int j2 = this.A.j();
        if (j2 != -1) {
            for (int i6 = 0; i6 < childCount; i6++) {
                m mVar = (m) this.K.get(getChildAt(i6));
                if (mVar != null) {
                    mVar.D(j2);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.K.size()];
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            m mVar2 = (m) this.K.get(getChildAt(i8));
            if (mVar2.h() != -1) {
                sparseBooleanArray.put(mVar2.h(), true);
                iArr[i7] = mVar2.h();
                i7++;
            }
        }
        if (this.f3604t0 != null) {
            for (int i9 = 0; i9 < i7; i9++) {
                m mVar3 = (m) this.K.get(findViewById(iArr[i9]));
                if (mVar3 != null) {
                    this.A.t(mVar3);
                }
            }
            Iterator it = this.f3604t0.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).D(this, this.K);
            }
            for (int i10 = 0; i10 < i7; i10++) {
                m mVar4 = (m) this.K.get(findViewById(iArr[i10]));
                if (mVar4 != null) {
                    mVar4.I(width, height, this.M, getNanoTime());
                }
            }
        } else {
            for (int i11 = 0; i11 < i7; i11++) {
                m mVar5 = (m) this.K.get(findViewById(iArr[i11]));
                if (mVar5 != null) {
                    this.A.t(mVar5);
                    mVar5.I(width, height, this.M, getNanoTime());
                }
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            m mVar6 = (m) this.K.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && mVar6 != null) {
                this.A.t(mVar6);
                mVar6.I(width, height, this.M, getNanoTime());
            }
        }
        float E = this.A.E();
        if (E != 0.0f) {
            boolean z4 = ((double) E) < 0.0d;
            float abs = Math.abs(E);
            float f4 = -3.4028235E38f;
            float f5 = Float.MAX_VALUE;
            float f6 = -3.4028235E38f;
            float f7 = Float.MAX_VALUE;
            for (int i13 = 0; i13 < childCount; i13++) {
                m mVar7 = (m) this.K.get(getChildAt(i13));
                if (!Float.isNaN(mVar7.f3793m)) {
                    for (int i14 = 0; i14 < childCount; i14++) {
                        m mVar8 = (m) this.K.get(getChildAt(i14));
                        if (!Float.isNaN(mVar8.f3793m)) {
                            f5 = Math.min(f5, mVar8.f3793m);
                            f4 = Math.max(f4, mVar8.f3793m);
                        }
                    }
                    while (i4 < childCount) {
                        m mVar9 = (m) this.K.get(getChildAt(i4));
                        if (!Float.isNaN(mVar9.f3793m)) {
                            mVar9.f3795o = 1.0f / (1.0f - abs);
                            if (z4) {
                                mVar9.f3794n = abs - (((f4 - mVar9.f3793m) / (f4 - f5)) * abs);
                            } else {
                                mVar9.f3794n = abs - (((mVar9.f3793m - f5) * abs) / (f4 - f5));
                            }
                        }
                        i4++;
                    }
                    return;
                }
                float n4 = mVar7.n();
                float o2 = mVar7.o();
                float f8 = z4 ? o2 - n4 : o2 + n4;
                f7 = Math.min(f7, f8);
                f6 = Math.max(f6, f8);
            }
            while (i4 < childCount) {
                m mVar10 = (m) this.K.get(getChildAt(i4));
                float n5 = mVar10.n();
                float o4 = mVar10.o();
                float f9 = z4 ? o4 - n5 : o4 + n5;
                mVar10.f3795o = 1.0f / (1.0f - abs);
                mVar10.f3794n = abs - (((f9 - f7) * abs) / (f6 - f7));
                i4++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect D0(ConstraintWidget constraintWidget) {
        this.V0.top = constraintWidget.a0();
        this.V0.left = constraintWidget.Z();
        Rect rect = this.V0;
        int Y = constraintWidget.Y();
        Rect rect2 = this.V0;
        rect.right = Y + rect2.left;
        int z4 = constraintWidget.z();
        Rect rect3 = this.V0;
        rect2.bottom = z4 + rect3.top;
        return rect3;
    }

    private static boolean O0(float f4, float f5, float f6) {
        if (f4 > 0.0f) {
            float f7 = f4 / f6;
            return f5 + ((f4 * f7) - (((f6 * f7) * f7) / 2.0f)) > 1.0f;
        }
        float f8 = (-f4) / f6;
        return f5 + ((f4 * f8) + (((f6 * f8) * f8) / 2.0f)) < 0.0f;
    }

    private boolean b0(View view, MotionEvent motionEvent, float f4, float f5) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f4, f5);
            boolean onTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f4, -f5);
            return onTouchEvent;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(f4, f5);
        if (this.f3587c1 == null) {
            this.f3587c1 = new Matrix();
        }
        matrix.invert(this.f3587c1);
        obtain.transform(this.f3587c1);
        boolean onTouchEvent2 = view.onTouchEvent(obtain);
        obtain.recycle();
        return onTouchEvent2;
    }

    private void c0() {
        p pVar = this.A;
        if (pVar == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int F = pVar.F();
        p pVar2 = this.A;
        d0(F, pVar2.l(pVar2.F()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator it = this.A.o().iterator();
        while (it.hasNext()) {
            p.b bVar = (p.b) it.next();
            if (bVar == this.A.f3828c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            e0(bVar);
            int A = bVar.A();
            int y4 = bVar.y();
            String c2 = androidx.constraintlayout.motion.widget.a.c(getContext(), A);
            String c4 = androidx.constraintlayout.motion.widget.a.c(getContext(), y4);
            if (sparseIntArray.get(A) == y4) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + c2 + "->" + c4);
            }
            if (sparseIntArray2.get(y4) == A) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + c2 + "->" + c4);
            }
            sparseIntArray.put(A, y4);
            sparseIntArray2.put(y4, A);
            if (this.A.l(A) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + c2);
            }
            if (this.A.l(y4) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + c2);
            }
        }
    }

    private void d0(int i4, androidx.constraintlayout.widget.b bVar) {
        String c2 = androidx.constraintlayout.motion.widget.a.c(getContext(), i4);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            if (id == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (bVar.u(id) == null) {
                Log.w("MotionLayout", "CHECK: " + c2 + " NO CONSTRAINTS for " + androidx.constraintlayout.motion.widget.a.d(childAt));
            }
        }
        int[] w2 = bVar.w();
        for (int i6 = 0; i6 < w2.length; i6++) {
            int i7 = w2[i6];
            String c4 = androidx.constraintlayout.motion.widget.a.c(getContext(), i7);
            if (findViewById(w2[i6]) == null) {
                Log.w("MotionLayout", "CHECK: " + c2 + " NO View matches id " + c4);
            }
            if (bVar.v(i7) == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + "(" + c4 + ") no LAYOUT_HEIGHT");
            }
            if (bVar.A(i7) == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + "(" + c4 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    private void e0(p.b bVar) {
        if (bVar.A() == bVar.y()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    private void f0() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            m mVar = (m) this.K.get(childAt);
            if (mVar != null) {
                mVar.E(childAt);
            }
        }
    }

    private void i0() {
        boolean z4;
        float signum = Math.signum(this.Q - this.O);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.B;
        float f4 = this.O + (!(interpolator instanceof w.b) ? ((((float) (nanoTime - this.P)) * signum) * 1.0E-9f) / this.M : 0.0f);
        if (this.R) {
            f4 = this.Q;
        }
        if ((signum <= 0.0f || f4 < this.Q) && (signum > 0.0f || f4 > this.Q)) {
            z4 = false;
        } else {
            f4 = this.Q;
            z4 = true;
        }
        if (interpolator != null && !z4) {
            f4 = this.f3586c0 ? interpolator.getInterpolation(((float) (nanoTime - this.L)) * 1.0E-9f) : interpolator.getInterpolation(f4);
        }
        if ((signum > 0.0f && f4 >= this.Q) || (signum <= 0.0f && f4 <= this.Q)) {
            f4 = this.Q;
        }
        this.I0 = f4;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.C;
        if (interpolator2 != null) {
            f4 = interpolator2.getInterpolation(f4);
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            m mVar = (m) this.K.get(childAt);
            if (mVar != null) {
                mVar.x(childAt, f4, nanoTime2, this.J0);
            }
        }
        if (this.B0) {
            requestLayout();
        }
    }

    private void j0() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.U == null && ((copyOnWriteArrayList = this.f3605u0) == null || copyOnWriteArrayList.isEmpty())) || this.f3610z0 == this.N) {
            return;
        }
        if (this.f3609y0 != -1) {
            l0();
            this.A0 = true;
        }
        this.f3609y0 = -1;
        float f4 = this.N;
        this.f3610z0 = f4;
        i iVar = this.U;
        if (iVar != null) {
            iVar.a(this, this.E, this.G, f4);
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.f3605u0;
        if (copyOnWriteArrayList2 != null) {
            Iterator it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a(this, this.E, this.G, this.N);
            }
        }
        this.A0 = true;
    }

    private void l0() {
        i iVar = this.U;
        if (iVar != null) {
            iVar.c(this, this.E, this.G);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f3605u0;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((i) it.next()).c(this, this.E, this.G);
            }
        }
    }

    private boolean s0(float f4, float f5, View view, MotionEvent motionEvent) {
        boolean z4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (s0((r3.getLeft() + f4) - view.getScrollX(), (r3.getTop() + f5) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z4 = true;
                    break;
                }
            }
        }
        z4 = false;
        if (!z4) {
            this.f3583a1.set(f4, f5, (view.getRight() + f4) - view.getLeft(), (view.getBottom() + f5) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.f3583a1.contains(motionEvent.getX(), motionEvent.getY())) && b0(view, motionEvent, -f4, -f5)) {
                return true;
            }
        }
        return z4;
    }

    private void t0(AttributeSet attributeSet) {
        p pVar;
        f3581e1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.O9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z4 = true;
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == androidx.constraintlayout.widget.e.R9) {
                    this.A = new p(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == androidx.constraintlayout.widget.e.Q9) {
                    this.F = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == androidx.constraintlayout.widget.e.T9) {
                    this.Q = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.S = true;
                } else if (index == androidx.constraintlayout.widget.e.P9) {
                    z4 = obtainStyledAttributes.getBoolean(index, z4);
                } else if (index == androidx.constraintlayout.widget.e.U9) {
                    if (this.f3582a0 == 0) {
                        this.f3582a0 = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == androidx.constraintlayout.widget.e.S9) {
                    this.f3582a0 = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.A == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z4) {
                this.A = null;
            }
        }
        if (this.f3582a0 != 0) {
            c0();
        }
        if (this.F != -1 || (pVar = this.A) == null) {
            return;
        }
        this.F = pVar.F();
        this.E = this.A.F();
        this.G = this.A.q();
    }

    private void x0() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.U == null && ((copyOnWriteArrayList = this.f3605u0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.A0 = false;
        Iterator it = this.f3589d1.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            i iVar = this.U;
            if (iVar != null) {
                iVar.b(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f3605u0;
            if (copyOnWriteArrayList2 != null) {
                Iterator it2 = copyOnWriteArrayList2.iterator();
                while (it2.hasNext()) {
                    ((i) it2.next()).b(this, num.intValue());
                }
            }
        }
        this.f3589d1.clear();
    }

    public void A0(int i4, int i5, int i6) {
        setState(TransitionState.SETUP);
        this.F = i4;
        this.E = -1;
        this.G = -1;
        androidx.constraintlayout.widget.a aVar = this.f4066l;
        if (aVar != null) {
            aVar.d(i4, i5, i6);
            return;
        }
        p pVar = this.A;
        if (pVar != null) {
            pVar.l(i4).i(this);
        }
    }

    public void B0(int i4, int i5) {
        if (!isAttachedToWindow()) {
            if (this.L0 == null) {
                this.L0 = new h();
            }
            this.L0.f(i4);
            this.L0.d(i5);
            return;
        }
        p pVar = this.A;
        if (pVar != null) {
            this.E = i4;
            this.G = i5;
            pVar.X(i4, i5);
            this.Y0.e(this.f4058d, this.A.l(i4), this.A.l(i5));
            y0();
            this.O = 0.0f;
            H0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r10 != 7) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void E0(int r10, float r11, float r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.E0(int, float, float):void");
    }

    public void F0() {
        Z(1.0f);
        this.M0 = null;
    }

    public void G0(Runnable runnable) {
        Z(1.0f);
        this.M0 = runnable;
    }

    public void H0() {
        Z(0.0f);
    }

    public void I0(int i4) {
        if (isAttachedToWindow()) {
            J0(i4, -1, -1);
            return;
        }
        if (this.L0 == null) {
            this.L0 = new h();
        }
        this.L0.d(i4);
    }

    public void J0(int i4, int i5, int i6) {
        K0(i4, i5, i6, -1);
    }

    public void K0(int i4, int i5, int i6, int i7) {
        androidx.constraintlayout.widget.g gVar;
        int a3;
        p pVar = this.A;
        if (pVar != null && (gVar = pVar.f3827b) != null && (a3 = gVar.a(this.F, i4, i5, i6)) != -1) {
            i4 = a3;
        }
        int i8 = this.F;
        if (i8 == i4) {
            return;
        }
        if (this.E == i4) {
            Z(0.0f);
            if (i7 > 0) {
                this.M = i7 / 1000.0f;
                return;
            }
            return;
        }
        if (this.G == i4) {
            Z(1.0f);
            if (i7 > 0) {
                this.M = i7 / 1000.0f;
                return;
            }
            return;
        }
        this.G = i4;
        if (i8 != -1) {
            B0(i8, i4);
            Z(1.0f);
            this.O = 0.0f;
            F0();
            if (i7 > 0) {
                this.M = i7 / 1000.0f;
                return;
            }
            return;
        }
        this.f3586c0 = false;
        this.Q = 1.0f;
        this.N = 0.0f;
        this.O = 0.0f;
        this.P = getNanoTime();
        this.L = getNanoTime();
        this.R = false;
        this.B = null;
        if (i7 == -1) {
            this.M = this.A.p() / 1000.0f;
        }
        this.E = -1;
        this.A.X(-1, this.G);
        SparseArray sparseArray = new SparseArray();
        if (i7 == 0) {
            this.M = this.A.p() / 1000.0f;
        } else if (i7 > 0) {
            this.M = i7 / 1000.0f;
        }
        int childCount = getChildCount();
        this.K.clear();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            this.K.put(childAt, new m(childAt));
            sparseArray.put(childAt.getId(), (m) this.K.get(childAt));
        }
        this.S = true;
        this.Y0.e(this.f4058d, null, this.A.l(i4));
        y0();
        this.Y0.a();
        f0();
        int width = getWidth();
        int height = getHeight();
        if (this.f3604t0 != null) {
            for (int i10 = 0; i10 < childCount; i10++) {
                m mVar = (m) this.K.get(getChildAt(i10));
                if (mVar != null) {
                    this.A.t(mVar);
                }
            }
            Iterator it = this.f3604t0.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).D(this, this.K);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                m mVar2 = (m) this.K.get(getChildAt(i11));
                if (mVar2 != null) {
                    mVar2.I(width, height, this.M, getNanoTime());
                }
            }
        } else {
            for (int i12 = 0; i12 < childCount; i12++) {
                m mVar3 = (m) this.K.get(getChildAt(i12));
                if (mVar3 != null) {
                    this.A.t(mVar3);
                    mVar3.I(width, height, this.M, getNanoTime());
                }
            }
        }
        float E = this.A.E();
        if (E != 0.0f) {
            float f4 = Float.MAX_VALUE;
            float f5 = -3.4028235E38f;
            for (int i13 = 0; i13 < childCount; i13++) {
                m mVar4 = (m) this.K.get(getChildAt(i13));
                float o2 = mVar4.o() + mVar4.n();
                f4 = Math.min(f4, o2);
                f5 = Math.max(f5, o2);
            }
            for (int i14 = 0; i14 < childCount; i14++) {
                m mVar5 = (m) this.K.get(getChildAt(i14));
                float n4 = mVar5.n();
                float o4 = mVar5.o();
                mVar5.f3795o = 1.0f / (1.0f - E);
                mVar5.f3794n = E - ((((n4 + o4) - f4) * E) / (f5 - f4));
            }
        }
        this.N = 0.0f;
        this.O = 0.0f;
        this.S = true;
        invalidate();
    }

    public void L0() {
        this.Y0.e(this.f4058d, this.A.l(this.E), this.A.l(this.G));
        y0();
    }

    public void M0(int i4, androidx.constraintlayout.widget.b bVar) {
        p pVar = this.A;
        if (pVar != null) {
            pVar.U(i4, bVar);
        }
        L0();
        if (this.F == i4) {
            bVar.i(this);
        }
    }

    public void N0(int i4, View... viewArr) {
        p pVar = this.A;
        if (pVar != null) {
            pVar.c0(i4, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    void Z(float f4) {
        if (this.A == null) {
            return;
        }
        float f5 = this.O;
        float f6 = this.N;
        if (f5 != f6 && this.R) {
            this.O = f6;
        }
        float f7 = this.O;
        if (f7 == f4) {
            return;
        }
        this.f3586c0 = false;
        this.Q = f4;
        this.M = r0.p() / 1000.0f;
        setProgress(this.Q);
        this.B = null;
        this.C = this.A.s();
        this.R = false;
        this.L = getNanoTime();
        this.S = true;
        this.N = f7;
        this.O = f7;
        invalidate();
    }

    public boolean a0(int i4, m mVar) {
        p pVar = this.A;
        if (pVar != null) {
            return pVar.g(i4, mVar);
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        t tVar;
        ArrayList arrayList = this.f3604t0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).C(canvas);
            }
        }
        h0(false);
        p pVar = this.A;
        if (pVar != null && (tVar = pVar.f3843r) != null) {
            tVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.A == null) {
            return;
        }
        if ((this.f3582a0 & 1) == 1 && !isInEditMode()) {
            this.f3606v0++;
            long nanoTime = getNanoTime();
            long j2 = this.f3607w0;
            if (j2 != -1) {
                if (nanoTime - j2 > 200000000) {
                    this.f3608x0 = ((int) ((this.f3606v0 / (((float) r5) * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f3606v0 = 0;
                    this.f3607w0 = nanoTime;
                }
            } else {
                this.f3607w0 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.f3608x0 + " fps " + androidx.constraintlayout.motion.widget.a.e(this, this.E) + " -> ";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(androidx.constraintlayout.motion.widget.a.e(this, this.G));
            sb.append(" (progress: ");
            sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb.append(" ) state=");
            int i4 = this.F;
            sb.append(i4 == -1 ? "undefined" : androidx.constraintlayout.motion.widget.a.e(this, i4));
            String sb2 = sb.toString();
            paint.setColor(-16777216);
            canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
        }
        if (this.f3582a0 > 1) {
            if (this.f3584b0 == null) {
                this.f3584b0 = new d();
            }
            this.f3584b0.a(canvas, this.K, this.A.p(), this.f3582a0);
        }
        ArrayList arrayList2 = this.f3604t0;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).B(canvas);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g0(boolean z4) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            m mVar = (m) this.K.get(getChildAt(i4));
            if (mVar != null) {
                mVar.f(z4);
            }
        }
    }

    public int[] getConstraintSetIds() {
        p pVar = this.A;
        if (pVar == null) {
            return null;
        }
        return pVar.n();
    }

    public int getCurrentState() {
        return this.F;
    }

    public ArrayList<p.b> getDefinedTransitions() {
        p pVar = this.A;
        if (pVar == null) {
            return null;
        }
        return pVar.o();
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.f3591f0 == null) {
            this.f3591f0 = new androidx.constraintlayout.motion.widget.b(this);
        }
        return this.f3591f0;
    }

    public int getEndState() {
        return this.G;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.O;
    }

    public p getScene() {
        return this.A;
    }

    public int getStartState() {
        return this.E;
    }

    public float getTargetPosition() {
        return this.Q;
    }

    public Bundle getTransitionState() {
        if (this.L0 == null) {
            this.L0 = new h();
        }
        this.L0.c();
        return this.L0.b();
    }

    public long getTransitionTimeMs() {
        if (this.A != null) {
            this.M = r0.p() / 1000.0f;
        }
        return this.M * 1000.0f;
    }

    public float getVelocity() {
        return this.D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h0(boolean r23) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.h0(boolean):void");
    }

    @Override // androidx.core.view.e0
    public void i(View view, View view2, int i4, int i5) {
        this.f3600o0 = getNanoTime();
        this.f3601p0 = 0.0f;
        this.f3598m0 = 0.0f;
        this.f3599n0 = 0.0f;
    }

    @Override // androidx.core.view.e0
    public void j(View view, int i4) {
        p pVar = this.A;
        if (pVar != null) {
            float f4 = this.f3601p0;
            if (f4 == 0.0f) {
                return;
            }
            pVar.Q(this.f3598m0 / f4, this.f3599n0 / f4);
        }
    }

    @Override // androidx.core.view.e0
    public void k(View view, int i4, int i5, int[] iArr, int i6) {
        p.b bVar;
        q B;
        int q4;
        p pVar = this.A;
        if (pVar == null || (bVar = pVar.f3828c) == null || !bVar.C()) {
            return;
        }
        int i7 = -1;
        if (!bVar.C() || (B = bVar.B()) == null || (q4 = B.q()) == -1 || view.getId() == q4) {
            if (pVar.w()) {
                q B2 = bVar.B();
                if (B2 != null && (B2.e() & 4) != 0) {
                    i7 = i5;
                }
                float f4 = this.N;
                if ((f4 == 1.0f || f4 == 0.0f) && view.canScrollVertically(i7)) {
                    return;
                }
            }
            if (bVar.B() != null && (bVar.B().e() & 1) != 0) {
                float x4 = pVar.x(i4, i5);
                float f5 = this.O;
                if ((f5 <= 0.0f && x4 < 0.0f) || (f5 >= 1.0f && x4 > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new a(view));
                    return;
                }
            }
            float f6 = this.N;
            long nanoTime = getNanoTime();
            float f7 = i4;
            this.f3598m0 = f7;
            float f8 = i5;
            this.f3599n0 = f8;
            this.f3601p0 = (float) ((nanoTime - this.f3600o0) * 1.0E-9d);
            this.f3600o0 = nanoTime;
            pVar.P(f7, f8);
            if (f6 != this.N) {
                iArr[0] = i4;
                iArr[1] = i5;
            }
            h0(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f3597l0 = true;
        }
    }

    protected void k0() {
        int i4;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.U != null || ((copyOnWriteArrayList = this.f3605u0) != null && !copyOnWriteArrayList.isEmpty())) && this.f3609y0 == -1) {
            this.f3609y0 = this.F;
            if (this.f3589d1.isEmpty()) {
                i4 = -1;
            } else {
                ArrayList arrayList = this.f3589d1;
                i4 = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            int i5 = this.F;
            if (i4 != i5 && i5 != -1) {
                this.f3589d1.add(Integer.valueOf(i5));
            }
        }
        x0();
        Runnable runnable = this.M0;
        if (runnable != null) {
            runnable.run();
            this.M0 = null;
        }
        int[] iArr = this.N0;
        if (iArr == null || this.O0 <= 0) {
            return;
        }
        I0(iArr[0]);
        int[] iArr2 = this.N0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.O0--;
    }

    @Override // androidx.core.view.f0
    public void m(View view, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
        if (this.f3597l0 || i4 != 0 || i5 != 0) {
            iArr[0] = iArr[0] + i6;
            iArr[1] = iArr[1] + i7;
        }
        this.f3597l0 = false;
    }

    public void m0(int i4, boolean z4, float f4) {
        i iVar = this.U;
        if (iVar != null) {
            iVar.d(this, i4, z4, f4);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f3605u0;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((i) it.next()).d(this, i4, z4, f4);
            }
        }
    }

    @Override // androidx.core.view.e0
    public void n(View view, int i4, int i5, int i6, int i7, int i8) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n0(int i4, float f4, float f5, float f6, float[] fArr) {
        String resourceName;
        HashMap hashMap = this.K;
        View p4 = p(i4);
        m mVar = (m) hashMap.get(p4);
        if (mVar != null) {
            mVar.l(f4, f5, f6, fArr);
            float y4 = p4.getY();
            this.V = f4;
            this.W = y4;
            return;
        }
        if (p4 == null) {
            resourceName = "" + i4;
        } else {
            resourceName = p4.getContext().getResources().getResourceName(i4);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    @Override // androidx.core.view.e0
    public boolean o(View view, View view2, int i4, int i5) {
        p.b bVar;
        p pVar = this.A;
        return (pVar == null || (bVar = pVar.f3828c) == null || bVar.B() == null || (this.A.f3828c.B().e() & 2) != 0) ? false : true;
    }

    public androidx.constraintlayout.widget.b o0(int i4) {
        p pVar = this.A;
        if (pVar == null) {
            return null;
        }
        return pVar.l(i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        p.b bVar;
        int i4;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.U0 = display.getRotation();
        }
        p pVar = this.A;
        if (pVar != null && (i4 = this.F) != -1) {
            androidx.constraintlayout.widget.b l4 = pVar.l(i4);
            this.A.T(this);
            ArrayList arrayList = this.f3604t0;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MotionHelper) it.next()).A(this);
                }
            }
            if (l4 != null) {
                l4.i(this);
            }
            this.E = this.F;
        }
        w0();
        h hVar = this.L0;
        if (hVar != null) {
            if (this.W0) {
                post(new b());
                return;
            } else {
                hVar.a();
                return;
            }
        }
        p pVar2 = this.A;
        if (pVar2 == null || (bVar = pVar2.f3828c) == null || bVar.x() != 4) {
            return;
        }
        F0();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        q B;
        int q4;
        RectF p4;
        p pVar = this.A;
        if (pVar != null && this.J) {
            t tVar = pVar.f3843r;
            if (tVar != null) {
                tVar.h(motionEvent);
            }
            p.b bVar = this.A.f3828c;
            if (bVar != null && bVar.C() && (B = bVar.B()) != null && ((motionEvent.getAction() != 0 || (p4 = B.p(this, new RectF())) == null || p4.contains(motionEvent.getX(), motionEvent.getY())) && (q4 = B.q()) != -1)) {
                View view = this.f3585b1;
                if (view == null || view.getId() != q4) {
                    this.f3585b1 = findViewById(q4);
                }
                if (this.f3585b1 != null) {
                    this.f3583a1.set(r0.getLeft(), this.f3585b1.getTop(), this.f3585b1.getRight(), this.f3585b1.getBottom());
                    if (this.f3583a1.contains(motionEvent.getX(), motionEvent.getY()) && !s0(this.f3585b1.getLeft(), this.f3585b1.getTop(), this.f3585b1, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        this.K0 = true;
        try {
            if (this.A == null) {
                super.onLayout(z4, i4, i5, i6, i7);
                return;
            }
            int i8 = i6 - i4;
            int i9 = i7 - i5;
            if (this.f3595j0 != i8 || this.f3596k0 != i9) {
                y0();
                h0(true);
            }
            this.f3595j0 = i8;
            this.f3596k0 = i9;
            this.f3593h0 = i8;
            this.f3594i0 = i9;
        } finally {
            this.K0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i4, int i5) {
        if (this.A == null) {
            super.onMeasure(i4, i5);
            return;
        }
        boolean z4 = false;
        boolean z5 = (this.H == i4 && this.I == i5) ? false : true;
        if (this.Z0) {
            this.Z0 = false;
            w0();
            x0();
            z5 = true;
        }
        if (this.f4063i) {
            z5 = true;
        }
        this.H = i4;
        this.I = i5;
        int F = this.A.F();
        int q4 = this.A.q();
        if ((z5 || this.Y0.f(F, q4)) && this.E != -1) {
            super.onMeasure(i4, i5);
            this.Y0.e(this.f4058d, this.A.l(F), this.A.l(q4));
            this.Y0.h();
            this.Y0.i(F, q4);
        } else {
            if (z5) {
                super.onMeasure(i4, i5);
            }
            z4 = true;
        }
        if (this.B0 || z4) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int Y = this.f4058d.Y() + getPaddingLeft() + getPaddingRight();
            int z6 = this.f4058d.z() + paddingTop;
            int i6 = this.G0;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                Y = (int) (this.C0 + (this.I0 * (this.E0 - r8)));
                requestLayout();
            }
            int i7 = this.H0;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                z6 = (int) (this.D0 + (this.I0 * (this.F0 - r8)));
                requestLayout();
            }
            setMeasuredDimension(Y, z6);
        }
        i0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f4, float f5, boolean z4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f4, float f5) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i4) {
        p pVar = this.A;
        if (pVar != null) {
            pVar.W(s());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p pVar = this.A;
        if (pVar == null || !this.J || !pVar.b0()) {
            return super.onTouchEvent(motionEvent);
        }
        p.b bVar = this.A.f3828c;
        if (bVar != null && !bVar.C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.A.R(motionEvent, getCurrentState(), this);
        if (this.A.f3828c.D(4)) {
            return this.A.f3828c.B().r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f3605u0 == null) {
                this.f3605u0 = new CopyOnWriteArrayList();
            }
            this.f3605u0.add(motionHelper);
            if (motionHelper.z()) {
                if (this.r0 == null) {
                    this.r0 = new ArrayList();
                }
                this.r0.add(motionHelper);
            }
            if (motionHelper.y()) {
                if (this.f3603s0 == null) {
                    this.f3603s0 = new ArrayList();
                }
                this.f3603s0.add(motionHelper);
            }
            if (motionHelper.x()) {
                if (this.f3604t0 == null) {
                    this.f3604t0 = new ArrayList();
                }
                this.f3604t0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.r0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.f3603s0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m p0(int i4) {
        return (m) this.K.get(findViewById(i4));
    }

    public p.b q0(int i4) {
        return this.A.G(i4);
    }

    public void r0(View view, float f4, float f5, float[] fArr, int i4) {
        float f6;
        float f7 = this.D;
        float f8 = this.O;
        if (this.B != null) {
            float signum = Math.signum(this.Q - f8);
            float interpolation = this.B.getInterpolation(this.O + 1.0E-5f);
            f6 = this.B.getInterpolation(this.O);
            f7 = (signum * ((interpolation - f6) / 1.0E-5f)) / this.M;
        } else {
            f6 = f8;
        }
        Interpolator interpolator = this.B;
        if (interpolator instanceof n) {
            f7 = ((n) interpolator).a();
        }
        m mVar = (m) this.K.get(view);
        if ((i4 & 1) == 0) {
            mVar.r(f6, view.getWidth(), view.getHeight(), f4, f5, fArr);
        } else {
            mVar.l(f6, f4, f5, fArr);
        }
        if (i4 < 2) {
            fArr[0] = fArr[0] * f7;
            fArr[1] = fArr[1] * f7;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        p pVar;
        p.b bVar;
        if (!this.B0 && this.F == -1 && (pVar = this.A) != null && (bVar = pVar.f3828c) != null) {
            int z4 = bVar.z();
            if (z4 == 0) {
                return;
            }
            if (z4 == 2) {
                int childCount = getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    ((m) this.K.get(getChildAt(i4))).z();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i4) {
        this.f3582a0 = i4;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z4) {
        this.W0 = z4;
    }

    public void setInteractionEnabled(boolean z4) {
        this.J = z4;
    }

    public void setInterpolatedProgress(float f4) {
        if (this.A != null) {
            setState(TransitionState.MOVING);
            Interpolator s4 = this.A.s();
            if (s4 != null) {
                setProgress(s4.getInterpolation(f4));
                return;
            }
        }
        setProgress(f4);
    }

    public void setOnHide(float f4) {
        ArrayList arrayList = this.f3603s0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((MotionHelper) this.f3603s0.get(i4)).setProgress(f4);
            }
        }
    }

    public void setOnShow(float f4) {
        ArrayList arrayList = this.r0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((MotionHelper) this.r0.get(i4)).setProgress(f4);
            }
        }
    }

    public void setProgress(float f4) {
        if (f4 < 0.0f || f4 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.L0 == null) {
                this.L0 = new h();
            }
            this.L0.e(f4);
            return;
        }
        if (f4 <= 0.0f) {
            if (this.O == 1.0f && this.F == this.G) {
                setState(TransitionState.MOVING);
            }
            this.F = this.E;
            if (this.O == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f4 >= 1.0f) {
            if (this.O == 0.0f && this.F == this.E) {
                setState(TransitionState.MOVING);
            }
            this.F = this.G;
            if (this.O == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.F = -1;
            setState(TransitionState.MOVING);
        }
        if (this.A == null) {
            return;
        }
        this.R = true;
        this.Q = f4;
        this.N = f4;
        this.P = -1L;
        this.L = -1L;
        this.B = null;
        this.S = true;
        invalidate();
    }

    public void setScene(p pVar) {
        this.A = pVar;
        pVar.W(s());
        y0();
    }

    void setStartState(int i4) {
        if (isAttachedToWindow()) {
            this.F = i4;
            return;
        }
        if (this.L0 == null) {
            this.L0 = new h();
        }
        this.L0.f(i4);
        this.L0.d(i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.F == -1) {
            return;
        }
        TransitionState transitionState3 = this.X0;
        this.X0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            j0();
        }
        int ordinal = transitionState3.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal == 2 && transitionState == transitionState2) {
                k0();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            j0();
        }
        if (transitionState == transitionState2) {
            k0();
        }
    }

    public void setTransition(int i4) {
        if (this.A != null) {
            p.b q02 = q0(i4);
            this.E = q02.A();
            this.G = q02.y();
            if (!isAttachedToWindow()) {
                if (this.L0 == null) {
                    this.L0 = new h();
                }
                this.L0.f(this.E);
                this.L0.d(this.G);
                return;
            }
            int i5 = this.F;
            float f4 = i5 == this.E ? 0.0f : i5 == this.G ? 1.0f : Float.NaN;
            this.A.Y(q02);
            this.Y0.e(this.f4058d, this.A.l(this.E), this.A.l(this.G));
            y0();
            if (this.O != f4) {
                if (f4 == 0.0f) {
                    g0(true);
                    this.A.l(this.E).i(this);
                } else if (f4 == 1.0f) {
                    g0(false);
                    this.A.l(this.G).i(this);
                }
            }
            this.O = Float.isNaN(f4) ? 0.0f : f4;
            if (!Float.isNaN(f4)) {
                setProgress(f4);
                return;
            }
            Log.v("MotionLayout", androidx.constraintlayout.motion.widget.a.b() + " transitionToStart ");
            H0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTransition(p.b bVar) {
        this.A.Y(bVar);
        setState(TransitionState.SETUP);
        if (this.F == this.A.q()) {
            this.O = 1.0f;
            this.N = 1.0f;
            this.Q = 1.0f;
        } else {
            this.O = 0.0f;
            this.N = 0.0f;
            this.Q = 0.0f;
        }
        this.P = bVar.D(1) ? -1L : getNanoTime();
        int F = this.A.F();
        int q4 = this.A.q();
        if (F == this.E && q4 == this.G) {
            return;
        }
        this.E = F;
        this.G = q4;
        this.A.X(F, q4);
        this.Y0.e(this.f4058d, this.A.l(this.E), this.A.l(this.G));
        this.Y0.i(this.E, this.G);
        this.Y0.h();
        y0();
    }

    public void setTransitionDuration(int i4) {
        p pVar = this.A;
        if (pVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            pVar.V(i4);
        }
    }

    public void setTransitionListener(i iVar) {
        this.U = iVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.L0 == null) {
            this.L0 = new h();
        }
        this.L0.g(bundle);
        if (isAttachedToWindow()) {
            this.L0.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.c(context, this.E) + "->" + androidx.constraintlayout.motion.widget.a.c(context, this.G) + " (pos:" + this.O + " Dpos/Dt:" + this.D;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void u(int i4) {
        this.f4066l = null;
    }

    public boolean u0() {
        return this.J;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f v0() {
        return g.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w0() {
        p pVar = this.A;
        if (pVar == null) {
            return;
        }
        if (pVar.h(this, this.F)) {
            requestLayout();
            return;
        }
        int i4 = this.F;
        if (i4 != -1) {
            this.A.f(this, i4);
        }
        if (this.A.b0()) {
            this.A.Z();
        }
    }

    public void y0() {
        this.Y0.h();
        invalidate();
    }

    public void z0(float f4, float f5) {
        if (!isAttachedToWindow()) {
            if (this.L0 == null) {
                this.L0 = new h();
            }
            this.L0.e(f4);
            this.L0.h(f5);
            return;
        }
        setProgress(f4);
        setState(TransitionState.MOVING);
        this.D = f5;
        if (f5 != 0.0f) {
            Z(f5 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f4 == 0.0f || f4 == 1.0f) {
                return;
            }
            Z(f4 > 0.5f ? 1.0f : 0.0f);
        }
    }
}
