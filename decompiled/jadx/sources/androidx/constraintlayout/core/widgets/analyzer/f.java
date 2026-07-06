package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class f {
    private static b.a a = new b.a();

    /* renamed from: b, reason: collision with root package name */
    private static int f3413b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static int f3414c = 0;

    private static boolean a(int i4, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour C = constraintWidget.C();
        ConstraintWidget.DimensionBehaviour V = constraintWidget.V();
        androidx.constraintlayout.core.widgets.d dVar = constraintWidget.M() != null ? (androidx.constraintlayout.core.widgets.d) constraintWidget.M() : null;
        if (dVar != null) {
            dVar.C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (dVar != null) {
            dVar.V();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z4 = C == dimensionBehaviour5 || constraintWidget.p0() || C == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (C == (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f3340w == 0 && constraintWidget.f3308f0 == 0.0f && constraintWidget.c0(0)) || (C == dimensionBehaviour2 && constraintWidget.f3340w == 1 && constraintWidget.f0(0, constraintWidget.Y()));
        boolean z5 = V == dimensionBehaviour5 || constraintWidget.q0() || V == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (V == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f3342x == 0 && constraintWidget.f3308f0 == 0.0f && constraintWidget.c0(1)) || (V == dimensionBehaviour && constraintWidget.f3342x == 1 && constraintWidget.f0(1, constraintWidget.z()));
        if (constraintWidget.f3308f0 <= 0.0f || !(z4 || z5)) {
            return z4 && z5;
        }
        return true;
    }

    private static void b(int i4, ConstraintWidget constraintWidget, b.InterfaceC0012b interfaceC0012b, boolean z4) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.i0()) {
            return;
        }
        boolean z5 = true;
        f3413b++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.o0()) {
            int i5 = i4 + 1;
            if (a(i5, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.Y1(i5, constraintWidget, interfaceC0012b, new b.a(), b.a.f3390k);
            }
        }
        ConstraintAnchor q4 = constraintWidget.q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor q5 = constraintWidget.q(ConstraintAnchor.Type.RIGHT);
        int e4 = q4.e();
        int e5 = q5.e();
        if (q4.d() != null && q4.n()) {
            Iterator it = q4.d().iterator();
            while (it.hasNext()) {
                ConstraintAnchor constraintAnchor5 = (ConstraintAnchor) it.next();
                ConstraintWidget constraintWidget2 = constraintAnchor5.f3282d;
                int i6 = i4 + 1;
                boolean a3 = a(i6, constraintWidget2);
                if (constraintWidget2.o0() && a3) {
                    androidx.constraintlayout.core.widgets.d.Y1(i6, constraintWidget2, interfaceC0012b, new b.a(), b.a.f3390k);
                }
                boolean z6 = ((constraintAnchor5 == constraintWidget2.Q && (constraintAnchor4 = constraintWidget2.S.f3284f) != null && constraintAnchor4.n()) || (constraintAnchor5 == constraintWidget2.S && (constraintAnchor3 = constraintWidget2.Q.f3284f) != null && constraintAnchor3.n())) ? z5 : false;
                ConstraintWidget.DimensionBehaviour C = constraintWidget2.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (C != dimensionBehaviour || a3) {
                    if (!constraintWidget2.o0()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.Q;
                        if (constraintAnchor5 == constraintAnchor6 && constraintWidget2.S.f3284f == null) {
                            int f4 = constraintAnchor6.f() + e4;
                            constraintWidget2.K0(f4, constraintWidget2.Y() + f4);
                            b(i6, constraintWidget2, interfaceC0012b, z4);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.S;
                            if (constraintAnchor5 == constraintAnchor7 && constraintAnchor6.f3284f == null) {
                                int f5 = e4 - constraintAnchor7.f();
                                constraintWidget2.K0(f5 - constraintWidget2.Y(), f5);
                                b(i6, constraintWidget2, interfaceC0012b, z4);
                            } else if (z6 && !constraintWidget2.k0()) {
                                d(i6, interfaceC0012b, constraintWidget2, z4);
                            }
                        }
                    }
                } else if (constraintWidget2.C() == dimensionBehaviour && constraintWidget2.A >= 0 && constraintWidget2.f3346z >= 0 && ((constraintWidget2.X() == 8 || (constraintWidget2.f3340w == 0 && constraintWidget2.x() == 0.0f)) && !constraintWidget2.k0() && !constraintWidget2.n0() && z6 && !constraintWidget2.k0())) {
                    e(i6, constraintWidget, interfaceC0012b, constraintWidget2, z4);
                }
                z5 = true;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (q5.d() != null && q5.n()) {
            Iterator it2 = q5.d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor constraintAnchor8 = (ConstraintAnchor) it2.next();
                ConstraintWidget constraintWidget3 = constraintAnchor8.f3282d;
                int i7 = i4 + 1;
                boolean a5 = a(i7, constraintWidget3);
                if (constraintWidget3.o0() && a5) {
                    androidx.constraintlayout.core.widgets.d.Y1(i7, constraintWidget3, interfaceC0012b, new b.a(), b.a.f3390k);
                }
                boolean z7 = (constraintAnchor8 == constraintWidget3.Q && (constraintAnchor2 = constraintWidget3.S.f3284f) != null && constraintAnchor2.n()) || (constraintAnchor8 == constraintWidget3.S && (constraintAnchor = constraintWidget3.Q.f3284f) != null && constraintAnchor.n());
                ConstraintWidget.DimensionBehaviour C2 = constraintWidget3.C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (C2 != dimensionBehaviour2 || a5) {
                    if (!constraintWidget3.o0()) {
                        ConstraintAnchor constraintAnchor9 = constraintWidget3.Q;
                        if (constraintAnchor8 == constraintAnchor9 && constraintWidget3.S.f3284f == null) {
                            int f6 = constraintAnchor9.f() + e5;
                            constraintWidget3.K0(f6, constraintWidget3.Y() + f6);
                            b(i7, constraintWidget3, interfaceC0012b, z4);
                        } else {
                            ConstraintAnchor constraintAnchor10 = constraintWidget3.S;
                            if (constraintAnchor8 == constraintAnchor10 && constraintAnchor9.f3284f == null) {
                                int f7 = e5 - constraintAnchor10.f();
                                constraintWidget3.K0(f7 - constraintWidget3.Y(), f7);
                                b(i7, constraintWidget3, interfaceC0012b, z4);
                            } else if (z7 && !constraintWidget3.k0()) {
                                d(i7, interfaceC0012b, constraintWidget3, z4);
                            }
                        }
                    }
                } else if (constraintWidget3.C() == dimensionBehaviour2 && constraintWidget3.A >= 0 && constraintWidget3.f3346z >= 0 && (constraintWidget3.X() == 8 || (constraintWidget3.f3340w == 0 && constraintWidget3.x() == 0.0f))) {
                    if (!constraintWidget3.k0() && !constraintWidget3.n0() && z7 && !constraintWidget3.k0()) {
                        e(i7, constraintWidget, interfaceC0012b, constraintWidget3, z4);
                    }
                }
            }
        }
        constraintWidget.s0();
    }

    private static void c(int i4, androidx.constraintlayout.core.widgets.a aVar, b.InterfaceC0012b interfaceC0012b, int i5, boolean z4) {
        if (aVar.y1()) {
            if (i5 == 0) {
                b(i4 + 1, aVar, interfaceC0012b, z4);
            } else {
                i(i4 + 1, aVar, interfaceC0012b);
            }
        }
    }

    private static void d(int i4, b.InterfaceC0012b interfaceC0012b, ConstraintWidget constraintWidget, boolean z4) {
        float A = constraintWidget.A();
        int e4 = constraintWidget.Q.f3284f.e();
        int e5 = constraintWidget.S.f3284f.e();
        int f4 = constraintWidget.Q.f() + e4;
        int f5 = e5 - constraintWidget.S.f();
        if (e4 == e5) {
            A = 0.5f;
        } else {
            e4 = f4;
            e5 = f5;
        }
        int Y = constraintWidget.Y();
        int i5 = (e5 - e4) - Y;
        if (e4 > e5) {
            i5 = (e4 - e5) - Y;
        }
        int i6 = ((int) (i5 > 0 ? (A * i5) + 0.5f : A * i5)) + e4;
        int i7 = i6 + Y;
        if (e4 > e5) {
            i7 = i6 - Y;
        }
        constraintWidget.K0(i6, i7);
        b(i4 + 1, constraintWidget, interfaceC0012b, z4);
    }

    private static void e(int i4, ConstraintWidget constraintWidget, b.InterfaceC0012b interfaceC0012b, ConstraintWidget constraintWidget2, boolean z4) {
        float A = constraintWidget2.A();
        int e4 = constraintWidget2.Q.f3284f.e() + constraintWidget2.Q.f();
        int e5 = constraintWidget2.S.f3284f.e() - constraintWidget2.S.f();
        if (e5 >= e4) {
            int Y = constraintWidget2.Y();
            if (constraintWidget2.X() != 8) {
                int i5 = constraintWidget2.f3340w;
                if (i5 == 2) {
                    Y = (int) (constraintWidget2.A() * 0.5f * (constraintWidget instanceof androidx.constraintlayout.core.widgets.d ? constraintWidget.Y() : constraintWidget.M().Y()));
                } else if (i5 == 0) {
                    Y = e5 - e4;
                }
                Y = Math.max(constraintWidget2.f3346z, Y);
                int i6 = constraintWidget2.A;
                if (i6 > 0) {
                    Y = Math.min(i6, Y);
                }
            }
            int i7 = e4 + ((int) ((A * ((e5 - e4) - Y)) + 0.5f));
            constraintWidget2.K0(i7, Y + i7);
            b(i4 + 1, constraintWidget2, interfaceC0012b, z4);
        }
    }

    private static void f(int i4, b.InterfaceC0012b interfaceC0012b, ConstraintWidget constraintWidget) {
        float T = constraintWidget.T();
        int e4 = constraintWidget.R.f3284f.e();
        int e5 = constraintWidget.T.f3284f.e();
        int f4 = constraintWidget.R.f() + e4;
        int f5 = e5 - constraintWidget.T.f();
        if (e4 == e5) {
            T = 0.5f;
        } else {
            e4 = f4;
            e5 = f5;
        }
        int z4 = constraintWidget.z();
        int i5 = (e5 - e4) - z4;
        if (e4 > e5) {
            i5 = (e4 - e5) - z4;
        }
        int i6 = (int) (i5 > 0 ? (T * i5) + 0.5f : T * i5);
        int i7 = e4 + i6;
        int i8 = i7 + z4;
        if (e4 > e5) {
            i7 = e4 - i6;
            i8 = i7 - z4;
        }
        constraintWidget.N0(i7, i8);
        i(i4 + 1, constraintWidget, interfaceC0012b);
    }

    private static void g(int i4, ConstraintWidget constraintWidget, b.InterfaceC0012b interfaceC0012b, ConstraintWidget constraintWidget2) {
        float T = constraintWidget2.T();
        int e4 = constraintWidget2.R.f3284f.e() + constraintWidget2.R.f();
        int e5 = constraintWidget2.T.f3284f.e() - constraintWidget2.T.f();
        if (e5 >= e4) {
            int z4 = constraintWidget2.z();
            if (constraintWidget2.X() != 8) {
                int i5 = constraintWidget2.f3342x;
                if (i5 == 2) {
                    z4 = (int) (T * 0.5f * (constraintWidget instanceof androidx.constraintlayout.core.widgets.d ? constraintWidget.z() : constraintWidget.M().z()));
                } else if (i5 == 0) {
                    z4 = e5 - e4;
                }
                z4 = Math.max(constraintWidget2.C, z4);
                int i6 = constraintWidget2.D;
                if (i6 > 0) {
                    z4 = Math.min(i6, z4);
                }
            }
            int i7 = e4 + ((int) ((T * ((e5 - e4) - z4)) + 0.5f));
            constraintWidget2.N0(i7, z4 + i7);
            i(i4 + 1, constraintWidget2, interfaceC0012b);
        }
    }

    public static void h(androidx.constraintlayout.core.widgets.d dVar, b.InterfaceC0012b interfaceC0012b) {
        ConstraintWidget.DimensionBehaviour C = dVar.C();
        ConstraintWidget.DimensionBehaviour V = dVar.V();
        f3413b = 0;
        f3414c = 0;
        dVar.y0();
        ArrayList w1 = dVar.w1();
        int size = w1.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((ConstraintWidget) w1.get(i4)).y0();
        }
        boolean V1 = dVar.V1();
        if (C == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.K0(0, dVar.Y());
        } else {
            dVar.L0(0);
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) w1.get(i5);
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                if (fVar.x1() == 1) {
                    if (fVar.y1() != -1) {
                        fVar.B1(fVar.y1());
                    } else if (fVar.z1() != -1 && dVar.p0()) {
                        fVar.B1(dVar.Y() - fVar.z1());
                    } else if (dVar.p0()) {
                        fVar.B1((int) ((fVar.A1() * dVar.Y()) + 0.5f));
                    }
                    z4 = true;
                }
            } else if ((constraintWidget instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget).C1() == 0) {
                z5 = true;
            }
        }
        if (z4) {
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) w1.get(i6);
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar2 = (androidx.constraintlayout.core.widgets.f) constraintWidget2;
                    if (fVar2.x1() == 1) {
                        b(0, fVar2, interfaceC0012b, V1);
                    }
                }
            }
        }
        b(0, dVar, interfaceC0012b, V1);
        if (z5) {
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) w1.get(i7);
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget3;
                    if (aVar.C1() == 0) {
                        c(0, aVar, interfaceC0012b, 0, V1);
                    }
                }
            }
        }
        if (V == ConstraintWidget.DimensionBehaviour.FIXED) {
            dVar.N0(0, dVar.z());
        } else {
            dVar.M0(0);
        }
        boolean z6 = false;
        boolean z7 = false;
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget4 = (ConstraintWidget) w1.get(i8);
            if (constraintWidget4 instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar3 = (androidx.constraintlayout.core.widgets.f) constraintWidget4;
                if (fVar3.x1() == 0) {
                    if (fVar3.y1() != -1) {
                        fVar3.B1(fVar3.y1());
                    } else if (fVar3.z1() != -1 && dVar.q0()) {
                        fVar3.B1(dVar.z() - fVar3.z1());
                    } else if (dVar.q0()) {
                        fVar3.B1((int) ((fVar3.A1() * dVar.z()) + 0.5f));
                    }
                    z6 = true;
                }
            } else if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) && ((androidx.constraintlayout.core.widgets.a) constraintWidget4).C1() == 1) {
                z7 = true;
            }
        }
        if (z6) {
            for (int i9 = 0; i9 < size; i9++) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) w1.get(i9);
                if (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.f) {
                    androidx.constraintlayout.core.widgets.f fVar4 = (androidx.constraintlayout.core.widgets.f) constraintWidget5;
                    if (fVar4.x1() == 0) {
                        i(1, fVar4, interfaceC0012b);
                    }
                }
            }
        }
        i(0, dVar, interfaceC0012b);
        if (z7) {
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) w1.get(i10);
                if (constraintWidget6 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) constraintWidget6;
                    if (aVar2.C1() == 1) {
                        c(0, aVar2, interfaceC0012b, 1, V1);
                    }
                }
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget7 = (ConstraintWidget) w1.get(i11);
            if (constraintWidget7.o0() && a(0, constraintWidget7)) {
                androidx.constraintlayout.core.widgets.d.Y1(0, constraintWidget7, interfaceC0012b, a, b.a.f3390k);
                if (!(constraintWidget7 instanceof androidx.constraintlayout.core.widgets.f)) {
                    b(0, constraintWidget7, interfaceC0012b, V1);
                    i(0, constraintWidget7, interfaceC0012b);
                } else if (((androidx.constraintlayout.core.widgets.f) constraintWidget7).x1() == 0) {
                    i(0, constraintWidget7, interfaceC0012b);
                } else {
                    b(0, constraintWidget7, interfaceC0012b, V1);
                }
            }
        }
    }

    private static void i(int i4, ConstraintWidget constraintWidget, b.InterfaceC0012b interfaceC0012b) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.r0()) {
            return;
        }
        f3414c++;
        if (!(constraintWidget instanceof androidx.constraintlayout.core.widgets.d) && constraintWidget.o0()) {
            int i5 = i4 + 1;
            if (a(i5, constraintWidget)) {
                androidx.constraintlayout.core.widgets.d.Y1(i5, constraintWidget, interfaceC0012b, new b.a(), b.a.f3390k);
            }
        }
        ConstraintAnchor q4 = constraintWidget.q(ConstraintAnchor.Type.TOP);
        ConstraintAnchor q5 = constraintWidget.q(ConstraintAnchor.Type.BOTTOM);
        int e4 = q4.e();
        int e5 = q5.e();
        if (q4.d() != null && q4.n()) {
            Iterator it = q4.d().iterator();
            while (it.hasNext()) {
                ConstraintAnchor constraintAnchor5 = (ConstraintAnchor) it.next();
                ConstraintWidget constraintWidget2 = constraintAnchor5.f3282d;
                int i6 = i4 + 1;
                boolean a3 = a(i6, constraintWidget2);
                if (constraintWidget2.o0() && a3) {
                    androidx.constraintlayout.core.widgets.d.Y1(i6, constraintWidget2, interfaceC0012b, new b.a(), b.a.f3390k);
                }
                boolean z4 = (constraintAnchor5 == constraintWidget2.R && (constraintAnchor4 = constraintWidget2.T.f3284f) != null && constraintAnchor4.n()) || (constraintAnchor5 == constraintWidget2.T && (constraintAnchor3 = constraintWidget2.R.f3284f) != null && constraintAnchor3.n());
                ConstraintWidget.DimensionBehaviour V = constraintWidget2.V();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (V != dimensionBehaviour || a3) {
                    if (!constraintWidget2.o0()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.R;
                        if (constraintAnchor5 == constraintAnchor6 && constraintWidget2.T.f3284f == null) {
                            int f4 = constraintAnchor6.f() + e4;
                            constraintWidget2.N0(f4, constraintWidget2.z() + f4);
                            i(i6, constraintWidget2, interfaceC0012b);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.T;
                            if (constraintAnchor5 == constraintAnchor7 && constraintAnchor6.f3284f == null) {
                                int f5 = e4 - constraintAnchor7.f();
                                constraintWidget2.N0(f5 - constraintWidget2.z(), f5);
                                i(i6, constraintWidget2, interfaceC0012b);
                            } else if (z4 && !constraintWidget2.m0()) {
                                f(i6, interfaceC0012b, constraintWidget2);
                            }
                        }
                    }
                } else if (constraintWidget2.V() == dimensionBehaviour && constraintWidget2.D >= 0 && constraintWidget2.C >= 0 && (constraintWidget2.X() == 8 || (constraintWidget2.f3342x == 0 && constraintWidget2.x() == 0.0f))) {
                    if (!constraintWidget2.m0() && !constraintWidget2.n0() && z4 && !constraintWidget2.m0()) {
                        g(i6, constraintWidget, interfaceC0012b, constraintWidget2);
                    }
                }
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
            return;
        }
        if (q5.d() != null && q5.n()) {
            Iterator it2 = q5.d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor constraintAnchor8 = (ConstraintAnchor) it2.next();
                ConstraintWidget constraintWidget3 = constraintAnchor8.f3282d;
                int i7 = i4 + 1;
                boolean a5 = a(i7, constraintWidget3);
                if (constraintWidget3.o0() && a5) {
                    androidx.constraintlayout.core.widgets.d.Y1(i7, constraintWidget3, interfaceC0012b, new b.a(), b.a.f3390k);
                }
                boolean z5 = (constraintAnchor8 == constraintWidget3.R && (constraintAnchor2 = constraintWidget3.T.f3284f) != null && constraintAnchor2.n()) || (constraintAnchor8 == constraintWidget3.T && (constraintAnchor = constraintWidget3.R.f3284f) != null && constraintAnchor.n());
                ConstraintWidget.DimensionBehaviour V2 = constraintWidget3.V();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (V2 != dimensionBehaviour2 || a5) {
                    if (!constraintWidget3.o0()) {
                        ConstraintAnchor constraintAnchor9 = constraintWidget3.R;
                        if (constraintAnchor8 == constraintAnchor9 && constraintWidget3.T.f3284f == null) {
                            int f6 = constraintAnchor9.f() + e5;
                            constraintWidget3.N0(f6, constraintWidget3.z() + f6);
                            i(i7, constraintWidget3, interfaceC0012b);
                        } else {
                            ConstraintAnchor constraintAnchor10 = constraintWidget3.T;
                            if (constraintAnchor8 == constraintAnchor10 && constraintAnchor9.f3284f == null) {
                                int f7 = e5 - constraintAnchor10.f();
                                constraintWidget3.N0(f7 - constraintWidget3.z(), f7);
                                i(i7, constraintWidget3, interfaceC0012b);
                            } else if (z5 && !constraintWidget3.m0()) {
                                f(i7, interfaceC0012b, constraintWidget3);
                            }
                        }
                    }
                } else if (constraintWidget3.V() == dimensionBehaviour2 && constraintWidget3.D >= 0 && constraintWidget3.C >= 0 && (constraintWidget3.X() == 8 || (constraintWidget3.f3342x == 0 && constraintWidget3.x() == 0.0f))) {
                    if (!constraintWidget3.m0() && !constraintWidget3.n0() && z5 && !constraintWidget3.m0()) {
                        g(i7, constraintWidget, interfaceC0012b, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor q6 = constraintWidget.q(ConstraintAnchor.Type.BASELINE);
        if (q6.d() != null && q6.n()) {
            int e6 = q6.e();
            Iterator it3 = q6.d().iterator();
            while (it3.hasNext()) {
                ConstraintAnchor constraintAnchor11 = (ConstraintAnchor) it3.next();
                ConstraintWidget constraintWidget4 = constraintAnchor11.f3282d;
                int i8 = i4 + 1;
                boolean a6 = a(i8, constraintWidget4);
                if (constraintWidget4.o0() && a6) {
                    androidx.constraintlayout.core.widgets.d.Y1(i8, constraintWidget4, interfaceC0012b, new b.a(), b.a.f3390k);
                }
                if (constraintWidget4.V() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || a6) {
                    if (!constraintWidget4.o0() && constraintAnchor11 == constraintWidget4.U) {
                        constraintWidget4.J0(constraintAnchor11.f() + e6);
                        i(i8, constraintWidget4, interfaceC0012b);
                    }
                }
            }
        }
        constraintWidget.t0();
    }
}
