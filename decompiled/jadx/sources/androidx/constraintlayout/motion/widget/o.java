package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.b;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o implements Comparable {

    /* renamed from: u, reason: collision with root package name */
    static String[] f3807u = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: b, reason: collision with root package name */
    s.c f3808b;

    /* renamed from: d, reason: collision with root package name */
    float f3810d;

    /* renamed from: e, reason: collision with root package name */
    float f3811e;

    /* renamed from: f, reason: collision with root package name */
    float f3812f;

    /* renamed from: g, reason: collision with root package name */
    float f3813g;

    /* renamed from: h, reason: collision with root package name */
    float f3814h;

    /* renamed from: i, reason: collision with root package name */
    float f3815i;

    /* renamed from: l, reason: collision with root package name */
    int f3818l;

    /* renamed from: m, reason: collision with root package name */
    int f3819m;

    /* renamed from: n, reason: collision with root package name */
    float f3820n;

    /* renamed from: o, reason: collision with root package name */
    m f3821o;

    /* renamed from: p, reason: collision with root package name */
    LinkedHashMap f3822p;

    /* renamed from: q, reason: collision with root package name */
    int f3823q;

    /* renamed from: r, reason: collision with root package name */
    int f3824r;

    /* renamed from: s, reason: collision with root package name */
    double[] f3825s;

    /* renamed from: t, reason: collision with root package name */
    double[] f3826t;

    /* renamed from: c, reason: collision with root package name */
    int f3809c = 0;

    /* renamed from: j, reason: collision with root package name */
    float f3816j = Float.NaN;

    /* renamed from: k, reason: collision with root package name */
    float f3817k = Float.NaN;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o() {
        int i4 = d.f3663f;
        this.f3818l = i4;
        this.f3819m = i4;
        this.f3820n = Float.NaN;
        this.f3821o = null;
        this.f3822p = new LinkedHashMap();
        this.f3823q = 0;
        this.f3825s = new double[18];
        this.f3826t = new double[18];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(int i4, int i5, h hVar, o oVar, o oVar2) {
        int i6 = d.f3663f;
        this.f3818l = i6;
        this.f3819m = i6;
        this.f3820n = Float.NaN;
        this.f3821o = null;
        this.f3822p = new LinkedHashMap();
        this.f3823q = 0;
        this.f3825s = new double[18];
        this.f3826t = new double[18];
        if (oVar.f3819m != d.f3663f) {
            p(i4, i5, hVar, oVar, oVar2);
            return;
        }
        int i7 = hVar.f3715q;
        if (i7 == 1) {
            o(hVar, oVar, oVar2);
            return;
        }
        if (i7 == 2) {
            q(i4, i5, hVar, oVar, oVar2);
        } else if (i7 != 3) {
            n(hVar, oVar, oVar2);
        } else {
            m(hVar, oVar, oVar2);
        }
    }

    private boolean c(float f4, float f5) {
        return (Float.isNaN(f4) || Float.isNaN(f5)) ? Float.isNaN(f4) != Float.isNaN(f5) : Math.abs(f4 - f5) > 1.0E-6f;
    }

    public void a(b.a aVar) {
        this.f3808b = s.c.c(aVar.f4173d.f4234d);
        b.c cVar = aVar.f4173d;
        this.f3818l = cVar.f4235e;
        this.f3819m = cVar.f4232b;
        this.f3816j = cVar.f4239i;
        this.f3809c = cVar.f4236f;
        this.f3824r = cVar.f4233c;
        this.f3817k = aVar.f4172c.f4248e;
        this.f3820n = aVar.f4174e.D;
        for (String str : aVar.f4176g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f4176g.get(str);
            if (constraintAttribute != null && constraintAttribute.g()) {
                this.f3822p.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        return Float.compare(this.f3811e, oVar.f3811e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(o oVar, boolean[] zArr, String[] strArr, boolean z4) {
        boolean c2 = c(this.f3812f, oVar.f3812f);
        boolean c4 = c(this.f3813g, oVar.f3813g);
        zArr[0] = zArr[0] | c(this.f3811e, oVar.f3811e);
        boolean z5 = c2 | c4 | z4;
        zArr[1] = zArr[1] | z5;
        zArr[2] = z5 | zArr[2];
        zArr[3] = zArr[3] | c(this.f3814h, oVar.f3814h);
        zArr[4] = c(this.f3815i, oVar.f3815i) | zArr[4];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(double[] dArr, int[] iArr) {
        float[] fArr = {this.f3811e, this.f3812f, this.f3813g, this.f3814h, this.f3815i, this.f3816j};
        int i4 = 0;
        for (int i5 : iArr) {
            if (i5 < 6) {
                dArr[i4] = fArr[r2];
                i4++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(double d3, int[] iArr, double[] dArr, float[] fArr, int i4) {
        float f4 = this.f3812f;
        float f5 = this.f3813g;
        float f6 = this.f3814h;
        float f7 = this.f3815i;
        for (int i5 = 0; i5 < iArr.length; i5++) {
            float f8 = (float) dArr[i5];
            int i6 = iArr[i5];
            if (i6 == 1) {
                f4 = f8;
            } else if (i6 == 2) {
                f5 = f8;
            } else if (i6 == 3) {
                f6 = f8;
            } else if (i6 == 4) {
                f7 = f8;
            }
        }
        m mVar = this.f3821o;
        if (mVar != null) {
            float[] fArr2 = new float[2];
            mVar.i(d3, fArr2, new float[2]);
            float f9 = fArr2[0];
            float f10 = fArr2[1];
            double d4 = f9;
            double d5 = f4;
            double d6 = f5;
            f4 = (float) ((d4 + (Math.sin(d6) * d5)) - (f6 / 2.0f));
            f5 = (float) ((f10 - (d5 * Math.cos(d6))) - (f7 / 2.0f));
        }
        fArr[i4] = f4 + (f6 / 2.0f) + 0.0f;
        fArr[i4 + 1] = f5 + (f7 / 2.0f) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(double d3, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f4;
        float f5 = this.f3812f;
        float f6 = this.f3813g;
        float f7 = this.f3814h;
        float f8 = this.f3815i;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            float f13 = (float) dArr[i4];
            float f14 = (float) dArr2[i4];
            int i5 = iArr[i4];
            if (i5 == 1) {
                f5 = f13;
                f9 = f14;
            } else if (i5 == 2) {
                f6 = f13;
                f11 = f14;
            } else if (i5 == 3) {
                f7 = f13;
                f10 = f14;
            } else if (i5 == 4) {
                f8 = f13;
                f12 = f14;
            }
        }
        float f15 = 2.0f;
        float f16 = (f10 / 2.0f) + f9;
        float f17 = (f12 / 2.0f) + f11;
        m mVar = this.f3821o;
        if (mVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            mVar.i(d3, fArr3, fArr4);
            float f18 = fArr3[0];
            float f19 = fArr3[1];
            float f20 = fArr4[0];
            float f21 = fArr4[1];
            double d4 = f5;
            double d5 = f6;
            f4 = f7;
            float sin = (float) ((f18 + (Math.sin(d5) * d4)) - (f7 / 2.0f));
            float cos = (float) ((f19 - (d4 * Math.cos(d5))) - (f8 / 2.0f));
            double d6 = f9;
            double d7 = f11;
            float sin2 = (float) (f20 + (Math.sin(d5) * d6) + (Math.cos(d5) * d7));
            f17 = (float) ((f21 - (d6 * Math.cos(d5))) + (Math.sin(d5) * d7));
            f16 = sin2;
            f5 = sin;
            f6 = cos;
            f15 = 2.0f;
        } else {
            f4 = f7;
        }
        fArr[0] = f5 + (f4 / f15) + 0.0f;
        fArr[1] = f6 + (f8 / f15) + 0.0f;
        fArr2[0] = f16;
        fArr2[1] = f17;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i(String str, double[] dArr, int i4) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3822p.get(str);
        int i5 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.h() == 1) {
            dArr[i4] = constraintAttribute.e();
            return 1;
        }
        int h4 = constraintAttribute.h();
        constraintAttribute.f(new float[h4]);
        while (i5 < h4) {
            dArr[i4] = r2[i5];
            i5++;
            i4++;
        }
        return h4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j(String str) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3822p.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(int[] iArr, double[] dArr, float[] fArr, int i4) {
        float f4 = this.f3812f;
        float f5 = this.f3813g;
        float f6 = this.f3814h;
        float f7 = this.f3815i;
        for (int i5 = 0; i5 < iArr.length; i5++) {
            float f8 = (float) dArr[i5];
            int i6 = iArr[i5];
            if (i6 == 1) {
                f4 = f8;
            } else if (i6 == 2) {
                f5 = f8;
            } else if (i6 == 3) {
                f6 = f8;
            } else if (i6 == 4) {
                f7 = f8;
            }
        }
        m mVar = this.f3821o;
        if (mVar != null) {
            float j2 = mVar.j();
            float k4 = this.f3821o.k();
            double d3 = f4;
            double d4 = f5;
            float sin = (float) ((j2 + (Math.sin(d4) * d3)) - (f6 / 2.0f));
            f5 = (float) ((k4 - (d3 * Math.cos(d4))) - (f7 / 2.0f));
            f4 = sin;
        }
        float f9 = f6 + f4;
        float f10 = f7 + f5;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i4] = f4 + 0.0f;
        fArr[i4 + 1] = f5 + 0.0f;
        fArr[i4 + 2] = f9 + 0.0f;
        fArr[i4 + 3] = f5 + 0.0f;
        fArr[i4 + 4] = f9 + 0.0f;
        fArr[i4 + 5] = f10 + 0.0f;
        fArr[i4 + 6] = f4 + 0.0f;
        fArr[i4 + 7] = f10 + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l(String str) {
        return this.f3822p.containsKey(str);
    }

    void m(h hVar, o oVar, o oVar2) {
        float f4 = hVar.a / 100.0f;
        this.f3810d = f4;
        this.f3809c = hVar.f3708j;
        float f5 = Float.isNaN(hVar.f3709k) ? f4 : hVar.f3709k;
        float f6 = Float.isNaN(hVar.f3710l) ? f4 : hVar.f3710l;
        float f7 = oVar2.f3814h;
        float f8 = oVar.f3814h;
        float f9 = f7 - f8;
        float f10 = oVar2.f3815i;
        float f11 = oVar.f3815i;
        float f12 = f10 - f11;
        this.f3811e = this.f3810d;
        float f13 = (f8 / 2.0f) + oVar.f3812f;
        float f14 = oVar.f3813g + (f11 / 2.0f);
        float f15 = oVar2.f3812f + (f7 / 2.0f);
        float f16 = oVar2.f3813g + (f10 / 2.0f);
        if (f13 > f15) {
            f13 = f15;
            f15 = f13;
        }
        if (f14 <= f16) {
            f14 = f16;
            f16 = f14;
        }
        float f17 = f15 - f13;
        float f18 = f14 - f16;
        float f19 = (f9 * f5) / 2.0f;
        this.f3812f = (int) ((r13 + (f17 * f4)) - f19);
        float f20 = (f12 * f6) / 2.0f;
        this.f3813g = (int) ((r1 + (f18 * f4)) - f20);
        this.f3814h = (int) (f8 + r9);
        this.f3815i = (int) (f11 + r12);
        float f21 = Float.isNaN(hVar.f3711m) ? f4 : hVar.f3711m;
        float f22 = Float.isNaN(hVar.f3714p) ? 0.0f : hVar.f3714p;
        if (!Float.isNaN(hVar.f3712n)) {
            f4 = hVar.f3712n;
        }
        float f23 = Float.isNaN(hVar.f3713o) ? 0.0f : hVar.f3713o;
        this.f3823q = 0;
        this.f3812f = (int) (((oVar.f3812f + (f21 * f17)) + (f23 * f18)) - f19);
        this.f3813g = (int) (((oVar.f3813g + (f17 * f22)) + (f18 * f4)) - f20);
        this.f3808b = s.c.c(hVar.f3706h);
        this.f3818l = hVar.f3707i;
    }

    void n(h hVar, o oVar, o oVar2) {
        float f4 = hVar.a / 100.0f;
        this.f3810d = f4;
        this.f3809c = hVar.f3708j;
        float f5 = Float.isNaN(hVar.f3709k) ? f4 : hVar.f3709k;
        float f6 = Float.isNaN(hVar.f3710l) ? f4 : hVar.f3710l;
        float f7 = oVar2.f3814h;
        float f8 = oVar.f3814h;
        float f9 = oVar2.f3815i;
        float f10 = oVar.f3815i;
        this.f3811e = this.f3810d;
        float f11 = oVar.f3812f;
        float f12 = oVar.f3813g;
        float f13 = (oVar2.f3812f + (f7 / 2.0f)) - ((f8 / 2.0f) + f11);
        float f14 = (oVar2.f3813g + (f9 / 2.0f)) - (f12 + (f10 / 2.0f));
        float f15 = ((f7 - f8) * f5) / 2.0f;
        this.f3812f = (int) ((f11 + (f13 * f4)) - f15);
        float f16 = ((f9 - f10) * f6) / 2.0f;
        this.f3813g = (int) ((f12 + (f14 * f4)) - f16);
        this.f3814h = (int) (f8 + r9);
        this.f3815i = (int) (f10 + r12);
        float f17 = Float.isNaN(hVar.f3711m) ? f4 : hVar.f3711m;
        float f18 = Float.isNaN(hVar.f3714p) ? 0.0f : hVar.f3714p;
        if (!Float.isNaN(hVar.f3712n)) {
            f4 = hVar.f3712n;
        }
        float f19 = Float.isNaN(hVar.f3713o) ? 0.0f : hVar.f3713o;
        this.f3823q = 0;
        this.f3812f = (int) (((oVar.f3812f + (f17 * f13)) + (f19 * f14)) - f15);
        this.f3813g = (int) (((oVar.f3813g + (f13 * f18)) + (f14 * f4)) - f16);
        this.f3808b = s.c.c(hVar.f3706h);
        this.f3818l = hVar.f3707i;
    }

    void o(h hVar, o oVar, o oVar2) {
        float f4 = hVar.a / 100.0f;
        this.f3810d = f4;
        this.f3809c = hVar.f3708j;
        float f5 = Float.isNaN(hVar.f3709k) ? f4 : hVar.f3709k;
        float f6 = Float.isNaN(hVar.f3710l) ? f4 : hVar.f3710l;
        float f7 = oVar2.f3814h - oVar.f3814h;
        float f8 = oVar2.f3815i - oVar.f3815i;
        this.f3811e = this.f3810d;
        if (!Float.isNaN(hVar.f3711m)) {
            f4 = hVar.f3711m;
        }
        float f9 = oVar.f3812f;
        float f10 = oVar.f3814h;
        float f11 = oVar.f3813g;
        float f12 = oVar.f3815i;
        float f13 = (oVar2.f3812f + (oVar2.f3814h / 2.0f)) - ((f10 / 2.0f) + f9);
        float f14 = (oVar2.f3813g + (oVar2.f3815i / 2.0f)) - ((f12 / 2.0f) + f11);
        float f15 = f13 * f4;
        float f16 = (f7 * f5) / 2.0f;
        this.f3812f = (int) ((f9 + f15) - f16);
        float f17 = f4 * f14;
        float f18 = (f8 * f6) / 2.0f;
        this.f3813g = (int) ((f11 + f17) - f18);
        this.f3814h = (int) (f10 + r7);
        this.f3815i = (int) (f12 + r8);
        float f19 = Float.isNaN(hVar.f3712n) ? 0.0f : hVar.f3712n;
        this.f3823q = 1;
        float f20 = (int) ((oVar.f3812f + f15) - f16);
        float f21 = (int) ((oVar.f3813g + f17) - f18);
        this.f3812f = f20 + ((-f14) * f19);
        this.f3813g = f21 + (f13 * f19);
        this.f3819m = this.f3819m;
        this.f3808b = s.c.c(hVar.f3706h);
        this.f3818l = hVar.f3707i;
    }

    void p(int i4, int i5, h hVar, o oVar, o oVar2) {
        float min;
        float f4;
        float f5 = hVar.a / 100.0f;
        this.f3810d = f5;
        this.f3809c = hVar.f3708j;
        this.f3823q = hVar.f3715q;
        float f6 = Float.isNaN(hVar.f3709k) ? f5 : hVar.f3709k;
        float f7 = Float.isNaN(hVar.f3710l) ? f5 : hVar.f3710l;
        float f8 = oVar2.f3814h;
        float f9 = oVar.f3814h;
        float f10 = oVar2.f3815i;
        float f11 = oVar.f3815i;
        this.f3811e = this.f3810d;
        this.f3814h = (int) (f9 + ((f8 - f9) * f6));
        this.f3815i = (int) (f11 + ((f10 - f11) * f7));
        if (hVar.f3715q != 2) {
            float f12 = Float.isNaN(hVar.f3711m) ? f5 : hVar.f3711m;
            float f13 = oVar2.f3812f;
            float f14 = oVar.f3812f;
            this.f3812f = (f12 * (f13 - f14)) + f14;
            if (!Float.isNaN(hVar.f3712n)) {
                f5 = hVar.f3712n;
            }
            float f15 = oVar2.f3813g;
            float f16 = oVar.f3813g;
            this.f3813g = (f5 * (f15 - f16)) + f16;
        } else {
            if (Float.isNaN(hVar.f3711m)) {
                float f17 = oVar2.f3812f;
                float f18 = oVar.f3812f;
                min = ((f17 - f18) * f5) + f18;
            } else {
                min = Math.min(f7, f6) * hVar.f3711m;
            }
            this.f3812f = min;
            if (Float.isNaN(hVar.f3712n)) {
                float f19 = oVar2.f3813g;
                float f20 = oVar.f3813g;
                f4 = (f5 * (f19 - f20)) + f20;
            } else {
                f4 = hVar.f3712n;
            }
            this.f3813g = f4;
        }
        this.f3819m = oVar.f3819m;
        this.f3808b = s.c.c(hVar.f3706h);
        this.f3818l = hVar.f3707i;
    }

    void q(int i4, int i5, h hVar, o oVar, o oVar2) {
        float f4 = hVar.a / 100.0f;
        this.f3810d = f4;
        this.f3809c = hVar.f3708j;
        float f5 = Float.isNaN(hVar.f3709k) ? f4 : hVar.f3709k;
        float f6 = Float.isNaN(hVar.f3710l) ? f4 : hVar.f3710l;
        float f7 = oVar2.f3814h;
        float f8 = oVar.f3814h;
        float f9 = oVar2.f3815i;
        float f10 = oVar.f3815i;
        this.f3811e = this.f3810d;
        float f11 = oVar.f3812f;
        float f12 = oVar.f3813g;
        float f13 = oVar2.f3812f + (f7 / 2.0f);
        float f14 = oVar2.f3813g + (f9 / 2.0f);
        float f15 = (f7 - f8) * f5;
        this.f3812f = (int) ((f11 + ((f13 - ((f8 / 2.0f) + f11)) * f4)) - (f15 / 2.0f));
        float f16 = (f9 - f10) * f6;
        this.f3813g = (int) ((f12 + ((f14 - (f12 + (f10 / 2.0f))) * f4)) - (f16 / 2.0f));
        this.f3814h = (int) (f8 + f15);
        this.f3815i = (int) (f10 + f16);
        this.f3823q = 2;
        if (!Float.isNaN(hVar.f3711m)) {
            this.f3812f = (int) (hVar.f3711m * (i4 - ((int) this.f3814h)));
        }
        if (!Float.isNaN(hVar.f3712n)) {
            this.f3813g = (int) (hVar.f3712n * (i5 - ((int) this.f3815i)));
        }
        this.f3819m = this.f3819m;
        this.f3808b = s.c.c(hVar.f3706h);
        this.f3818l = hVar.f3707i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(float f4, float f5, float f6, float f7) {
        this.f3812f = f4;
        this.f3813g = f5;
        this.f3814h = f6;
        this.f3815i = f7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(float f4, float f5, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            float f10 = (float) dArr[i4];
            double d3 = dArr2[i4];
            int i5 = iArr[i4];
            if (i5 == 1) {
                f6 = f10;
            } else if (i5 == 2) {
                f8 = f10;
            } else if (i5 == 3) {
                f7 = f10;
            } else if (i5 == 4) {
                f9 = f10;
            }
        }
        float f11 = f6 - ((0.0f * f7) / 2.0f);
        float f12 = f8 - ((0.0f * f9) / 2.0f);
        fArr[0] = (f11 * (1.0f - f4)) + (((f7 * 1.0f) + f11) * f4) + 0.0f;
        fArr[1] = (f12 * (1.0f - f5)) + (((f9 * 1.0f) + f12) * f5) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public void t(float f4, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z4) {
        float f5;
        float f6;
        float f7 = this.f3812f;
        float f8 = this.f3813g;
        float f9 = this.f3814h;
        float f10 = this.f3815i;
        if (iArr.length != 0 && this.f3825s.length <= iArr[iArr.length - 1]) {
            int i4 = iArr[iArr.length - 1] + 1;
            this.f3825s = new double[i4];
            this.f3826t = new double[i4];
        }
        Arrays.fill(this.f3825s, Double.NaN);
        for (int i5 = 0; i5 < iArr.length; i5++) {
            double[] dArr4 = this.f3825s;
            int i6 = iArr[i5];
            dArr4[i6] = dArr[i5];
            this.f3826t[i6] = dArr2[i5];
        }
        float f11 = Float.NaN;
        int i7 = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (true) {
            double[] dArr5 = this.f3825s;
            if (i7 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i7]) && (dArr3 == null || dArr3[i7] == 0.0d)) {
                f6 = f11;
            } else {
                double d3 = dArr3 != null ? dArr3[i7] : 0.0d;
                if (!Double.isNaN(this.f3825s[i7])) {
                    d3 = this.f3825s[i7] + d3;
                }
                f6 = f11;
                float f16 = (float) d3;
                float f17 = (float) this.f3826t[i7];
                if (i7 == 1) {
                    f11 = f6;
                    f12 = f17;
                    f7 = f16;
                } else if (i7 == 2) {
                    f11 = f6;
                    f13 = f17;
                    f8 = f16;
                } else if (i7 == 3) {
                    f11 = f6;
                    f14 = f17;
                    f9 = f16;
                } else if (i7 == 4) {
                    f11 = f6;
                    f15 = f17;
                    f10 = f16;
                } else if (i7 == 5) {
                    f11 = f16;
                }
                i7++;
            }
            f11 = f6;
            i7++;
        }
        float f18 = f11;
        m mVar = this.f3821o;
        if (mVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            mVar.i(f4, fArr, fArr2);
            float f19 = fArr[0];
            float f20 = fArr[1];
            float f21 = fArr2[0];
            float f22 = fArr2[1];
            double d4 = f7;
            double d5 = f8;
            float sin = (float) ((f19 + (Math.sin(d5) * d4)) - (f9 / 2.0f));
            f5 = f10;
            float cos = (float) ((f20 - (Math.cos(d5) * d4)) - (f10 / 2.0f));
            double d6 = f12;
            double d7 = f13;
            float sin2 = (float) (f21 + (Math.sin(d5) * d6) + (Math.cos(d5) * d4 * d7));
            float cos2 = (float) ((f22 - (d6 * Math.cos(d5))) + (d4 * Math.sin(d5) * d7));
            if (dArr2.length >= 2) {
                dArr2[0] = sin2;
                dArr2[1] = cos2;
            }
            if (!Float.isNaN(f18)) {
                view.setRotation((float) (f18 + Math.toDegrees(Math.atan2(cos2, sin2))));
            }
            f7 = sin;
            f8 = cos;
        } else {
            f5 = f10;
            if (!Float.isNaN(f18)) {
                view.setRotation(f18 + ((float) Math.toDegrees(Math.atan2(f13 + (f15 / 2.0f), f12 + (f14 / 2.0f)))) + 0.0f);
            }
        }
        if (view instanceof c) {
            ((c) view).a(f7, f8, f9 + f7, f8 + f5);
            return;
        }
        float f23 = f7 + 0.5f;
        int i8 = (int) f23;
        float f24 = f8 + 0.5f;
        int i9 = (int) f24;
        int i10 = (int) (f23 + f9);
        int i11 = (int) (f24 + f5);
        int i12 = i10 - i8;
        int i13 = i11 - i9;
        if (i12 != view.getMeasuredWidth() || i13 != view.getMeasuredHeight() || z4) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
        }
        view.layout(i8, i9, i10, i11);
    }

    public void u(m mVar, o oVar) {
        double d3 = ((this.f3812f + (this.f3814h / 2.0f)) - oVar.f3812f) - (oVar.f3814h / 2.0f);
        double d4 = ((this.f3813g + (this.f3815i / 2.0f)) - oVar.f3813g) - (oVar.f3815i / 2.0f);
        this.f3821o = mVar;
        this.f3812f = (float) Math.hypot(d4, d3);
        if (Float.isNaN(this.f3820n)) {
            this.f3813g = (float) (Math.atan2(d4, d3) + 1.5707963267948966d);
        } else {
            this.f3813g = (float) Math.toRadians(this.f3820n);
        }
    }
}
