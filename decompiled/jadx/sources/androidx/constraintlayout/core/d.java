package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class d {

    /* renamed from: s, reason: collision with root package name */
    public static boolean f3233s = false;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f3234t = true;

    /* renamed from: u, reason: collision with root package name */
    public static boolean f3235u = true;

    /* renamed from: v, reason: collision with root package name */
    public static boolean f3236v = true;

    /* renamed from: w, reason: collision with root package name */
    public static boolean f3237w;

    /* renamed from: x, reason: collision with root package name */
    public static long f3238x;

    /* renamed from: y, reason: collision with root package name */
    public static long f3239y;

    /* renamed from: e, reason: collision with root package name */
    private a f3243e;

    /* renamed from: o, reason: collision with root package name */
    final c f3253o;

    /* renamed from: r, reason: collision with root package name */
    private a f3256r;
    private int a = AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3240b = false;

    /* renamed from: c, reason: collision with root package name */
    int f3241c = 0;

    /* renamed from: d, reason: collision with root package name */
    private HashMap f3242d = null;

    /* renamed from: f, reason: collision with root package name */
    private int f3244f = 32;

    /* renamed from: g, reason: collision with root package name */
    private int f3245g = 32;

    /* renamed from: i, reason: collision with root package name */
    public boolean f3247i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3248j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean[] f3249k = new boolean[32];

    /* renamed from: l, reason: collision with root package name */
    int f3250l = 1;

    /* renamed from: m, reason: collision with root package name */
    int f3251m = 0;

    /* renamed from: n, reason: collision with root package name */
    private int f3252n = 32;

    /* renamed from: p, reason: collision with root package name */
    private SolverVariable[] f3254p = new SolverVariable[AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT];

    /* renamed from: q, reason: collision with root package name */
    private int f3255q = 0;

    /* renamed from: h, reason: collision with root package name */
    androidx.constraintlayout.core.b[] f3246h = new androidx.constraintlayout.core.b[32];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a(a aVar);

        SolverVariable b(d dVar, boolean[] zArr);

        void c(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends androidx.constraintlayout.core.b {
        b(c cVar) {
            this.f3228e = new h(this, cVar);
        }
    }

    public d() {
        D();
        c cVar = new c();
        this.f3253o = cVar;
        this.f3243e = new g(cVar);
        if (f3237w) {
            this.f3256r = new b(cVar);
        } else {
            this.f3256r = new androidx.constraintlayout.core.b(cVar);
        }
    }

    private int C(a aVar, boolean z4) {
        for (int i4 = 0; i4 < this.f3250l; i4++) {
            this.f3249k[i4] = false;
        }
        boolean z5 = false;
        int i5 = 0;
        while (!z5) {
            i5++;
            if (i5 >= this.f3250l * 2) {
                return i5;
            }
            if (aVar.getKey() != null) {
                this.f3249k[aVar.getKey().f3193d] = true;
            }
            SolverVariable b2 = aVar.b(this, this.f3249k);
            if (b2 != null) {
                boolean[] zArr = this.f3249k;
                int i6 = b2.f3193d;
                if (zArr[i6]) {
                    return i5;
                }
                zArr[i6] = true;
            }
            if (b2 != null) {
                float f4 = Float.MAX_VALUE;
                int i7 = -1;
                for (int i8 = 0; i8 < this.f3251m; i8++) {
                    androidx.constraintlayout.core.b bVar = this.f3246h[i8];
                    if (bVar.a.f3200k != SolverVariable.Type.UNRESTRICTED && !bVar.f3229f && bVar.t(b2)) {
                        float j2 = bVar.f3228e.j(b2);
                        if (j2 < 0.0f) {
                            float f5 = (-bVar.f3225b) / j2;
                            if (f5 < f4) {
                                i7 = i8;
                                f4 = f5;
                            }
                        }
                    }
                }
                if (i7 > -1) {
                    androidx.constraintlayout.core.b bVar2 = this.f3246h[i7];
                    bVar2.a.f3194e = -1;
                    bVar2.x(b2);
                    SolverVariable solverVariable = bVar2.a;
                    solverVariable.f3194e = i7;
                    solverVariable.i(this, bVar2);
                }
            } else {
                z5 = true;
            }
        }
        return i5;
    }

    private void D() {
        int i4 = 0;
        if (f3237w) {
            while (i4 < this.f3251m) {
                androidx.constraintlayout.core.b bVar = this.f3246h[i4];
                if (bVar != null) {
                    this.f3253o.a.a(bVar);
                }
                this.f3246h[i4] = null;
                i4++;
            }
            return;
        }
        while (i4 < this.f3251m) {
            androidx.constraintlayout.core.b bVar2 = this.f3246h[i4];
            if (bVar2 != null) {
                this.f3253o.f3230b.a(bVar2);
            }
            this.f3246h[i4] = null;
            i4++;
        }
    }

    private SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.f3253o.f3231c.b();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.h(type, str);
        } else {
            solverVariable.f();
            solverVariable.h(type, str);
        }
        int i4 = this.f3255q;
        int i5 = this.a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.a = i6;
            this.f3254p = (SolverVariable[]) Arrays.copyOf(this.f3254p, i6);
        }
        SolverVariable[] solverVariableArr = this.f3254p;
        int i7 = this.f3255q;
        this.f3255q = i7 + 1;
        solverVariableArr[i7] = solverVariable;
        return solverVariable;
    }

    private void l(androidx.constraintlayout.core.b bVar) {
        int i4;
        if (f3235u && bVar.f3229f) {
            bVar.a.g(this, bVar.f3225b);
        } else {
            androidx.constraintlayout.core.b[] bVarArr = this.f3246h;
            int i5 = this.f3251m;
            bVarArr[i5] = bVar;
            SolverVariable solverVariable = bVar.a;
            solverVariable.f3194e = i5;
            this.f3251m = i5 + 1;
            solverVariable.i(this, bVar);
        }
        if (f3235u && this.f3240b) {
            int i6 = 0;
            while (i6 < this.f3251m) {
                if (this.f3246h[i6] == null) {
                    System.out.println("WTF");
                }
                androidx.constraintlayout.core.b bVar2 = this.f3246h[i6];
                if (bVar2 != null && bVar2.f3229f) {
                    bVar2.a.g(this, bVar2.f3225b);
                    if (f3237w) {
                        this.f3253o.a.a(bVar2);
                    } else {
                        this.f3253o.f3230b.a(bVar2);
                    }
                    this.f3246h[i6] = null;
                    int i7 = i6 + 1;
                    int i8 = i7;
                    while (true) {
                        i4 = this.f3251m;
                        if (i7 >= i4) {
                            break;
                        }
                        androidx.constraintlayout.core.b[] bVarArr2 = this.f3246h;
                        int i9 = i7 - 1;
                        androidx.constraintlayout.core.b bVar3 = bVarArr2[i7];
                        bVarArr2[i9] = bVar3;
                        SolverVariable solverVariable2 = bVar3.a;
                        if (solverVariable2.f3194e == i7) {
                            solverVariable2.f3194e = i9;
                        }
                        i8 = i7;
                        i7++;
                    }
                    if (i8 < i4) {
                        this.f3246h[i8] = null;
                    }
                    this.f3251m = i4 - 1;
                    i6--;
                }
                i6++;
            }
            this.f3240b = false;
        }
    }

    private void n() {
        for (int i4 = 0; i4 < this.f3251m; i4++) {
            androidx.constraintlayout.core.b bVar = this.f3246h[i4];
            bVar.a.f3196g = bVar.f3225b;
        }
    }

    public static androidx.constraintlayout.core.b s(d dVar, SolverVariable solverVariable, SolverVariable solverVariable2, float f4) {
        return dVar.r().j(solverVariable, solverVariable2, f4);
    }

    private int u(a aVar) {
        for (int i4 = 0; i4 < this.f3251m; i4++) {
            androidx.constraintlayout.core.b bVar = this.f3246h[i4];
            if (bVar.a.f3200k != SolverVariable.Type.UNRESTRICTED && bVar.f3225b < 0.0f) {
                boolean z4 = false;
                int i5 = 0;
                while (!z4) {
                    i5++;
                    float f4 = Float.MAX_VALUE;
                    int i6 = 0;
                    int i7 = -1;
                    int i8 = -1;
                    int i9 = 0;
                    while (true) {
                        if (i6 >= this.f3251m) {
                            break;
                        }
                        androidx.constraintlayout.core.b bVar2 = this.f3246h[i6];
                        if (bVar2.a.f3200k != SolverVariable.Type.UNRESTRICTED && !bVar2.f3229f && bVar2.f3225b < 0.0f) {
                            int i10 = 9;
                            if (f3236v) {
                                int f5 = bVar2.f3228e.f();
                                int i11 = 0;
                                while (i11 < f5) {
                                    SolverVariable b2 = bVar2.f3228e.b(i11);
                                    float j2 = bVar2.f3228e.j(b2);
                                    if (j2 > 0.0f) {
                                        int i12 = 0;
                                        while (i12 < i10) {
                                            float f6 = b2.f3198i[i12] / j2;
                                            if ((f6 < f4 && i12 == i9) || i12 > i9) {
                                                i9 = i12;
                                                i8 = b2.f3193d;
                                                i7 = i6;
                                                f4 = f6;
                                            }
                                            i12++;
                                            i10 = 9;
                                        }
                                    }
                                    i11++;
                                    i10 = 9;
                                }
                            } else {
                                for (int i13 = 1; i13 < this.f3250l; i13++) {
                                    SolverVariable solverVariable = this.f3253o.f3232d[i13];
                                    float j4 = bVar2.f3228e.j(solverVariable);
                                    if (j4 > 0.0f) {
                                        for (int i14 = 0; i14 < 9; i14++) {
                                            float f7 = solverVariable.f3198i[i14] / j4;
                                            if ((f7 < f4 && i14 == i9) || i14 > i9) {
                                                i7 = i6;
                                                i8 = i13;
                                                i9 = i14;
                                                f4 = f7;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i6++;
                    }
                    if (i7 != -1) {
                        androidx.constraintlayout.core.b bVar3 = this.f3246h[i7];
                        bVar3.a.f3194e = -1;
                        bVar3.x(this.f3253o.f3232d[i8]);
                        SolverVariable solverVariable2 = bVar3.a;
                        solverVariable2.f3194e = i7;
                        solverVariable2.i(this, bVar3);
                    } else {
                        z4 = true;
                    }
                    if (i5 > this.f3250l / 2) {
                        z4 = true;
                    }
                }
                return i5;
            }
        }
        return 0;
    }

    public static r.a x() {
        return null;
    }

    private void z() {
        int i4 = this.f3244f * 2;
        this.f3244f = i4;
        this.f3246h = (androidx.constraintlayout.core.b[]) Arrays.copyOf(this.f3246h, i4);
        c cVar = this.f3253o;
        cVar.f3232d = (SolverVariable[]) Arrays.copyOf(cVar.f3232d, this.f3244f);
        int i5 = this.f3244f;
        this.f3249k = new boolean[i5];
        this.f3245g = i5;
        this.f3252n = i5;
    }

    public void A() {
        if (this.f3243e.isEmpty()) {
            n();
            return;
        }
        if (!this.f3247i && !this.f3248j) {
            B(this.f3243e);
            return;
        }
        for (int i4 = 0; i4 < this.f3251m; i4++) {
            if (!this.f3246h[i4].f3229f) {
                B(this.f3243e);
                return;
            }
        }
        n();
    }

    void B(a aVar) {
        u(aVar);
        C(aVar, false);
        n();
    }

    public void E() {
        c cVar;
        int i4 = 0;
        while (true) {
            cVar = this.f3253o;
            SolverVariable[] solverVariableArr = cVar.f3232d;
            if (i4 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i4];
            if (solverVariable != null) {
                solverVariable.f();
            }
            i4++;
        }
        cVar.f3231c.c(this.f3254p, this.f3255q);
        this.f3255q = 0;
        Arrays.fill(this.f3253o.f3232d, (Object) null);
        HashMap hashMap = this.f3242d;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f3241c = 0;
        this.f3243e.clear();
        this.f3250l = 1;
        for (int i5 = 0; i5 < this.f3251m; i5++) {
            androidx.constraintlayout.core.b bVar = this.f3246h[i5];
            if (bVar != null) {
                bVar.f3226c = false;
            }
        }
        D();
        this.f3251m = 0;
        if (f3237w) {
            this.f3256r = new b(this.f3253o);
        } else {
            this.f3256r = new androidx.constraintlayout.core.b(this.f3253o);
        }
    }

    public void b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f4, int i4) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable q4 = q(constraintWidget.q(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable q5 = q(constraintWidget.q(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable q6 = q(constraintWidget.q(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable q7 = q(constraintWidget.q(type4));
        SolverVariable q8 = q(constraintWidget2.q(type));
        SolverVariable q9 = q(constraintWidget2.q(type2));
        SolverVariable q10 = q(constraintWidget2.q(type3));
        SolverVariable q11 = q(constraintWidget2.q(type4));
        androidx.constraintlayout.core.b r4 = r();
        double d3 = f4;
        double d4 = i4;
        r4.q(q5, q7, q9, q11, (float) (Math.sin(d3) * d4));
        d(r4);
        androidx.constraintlayout.core.b r5 = r();
        r5.q(q4, q6, q8, q10, (float) (Math.cos(d3) * d4));
        d(r5);
    }

    public void c(SolverVariable solverVariable, SolverVariable solverVariable2, int i4, float f4, SolverVariable solverVariable3, SolverVariable solverVariable4, int i5, int i6) {
        androidx.constraintlayout.core.b r4 = r();
        r4.h(solverVariable, solverVariable2, i4, f4, solverVariable3, solverVariable4, i5);
        if (i6 != 8) {
            r4.d(this, i6);
        }
        d(r4);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(androidx.constraintlayout.core.b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            int r0 = r5.f3251m
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f3252n
            if (r0 >= r2) goto L12
            int r0 = r5.f3250l
            int r0 = r0 + r1
            int r2 = r5.f3245g
            if (r0 < r2) goto L15
        L12:
            r5.z()
        L15:
            boolean r0 = r6.f3229f
            r2 = 0
            if (r0 != 0) goto L84
            r6.D(r5)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L24
            return
        L24:
            r6.r()
            boolean r0 = r6.f(r5)
            if (r0 == 0) goto L7b
            androidx.constraintlayout.core.SolverVariable r0 = r5.p()
            r6.a = r0
            int r3 = r5.f3251m
            r5.l(r6)
            int r4 = r5.f3251m
            int r3 = r3 + r1
            if (r4 != r3) goto L7b
            androidx.constraintlayout.core.d$a r2 = r5.f3256r
            r2.a(r6)
            androidx.constraintlayout.core.d$a r2 = r5.f3256r
            r5.C(r2, r1)
            int r2 = r0.f3194e
            r3 = -1
            if (r2 != r3) goto L7c
            androidx.constraintlayout.core.SolverVariable r2 = r6.a
            if (r2 != r0) goto L59
            androidx.constraintlayout.core.SolverVariable r0 = r6.v(r0)
            if (r0 == 0) goto L59
            r6.x(r0)
        L59:
            boolean r0 = r6.f3229f
            if (r0 != 0) goto L62
            androidx.constraintlayout.core.SolverVariable r0 = r6.a
            r0.i(r5, r6)
        L62:
            boolean r0 = androidx.constraintlayout.core.d.f3237w
            if (r0 == 0) goto L6e
            androidx.constraintlayout.core.c r0 = r5.f3253o
            androidx.constraintlayout.core.e r0 = r0.a
            r0.a(r6)
            goto L75
        L6e:
            androidx.constraintlayout.core.c r0 = r5.f3253o
            androidx.constraintlayout.core.e r0 = r0.f3230b
            r0.a(r6)
        L75:
            int r0 = r5.f3251m
            int r0 = r0 - r1
            r5.f3251m = r0
            goto L7c
        L7b:
            r1 = r2
        L7c:
            boolean r0 = r6.s()
            if (r0 != 0) goto L83
            return
        L83:
            r2 = r1
        L84:
            if (r2 != 0) goto L89
            r5.l(r6)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.d.d(androidx.constraintlayout.core.b):void");
    }

    public androidx.constraintlayout.core.b e(SolverVariable solverVariable, SolverVariable solverVariable2, int i4, int i5) {
        if (f3234t && i5 == 8 && solverVariable2.f3197h && solverVariable.f3194e == -1) {
            solverVariable.g(this, solverVariable2.f3196g + i4);
            return null;
        }
        androidx.constraintlayout.core.b r4 = r();
        r4.n(solverVariable, solverVariable2, i4);
        if (i5 != 8) {
            r4.d(this, i5);
        }
        d(r4);
        return r4;
    }

    public void f(SolverVariable solverVariable, int i4) {
        if (f3234t && solverVariable.f3194e == -1) {
            float f4 = i4;
            solverVariable.g(this, f4);
            for (int i5 = 0; i5 < this.f3241c + 1; i5++) {
                SolverVariable solverVariable2 = this.f3253o.f3232d[i5];
                if (solverVariable2 != null && solverVariable2.f3204o && solverVariable2.f3205p == solverVariable.f3193d) {
                    solverVariable2.g(this, solverVariable2.f3206q + f4);
                }
            }
            return;
        }
        int i6 = solverVariable.f3194e;
        if (i6 == -1) {
            androidx.constraintlayout.core.b r4 = r();
            r4.i(solverVariable, i4);
            d(r4);
            return;
        }
        androidx.constraintlayout.core.b bVar = this.f3246h[i6];
        if (bVar.f3229f) {
            bVar.f3225b = i4;
            return;
        }
        if (bVar.f3228e.f() == 0) {
            bVar.f3229f = true;
            bVar.f3225b = i4;
        } else {
            androidx.constraintlayout.core.b r5 = r();
            r5.m(solverVariable, i4);
            d(r5);
        }
    }

    public void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i4, boolean z4) {
        androidx.constraintlayout.core.b r4 = r();
        SolverVariable t4 = t();
        t4.f3195f = 0;
        r4.o(solverVariable, solverVariable2, t4, i4);
        d(r4);
    }

    public void h(SolverVariable solverVariable, SolverVariable solverVariable2, int i4, int i5) {
        androidx.constraintlayout.core.b r4 = r();
        SolverVariable t4 = t();
        t4.f3195f = 0;
        r4.o(solverVariable, solverVariable2, t4, i4);
        if (i5 != 8) {
            m(r4, (int) (r4.f3228e.j(t4) * (-1.0f)), i5);
        }
        d(r4);
    }

    public void i(SolverVariable solverVariable, SolverVariable solverVariable2, int i4, boolean z4) {
        androidx.constraintlayout.core.b r4 = r();
        SolverVariable t4 = t();
        t4.f3195f = 0;
        r4.p(solverVariable, solverVariable2, t4, i4);
        d(r4);
    }

    public void j(SolverVariable solverVariable, SolverVariable solverVariable2, int i4, int i5) {
        androidx.constraintlayout.core.b r4 = r();
        SolverVariable t4 = t();
        t4.f3195f = 0;
        r4.p(solverVariable, solverVariable2, t4, i4);
        if (i5 != 8) {
            m(r4, (int) (r4.f3228e.j(t4) * (-1.0f)), i5);
        }
        d(r4);
    }

    public void k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f4, int i4) {
        androidx.constraintlayout.core.b r4 = r();
        r4.k(solverVariable, solverVariable2, solverVariable3, solverVariable4, f4);
        if (i4 != 8) {
            r4.d(this, i4);
        }
        d(r4);
    }

    void m(androidx.constraintlayout.core.b bVar, int i4, int i5) {
        bVar.e(o(i5, null), i4);
    }

    public SolverVariable o(int i4, String str) {
        if (this.f3250l + 1 >= this.f3245g) {
            z();
        }
        SolverVariable a3 = a(SolverVariable.Type.ERROR, str);
        int i5 = this.f3241c + 1;
        this.f3241c = i5;
        this.f3250l++;
        a3.f3193d = i5;
        a3.f3195f = i4;
        this.f3253o.f3232d[i5] = a3;
        this.f3243e.c(a3);
        return a3;
    }

    public SolverVariable p() {
        if (this.f3250l + 1 >= this.f3245g) {
            z();
        }
        SolverVariable a3 = a(SolverVariable.Type.SLACK, null);
        int i4 = this.f3241c + 1;
        this.f3241c = i4;
        this.f3250l++;
        a3.f3193d = i4;
        this.f3253o.f3232d[i4] = a3;
        return a3;
    }

    public SolverVariable q(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f3250l + 1 >= this.f3245g) {
            z();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.i();
            if (solverVariable == null) {
                constraintAnchor.s(this.f3253o);
                solverVariable = constraintAnchor.i();
            }
            int i4 = solverVariable.f3193d;
            if (i4 == -1 || i4 > this.f3241c || this.f3253o.f3232d[i4] == null) {
                if (i4 != -1) {
                    solverVariable.f();
                }
                int i5 = this.f3241c + 1;
                this.f3241c = i5;
                this.f3250l++;
                solverVariable.f3193d = i5;
                solverVariable.f3200k = SolverVariable.Type.UNRESTRICTED;
                this.f3253o.f3232d[i5] = solverVariable;
            }
        }
        return solverVariable;
    }

    public androidx.constraintlayout.core.b r() {
        androidx.constraintlayout.core.b bVar;
        if (f3237w) {
            bVar = (androidx.constraintlayout.core.b) this.f3253o.a.b();
            if (bVar == null) {
                bVar = new b(this.f3253o);
                f3239y++;
            } else {
                bVar.y();
            }
        } else {
            bVar = (androidx.constraintlayout.core.b) this.f3253o.f3230b.b();
            if (bVar == null) {
                bVar = new androidx.constraintlayout.core.b(this.f3253o);
                f3238x++;
            } else {
                bVar.y();
            }
        }
        SolverVariable.c();
        return bVar;
    }

    public SolverVariable t() {
        if (this.f3250l + 1 >= this.f3245g) {
            z();
        }
        SolverVariable a3 = a(SolverVariable.Type.SLACK, null);
        int i4 = this.f3241c + 1;
        this.f3241c = i4;
        this.f3250l++;
        a3.f3193d = i4;
        this.f3253o.f3232d[i4] = a3;
        return a3;
    }

    public void v(r.a aVar) {
    }

    public c w() {
        return this.f3253o;
    }

    public int y(Object obj) {
        SolverVariable i4 = ((ConstraintAnchor) obj).i();
        if (i4 != null) {
            return (int) (i4.f3196g + 0.5f);
        }
        return 0;
    }
}
