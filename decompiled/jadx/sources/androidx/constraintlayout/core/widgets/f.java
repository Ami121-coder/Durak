package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;

/* loaded from: classes.dex */
public class f extends ConstraintWidget {
    protected float V0 = -1.0f;
    protected int W0 = -1;
    protected int X0 = -1;
    protected boolean Y0 = true;
    private ConstraintAnchor Z0 = this.R;

    /* renamed from: a1, reason: collision with root package name */
    private int f3499a1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    private int f3500b1 = 0;

    /* renamed from: c1, reason: collision with root package name */
    private boolean f3501c1;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.Z.clear();
        this.Z.add(this.Z0);
        int length = this.Y.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.Y[i4] = this.Z0;
        }
    }

    public float A1() {
        return this.V0;
    }

    public void B1(int i4) {
        this.Z0.t(i4);
        this.f3501c1 = true;
    }

    public void C1(int i4) {
        if (i4 > -1) {
            this.V0 = -1.0f;
            this.W0 = i4;
            this.X0 = -1;
        }
    }

    public void D1(int i4) {
        if (i4 > -1) {
            this.V0 = -1.0f;
            this.W0 = -1;
            this.X0 = i4;
        }
    }

    public void E1(float f4) {
        if (f4 > -1.0f) {
            this.V0 = f4;
            this.W0 = -1;
            this.X0 = -1;
        }
    }

    public void F1(int i4) {
        if (this.f3499a1 == i4) {
            return;
        }
        this.f3499a1 = i4;
        this.Z.clear();
        if (this.f3499a1 == 1) {
            this.Z0 = this.Q;
        } else {
            this.Z0 = this.R;
        }
        this.Z.add(this.Z0);
        int length = this.Y.length;
        for (int i5 = 0; i5 < length; i5++) {
            this.Y[i5] = this.Z0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.d dVar, boolean z4) {
        d dVar2 = (d) M();
        if (dVar2 == null) {
            return;
        }
        ConstraintAnchor q4 = dVar2.q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor q5 = dVar2.q(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.f3302c0;
        boolean z5 = constraintWidget != null && constraintWidget.f3300b0[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f3499a1 == 0) {
            q4 = dVar2.q(ConstraintAnchor.Type.TOP);
            q5 = dVar2.q(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.f3302c0;
            z5 = constraintWidget2 != null && constraintWidget2.f3300b0[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f3501c1 && this.Z0.n()) {
            SolverVariable q6 = dVar.q(this.Z0);
            dVar.f(q6, this.Z0.e());
            if (this.W0 != -1) {
                if (z5) {
                    dVar.h(dVar.q(q5), q6, 0, 5);
                }
            } else if (this.X0 != -1 && z5) {
                SolverVariable q7 = dVar.q(q5);
                dVar.h(q6, dVar.q(q4), 0, 5);
                dVar.h(q7, q6, 0, 5);
            }
            this.f3501c1 = false;
            return;
        }
        if (this.W0 != -1) {
            SolverVariable q8 = dVar.q(this.Z0);
            dVar.e(q8, dVar.q(q4), this.W0, 8);
            if (z5) {
                dVar.h(dVar.q(q5), q8, 0, 5);
                return;
            }
            return;
        }
        if (this.X0 == -1) {
            if (this.V0 != -1.0f) {
                dVar.d(androidx.constraintlayout.core.d.s(dVar, dVar.q(this.Z0), dVar.q(q5), this.V0));
                return;
            }
            return;
        }
        SolverVariable q9 = dVar.q(this.Z0);
        SolverVariable q10 = dVar.q(q5);
        dVar.e(q9, q10, -this.X0, 8);
        if (z5) {
            dVar.h(q9, dVar.q(q4), 0, 5);
            dVar.h(q10, q9, 0, 5);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean h() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        f fVar = (f) constraintWidget;
        this.V0 = fVar.V0;
        this.W0 = fVar.W0;
        this.X0 = fVar.X0;
        this.Y0 = fVar.Y0;
        F1(fVar.f3499a1);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean p0() {
        return this.f3501c1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public ConstraintAnchor q(ConstraintAnchor.Type type) {
        int i4 = a.a[type.ordinal()];
        if (i4 == 1 || i4 == 2) {
            if (this.f3499a1 == 1) {
                return this.Z0;
            }
            return null;
        }
        if ((i4 == 3 || i4 == 4) && this.f3499a1 == 0) {
            return this.Z0;
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean q0() {
        return this.f3501c1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void v1(androidx.constraintlayout.core.d dVar, boolean z4) {
        if (M() == null) {
            return;
        }
        int y4 = dVar.y(this.Z0);
        if (this.f3499a1 == 1) {
            r1(y4);
            s1(0);
            Q0(M().z());
            p1(0);
            return;
        }
        r1(0);
        s1(y4);
        p1(M().Y());
        Q0(0);
    }

    public ConstraintAnchor w1() {
        return this.Z0;
    }

    public int x1() {
        return this.f3499a1;
    }

    public int y1() {
        return this.W0;
    }

    public int z1() {
        return this.X0;
    }
}
