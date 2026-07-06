package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class d extends u.c {
    private int Y0;

    /* renamed from: c1, reason: collision with root package name */
    int f3448c1;

    /* renamed from: d1, reason: collision with root package name */
    int f3449d1;

    /* renamed from: e1, reason: collision with root package name */
    int f3450e1;

    /* renamed from: f1, reason: collision with root package name */
    int f3451f1;
    androidx.constraintlayout.core.widgets.analyzer.b W0 = new androidx.constraintlayout.core.widgets.analyzer.b(this);
    public androidx.constraintlayout.core.widgets.analyzer.d X0 = new androidx.constraintlayout.core.widgets.analyzer.d(this);
    protected b.InterfaceC0012b Z0 = null;

    /* renamed from: a1, reason: collision with root package name */
    private boolean f3446a1 = false;

    /* renamed from: b1, reason: collision with root package name */
    protected androidx.constraintlayout.core.d f3447b1 = new androidx.constraintlayout.core.d();

    /* renamed from: g1, reason: collision with root package name */
    public int f3452g1 = 0;

    /* renamed from: h1, reason: collision with root package name */
    public int f3453h1 = 0;

    /* renamed from: i1, reason: collision with root package name */
    c[] f3454i1 = new c[4];

    /* renamed from: j1, reason: collision with root package name */
    c[] f3455j1 = new c[4];

    /* renamed from: k1, reason: collision with root package name */
    public boolean f3456k1 = false;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f3457l1 = false;

    /* renamed from: m1, reason: collision with root package name */
    public boolean f3458m1 = false;

    /* renamed from: n1, reason: collision with root package name */
    public int f3459n1 = 0;

    /* renamed from: o1, reason: collision with root package name */
    public int f3460o1 = 0;

    /* renamed from: p1, reason: collision with root package name */
    private int f3461p1 = 257;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f3462q1 = false;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f3463r1 = false;

    /* renamed from: s1, reason: collision with root package name */
    private boolean f3464s1 = false;

    /* renamed from: t1, reason: collision with root package name */
    int f3465t1 = 0;

    /* renamed from: u1, reason: collision with root package name */
    private WeakReference f3466u1 = null;

    /* renamed from: v1, reason: collision with root package name */
    private WeakReference f3467v1 = null;
    private WeakReference w1 = null;

    /* renamed from: x1, reason: collision with root package name */
    private WeakReference f3468x1 = null;
    HashSet y1 = new HashSet();
    public b.a z1 = new b.a();

    private void C1(ConstraintWidget constraintWidget) {
        int i4 = this.f3452g1 + 1;
        c[] cVarArr = this.f3455j1;
        if (i4 >= cVarArr.length) {
            this.f3455j1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f3455j1[this.f3452g1] = new c(constraintWidget, 0, V1());
        this.f3452g1++;
    }

    private void F1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f3447b1.h(solverVariable, this.f3447b1.q(constraintAnchor), 0, 5);
    }

    private void G1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f3447b1.h(this.f3447b1.q(constraintAnchor), solverVariable, 0, 5);
    }

    private void H1(ConstraintWidget constraintWidget) {
        int i4 = this.f3453h1 + 1;
        c[] cVarArr = this.f3454i1;
        if (i4 >= cVarArr.length) {
            this.f3454i1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f3454i1[this.f3453h1] = new c(constraintWidget, 1, V1());
        this.f3453h1++;
    }

    public static boolean Y1(int i4, ConstraintWidget constraintWidget, b.InterfaceC0012b interfaceC0012b, b.a aVar, int i5) {
        int i6;
        int i7;
        if (interfaceC0012b == null) {
            return false;
        }
        if (constraintWidget.X() == 8 || (constraintWidget instanceof f) || (constraintWidget instanceof a)) {
            aVar.f3396e = 0;
            aVar.f3397f = 0;
            return false;
        }
        aVar.a = constraintWidget.C();
        aVar.f3393b = constraintWidget.V();
        aVar.f3394c = constraintWidget.Y();
        aVar.f3395d = constraintWidget.z();
        aVar.f3400i = false;
        aVar.f3401j = i5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z4 = dimensionBehaviour == dimensionBehaviour2;
        boolean z5 = aVar.f3393b == dimensionBehaviour2;
        boolean z6 = z4 && constraintWidget.f3308f0 > 0.0f;
        boolean z7 = z5 && constraintWidget.f3308f0 > 0.0f;
        if (z4 && constraintWidget.c0(0) && constraintWidget.f3340w == 0 && !z6) {
            aVar.a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z5 && constraintWidget.f3342x == 0) {
                aVar.a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z4 = false;
        }
        if (z5 && constraintWidget.c0(1) && constraintWidget.f3342x == 0 && !z7) {
            aVar.f3393b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z4 && constraintWidget.f3340w == 0) {
                aVar.f3393b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z5 = false;
        }
        if (constraintWidget.p0()) {
            aVar.a = ConstraintWidget.DimensionBehaviour.FIXED;
            z4 = false;
        }
        if (constraintWidget.q0()) {
            aVar.f3393b = ConstraintWidget.DimensionBehaviour.FIXED;
            z5 = false;
        }
        if (z6) {
            if (constraintWidget.f3344y[0] == 4) {
                aVar.a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z5) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f3393b;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i7 = aVar.f3395d;
                } else {
                    aVar.a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    interfaceC0012b.b(constraintWidget, aVar);
                    i7 = aVar.f3397f;
                }
                aVar.a = dimensionBehaviour4;
                aVar.f3394c = (int) (constraintWidget.x() * i7);
            }
        }
        if (z7) {
            if (constraintWidget.f3344y[1] == 4) {
                aVar.f3393b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z4) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i6 = aVar.f3394c;
                } else {
                    aVar.f3393b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    interfaceC0012b.b(constraintWidget, aVar);
                    i6 = aVar.f3396e;
                }
                aVar.f3393b = dimensionBehaviour6;
                if (constraintWidget.y() == -1) {
                    aVar.f3395d = (int) (i6 / constraintWidget.x());
                } else {
                    aVar.f3395d = (int) (constraintWidget.x() * i6);
                }
            }
        }
        interfaceC0012b.b(constraintWidget, aVar);
        constraintWidget.p1(aVar.f3396e);
        constraintWidget.Q0(aVar.f3397f);
        constraintWidget.P0(aVar.f3399h);
        constraintWidget.F0(aVar.f3398g);
        aVar.f3401j = b.a.f3390k;
        return aVar.f3400i;
    }

    private void a2() {
        this.f3452g1 = 0;
        this.f3453h1 = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A1(ConstraintWidget constraintWidget, int i4) {
        if (i4 == 0) {
            C1(constraintWidget);
        } else if (i4 == 1) {
            H1(constraintWidget);
        }
    }

    public boolean B1(androidx.constraintlayout.core.d dVar) {
        boolean Z1 = Z1(64);
        g(dVar, Z1);
        int size = this.V0.size();
        boolean z4 = false;
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.V0.get(i4);
            constraintWidget.X0(0, false);
            constraintWidget.X0(1, false);
            if (constraintWidget instanceof a) {
                z4 = true;
            }
        }
        if (z4) {
            for (int i5 = 0; i5 < size; i5++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) this.V0.get(i5);
                if (constraintWidget2 instanceof a) {
                    ((a) constraintWidget2).D1();
                }
            }
        }
        this.y1.clear();
        for (int i6 = 0; i6 < size; i6++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) this.V0.get(i6);
            if (constraintWidget3.f()) {
                if (constraintWidget3 instanceof i) {
                    this.y1.add(constraintWidget3);
                } else {
                    constraintWidget3.g(dVar, Z1);
                }
            }
        }
        while (this.y1.size() > 0) {
            int size2 = this.y1.size();
            Iterator it = this.y1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i iVar = (i) ((ConstraintWidget) it.next());
                if (iVar.A1(this.y1)) {
                    iVar.g(dVar, Z1);
                    this.y1.remove(iVar);
                    break;
                }
            }
            if (size2 == this.y1.size()) {
                Iterator it2 = this.y1.iterator();
                while (it2.hasNext()) {
                    ((ConstraintWidget) it2.next()).g(dVar, Z1);
                }
                this.y1.clear();
            }
        }
        if (androidx.constraintlayout.core.d.f3233s) {
            HashSet hashSet = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget4 = (ConstraintWidget) this.V0.get(i7);
                if (!constraintWidget4.f()) {
                    hashSet.add(constraintWidget4);
                }
            }
            e(this, dVar, hashSet, C() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) it3.next();
                g.a(this, dVar, constraintWidget5);
                constraintWidget5.g(dVar, Z1);
            }
        } else {
            for (int i8 = 0; i8 < size; i8++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) this.V0.get(i8);
                if (constraintWidget6 instanceof d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f3300b0;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.U0(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.l1(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget6.g(dVar, Z1);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.U0(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.l1(dimensionBehaviour2);
                    }
                } else {
                    g.a(this, dVar, constraintWidget6);
                    if (!constraintWidget6.f()) {
                        constraintWidget6.g(dVar, Z1);
                    }
                }
            }
        }
        if (this.f3452g1 > 0) {
            b.b(this, dVar, null, 0);
        }
        if (this.f3453h1 > 0) {
            b.b(this, dVar, null, 1);
        }
        return true;
    }

    public void D1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f3468x1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.f3468x1.get()).e()) {
            this.f3468x1 = new WeakReference(constraintAnchor);
        }
    }

    public void E1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f3467v1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.f3467v1.get()).e()) {
            this.f3467v1 = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.w1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.w1.get()).e()) {
            this.w1 = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f3466u1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.e() > ((ConstraintAnchor) this.f3466u1.get()).e()) {
            this.f3466u1 = new WeakReference(constraintAnchor);
        }
    }

    public boolean K1(boolean z4) {
        return this.X0.f(z4);
    }

    public boolean L1(boolean z4) {
        return this.X0.g(z4);
    }

    public boolean M1(boolean z4, int i4) {
        return this.X0.h(z4, i4);
    }

    public void N1(r.a aVar) {
        this.f3447b1.v(aVar);
    }

    public b.InterfaceC0012b O1() {
        return this.Z0;
    }

    public int P1() {
        return this.f3461p1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void Q(StringBuilder sb) {
        sb.append(this.f3325o + ":{\n");
        sb.append("  actualWidth:" + this.f3304d0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f3306e0);
        sb.append("\n");
        Iterator it = w1().iterator();
        while (it.hasNext()) {
            ((ConstraintWidget) it.next()).Q(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public androidx.constraintlayout.core.d Q1() {
        return this.f3447b1;
    }

    public boolean R1() {
        return false;
    }

    public void S1() {
        this.X0.j();
    }

    public void T1() {
        this.X0.k();
    }

    public boolean U1() {
        return this.f3464s1;
    }

    public boolean V1() {
        return this.f3446a1;
    }

    public boolean W1() {
        return this.f3463r1;
    }

    public long X1(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.f3448c1 = i11;
        this.f3449d1 = i12;
        return this.W0.d(this, i4, i11, i12, i5, i6, i7, i8, i9, i10);
    }

    public boolean Z1(int i4) {
        return (this.f3461p1 & i4) == i4;
    }

    public void b2(b.InterfaceC0012b interfaceC0012b) {
        this.Z0 = interfaceC0012b;
        this.X0.n(interfaceC0012b);
    }

    public void c2(int i4) {
        this.f3461p1 = i4;
        androidx.constraintlayout.core.d.f3233s = Z1(512);
    }

    public void d2(int i4) {
        this.Y0 = i4;
    }

    public void e2(boolean z4) {
        this.f3446a1 = z4;
    }

    public boolean f2(androidx.constraintlayout.core.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean Z1 = Z1(64);
        v1(dVar, Z1);
        int size = this.V0.size();
        boolean z4 = false;
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.V0.get(i4);
            constraintWidget.v1(dVar, Z1);
            if (constraintWidget.e0()) {
                z4 = true;
            }
        }
        return z4;
    }

    public void g2() {
        this.W0.e(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void u1(boolean z4, boolean z5) {
        super.u1(z4, z5);
        int size = this.V0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((ConstraintWidget) this.V0.get(i4)).u1(z4, z5);
        }
    }

    @Override // u.c, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void v0() {
        this.f3447b1.E();
        this.f3448c1 = 0;
        this.f3450e1 = 0;
        this.f3449d1 = 0;
        this.f3451f1 = 0;
        this.f3462q1 = false;
        super.v0();
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0310  */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // u.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x1() {
        /*
            Method dump skipped, instructions count: 813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.d.x1():void");
    }
}
