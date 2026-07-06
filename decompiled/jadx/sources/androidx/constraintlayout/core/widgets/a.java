package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a extends u.b {
    private int X0 = 0;
    private boolean Y0 = true;
    private int Z0 = 0;

    /* renamed from: a1, reason: collision with root package name */
    boolean f3353a1 = false;

    public int A1() {
        return this.X0;
    }

    public int B1() {
        return this.Z0;
    }

    public int C1() {
        int i4 = this.X0;
        if (i4 == 0 || i4 == 1) {
            return 0;
        }
        return (i4 == 2 || i4 == 3) ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void D1() {
        for (int i4 = 0; i4 < this.W0; i4++) {
            ConstraintWidget constraintWidget = this.V0[i4];
            if (this.Y0 || constraintWidget.h()) {
                int i5 = this.X0;
                if (i5 == 0 || i5 == 1) {
                    constraintWidget.X0(0, true);
                } else if (i5 == 2 || i5 == 3) {
                    constraintWidget.X0(1, true);
                }
            }
        }
    }

    public void E1(boolean z4) {
        this.Y0 = z4;
    }

    public void F1(int i4) {
        this.X0 = i4;
    }

    public void G1(int i4) {
        this.Z0 = i4;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.d dVar, boolean z4) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z5;
        int i4;
        int i5;
        int i6;
        ConstraintAnchor[] constraintAnchorArr2 = this.Y;
        constraintAnchorArr2[0] = this.Q;
        constraintAnchorArr2[2] = this.R;
        constraintAnchorArr2[1] = this.S;
        constraintAnchorArr2[3] = this.T;
        int i7 = 0;
        while (true) {
            constraintAnchorArr = this.Y;
            if (i7 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i7];
            constraintAnchor.f3287i = dVar.q(constraintAnchor);
            i7++;
        }
        int i8 = this.X0;
        if (i8 < 0 || i8 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i8];
        if (!this.f3353a1) {
            y1();
        }
        if (this.f3353a1) {
            this.f3353a1 = false;
            int i9 = this.X0;
            if (i9 == 0 || i9 == 1) {
                dVar.f(this.Q.f3287i, this.f3312h0);
                dVar.f(this.S.f3287i, this.f3312h0);
                return;
            } else {
                if (i9 == 2 || i9 == 3) {
                    dVar.f(this.R.f3287i, this.f3314i0);
                    dVar.f(this.T.f3287i, this.f3314i0);
                    return;
                }
                return;
            }
        }
        for (int i10 = 0; i10 < this.W0; i10++) {
            ConstraintWidget constraintWidget = this.V0[i10];
            if ((this.Y0 || constraintWidget.h()) && ((((i5 = this.X0) == 0 || i5 == 1) && constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.Q.f3284f != null && constraintWidget.S.f3284f != null) || (((i6 = this.X0) == 2 || i6 == 3) && constraintWidget.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.R.f3284f != null && constraintWidget.T.f3284f != null))) {
                z5 = true;
                break;
            }
        }
        z5 = false;
        boolean z6 = this.Q.l() || this.S.l();
        boolean z7 = this.R.l() || this.T.l();
        int i11 = !(!z5 && (((i4 = this.X0) == 0 && z6) || ((i4 == 2 && z7) || ((i4 == 1 && z6) || (i4 == 3 && z7))))) ? 4 : 5;
        for (int i12 = 0; i12 < this.W0; i12++) {
            ConstraintWidget constraintWidget2 = this.V0[i12];
            if (this.Y0 || constraintWidget2.h()) {
                SolverVariable q4 = dVar.q(constraintWidget2.Y[this.X0]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.Y;
                int i13 = this.X0;
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i13];
                constraintAnchor3.f3287i = q4;
                ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3284f;
                int i14 = (constraintAnchor4 == null || constraintAnchor4.f3282d != this) ? 0 : constraintAnchor3.f3285g;
                if (i13 == 0 || i13 == 2) {
                    dVar.i(constraintAnchor2.f3287i, q4, this.Z0 - i14, z5);
                } else {
                    dVar.g(constraintAnchor2.f3287i, q4, this.Z0 + i14, z5);
                }
                dVar.e(constraintAnchor2.f3287i, q4, this.Z0 + i14, i11);
            }
        }
        int i15 = this.X0;
        if (i15 == 0) {
            dVar.e(this.S.f3287i, this.Q.f3287i, 0, 8);
            dVar.e(this.Q.f3287i, this.f3302c0.S.f3287i, 0, 4);
            dVar.e(this.Q.f3287i, this.f3302c0.Q.f3287i, 0, 0);
            return;
        }
        if (i15 == 1) {
            dVar.e(this.Q.f3287i, this.S.f3287i, 0, 8);
            dVar.e(this.Q.f3287i, this.f3302c0.Q.f3287i, 0, 4);
            dVar.e(this.Q.f3287i, this.f3302c0.S.f3287i, 0, 0);
        } else if (i15 == 2) {
            dVar.e(this.T.f3287i, this.R.f3287i, 0, 8);
            dVar.e(this.R.f3287i, this.f3302c0.T.f3287i, 0, 4);
            dVar.e(this.R.f3287i, this.f3302c0.R.f3287i, 0, 0);
        } else if (i15 == 3) {
            dVar.e(this.R.f3287i, this.T.f3287i, 0, 8);
            dVar.e(this.R.f3287i, this.f3302c0.R.f3287i, 0, 4);
            dVar.e(this.R.f3287i, this.f3302c0.T.f3287i, 0, 0);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean h() {
        return true;
    }

    @Override // u.b, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        a aVar = (a) constraintWidget;
        this.X0 = aVar.X0;
        this.Y0 = aVar.Y0;
        this.Z0 = aVar.Z0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean p0() {
        return this.f3353a1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean q0() {
        return this.f3353a1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + v() + " {";
        for (int i4 = 0; i4 < this.W0; i4++) {
            ConstraintWidget constraintWidget = this.V0[i4];
            if (i4 > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.v();
        }
        return str + "}";
    }

    public boolean y1() {
        int i4;
        int i5;
        int i6;
        boolean z4 = true;
        int i7 = 0;
        while (true) {
            i4 = this.W0;
            if (i7 >= i4) {
                break;
            }
            ConstraintWidget constraintWidget = this.V0[i7];
            if ((this.Y0 || constraintWidget.h()) && ((((i5 = this.X0) == 0 || i5 == 1) && !constraintWidget.p0()) || (((i6 = this.X0) == 2 || i6 == 3) && !constraintWidget.q0()))) {
                z4 = false;
            }
            i7++;
        }
        if (!z4 || i4 <= 0) {
            return false;
        }
        int i8 = 0;
        boolean z5 = false;
        for (int i9 = 0; i9 < this.W0; i9++) {
            ConstraintWidget constraintWidget2 = this.V0[i9];
            if (this.Y0 || constraintWidget2.h()) {
                if (!z5) {
                    int i10 = this.X0;
                    if (i10 == 0) {
                        i8 = constraintWidget2.q(ConstraintAnchor.Type.LEFT).e();
                    } else if (i10 == 1) {
                        i8 = constraintWidget2.q(ConstraintAnchor.Type.RIGHT).e();
                    } else if (i10 == 2) {
                        i8 = constraintWidget2.q(ConstraintAnchor.Type.TOP).e();
                    } else if (i10 == 3) {
                        i8 = constraintWidget2.q(ConstraintAnchor.Type.BOTTOM).e();
                    }
                    z5 = true;
                }
                int i11 = this.X0;
                if (i11 == 0) {
                    i8 = Math.min(i8, constraintWidget2.q(ConstraintAnchor.Type.LEFT).e());
                } else if (i11 == 1) {
                    i8 = Math.max(i8, constraintWidget2.q(ConstraintAnchor.Type.RIGHT).e());
                } else if (i11 == 2) {
                    i8 = Math.min(i8, constraintWidget2.q(ConstraintAnchor.Type.TOP).e());
                } else if (i11 == 3) {
                    i8 = Math.max(i8, constraintWidget2.q(ConstraintAnchor.Type.BOTTOM).e());
                }
            }
        }
        int i12 = i8 + this.Z0;
        int i13 = this.X0;
        if (i13 == 0 || i13 == 1) {
            K0(i12, i12);
        } else {
            N0(i12, i12);
        }
        this.f3353a1 = true;
        return true;
    }

    public boolean z1() {
        return this.Y0;
    }
}
