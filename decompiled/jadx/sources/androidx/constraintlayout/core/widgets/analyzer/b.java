package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b {
    private final ArrayList a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private a f3388b = new a();

    /* renamed from: c, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f3389c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: k, reason: collision with root package name */
        public static int f3390k = 0;

        /* renamed from: l, reason: collision with root package name */
        public static int f3391l = 1;

        /* renamed from: m, reason: collision with root package name */
        public static int f3392m = 2;
        public ConstraintWidget.DimensionBehaviour a;

        /* renamed from: b, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f3393b;

        /* renamed from: c, reason: collision with root package name */
        public int f3394c;

        /* renamed from: d, reason: collision with root package name */
        public int f3395d;

        /* renamed from: e, reason: collision with root package name */
        public int f3396e;

        /* renamed from: f, reason: collision with root package name */
        public int f3397f;

        /* renamed from: g, reason: collision with root package name */
        public int f3398g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f3399h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f3400i;

        /* renamed from: j, reason: collision with root package name */
        public int f3401j;
    }

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0012b {
        void a();

        void b(ConstraintWidget constraintWidget, a aVar);
    }

    public b(androidx.constraintlayout.core.widgets.d dVar) {
        this.f3389c = dVar;
    }

    private boolean a(InterfaceC0012b interfaceC0012b, ConstraintWidget constraintWidget, int i4) {
        this.f3388b.a = constraintWidget.C();
        this.f3388b.f3393b = constraintWidget.V();
        this.f3388b.f3394c = constraintWidget.Y();
        this.f3388b.f3395d = constraintWidget.z();
        a aVar = this.f3388b;
        aVar.f3400i = false;
        aVar.f3401j = i4;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z4 = dimensionBehaviour == dimensionBehaviour2;
        boolean z5 = aVar.f3393b == dimensionBehaviour2;
        boolean z6 = z4 && constraintWidget.f3308f0 > 0.0f;
        boolean z7 = z5 && constraintWidget.f3308f0 > 0.0f;
        if (z6 && constraintWidget.f3344y[0] == 4) {
            aVar.a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z7 && constraintWidget.f3344y[1] == 4) {
            aVar.f3393b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        interfaceC0012b.b(constraintWidget, aVar);
        constraintWidget.p1(this.f3388b.f3396e);
        constraintWidget.Q0(this.f3388b.f3397f);
        constraintWidget.P0(this.f3388b.f3399h);
        constraintWidget.F0(this.f3388b.f3398g);
        a aVar2 = this.f3388b;
        aVar2.f3401j = a.f3390k;
        return aVar2.f3400i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
    
        if (r8 != r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
    
        if (r5.f3308f0 <= 0.0f) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(androidx.constraintlayout.core.widgets.d r13) {
        /*
            r12 = this;
            java.util.ArrayList r0 = r13.V0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.Z1(r1)
            androidx.constraintlayout.core.widgets.analyzer.b$b r2 = r13.O1()
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r0) goto La4
            java.util.ArrayList r5 = r13.V0
            java.lang.Object r5 = r5.get(r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.f
            if (r6 == 0) goto L22
            goto La0
        L22:
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.a
            if (r6 == 0) goto L28
            goto La0
        L28:
            boolean r6 = r5.n0()
            if (r6 == 0) goto L30
            goto La0
        L30:
            if (r1 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.j r6 = r5.f3305e
            if (r6 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.l r7 = r5.f3307f
            if (r7 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.e r6 = r6.f3377e
            boolean r6 = r6.f3362j
            if (r6 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.e r6 = r7.f3377e
            boolean r6 = r6.f3362j
            if (r6 == 0) goto L47
            goto La0
        L47:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = r5.w(r3)
            r7 = 1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = r5.w(r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r6 != r9) goto L60
            int r10 = r5.f3340w
            if (r10 == r7) goto L60
            if (r8 != r9) goto L60
            int r10 = r5.f3342x
            if (r10 == r7) goto L60
            r10 = r7
            goto L61
        L60:
            r10 = r3
        L61:
            if (r10 != 0) goto L97
            boolean r11 = r13.Z1(r7)
            if (r11 == 0) goto L97
            boolean r11 = r5 instanceof androidx.constraintlayout.core.widgets.i
            if (r11 != 0) goto L97
            if (r6 != r9) goto L7c
            int r11 = r5.f3340w
            if (r11 != 0) goto L7c
            if (r8 == r9) goto L7c
            boolean r11 = r5.k0()
            if (r11 != 0) goto L7c
            r10 = r7
        L7c:
            if (r8 != r9) goto L8b
            int r11 = r5.f3342x
            if (r11 != 0) goto L8b
            if (r6 == r9) goto L8b
            boolean r11 = r5.k0()
            if (r11 != 0) goto L8b
            r10 = r7
        L8b:
            if (r6 == r9) goto L8f
            if (r8 != r9) goto L97
        L8f:
            float r6 = r5.f3308f0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L97
            goto L98
        L97:
            r7 = r10
        L98:
            if (r7 == 0) goto L9b
            goto La0
        L9b:
            int r6 = androidx.constraintlayout.core.widgets.analyzer.b.a.f3390k
            r12.a(r2, r5, r6)
        La0:
            int r4 = r4 + 1
            goto L12
        La4:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.b.b(androidx.constraintlayout.core.widgets.d):void");
    }

    private void c(androidx.constraintlayout.core.widgets.d dVar, String str, int i4, int i5, int i6) {
        dVar.getClass();
        int K = dVar.K();
        int J = dVar.J();
        dVar.f1(0);
        dVar.e1(0);
        dVar.p1(i5);
        dVar.Q0(i6);
        dVar.f1(K);
        dVar.e1(J);
        this.f3389c.d2(i4);
        this.f3389c.x1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    public long d(androidx.constraintlayout.core.widgets.d dVar, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        boolean z4;
        boolean z5;
        int i13;
        androidx.constraintlayout.core.widgets.d dVar2;
        int i14;
        boolean z6;
        boolean z7;
        int i15;
        int i16;
        boolean z8;
        int i17;
        b bVar = this;
        InterfaceC0012b O1 = dVar.O1();
        int size = dVar.V0.size();
        int Y = dVar.Y();
        int z9 = dVar.z();
        boolean b2 = androidx.constraintlayout.core.widgets.g.b(i4, 128);
        int i18 = 1;
        boolean z10 = b2 || androidx.constraintlayout.core.widgets.g.b(i4, 64);
        if (z10) {
            for (int i19 = 0; i19 < size; i19++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) dVar.V0.get(i19);
                ConstraintWidget.DimensionBehaviour C = constraintWidget.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z11 = (C == dimensionBehaviour) && (constraintWidget.V() == dimensionBehaviour) && constraintWidget.x() > 0.0f;
                if ((constraintWidget.k0() && z11) || ((constraintWidget.m0() && z11) || (constraintWidget instanceof androidx.constraintlayout.core.widgets.i) || constraintWidget.k0() || constraintWidget.m0())) {
                    z10 = false;
                    break;
                }
            }
        }
        if (z10) {
            boolean z12 = androidx.constraintlayout.core.d.f3233s;
        }
        boolean z13 = z10 & ((i7 == 1073741824 && i9 == 1073741824) || b2);
        int i20 = 2;
        if (z13) {
            int min = Math.min(dVar.I(), i8);
            int min2 = Math.min(dVar.H(), i10);
            if (i7 == 1073741824 && dVar.Y() != min) {
                dVar.p1(min);
                dVar.S1();
            }
            if (i9 == 1073741824 && dVar.z() != min2) {
                dVar.Q0(min2);
                dVar.S1();
            }
            if (i7 == 1073741824 && i9 == 1073741824) {
                z5 = dVar.K1(b2);
                i13 = 2;
                z4 = false;
            } else {
                boolean L1 = dVar.L1(b2);
                z4 = false;
                if (i7 == 1073741824) {
                    L1 &= dVar.M1(b2, 0);
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                if (i9 == 1073741824) {
                    z5 = dVar.M1(b2, 1) & L1;
                    i13++;
                } else {
                    z5 = L1;
                }
            }
            if (z5) {
                dVar.u1(i7 == 1073741824 ? true : z4, i9 == 1073741824 ? true : z4);
            }
        } else {
            z4 = false;
            z5 = false;
            i13 = 0;
        }
        if (z5 && i13 == 2) {
            return 0L;
        }
        int P1 = dVar.P1();
        if (size > 0) {
            b(dVar);
        }
        e(dVar);
        int size2 = bVar.a.size();
        if (size > 0) {
            c(dVar, "First pass", 0, Y, z9);
        }
        if (size2 > 0) {
            ConstraintWidget.DimensionBehaviour C2 = dVar.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z14 = C2 == dimensionBehaviour2 ? true : z4;
            boolean z15 = dVar.V() == dimensionBehaviour2 ? true : z4;
            int max = Math.max(dVar.Y(), bVar.f3389c.K());
            int max2 = Math.max(dVar.z(), bVar.f3389c.J());
            boolean z16 = z4;
            boolean z17 = z16;
            ?? r15 = z16;
            while (r15 < size2) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) bVar.a.get(r15);
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.i) {
                    int Y2 = constraintWidget2.Y();
                    int z18 = constraintWidget2.z();
                    boolean a3 = z17 | bVar.a(O1, constraintWidget2, a.f3391l);
                    int Y3 = constraintWidget2.Y();
                    i16 = P1;
                    int z19 = constraintWidget2.z();
                    if (Y3 != Y2) {
                        constraintWidget2.p1(Y3);
                        if (z14 && constraintWidget2.O() > max) {
                            max = Math.max(max, constraintWidget2.O() + constraintWidget2.q(ConstraintAnchor.Type.RIGHT).f());
                        }
                        z8 = true;
                    } else {
                        z8 = a3;
                    }
                    if (z19 != z18) {
                        constraintWidget2.Q0(z19);
                        if (z15 && constraintWidget2.t() > max2) {
                            max2 = Math.max(max2, constraintWidget2.t() + constraintWidget2.q(ConstraintAnchor.Type.BOTTOM).f());
                        }
                        z8 = true;
                    }
                    z17 = z8 | ((androidx.constraintlayout.core.widgets.i) constraintWidget2).K1();
                    i17 = 1;
                } else {
                    i16 = P1;
                    i17 = i18;
                }
                P1 = i16;
                i18 = i17;
                i20 = 2;
                r15 += i17;
            }
            int i21 = P1;
            int i22 = i20;
            int i23 = 0;
            while (i23 < i22) {
                int i24 = 0;
                while (i24 < size2) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) bVar.a.get(i24);
                    if (((constraintWidget3 instanceof u.a) && !(constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i)) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.f) || constraintWidget3.X() == 8 || ((z13 && constraintWidget3.f3305e.f3377e.f3362j && constraintWidget3.f3307f.f3377e.f3362j) || (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i))) {
                        z6 = z13;
                    } else {
                        int Y4 = constraintWidget3.Y();
                        int z20 = constraintWidget3.z();
                        int r4 = constraintWidget3.r();
                        int i25 = a.f3391l;
                        z6 = z13;
                        if (i23 == 1) {
                            i25 = a.f3392m;
                        }
                        boolean a5 = z17 | bVar.a(O1, constraintWidget3, i25);
                        int Y5 = constraintWidget3.Y();
                        int z21 = constraintWidget3.z();
                        if (Y5 != Y4) {
                            constraintWidget3.p1(Y5);
                            if (z14 && constraintWidget3.O() > max) {
                                max = Math.max(max, constraintWidget3.O() + constraintWidget3.q(ConstraintAnchor.Type.RIGHT).f());
                            }
                            z7 = true;
                        } else {
                            z7 = a5;
                        }
                        if (z21 != z20) {
                            constraintWidget3.Q0(z21);
                            if (z15 && constraintWidget3.t() > max2) {
                                max2 = Math.max(max2, constraintWidget3.t() + constraintWidget3.q(ConstraintAnchor.Type.BOTTOM).f());
                            }
                            z7 = true;
                        }
                        if (!constraintWidget3.b0() || r4 == constraintWidget3.r()) {
                            z17 = z7;
                        } else {
                            i15 = 1;
                            z17 = true;
                            i24 += i15;
                            bVar = this;
                            z13 = z6;
                        }
                    }
                    i15 = 1;
                    i24 += i15;
                    bVar = this;
                    z13 = z6;
                }
                boolean z22 = z13;
                if (!z17) {
                    break;
                }
                i23++;
                c(dVar, "intermediate pass", i23, Y, z9);
                i22 = 2;
                z17 = false;
                bVar = this;
                z13 = z22;
            }
            dVar2 = dVar;
            i14 = i21;
        } else {
            dVar2 = dVar;
            i14 = P1;
        }
        dVar2.c2(i14);
        return 0L;
    }

    public void e(androidx.constraintlayout.core.widgets.d dVar) {
        this.a.clear();
        int size = dVar.V0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) dVar.V0.get(i4);
            ConstraintWidget.DimensionBehaviour C = constraintWidget.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (C == dimensionBehaviour || constraintWidget.V() == dimensionBehaviour) {
                this.a.add(constraintWidget);
            }
        }
        dVar.S1();
    }
}
