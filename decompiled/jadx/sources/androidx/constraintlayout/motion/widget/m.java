package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import w.c;
import w.d;
import w.f;

/* loaded from: classes.dex */
public class m {
    private HashMap B;
    private HashMap C;
    private HashMap D;
    private k[] E;
    private int F;
    private int G;
    private View H;
    private int I;
    private float J;
    private Interpolator K;
    private boolean L;

    /* renamed from: b, reason: collision with root package name */
    View f3782b;

    /* renamed from: c, reason: collision with root package name */
    int f3783c;

    /* renamed from: e, reason: collision with root package name */
    String f3785e;

    /* renamed from: k, reason: collision with root package name */
    private s.b[] f3791k;

    /* renamed from: l, reason: collision with root package name */
    private s.b f3792l;

    /* renamed from: p, reason: collision with root package name */
    float f3796p;

    /* renamed from: q, reason: collision with root package name */
    float f3797q;

    /* renamed from: r, reason: collision with root package name */
    private int[] f3798r;

    /* renamed from: s, reason: collision with root package name */
    private double[] f3799s;

    /* renamed from: t, reason: collision with root package name */
    private double[] f3800t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f3801u;

    /* renamed from: v, reason: collision with root package name */
    private int[] f3802v;
    Rect a = new Rect();

    /* renamed from: d, reason: collision with root package name */
    boolean f3784d = false;

    /* renamed from: f, reason: collision with root package name */
    private int f3786f = -1;

    /* renamed from: g, reason: collision with root package name */
    private o f3787g = new o();

    /* renamed from: h, reason: collision with root package name */
    private o f3788h = new o();

    /* renamed from: i, reason: collision with root package name */
    private l f3789i = new l();

    /* renamed from: j, reason: collision with root package name */
    private l f3790j = new l();

    /* renamed from: m, reason: collision with root package name */
    float f3793m = Float.NaN;

    /* renamed from: n, reason: collision with root package name */
    float f3794n = 0.0f;

    /* renamed from: o, reason: collision with root package name */
    float f3795o = 1.0f;

    /* renamed from: w, reason: collision with root package name */
    private int f3803w = 4;

    /* renamed from: x, reason: collision with root package name */
    private float[] f3804x = new float[4];

    /* renamed from: y, reason: collision with root package name */
    private ArrayList f3805y = new ArrayList();

    /* renamed from: z, reason: collision with root package name */
    private float[] f3806z = new float[1];
    private ArrayList A = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Interpolator {
        final /* synthetic */ s.c a;

        a(s.c cVar) {
            this.a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f4) {
            return (float) this.a.a(f4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(View view) {
        int i4 = d.f3663f;
        this.F = i4;
        this.G = i4;
        this.H = null;
        this.I = i4;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        H(view);
    }

    private float g(float f4, float[] fArr) {
        float f5 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f6 = this.f3795o;
            if (f6 != 1.0d) {
                float f7 = this.f3794n;
                if (f4 < f7) {
                    f4 = 0.0f;
                }
                if (f4 > f7 && f4 < 1.0d) {
                    f4 = Math.min((f4 - f7) * f6, 1.0f);
                }
            }
        }
        s.c cVar = this.f3787g.f3808b;
        Iterator it = this.f3805y.iterator();
        float f8 = Float.NaN;
        while (it.hasNext()) {
            o oVar = (o) it.next();
            s.c cVar2 = oVar.f3808b;
            if (cVar2 != null) {
                float f9 = oVar.f3810d;
                if (f9 < f4) {
                    cVar = cVar2;
                    f5 = f9;
                } else if (Float.isNaN(f8)) {
                    f8 = oVar.f3810d;
                }
            }
        }
        if (cVar != null) {
            float f10 = (Float.isNaN(f8) ? 1.0f : f8) - f5;
            double d3 = (f4 - f5) / f10;
            f4 = (((float) cVar.a(d3)) * f10) + f5;
            if (fArr != null) {
                fArr[0] = (float) cVar.b(d3);
            }
        }
        return f4;
    }

    private static Interpolator p(Context context, int i4, String str, int i5) {
        if (i4 == -2) {
            return AnimationUtils.loadInterpolator(context, i5);
        }
        if (i4 == -1) {
            return new a(s.c.c(str));
        }
        if (i4 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i4 == 1) {
            return new AccelerateInterpolator();
        }
        if (i4 == 2) {
            return new DecelerateInterpolator();
        }
        if (i4 == 4) {
            return new BounceInterpolator();
        }
        if (i4 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    private float s() {
        char c2;
        float[] fArr = new float[2];
        float f4 = 1.0f / 99;
        double d3 = 0.0d;
        double d4 = 0.0d;
        int i4 = 0;
        float f5 = 0.0f;
        while (i4 < 100) {
            float f6 = i4 * f4;
            double d5 = f6;
            s.c cVar = this.f3787g.f3808b;
            Iterator it = this.f3805y.iterator();
            float f7 = Float.NaN;
            float f8 = 0.0f;
            while (it.hasNext()) {
                o oVar = (o) it.next();
                s.c cVar2 = oVar.f3808b;
                if (cVar2 != null) {
                    float f9 = oVar.f3810d;
                    if (f9 < f6) {
                        cVar = cVar2;
                        f8 = f9;
                    } else if (Float.isNaN(f7)) {
                        f7 = oVar.f3810d;
                    }
                }
            }
            if (cVar != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                d5 = (((float) cVar.a((f6 - f8) / r7)) * (f7 - f8)) + f8;
            }
            this.f3791k[0].d(d5, this.f3799s);
            int i5 = i4;
            this.f3787g.g(d5, this.f3798r, this.f3799s, fArr, 0);
            if (i5 > 0) {
                c2 = 0;
                f5 += (float) Math.hypot(d4 - fArr[1], d3 - fArr[0]);
            } else {
                c2 = 0;
            }
            d3 = fArr[c2];
            i4 = i5 + 1;
            d4 = fArr[1];
        }
        return f5;
    }

    private void w(o oVar) {
        if (Collections.binarySearch(this.f3805y, oVar) == 0) {
            Log.e("MotionController", " KeyPath position \"" + oVar.f3811e + "\" outside of range");
        }
        this.f3805y.add((-r0) - 1, oVar);
    }

    private void y(o oVar) {
        oVar.r((int) this.f3782b.getX(), (int) this.f3782b.getY(), this.f3782b.getWidth(), this.f3782b.getHeight());
    }

    void A(Rect rect, Rect rect2, int i4, int i5, int i6) {
        if (i4 == 1) {
            int i7 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i6 - ((i7 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i4 == 2) {
            int i8 = rect.left + rect.right;
            rect2.left = i5 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i8 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i4 == 3) {
            int i9 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i9 / 2);
            rect2.top = i6 - ((i9 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i4 != 4) {
            return;
        }
        int i10 = rect.left + rect.right;
        rect2.left = i5 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i10 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(View view) {
        o oVar = this.f3787g;
        oVar.f3810d = 0.0f;
        oVar.f3811e = 0.0f;
        this.L = true;
        oVar.r(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f3788h.r(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f3789i.j(view);
        this.f3790j.j(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(Rect rect, androidx.constraintlayout.widget.b bVar, int i4, int i5) {
        int i6 = bVar.f4167e;
        if (i6 != 0) {
            A(rect, this.a, i6, i4, i5);
            rect = this.a;
        }
        o oVar = this.f3788h;
        oVar.f3810d = 1.0f;
        oVar.f3811e = 1.0f;
        y(oVar);
        this.f3788h.r(rect.left, rect.top, rect.width(), rect.height());
        this.f3788h.a(bVar.x(this.f3783c));
        this.f3790j.i(rect, bVar, i6, this.f3783c);
    }

    public void D(int i4) {
        this.F = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(View view) {
        o oVar = this.f3787g;
        oVar.f3810d = 0.0f;
        oVar.f3811e = 0.0f;
        oVar.r(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f3789i.j(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(Rect rect, androidx.constraintlayout.widget.b bVar, int i4, int i5) {
        int i6 = bVar.f4167e;
        if (i6 != 0) {
            A(rect, this.a, i6, i4, i5);
        }
        o oVar = this.f3787g;
        oVar.f3810d = 0.0f;
        oVar.f3811e = 0.0f;
        y(oVar);
        this.f3787g.r(rect.left, rect.top, rect.width(), rect.height());
        b.a x4 = bVar.x(this.f3783c);
        this.f3787g.a(x4);
        this.f3793m = x4.f4173d.f4237g;
        this.f3789i.i(rect, bVar, i6, this.f3783c);
        this.G = x4.f4175f.f4257i;
        b.c cVar = x4.f4173d;
        this.I = cVar.f4241k;
        this.J = cVar.f4240j;
        Context context = this.f3782b.getContext();
        b.c cVar2 = x4.f4173d;
        this.K = p(context, cVar2.f4243m, cVar2.f4242l, cVar2.f4244n);
    }

    public void G(w.e eVar, View view, int i4, int i5, int i6) {
        o oVar = this.f3787g;
        oVar.f3810d = 0.0f;
        oVar.f3811e = 0.0f;
        Rect rect = new Rect();
        if (i4 == 1) {
            throw null;
        }
        if (i4 == 2) {
            throw null;
        }
        this.f3787g.r(rect.left, rect.top, rect.width(), rect.height());
        throw null;
    }

    public void H(View view) {
        this.f3782b = view;
        this.f3783c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f3785e = ((ConstraintLayout.LayoutParams) layoutParams).a();
        }
    }

    public void I(int i4, int i5, float f4, long j2) {
        ArrayList arrayList;
        String[] strArr;
        double[][] dArr;
        ConstraintAttribute constraintAttribute;
        w.f h4;
        ConstraintAttribute constraintAttribute2;
        Integer num;
        w.d g4;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap hashMap = new HashMap();
        int i6 = this.F;
        if (i6 != d.f3663f) {
            this.f3787g.f3818l = i6;
        }
        this.f3789i.g(this.f3790j, hashSet2);
        ArrayList arrayList2 = this.A;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar instanceof h) {
                    h hVar = (h) dVar;
                    w(new o(i4, i5, hVar, this.f3787g, this.f3788h));
                    int i7 = hVar.f3718g;
                    if (i7 != d.f3663f) {
                        this.f3786f = i7;
                    }
                } else if (dVar instanceof f) {
                    dVar.d(hashSet3);
                } else if (dVar instanceof j) {
                    dVar.d(hashSet);
                } else if (dVar instanceof k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((k) dVar);
                } else {
                    dVar.h(hashMap);
                    dVar.d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.E = (k[]) arrayList.toArray(new k[0]);
        }
        char c2 = 1;
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap();
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    Iterator it3 = this.A.iterator();
                    while (it3.hasNext()) {
                        d dVar2 = (d) it3.next();
                        HashMap hashMap2 = dVar2.f3667e;
                        if (hashMap2 != null && (constraintAttribute3 = (ConstraintAttribute) hashMap2.get(str2)) != null) {
                            sparseArray.append(dVar2.a, constraintAttribute3);
                        }
                    }
                    g4 = w.d.f(str, sparseArray);
                } else {
                    g4 = w.d.g(str);
                }
                if (g4 != null) {
                    g4.d(str);
                    this.C.put(str, g4);
                }
            }
            ArrayList arrayList3 = this.A;
            if (arrayList3 != null) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    d dVar3 = (d) it4.next();
                    if (dVar3 instanceof e) {
                        dVar3.a(this.C);
                    }
                }
            }
            this.f3789i.a(this.C, 0);
            this.f3790j.a(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int intValue = (!hashMap.containsKey(str3) || (num = (Integer) hashMap.get(str3)) == null) ? 0 : num.intValue();
                s.j jVar = (s.j) this.C.get(str3);
                if (jVar != null) {
                    jVar.e(intValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap();
            }
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String str4 = (String) it5.next();
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        Iterator it6 = this.A.iterator();
                        while (it6.hasNext()) {
                            d dVar4 = (d) it6.next();
                            HashMap hashMap3 = dVar4.f3667e;
                            if (hashMap3 != null && (constraintAttribute2 = (ConstraintAttribute) hashMap3.get(str5)) != null) {
                                sparseArray2.append(dVar4.a, constraintAttribute2);
                            }
                        }
                        h4 = w.f.g(str4, sparseArray2);
                    } else {
                        h4 = w.f.h(str4, j2);
                    }
                    if (h4 != null) {
                        h4.d(str4);
                        this.B.put(str4, h4);
                    }
                }
            }
            ArrayList arrayList4 = this.A;
            if (arrayList4 != null) {
                Iterator it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    d dVar5 = (d) it7.next();
                    if (dVar5 instanceof j) {
                        ((j) dVar5).U(this.B);
                    }
                }
            }
            for (String str6 : this.B.keySet()) {
                ((w.f) this.B.get(str6)).e(hashMap.containsKey(str6) ? ((Integer) hashMap.get(str6)).intValue() : 0);
            }
        }
        int size = this.f3805y.size();
        int i8 = size + 2;
        o[] oVarArr = new o[i8];
        oVarArr[0] = this.f3787g;
        oVarArr[size + 1] = this.f3788h;
        if (this.f3805y.size() > 0 && this.f3786f == -1) {
            this.f3786f = 0;
        }
        Iterator it8 = this.f3805y.iterator();
        int i9 = 1;
        while (it8.hasNext()) {
            oVarArr[i9] = (o) it8.next();
            i9++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f3788h.f3822p.keySet()) {
            if (this.f3787g.f3822p.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f3801u = strArr2;
        this.f3802v = new int[strArr2.length];
        int i10 = 0;
        while (true) {
            strArr = this.f3801u;
            if (i10 >= strArr.length) {
                break;
            }
            String str8 = strArr[i10];
            this.f3802v[i10] = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= i8) {
                    break;
                }
                if (oVarArr[i11].f3822p.containsKey(str8) && (constraintAttribute = (ConstraintAttribute) oVarArr[i11].f3822p.get(str8)) != null) {
                    int[] iArr = this.f3802v;
                    iArr[i10] = iArr[i10] + constraintAttribute.h();
                    break;
                }
                i11++;
            }
            i10++;
        }
        boolean z4 = oVarArr[0].f3818l != d.f3663f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i12 = 1; i12 < i8; i12++) {
            oVarArr[i12].e(oVarArr[i12 - 1], zArr, this.f3801u, z4);
        }
        int i13 = 0;
        for (int i14 = 1; i14 < length; i14++) {
            if (zArr[i14]) {
                i13++;
            }
        }
        this.f3798r = new int[i13];
        int i15 = 2;
        int max = Math.max(2, i13);
        this.f3799s = new double[max];
        this.f3800t = new double[max];
        int i16 = 0;
        for (int i17 = 1; i17 < length; i17++) {
            if (zArr[i17]) {
                this.f3798r[i16] = i17;
                i16++;
            }
        }
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i8, this.f3798r.length);
        double[] dArr3 = new double[i8];
        for (int i18 = 0; i18 < i8; i18++) {
            oVarArr[i18].f(dArr2[i18], this.f3798r);
            dArr3[i18] = oVarArr[i18].f3810d;
        }
        int i19 = 0;
        while (true) {
            int[] iArr2 = this.f3798r;
            if (i19 >= iArr2.length) {
                break;
            }
            if (iArr2[i19] < o.f3807u.length) {
                String str9 = o.f3807u[this.f3798r[i19]] + " [";
                for (int i20 = 0; i20 < i8; i20++) {
                    str9 = str9 + dArr2[i20][i19];
                }
            }
            i19++;
        }
        this.f3791k = new s.b[this.f3801u.length + 1];
        int i21 = 0;
        while (true) {
            String[] strArr3 = this.f3801u;
            if (i21 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i21];
            int i22 = 0;
            int i23 = 0;
            double[] dArr4 = null;
            double[][] dArr5 = null;
            while (i22 < i8) {
                if (oVarArr[i22].l(str10)) {
                    if (dArr5 == null) {
                        dArr4 = new double[i8];
                        int[] iArr3 = new int[i15];
                        iArr3[c2] = oVarArr[i22].j(str10);
                        iArr3[0] = i8;
                        dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    }
                    o oVar = oVarArr[i22];
                    dArr = dArr2;
                    dArr4[i23] = oVar.f3810d;
                    oVar.i(str10, dArr5[i23], 0);
                    i23++;
                } else {
                    dArr = dArr2;
                }
                i22++;
                dArr2 = dArr;
                i15 = 2;
                c2 = 1;
            }
            i21++;
            this.f3791k[i21] = s.b.a(this.f3786f, Arrays.copyOf(dArr4, i23), (double[][]) Arrays.copyOf(dArr5, i23));
            dArr2 = dArr2;
            i15 = 2;
            c2 = 1;
        }
        this.f3791k[0] = s.b.a(this.f3786f, dArr3, dArr2);
        if (oVarArr[0].f3818l != d.f3663f) {
            int[] iArr4 = new int[i8];
            double[] dArr6 = new double[i8];
            double[][] dArr7 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i8, 2);
            for (int i24 = 0; i24 < i8; i24++) {
                iArr4[i24] = oVarArr[i24].f3818l;
                dArr6[i24] = r9.f3810d;
                double[] dArr8 = dArr7[i24];
                dArr8[0] = r9.f3812f;
                dArr8[1] = r9.f3813g;
            }
            this.f3792l = s.b.b(iArr4, dArr6, dArr7);
        }
        this.D = new HashMap();
        if (this.A != null) {
            Iterator it9 = hashSet3.iterator();
            float f5 = Float.NaN;
            while (it9.hasNext()) {
                String str11 = (String) it9.next();
                w.c i25 = w.c.i(str11);
                if (i25 != null) {
                    if (i25.h() && Float.isNaN(f5)) {
                        f5 = s();
                    }
                    i25.f(str11);
                    this.D.put(str11, i25);
                }
            }
            Iterator it10 = this.A.iterator();
            while (it10.hasNext()) {
                d dVar6 = (d) it10.next();
                if (dVar6 instanceof f) {
                    ((f) dVar6).Y(this.D);
                }
            }
            Iterator it11 = this.D.values().iterator();
            while (it11.hasNext()) {
                ((w.c) it11.next()).g(f5);
            }
        }
    }

    public void J(m mVar) {
        this.f3787g.u(mVar, mVar.f3787g);
        this.f3788h.u(mVar, mVar.f3788h);
    }

    public void a(d dVar) {
        this.A.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ArrayList arrayList) {
        this.A.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] h4 = this.f3791k[0].h();
        if (iArr != null) {
            Iterator it = this.f3805y.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                iArr[i4] = ((o) it.next()).f3823q;
                i4++;
            }
        }
        int i5 = 0;
        for (int i6 = 0; i6 < h4.length; i6++) {
            this.f3791k[0].d(h4[i6], this.f3799s);
            this.f3787g.g(h4[i6], this.f3798r, this.f3799s, fArr, i5);
            i5 += 2;
        }
        return i5 / 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(float[] fArr, int i4) {
        int i5 = i4;
        float f4 = 1.0f;
        float f5 = 1.0f / (i5 - 1);
        HashMap hashMap = this.C;
        s.j jVar = hashMap == null ? null : (s.j) hashMap.get("translationX");
        HashMap hashMap2 = this.C;
        s.j jVar2 = hashMap2 == null ? null : (s.j) hashMap2.get("translationY");
        HashMap hashMap3 = this.D;
        w.c cVar = hashMap3 == null ? null : (w.c) hashMap3.get("translationX");
        HashMap hashMap4 = this.D;
        w.c cVar2 = hashMap4 != null ? (w.c) hashMap4.get("translationY") : null;
        int i6 = 0;
        while (i6 < i5) {
            float f6 = i6 * f5;
            float f7 = this.f3795o;
            float f8 = 0.0f;
            if (f7 != f4) {
                float f9 = this.f3794n;
                if (f6 < f9) {
                    f6 = 0.0f;
                }
                if (f6 > f9 && f6 < 1.0d) {
                    f6 = Math.min((f6 - f9) * f7, f4);
                }
            }
            double d3 = f6;
            s.c cVar3 = this.f3787g.f3808b;
            Iterator it = this.f3805y.iterator();
            float f10 = Float.NaN;
            while (it.hasNext()) {
                o oVar = (o) it.next();
                s.c cVar4 = oVar.f3808b;
                if (cVar4 != null) {
                    float f11 = oVar.f3810d;
                    if (f11 < f6) {
                        f8 = f11;
                        cVar3 = cVar4;
                    } else if (Float.isNaN(f10)) {
                        f10 = oVar.f3810d;
                    }
                }
            }
            if (cVar3 != null) {
                if (Float.isNaN(f10)) {
                    f10 = 1.0f;
                }
                d3 = (((float) cVar3.a((f6 - f8) / r16)) * (f10 - f8)) + f8;
            }
            this.f3791k[0].d(d3, this.f3799s);
            s.b bVar = this.f3792l;
            if (bVar != null) {
                double[] dArr = this.f3799s;
                if (dArr.length > 0) {
                    bVar.d(d3, dArr);
                }
            }
            int i7 = i6 * 2;
            this.f3787g.g(d3, this.f3798r, this.f3799s, fArr, i7);
            if (cVar != null) {
                fArr[i7] = fArr[i7] + cVar.a(f6);
            } else if (jVar != null) {
                fArr[i7] = fArr[i7] + jVar.a(f6);
            }
            if (cVar2 != null) {
                int i8 = i7 + 1;
                fArr[i8] = fArr[i8] + cVar2.a(f6);
            } else if (jVar2 != null) {
                int i9 = i7 + 1;
                fArr[i9] = fArr[i9] + jVar2.a(f6);
            }
            i6++;
            i5 = i4;
            f4 = 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(float f4, float[] fArr, int i4) {
        this.f3791k[0].d(g(f4, null), this.f3799s);
        this.f3787g.k(this.f3798r, this.f3799s, fArr, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(boolean z4) {
        if (!"button".equals(androidx.constraintlayout.motion.widget.a.d(this.f3782b)) || this.E == null) {
            return;
        }
        int i4 = 0;
        while (true) {
            k[] kVarArr = this.E;
            if (i4 >= kVarArr.length) {
                return;
            }
            kVarArr[i4].y(z4 ? -100.0f : 100.0f, this.f3782b);
            i4++;
        }
    }

    public int h() {
        return this.f3787g.f3819m;
    }

    public void i(double d3, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f3791k[0].d(d3, dArr);
        this.f3791k[0].g(d3, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f3787g.h(d3, this.f3798r, dArr, fArr, dArr2, fArr2);
    }

    public float j() {
        return this.f3796p;
    }

    public float k() {
        return this.f3797q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(float f4, float f5, float f6, float[] fArr) {
        double[] dArr;
        float g4 = g(f4, this.f3806z);
        s.b[] bVarArr = this.f3791k;
        int i4 = 0;
        if (bVarArr == null) {
            o oVar = this.f3788h;
            float f7 = oVar.f3812f;
            o oVar2 = this.f3787g;
            float f8 = f7 - oVar2.f3812f;
            float f9 = oVar.f3813g - oVar2.f3813g;
            float f10 = (oVar.f3814h - oVar2.f3814h) + f8;
            float f11 = (oVar.f3815i - oVar2.f3815i) + f9;
            fArr[0] = (f8 * (1.0f - f5)) + (f10 * f5);
            fArr[1] = (f9 * (1.0f - f6)) + (f11 * f6);
            return;
        }
        double d3 = g4;
        bVarArr[0].g(d3, this.f3800t);
        this.f3791k[0].d(d3, this.f3799s);
        float f12 = this.f3806z[0];
        while (true) {
            dArr = this.f3800t;
            if (i4 >= dArr.length) {
                break;
            }
            dArr[i4] = dArr[i4] * f12;
            i4++;
        }
        s.b bVar = this.f3792l;
        if (bVar == null) {
            this.f3787g.s(f5, f6, fArr, this.f3798r, dArr, this.f3799s);
            return;
        }
        double[] dArr2 = this.f3799s;
        if (dArr2.length > 0) {
            bVar.d(d3, dArr2);
            this.f3792l.g(d3, this.f3800t);
            this.f3787g.s(f5, f6, fArr, this.f3798r, this.f3800t, this.f3799s);
        }
    }

    public int m() {
        int i4 = this.f3787g.f3809c;
        Iterator it = this.f3805y.iterator();
        while (it.hasNext()) {
            i4 = Math.max(i4, ((o) it.next()).f3809c);
        }
        return Math.max(i4, this.f3788h.f3809c);
    }

    public float n() {
        return this.f3788h.f3812f;
    }

    public float o() {
        return this.f3788h.f3813g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o q(int i4) {
        return (o) this.f3805y.get(i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(float f4, int i4, int i5, float f5, float f6, float[] fArr) {
        float g4 = g(f4, this.f3806z);
        HashMap hashMap = this.C;
        s.j jVar = hashMap == null ? null : (s.j) hashMap.get("translationX");
        HashMap hashMap2 = this.C;
        s.j jVar2 = hashMap2 == null ? null : (s.j) hashMap2.get("translationY");
        HashMap hashMap3 = this.C;
        s.j jVar3 = hashMap3 == null ? null : (s.j) hashMap3.get("rotation");
        HashMap hashMap4 = this.C;
        s.j jVar4 = hashMap4 == null ? null : (s.j) hashMap4.get("scaleX");
        HashMap hashMap5 = this.C;
        s.j jVar5 = hashMap5 == null ? null : (s.j) hashMap5.get("scaleY");
        HashMap hashMap6 = this.D;
        w.c cVar = hashMap6 == null ? null : (w.c) hashMap6.get("translationX");
        HashMap hashMap7 = this.D;
        w.c cVar2 = hashMap7 == null ? null : (w.c) hashMap7.get("translationY");
        HashMap hashMap8 = this.D;
        w.c cVar3 = hashMap8 == null ? null : (w.c) hashMap8.get("rotation");
        HashMap hashMap9 = this.D;
        w.c cVar4 = hashMap9 == null ? null : (w.c) hashMap9.get("scaleX");
        HashMap hashMap10 = this.D;
        w.c cVar5 = hashMap10 != null ? (w.c) hashMap10.get("scaleY") : null;
        s.p pVar = new s.p();
        pVar.b();
        pVar.d(jVar3, g4);
        pVar.h(jVar, jVar2, g4);
        pVar.f(jVar4, jVar5, g4);
        pVar.c(cVar3, g4);
        pVar.g(cVar, cVar2, g4);
        pVar.e(cVar4, cVar5, g4);
        s.b bVar = this.f3792l;
        if (bVar != null) {
            double[] dArr = this.f3799s;
            if (dArr.length > 0) {
                double d3 = g4;
                bVar.d(d3, dArr);
                this.f3792l.g(d3, this.f3800t);
                this.f3787g.s(f5, f6, fArr, this.f3798r, this.f3800t, this.f3799s);
            }
            pVar.a(f5, f6, i4, i5, fArr);
            return;
        }
        int i6 = 0;
        if (this.f3791k == null) {
            o oVar = this.f3788h;
            float f7 = oVar.f3812f;
            o oVar2 = this.f3787g;
            float f8 = f7 - oVar2.f3812f;
            w.c cVar6 = cVar5;
            float f9 = oVar.f3813g - oVar2.f3813g;
            w.c cVar7 = cVar4;
            float f10 = (oVar.f3814h - oVar2.f3814h) + f8;
            float f11 = (oVar.f3815i - oVar2.f3815i) + f9;
            fArr[0] = (f8 * (1.0f - f5)) + (f10 * f5);
            fArr[1] = (f9 * (1.0f - f6)) + (f11 * f6);
            pVar.b();
            pVar.d(jVar3, g4);
            pVar.h(jVar, jVar2, g4);
            pVar.f(jVar4, jVar5, g4);
            pVar.c(cVar3, g4);
            pVar.g(cVar, cVar2, g4);
            pVar.e(cVar7, cVar6, g4);
            pVar.a(f5, f6, i4, i5, fArr);
            return;
        }
        double g5 = g(g4, this.f3806z);
        this.f3791k[0].g(g5, this.f3800t);
        this.f3791k[0].d(g5, this.f3799s);
        float f12 = this.f3806z[0];
        while (true) {
            double[] dArr2 = this.f3800t;
            if (i6 >= dArr2.length) {
                this.f3787g.s(f5, f6, fArr, this.f3798r, dArr2, this.f3799s);
                pVar.a(f5, f6, i4, i5, fArr);
                return;
            } else {
                dArr2[i6] = dArr2[i6] * f12;
                i6++;
            }
        }
    }

    public float t() {
        return this.f3787g.f3812f;
    }

    public String toString() {
        return " start: x: " + this.f3787g.f3812f + " y: " + this.f3787g.f3813g + " end: x: " + this.f3788h.f3812f + " y: " + this.f3788h.f3813g;
    }

    public float u() {
        return this.f3787g.f3813g;
    }

    public View v() {
        return this.f3782b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x(View view, float f4, long j2, s.d dVar) {
        f.d dVar2;
        boolean z4;
        int i4;
        double d3;
        float g4 = g(f4, null);
        int i5 = this.I;
        if (i5 != d.f3663f) {
            float f5 = 1.0f / i5;
            float floor = ((float) Math.floor(g4 / f5)) * f5;
            float f6 = (g4 % f5) / f5;
            if (!Float.isNaN(this.J)) {
                f6 = (f6 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            g4 = ((interpolator != null ? interpolator.getInterpolation(f6) : ((double) f6) > 0.5d ? 1.0f : 0.0f) * f5) + floor;
        }
        float f7 = g4;
        HashMap hashMap = this.C;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((w.d) it.next()).h(view, f7);
            }
        }
        HashMap hashMap2 = this.B;
        if (hashMap2 != null) {
            f.d dVar3 = null;
            boolean z5 = false;
            for (w.f fVar : hashMap2.values()) {
                if (fVar instanceof f.d) {
                    dVar3 = (f.d) fVar;
                } else {
                    z5 |= fVar.i(view, f7, j2, dVar);
                }
            }
            z4 = z5;
            dVar2 = dVar3;
        } else {
            dVar2 = null;
            z4 = false;
        }
        s.b[] bVarArr = this.f3791k;
        if (bVarArr != null) {
            double d4 = f7;
            bVarArr[0].d(d4, this.f3799s);
            this.f3791k[0].g(d4, this.f3800t);
            s.b bVar = this.f3792l;
            if (bVar != null) {
                double[] dArr = this.f3799s;
                if (dArr.length > 0) {
                    bVar.d(d4, dArr);
                    this.f3792l.g(d4, this.f3800t);
                }
            }
            if (this.L) {
                d3 = d4;
            } else {
                d3 = d4;
                this.f3787g.t(f7, view, this.f3798r, this.f3799s, this.f3800t, null, this.f3784d);
                this.f3784d = false;
            }
            if (this.G != d.f3663f) {
                if (this.H == null) {
                    this.H = ((View) view.getParent()).findViewById(this.G);
                }
                if (this.H != null) {
                    float top = (r1.getTop() + this.H.getBottom()) / 2.0f;
                    float left = (this.H.getLeft() + this.H.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(left - view.getLeft());
                        view.setPivotY(top - view.getTop());
                    }
                }
            }
            HashMap hashMap3 = this.C;
            if (hashMap3 != null) {
                for (s.j jVar : hashMap3.values()) {
                    if (jVar instanceof d.C0141d) {
                        double[] dArr2 = this.f3800t;
                        if (dArr2.length > 1) {
                            ((d.C0141d) jVar).i(view, f7, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (dVar2 != null) {
                double[] dArr3 = this.f3800t;
                i4 = 1;
                z4 |= dVar2.j(view, dVar, f7, j2, dArr3[0], dArr3[1]);
            } else {
                i4 = 1;
            }
            int i6 = i4;
            while (true) {
                s.b[] bVarArr2 = this.f3791k;
                if (i6 >= bVarArr2.length) {
                    break;
                }
                bVarArr2[i6].e(d3, this.f3804x);
                w.a.b((ConstraintAttribute) this.f3787g.f3822p.get(this.f3801u[i6 - 1]), view, this.f3804x);
                i6++;
            }
            l lVar = this.f3789i;
            if (lVar.f3758c == 0) {
                if (f7 <= 0.0f) {
                    view.setVisibility(lVar.f3759d);
                } else if (f7 >= 1.0f) {
                    view.setVisibility(this.f3790j.f3759d);
                } else if (this.f3790j.f3759d != lVar.f3759d) {
                    view.setVisibility(0);
                }
            }
            if (this.E != null) {
                int i7 = 0;
                while (true) {
                    k[] kVarArr = this.E;
                    if (i7 >= kVarArr.length) {
                        break;
                    }
                    kVarArr[i7].y(f7, view);
                    i7++;
                }
            }
        } else {
            i4 = 1;
            o oVar = this.f3787g;
            float f8 = oVar.f3812f;
            o oVar2 = this.f3788h;
            float f9 = f8 + ((oVar2.f3812f - f8) * f7);
            float f10 = oVar.f3813g;
            float f11 = f10 + ((oVar2.f3813g - f10) * f7);
            float f12 = oVar.f3814h;
            float f13 = oVar2.f3814h;
            float f14 = oVar.f3815i;
            float f15 = oVar2.f3815i;
            float f16 = f9 + 0.5f;
            int i8 = (int) f16;
            float f17 = f11 + 0.5f;
            int i9 = (int) f17;
            int i10 = (int) (f16 + ((f13 - f12) * f7) + f12);
            int i11 = (int) (f17 + ((f15 - f14) * f7) + f14);
            int i12 = i10 - i8;
            int i13 = i11 - i9;
            if (f13 != f12 || f15 != f14 || this.f3784d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
                this.f3784d = false;
            }
            view.layout(i8, i9, i10, i11);
        }
        HashMap hashMap4 = this.D;
        if (hashMap4 != null) {
            for (w.c cVar : hashMap4.values()) {
                if (cVar instanceof c.d) {
                    double[] dArr4 = this.f3800t;
                    ((c.d) cVar).k(view, f7, dArr4[0], dArr4[i4]);
                } else {
                    cVar.j(view, f7);
                }
            }
        }
        return z4;
    }

    public void z() {
        this.f3784d = true;
    }
}
