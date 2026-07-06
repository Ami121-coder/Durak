package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class i extends u.b {
    private int X0 = 0;
    private int Y0 = 0;
    private int Z0 = 0;

    /* renamed from: a1, reason: collision with root package name */
    private int f3502a1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    private int f3503b1 = 0;

    /* renamed from: c1, reason: collision with root package name */
    private int f3504c1 = 0;

    /* renamed from: d1, reason: collision with root package name */
    private int f3505d1 = 0;

    /* renamed from: e1, reason: collision with root package name */
    private int f3506e1 = 0;

    /* renamed from: f1, reason: collision with root package name */
    private boolean f3507f1 = false;

    /* renamed from: g1, reason: collision with root package name */
    private int f3508g1 = 0;

    /* renamed from: h1, reason: collision with root package name */
    private int f3509h1 = 0;

    /* renamed from: i1, reason: collision with root package name */
    protected b.a f3510i1 = new b.a();

    /* renamed from: j1, reason: collision with root package name */
    b.InterfaceC0012b f3511j1 = null;

    public boolean A1(HashSet hashSet) {
        for (int i4 = 0; i4 < this.W0; i4++) {
            if (hashSet.contains(this.V0[i4])) {
                return true;
            }
        }
        return false;
    }

    public int B1() {
        return this.f3509h1;
    }

    public int C1() {
        return this.f3508g1;
    }

    public int D1() {
        return this.Y0;
    }

    public int E1() {
        return this.f3505d1;
    }

    public int F1() {
        return this.f3506e1;
    }

    public int G1() {
        return this.X0;
    }

    public abstract void H1(int i4, int i5, int i6, int i7);

    /* JADX INFO: Access modifiers changed from: protected */
    public void I1(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i4, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i5) {
        while (this.f3511j1 == null && M() != null) {
            this.f3511j1 = ((d) M()).O1();
        }
        b.a aVar = this.f3510i1;
        aVar.a = dimensionBehaviour;
        aVar.f3393b = dimensionBehaviour2;
        aVar.f3394c = i4;
        aVar.f3395d = i5;
        this.f3511j1.b(constraintWidget, aVar);
        constraintWidget.p1(this.f3510i1.f3396e);
        constraintWidget.Q0(this.f3510i1.f3397f);
        constraintWidget.P0(this.f3510i1.f3399h);
        constraintWidget.F0(this.f3510i1.f3398g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean J1() {
        ConstraintWidget constraintWidget = this.f3302c0;
        b.InterfaceC0012b O1 = constraintWidget != null ? ((d) constraintWidget).O1() : null;
        if (O1 == null) {
            return false;
        }
        for (int i4 = 0; i4 < this.W0; i4++) {
            ConstraintWidget constraintWidget2 = this.V0[i4];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof f)) {
                ConstraintWidget.DimensionBehaviour w2 = constraintWidget2.w(0);
                ConstraintWidget.DimensionBehaviour w4 = constraintWidget2.w(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (w2 != dimensionBehaviour || constraintWidget2.f3340w == 1 || w4 != dimensionBehaviour || constraintWidget2.f3342x == 1) {
                    if (w2 == dimensionBehaviour) {
                        w2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (w4 == dimensionBehaviour) {
                        w4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    b.a aVar = this.f3510i1;
                    aVar.a = w2;
                    aVar.f3393b = w4;
                    aVar.f3394c = constraintWidget2.Y();
                    this.f3510i1.f3395d = constraintWidget2.z();
                    O1.b(constraintWidget2, this.f3510i1);
                    constraintWidget2.p1(this.f3510i1.f3396e);
                    constraintWidget2.Q0(this.f3510i1.f3397f);
                    constraintWidget2.F0(this.f3510i1.f3398g);
                }
            }
        }
        return true;
    }

    public boolean K1() {
        return this.f3507f1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void L1(boolean z4) {
        this.f3507f1 = z4;
    }

    public void M1(int i4, int i5) {
        this.f3508g1 = i4;
        this.f3509h1 = i5;
    }

    public void N1(int i4) {
        this.Z0 = i4;
        this.X0 = i4;
        this.f3502a1 = i4;
        this.Y0 = i4;
        this.f3503b1 = i4;
        this.f3504c1 = i4;
    }

    public void O1(int i4) {
        this.Y0 = i4;
    }

    public void P1(int i4) {
        this.f3504c1 = i4;
    }

    public void Q1(int i4) {
        this.Z0 = i4;
        this.f3505d1 = i4;
    }

    public void R1(int i4) {
        this.f3502a1 = i4;
        this.f3506e1 = i4;
    }

    public void S1(int i4) {
        this.f3503b1 = i4;
        this.f3505d1 = i4;
        this.f3506e1 = i4;
    }

    public void T1(int i4) {
        this.X0 = i4;
    }

    @Override // u.b, u.a
    public void c(d dVar) {
        z1();
    }

    public void y1(boolean z4) {
        int i4 = this.f3503b1;
        if (i4 > 0 || this.f3504c1 > 0) {
            if (z4) {
                this.f3505d1 = this.f3504c1;
                this.f3506e1 = i4;
            } else {
                this.f3505d1 = i4;
                this.f3506e1 = this.f3504c1;
            }
        }
    }

    public void z1() {
        for (int i4 = 0; i4 < this.W0; i4++) {
            ConstraintWidget constraintWidget = this.V0[i4];
            if (constraintWidget != null) {
                constraintWidget.Z0(true);
            }
        }
    }
}
