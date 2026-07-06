package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.core.widget.NestedScrollView;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class q {
    private static final float[][] G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: r, reason: collision with root package name */
    private float f3883r;

    /* renamed from: s, reason: collision with root package name */
    private float f3884s;

    /* renamed from: t, reason: collision with root package name */
    private final MotionLayout f3885t;
    private int a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f3867b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f3868c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f3869d = -1;

    /* renamed from: e, reason: collision with root package name */
    private int f3870e = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f3871f = -1;

    /* renamed from: g, reason: collision with root package name */
    private float f3872g = 0.5f;

    /* renamed from: h, reason: collision with root package name */
    private float f3873h = 0.5f;

    /* renamed from: i, reason: collision with root package name */
    float f3874i = 0.5f;

    /* renamed from: j, reason: collision with root package name */
    float f3875j = 0.5f;

    /* renamed from: k, reason: collision with root package name */
    private int f3876k = -1;

    /* renamed from: l, reason: collision with root package name */
    boolean f3877l = false;

    /* renamed from: m, reason: collision with root package name */
    private float f3878m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    private float f3879n = 1.0f;

    /* renamed from: o, reason: collision with root package name */
    private boolean f3880o = false;

    /* renamed from: p, reason: collision with root package name */
    private float[] f3881p = new float[2];

    /* renamed from: q, reason: collision with root package name */
    private int[] f3882q = new int[2];

    /* renamed from: u, reason: collision with root package name */
    private float f3886u = 4.0f;

    /* renamed from: v, reason: collision with root package name */
    private float f3887v = 1.2f;

    /* renamed from: w, reason: collision with root package name */
    private boolean f3888w = true;

    /* renamed from: x, reason: collision with root package name */
    private float f3889x = 1.0f;

    /* renamed from: y, reason: collision with root package name */
    private int f3890y = 0;

    /* renamed from: z, reason: collision with root package name */
    private float f3891z = 10.0f;
    private float A = 10.0f;
    private float B = 1.0f;
    private float C = Float.NaN;
    private float D = Float.NaN;
    private int E = 0;
    private int F = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements NestedScrollView.d {
        b() {
        }

        @Override // androidx.core.widget.NestedScrollView.d
        public void a(NestedScrollView nestedScrollView, int i4, int i5, int i6, int i7) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f3885t = motionLayout;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArray.getIndex(i4);
            if (index == androidx.constraintlayout.widget.e.wa) {
                this.f3869d = typedArray.getResourceId(index, this.f3869d);
            } else if (index == androidx.constraintlayout.widget.e.xa) {
                int i5 = typedArray.getInt(index, this.a);
                this.a = i5;
                float[] fArr = G[i5];
                this.f3873h = fArr[0];
                this.f3872g = fArr[1];
            } else if (index == androidx.constraintlayout.widget.e.ha) {
                int i6 = typedArray.getInt(index, this.f3867b);
                this.f3867b = i6;
                float[][] fArr2 = H;
                if (i6 < fArr2.length) {
                    float[] fArr3 = fArr2[i6];
                    this.f3878m = fArr3[0];
                    this.f3879n = fArr3[1];
                } else {
                    this.f3879n = Float.NaN;
                    this.f3878m = Float.NaN;
                    this.f3877l = true;
                }
            } else if (index == androidx.constraintlayout.widget.e.ma) {
                this.f3886u = typedArray.getFloat(index, this.f3886u);
            } else if (index == androidx.constraintlayout.widget.e.la) {
                this.f3887v = typedArray.getFloat(index, this.f3887v);
            } else if (index == androidx.constraintlayout.widget.e.na) {
                this.f3888w = typedArray.getBoolean(index, this.f3888w);
            } else if (index == androidx.constraintlayout.widget.e.ia) {
                this.f3889x = typedArray.getFloat(index, this.f3889x);
            } else if (index == androidx.constraintlayout.widget.e.ja) {
                this.f3891z = typedArray.getFloat(index, this.f3891z);
            } else if (index == androidx.constraintlayout.widget.e.ya) {
                this.f3870e = typedArray.getResourceId(index, this.f3870e);
            } else if (index == androidx.constraintlayout.widget.e.pa) {
                this.f3868c = typedArray.getInt(index, this.f3868c);
            } else if (index == androidx.constraintlayout.widget.e.oa) {
                this.f3890y = typedArray.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.e.ka) {
                this.f3871f = typedArray.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.e.qa) {
                this.f3876k = typedArray.getResourceId(index, this.f3876k);
            } else if (index == androidx.constraintlayout.widget.e.sa) {
                this.A = typedArray.getFloat(index, this.A);
            } else if (index == androidx.constraintlayout.widget.e.ta) {
                this.B = typedArray.getFloat(index, this.B);
            } else if (index == androidx.constraintlayout.widget.e.ua) {
                this.C = typedArray.getFloat(index, this.C);
            } else if (index == androidx.constraintlayout.widget.e.va) {
                this.D = typedArray.getFloat(index, this.D);
            } else if (index == androidx.constraintlayout.widget.e.ra) {
                this.E = typedArray.getInt(index, this.E);
            } else if (index == androidx.constraintlayout.widget.e.ga) {
                this.F = typedArray.getInt(index, this.F);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.fa);
        b(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A() {
        View view;
        int i4 = this.f3869d;
        if (i4 != -1) {
            view = this.f3885t.findViewById(i4);
            if (view == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + androidx.constraintlayout.motion.widget.a.c(this.f3885t.getContext(), this.f3869d));
            }
        } else {
            view = null;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.setOnScrollChangeListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a(float f4, float f5) {
        return (f4 * this.f3878m) + (f5 * this.f3879n);
    }

    public int d() {
        return this.F;
    }

    public int e() {
        return this.f3890y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RectF f(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i4 = this.f3871f;
        if (i4 == -1 || (findViewById = viewGroup.findViewById(i4)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float g() {
        return this.f3887v;
    }

    public float h() {
        return this.f3886u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return this.f3888w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j(float f4, float f5) {
        this.f3885t.n0(this.f3869d, this.f3885t.getProgress(), this.f3873h, this.f3872g, this.f3881p);
        float f6 = this.f3878m;
        if (f6 != 0.0f) {
            float[] fArr = this.f3881p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f4 * f6) / fArr[0];
        }
        float[] fArr2 = this.f3881p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f5 * this.f3879n) / fArr2[1];
    }

    public int k() {
        return this.E;
    }

    public float l() {
        return this.A;
    }

    public float m() {
        return this.B;
    }

    public float n() {
        return this.C;
    }

    public float o() {
        return this.D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RectF p(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i4 = this.f3870e;
        if (i4 == -1 || (findViewById = viewGroup.findViewById(i4)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        return this.f3870e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r() {
        return this.f3880o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(MotionEvent motionEvent, MotionLayout.f fVar, int i4, p pVar) {
        int i5;
        if (this.f3877l) {
            t(motionEvent, fVar, i4, pVar);
            return;
        }
        fVar.a(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f3883r = motionEvent.getRawX();
            this.f3884s = motionEvent.getRawY();
            this.f3880o = false;
            return;
        }
        if (action == 1) {
            this.f3880o = false;
            fVar.e(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
            float c2 = fVar.c();
            float b2 = fVar.b();
            float progress = this.f3885t.getProgress();
            int i6 = this.f3869d;
            if (i6 != -1) {
                this.f3885t.n0(i6, progress, this.f3873h, this.f3872g, this.f3881p);
            } else {
                float min = Math.min(this.f3885t.getWidth(), this.f3885t.getHeight());
                float[] fArr = this.f3881p;
                fArr[1] = this.f3879n * min;
                fArr[0] = min * this.f3878m;
            }
            float f4 = this.f3878m;
            float[] fArr2 = this.f3881p;
            float f5 = f4 != 0.0f ? c2 / fArr2[0] : b2 / fArr2[1];
            float f6 = !Float.isNaN(f5) ? (f5 / 3.0f) + progress : progress;
            if (f6 == 0.0f || f6 == 1.0f || (i5 = this.f3868c) == 3) {
                if (0.0f >= f6 || 1.0f <= f6) {
                    this.f3885t.setState(MotionLayout.TransitionState.FINISHED);
                    return;
                }
                return;
            }
            float f7 = ((double) f6) < 0.5d ? 0.0f : 1.0f;
            if (i5 == 6) {
                if (progress + f5 < 0.0f) {
                    f5 = Math.abs(f5);
                }
                f7 = 1.0f;
            }
            if (this.f3868c == 7) {
                if (progress + f5 > 1.0f) {
                    f5 = -Math.abs(f5);
                }
                f7 = 0.0f;
            }
            this.f3885t.E0(this.f3868c, f7, f5);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f3885t.setState(MotionLayout.TransitionState.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f3884s;
        float rawX = motionEvent.getRawX() - this.f3883r;
        if (Math.abs((this.f3878m * rawX) + (this.f3879n * rawY)) > this.f3891z || this.f3880o) {
            float progress2 = this.f3885t.getProgress();
            if (!this.f3880o) {
                this.f3880o = true;
                this.f3885t.setProgress(progress2);
            }
            int i7 = this.f3869d;
            if (i7 != -1) {
                this.f3885t.n0(i7, progress2, this.f3873h, this.f3872g, this.f3881p);
            } else {
                float min2 = Math.min(this.f3885t.getWidth(), this.f3885t.getHeight());
                float[] fArr3 = this.f3881p;
                fArr3[1] = this.f3879n * min2;
                fArr3[0] = min2 * this.f3878m;
            }
            float f8 = this.f3878m;
            float[] fArr4 = this.f3881p;
            if (Math.abs(((f8 * fArr4[0]) + (this.f3879n * fArr4[1])) * this.f3889x) < 0.01d) {
                float[] fArr5 = this.f3881p;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float max = Math.max(Math.min(progress2 + (this.f3878m != 0.0f ? rawX / this.f3881p[0] : rawY / this.f3881p[1]), 1.0f), 0.0f);
            if (this.f3868c == 6) {
                max = Math.max(max, 0.01f);
            }
            if (this.f3868c == 7) {
                max = Math.min(max, 0.99f);
            }
            float progress3 = this.f3885t.getProgress();
            if (max != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f3885t.g0(progress3 == 0.0f);
                }
                this.f3885t.setProgress(max);
                fVar.e(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
                this.f3885t.D = this.f3878m != 0.0f ? fVar.c() / this.f3881p[0] : fVar.b() / this.f3881p[1];
            } else {
                this.f3885t.D = 0.0f;
            }
            this.f3883r = motionEvent.getRawX();
            this.f3884s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void t(android.view.MotionEvent r24, androidx.constraintlayout.motion.widget.MotionLayout.f r25, int r26, androidx.constraintlayout.motion.widget.p r27) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.q.t(android.view.MotionEvent, androidx.constraintlayout.motion.widget.MotionLayout$f, int, androidx.constraintlayout.motion.widget.p):void");
    }

    public String toString() {
        if (Float.isNaN(this.f3878m)) {
            return "rotation";
        }
        return this.f3878m + " , " + this.f3879n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(float f4, float f5) {
        float progress = this.f3885t.getProgress();
        if (!this.f3880o) {
            this.f3880o = true;
            this.f3885t.setProgress(progress);
        }
        this.f3885t.n0(this.f3869d, progress, this.f3873h, this.f3872g, this.f3881p);
        float f6 = this.f3878m;
        float[] fArr = this.f3881p;
        if (Math.abs((f6 * fArr[0]) + (this.f3879n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f3881p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f7 = this.f3878m;
        float max = Math.max(Math.min(progress + (f7 != 0.0f ? (f4 * f7) / this.f3881p[0] : (f5 * this.f3879n) / this.f3881p[1]), 1.0f), 0.0f);
        if (max != this.f3885t.getProgress()) {
            this.f3885t.setProgress(max);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(float f4, float f5) {
        int i4;
        this.f3880o = false;
        float progress = this.f3885t.getProgress();
        this.f3885t.n0(this.f3869d, progress, this.f3873h, this.f3872g, this.f3881p);
        float f6 = this.f3878m;
        float[] fArr = this.f3881p;
        float f7 = f6 != 0.0f ? (f4 * f6) / fArr[0] : (f5 * this.f3879n) / fArr[1];
        if (!Float.isNaN(f7)) {
            progress += f7 / 3.0f;
        }
        if (progress == 0.0f || progress == 1.0f || (i4 = this.f3868c) == 3) {
            return;
        }
        this.f3885t.E0(i4, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(float f4, float f5) {
        this.f3883r = f4;
        this.f3884s = f5;
    }

    public void x(boolean z4) {
        if (z4) {
            float[][] fArr = H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = G[this.a];
        this.f3873h = fArr5[0];
        this.f3872g = fArr5[1];
        int i4 = this.f3867b;
        float[][] fArr6 = H;
        if (i4 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i4];
        this.f3878m = fArr7[0];
        this.f3879n = fArr7[1];
    }

    public void y(int i4) {
        this.f3868c = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(float f4, float f5) {
        this.f3883r = f4;
        this.f3884s = f5;
        this.f3880o = false;
    }
}
