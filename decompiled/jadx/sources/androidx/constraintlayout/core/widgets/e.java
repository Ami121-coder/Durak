package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class e extends i {
    private ConstraintWidget[] H1;

    /* renamed from: k1, reason: collision with root package name */
    private int f3469k1 = -1;

    /* renamed from: l1, reason: collision with root package name */
    private int f3470l1 = -1;

    /* renamed from: m1, reason: collision with root package name */
    private int f3471m1 = -1;

    /* renamed from: n1, reason: collision with root package name */
    private int f3472n1 = -1;

    /* renamed from: o1, reason: collision with root package name */
    private int f3473o1 = -1;

    /* renamed from: p1, reason: collision with root package name */
    private int f3474p1 = -1;

    /* renamed from: q1, reason: collision with root package name */
    private float f3475q1 = 0.5f;

    /* renamed from: r1, reason: collision with root package name */
    private float f3476r1 = 0.5f;

    /* renamed from: s1, reason: collision with root package name */
    private float f3477s1 = 0.5f;

    /* renamed from: t1, reason: collision with root package name */
    private float f3478t1 = 0.5f;

    /* renamed from: u1, reason: collision with root package name */
    private float f3479u1 = 0.5f;

    /* renamed from: v1, reason: collision with root package name */
    private float f3480v1 = 0.5f;
    private int w1 = 0;

    /* renamed from: x1, reason: collision with root package name */
    private int f3481x1 = 0;
    private int y1 = 2;
    private int z1 = 2;
    private int A1 = 0;
    private int B1 = -1;
    private int C1 = 0;
    private ArrayList D1 = new ArrayList();
    private ConstraintWidget[] E1 = null;
    private ConstraintWidget[] F1 = null;
    private int[] G1 = null;
    private int I1 = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a {
        private int a;

        /* renamed from: d, reason: collision with root package name */
        private ConstraintAnchor f3484d;

        /* renamed from: e, reason: collision with root package name */
        private ConstraintAnchor f3485e;

        /* renamed from: f, reason: collision with root package name */
        private ConstraintAnchor f3486f;

        /* renamed from: g, reason: collision with root package name */
        private ConstraintAnchor f3487g;

        /* renamed from: h, reason: collision with root package name */
        private int f3488h;

        /* renamed from: i, reason: collision with root package name */
        private int f3489i;

        /* renamed from: j, reason: collision with root package name */
        private int f3490j;

        /* renamed from: k, reason: collision with root package name */
        private int f3491k;

        /* renamed from: q, reason: collision with root package name */
        private int f3497q;

        /* renamed from: b, reason: collision with root package name */
        private ConstraintWidget f3482b = null;

        /* renamed from: c, reason: collision with root package name */
        int f3483c = 0;

        /* renamed from: l, reason: collision with root package name */
        private int f3492l = 0;

        /* renamed from: m, reason: collision with root package name */
        private int f3493m = 0;

        /* renamed from: n, reason: collision with root package name */
        private int f3494n = 0;

        /* renamed from: o, reason: collision with root package name */
        private int f3495o = 0;

        /* renamed from: p, reason: collision with root package name */
        private int f3496p = 0;

        a(int i4, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i5) {
            this.f3488h = 0;
            this.f3489i = 0;
            this.f3490j = 0;
            this.f3491k = 0;
            this.f3497q = 0;
            this.a = i4;
            this.f3484d = constraintAnchor;
            this.f3485e = constraintAnchor2;
            this.f3486f = constraintAnchor3;
            this.f3487g = constraintAnchor4;
            this.f3488h = e.this.E1();
            this.f3489i = e.this.G1();
            this.f3490j = e.this.F1();
            this.f3491k = e.this.D1();
            this.f3497q = i5;
        }

        private void h() {
            this.f3492l = 0;
            this.f3493m = 0;
            this.f3482b = null;
            this.f3483c = 0;
            int i4 = this.f3495o;
            for (int i5 = 0; i5 < i4 && this.f3494n + i5 < e.this.I1; i5++) {
                ConstraintWidget constraintWidget = e.this.H1[this.f3494n + i5];
                if (this.a == 0) {
                    int Y = constraintWidget.Y();
                    int i6 = e.this.w1;
                    if (constraintWidget.X() == 8) {
                        i6 = 0;
                    }
                    this.f3492l += Y + i6;
                    int p22 = e.this.p2(constraintWidget, this.f3497q);
                    if (this.f3482b == null || this.f3483c < p22) {
                        this.f3482b = constraintWidget;
                        this.f3483c = p22;
                        this.f3493m = p22;
                    }
                } else {
                    int q22 = e.this.q2(constraintWidget, this.f3497q);
                    int p23 = e.this.p2(constraintWidget, this.f3497q);
                    int i7 = e.this.f3481x1;
                    if (constraintWidget.X() == 8) {
                        i7 = 0;
                    }
                    this.f3493m += p23 + i7;
                    if (this.f3482b == null || this.f3483c < q22) {
                        this.f3482b = constraintWidget;
                        this.f3483c = q22;
                        this.f3492l = q22;
                    }
                }
            }
        }

        public void b(ConstraintWidget constraintWidget) {
            if (this.a == 0) {
                int q22 = e.this.q2(constraintWidget, this.f3497q);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3496p++;
                    q22 = 0;
                }
                this.f3492l += q22 + (constraintWidget.X() != 8 ? e.this.w1 : 0);
                int p22 = e.this.p2(constraintWidget, this.f3497q);
                if (this.f3482b == null || this.f3483c < p22) {
                    this.f3482b = constraintWidget;
                    this.f3483c = p22;
                    this.f3493m = p22;
                }
            } else {
                int q23 = e.this.q2(constraintWidget, this.f3497q);
                int p23 = e.this.p2(constraintWidget, this.f3497q);
                if (constraintWidget.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3496p++;
                    p23 = 0;
                }
                this.f3493m += p23 + (constraintWidget.X() != 8 ? e.this.f3481x1 : 0);
                if (this.f3482b == null || this.f3483c < q23) {
                    this.f3482b = constraintWidget;
                    this.f3483c = q23;
                    this.f3492l = q23;
                }
            }
            this.f3495o++;
        }

        public void c() {
            this.f3483c = 0;
            this.f3482b = null;
            this.f3492l = 0;
            this.f3493m = 0;
            this.f3494n = 0;
            this.f3495o = 0;
            this.f3496p = 0;
        }

        public void d(boolean z4, int i4, boolean z5) {
            ConstraintWidget constraintWidget;
            char c2;
            float f4;
            float f5;
            int i5 = this.f3495o;
            for (int i6 = 0; i6 < i5 && this.f3494n + i6 < e.this.I1; i6++) {
                ConstraintWidget constraintWidget2 = e.this.H1[this.f3494n + i6];
                if (constraintWidget2 != null) {
                    constraintWidget2.x0();
                }
            }
            if (i5 == 0 || this.f3482b == null) {
                return;
            }
            boolean z6 = z5 && i4 == 0;
            int i7 = -1;
            int i8 = -1;
            for (int i9 = 0; i9 < i5; i9++) {
                int i10 = z4 ? (i5 - 1) - i9 : i9;
                if (this.f3494n + i10 >= e.this.I1) {
                    break;
                }
                ConstraintWidget constraintWidget3 = e.this.H1[this.f3494n + i10];
                if (constraintWidget3 != null && constraintWidget3.X() == 0) {
                    if (i7 == -1) {
                        i7 = i9;
                    }
                    i8 = i9;
                }
            }
            ConstraintWidget constraintWidget4 = null;
            if (this.a != 0) {
                ConstraintWidget constraintWidget5 = this.f3482b;
                constraintWidget5.S0(e.this.f3469k1);
                int i11 = this.f3488h;
                if (i4 > 0) {
                    i11 += e.this.w1;
                }
                if (z4) {
                    constraintWidget5.S.a(this.f3486f, i11);
                    if (z5) {
                        constraintWidget5.Q.a(this.f3484d, this.f3490j);
                    }
                    if (i4 > 0) {
                        this.f3486f.f3282d.Q.a(constraintWidget5.S, 0);
                    }
                } else {
                    constraintWidget5.Q.a(this.f3484d, i11);
                    if (z5) {
                        constraintWidget5.S.a(this.f3486f, this.f3490j);
                    }
                    if (i4 > 0) {
                        this.f3484d.f3282d.S.a(constraintWidget5.Q, 0);
                    }
                }
                for (int i12 = 0; i12 < i5 && this.f3494n + i12 < e.this.I1; i12++) {
                    ConstraintWidget constraintWidget6 = e.this.H1[this.f3494n + i12];
                    if (constraintWidget6 != null) {
                        if (i12 == 0) {
                            constraintWidget6.l(constraintWidget6.R, this.f3485e, this.f3489i);
                            int i13 = e.this.f3470l1;
                            float f6 = e.this.f3476r1;
                            if (this.f3494n == 0 && e.this.f3472n1 != -1) {
                                i13 = e.this.f3472n1;
                                f6 = e.this.f3478t1;
                            } else if (z5 && e.this.f3474p1 != -1) {
                                i13 = e.this.f3474p1;
                                f6 = e.this.f3480v1;
                            }
                            constraintWidget6.j1(i13);
                            constraintWidget6.i1(f6);
                        }
                        if (i12 == i5 - 1) {
                            constraintWidget6.l(constraintWidget6.T, this.f3487g, this.f3491k);
                        }
                        if (constraintWidget4 != null) {
                            constraintWidget6.R.a(constraintWidget4.T, e.this.f3481x1);
                            if (i12 == i7) {
                                constraintWidget6.R.u(this.f3489i);
                            }
                            constraintWidget4.T.a(constraintWidget6.R, 0);
                            if (i12 == i8 + 1) {
                                constraintWidget4.T.u(this.f3491k);
                            }
                        }
                        if (constraintWidget6 != constraintWidget5) {
                            if (z4) {
                                int i14 = e.this.y1;
                                if (i14 == 0) {
                                    constraintWidget6.S.a(constraintWidget5.S, 0);
                                } else if (i14 == 1) {
                                    constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                } else if (i14 == 2) {
                                    constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                    constraintWidget6.S.a(constraintWidget5.S, 0);
                                }
                            } else {
                                int i15 = e.this.y1;
                                if (i15 == 0) {
                                    constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                } else if (i15 == 1) {
                                    constraintWidget6.S.a(constraintWidget5.S, 0);
                                } else if (i15 == 2) {
                                    if (z6) {
                                        constraintWidget6.Q.a(this.f3484d, this.f3488h);
                                        constraintWidget6.S.a(this.f3486f, this.f3490j);
                                    } else {
                                        constraintWidget6.Q.a(constraintWidget5.Q, 0);
                                        constraintWidget6.S.a(constraintWidget5.S, 0);
                                    }
                                }
                                constraintWidget4 = constraintWidget6;
                            }
                        }
                        constraintWidget4 = constraintWidget6;
                    }
                }
                return;
            }
            ConstraintWidget constraintWidget7 = this.f3482b;
            constraintWidget7.j1(e.this.f3470l1);
            int i16 = this.f3489i;
            if (i4 > 0) {
                i16 += e.this.f3481x1;
            }
            constraintWidget7.R.a(this.f3485e, i16);
            if (z5) {
                constraintWidget7.T.a(this.f3487g, this.f3491k);
            }
            if (i4 > 0) {
                this.f3485e.f3282d.T.a(constraintWidget7.R, 0);
            }
            char c4 = 3;
            if (e.this.z1 == 3 && !constraintWidget7.b0()) {
                for (int i17 = 0; i17 < i5; i17++) {
                    int i18 = z4 ? (i5 - 1) - i17 : i17;
                    if (this.f3494n + i18 >= e.this.I1) {
                        break;
                    }
                    constraintWidget = e.this.H1[this.f3494n + i18];
                    if (constraintWidget.b0()) {
                        break;
                    }
                }
            }
            constraintWidget = constraintWidget7;
            int i19 = 0;
            while (i19 < i5) {
                int i20 = z4 ? (i5 - 1) - i19 : i19;
                if (this.f3494n + i20 >= e.this.I1) {
                    return;
                }
                ConstraintWidget constraintWidget8 = e.this.H1[this.f3494n + i20];
                if (constraintWidget8 == null) {
                    constraintWidget8 = constraintWidget4;
                    c2 = c4;
                } else {
                    if (i19 == 0) {
                        constraintWidget8.l(constraintWidget8.Q, this.f3484d, this.f3488h);
                    }
                    if (i20 == 0) {
                        int i21 = e.this.f3469k1;
                        float f7 = e.this.f3475q1;
                        if (z4) {
                            f7 = 1.0f - f7;
                        }
                        if (this.f3494n == 0 && e.this.f3471m1 != -1) {
                            i21 = e.this.f3471m1;
                            if (z4) {
                                f5 = e.this.f3477s1;
                                f4 = 1.0f - f5;
                                f7 = f4;
                            } else {
                                f4 = e.this.f3477s1;
                                f7 = f4;
                            }
                        } else if (z5 && e.this.f3473o1 != -1) {
                            i21 = e.this.f3473o1;
                            if (z4) {
                                f5 = e.this.f3479u1;
                                f4 = 1.0f - f5;
                                f7 = f4;
                            } else {
                                f4 = e.this.f3479u1;
                                f7 = f4;
                            }
                        }
                        constraintWidget8.S0(i21);
                        constraintWidget8.R0(f7);
                    }
                    if (i19 == i5 - 1) {
                        constraintWidget8.l(constraintWidget8.S, this.f3486f, this.f3490j);
                    }
                    if (constraintWidget4 != null) {
                        constraintWidget8.Q.a(constraintWidget4.S, e.this.w1);
                        if (i19 == i7) {
                            constraintWidget8.Q.u(this.f3488h);
                        }
                        constraintWidget4.S.a(constraintWidget8.Q, 0);
                        if (i19 == i8 + 1) {
                            constraintWidget4.S.u(this.f3490j);
                        }
                    }
                    if (constraintWidget8 != constraintWidget7) {
                        c2 = 3;
                        if (e.this.z1 == 3 && constraintWidget.b0() && constraintWidget8 != constraintWidget && constraintWidget8.b0()) {
                            constraintWidget8.U.a(constraintWidget.U, 0);
                        } else {
                            int i22 = e.this.z1;
                            if (i22 == 0) {
                                constraintWidget8.R.a(constraintWidget7.R, 0);
                            } else if (i22 == 1) {
                                constraintWidget8.T.a(constraintWidget7.T, 0);
                            } else if (z6) {
                                constraintWidget8.R.a(this.f3485e, this.f3489i);
                                constraintWidget8.T.a(this.f3487g, this.f3491k);
                            } else {
                                constraintWidget8.R.a(constraintWidget7.R, 0);
                                constraintWidget8.T.a(constraintWidget7.T, 0);
                            }
                        }
                    } else {
                        c2 = 3;
                    }
                }
                i19++;
                c4 = c2;
                constraintWidget4 = constraintWidget8;
            }
        }

        public int e() {
            return this.a == 1 ? this.f3493m - e.this.f3481x1 : this.f3493m;
        }

        public int f() {
            return this.a == 0 ? this.f3492l - e.this.w1 : this.f3492l;
        }

        public void g(int i4) {
            int i5 = this.f3496p;
            if (i5 == 0) {
                return;
            }
            int i6 = this.f3495o;
            int i7 = i4 / i5;
            for (int i8 = 0; i8 < i6 && this.f3494n + i8 < e.this.I1; i8++) {
                ConstraintWidget constraintWidget = e.this.H1[this.f3494n + i8];
                if (this.a == 0) {
                    if (constraintWidget != null && constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3340w == 0) {
                        e.this.I1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i7, constraintWidget.V(), constraintWidget.z());
                    }
                } else if (constraintWidget != null && constraintWidget.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3342x == 0) {
                    e.this.I1(constraintWidget, constraintWidget.C(), constraintWidget.Y(), ConstraintWidget.DimensionBehaviour.FIXED, i7);
                }
            }
            h();
        }

        public void i(int i4) {
            this.f3494n = i4;
        }

        public void j(int i4, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i5, int i6, int i7, int i8, int i9) {
            this.a = i4;
            this.f3484d = constraintAnchor;
            this.f3485e = constraintAnchor2;
            this.f3486f = constraintAnchor3;
            this.f3487g = constraintAnchor4;
            this.f3488h = i5;
            this.f3489i = i6;
            this.f3490j = i7;
            this.f3491k = i8;
            this.f3497q = i9;
        }
    }

    private void o2(boolean z4) {
        ConstraintWidget constraintWidget;
        float f4;
        int i4;
        if (this.G1 == null || this.F1 == null || this.E1 == null) {
            return;
        }
        for (int i5 = 0; i5 < this.I1; i5++) {
            this.H1[i5].x0();
        }
        int[] iArr = this.G1;
        int i6 = iArr[0];
        int i7 = iArr[1];
        float f5 = this.f3475q1;
        ConstraintWidget constraintWidget2 = null;
        int i8 = 0;
        while (i8 < i6) {
            if (z4) {
                i4 = (i6 - i8) - 1;
                f4 = 1.0f - this.f3475q1;
            } else {
                f4 = f5;
                i4 = i8;
            }
            ConstraintWidget constraintWidget3 = this.F1[i4];
            if (constraintWidget3 != null && constraintWidget3.X() != 8) {
                if (i8 == 0) {
                    constraintWidget3.l(constraintWidget3.Q, this.Q, E1());
                    constraintWidget3.S0(this.f3469k1);
                    constraintWidget3.R0(f4);
                }
                if (i8 == i6 - 1) {
                    constraintWidget3.l(constraintWidget3.S, this.S, F1());
                }
                if (i8 > 0 && constraintWidget2 != null) {
                    constraintWidget3.l(constraintWidget3.Q, constraintWidget2.S, this.w1);
                    constraintWidget2.l(constraintWidget2.S, constraintWidget3.Q, 0);
                }
                constraintWidget2 = constraintWidget3;
            }
            i8++;
            f5 = f4;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            ConstraintWidget constraintWidget4 = this.E1[i9];
            if (constraintWidget4 != null && constraintWidget4.X() != 8) {
                if (i9 == 0) {
                    constraintWidget4.l(constraintWidget4.R, this.R, G1());
                    constraintWidget4.j1(this.f3470l1);
                    constraintWidget4.i1(this.f3476r1);
                }
                if (i9 == i7 - 1) {
                    constraintWidget4.l(constraintWidget4.T, this.T, D1());
                }
                if (i9 > 0 && constraintWidget2 != null) {
                    constraintWidget4.l(constraintWidget4.R, constraintWidget2.T, this.f3481x1);
                    constraintWidget2.l(constraintWidget2.T, constraintWidget4.R, 0);
                }
                constraintWidget2 = constraintWidget4;
            }
        }
        for (int i10 = 0; i10 < i6; i10++) {
            for (int i11 = 0; i11 < i7; i11++) {
                int i12 = (i11 * i6) + i10;
                if (this.C1 == 1) {
                    i12 = (i10 * i7) + i11;
                }
                ConstraintWidget[] constraintWidgetArr = this.H1;
                if (i12 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i12]) != null && constraintWidget.X() != 8) {
                    ConstraintWidget constraintWidget5 = this.F1[i10];
                    ConstraintWidget constraintWidget6 = this.E1[i11];
                    if (constraintWidget != constraintWidget5) {
                        constraintWidget.l(constraintWidget.Q, constraintWidget5.Q, 0);
                        constraintWidget.l(constraintWidget.S, constraintWidget5.S, 0);
                    }
                    if (constraintWidget != constraintWidget6) {
                        constraintWidget.l(constraintWidget.R, constraintWidget6.R, 0);
                        constraintWidget.l(constraintWidget.T, constraintWidget6.T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int p2(ConstraintWidget constraintWidget, int i4) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i5 = constraintWidget.f3342x;
            if (i5 == 0) {
                return 0;
            }
            if (i5 == 2) {
                int i6 = (int) (constraintWidget.E * i4);
                if (i6 != constraintWidget.z()) {
                    constraintWidget.d1(true);
                    I1(constraintWidget, constraintWidget.C(), constraintWidget.Y(), ConstraintWidget.DimensionBehaviour.FIXED, i6);
                }
                return i6;
            }
            if (i5 == 1) {
                return constraintWidget.z();
            }
            if (i5 == 3) {
                return (int) ((constraintWidget.Y() * constraintWidget.f3308f0) + 0.5f);
            }
        }
        return constraintWidget.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int q2(ConstraintWidget constraintWidget, int i4) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i5 = constraintWidget.f3340w;
            if (i5 == 0) {
                return 0;
            }
            if (i5 == 2) {
                int i6 = (int) (constraintWidget.B * i4);
                if (i6 != constraintWidget.Y()) {
                    constraintWidget.d1(true);
                    I1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i6, constraintWidget.V(), constraintWidget.z());
                }
                return i6;
            }
            if (i5 == 1) {
                return constraintWidget.Y();
            }
            if (i5 == 3) {
                return (int) ((constraintWidget.z() * constraintWidget.f3308f0) + 0.5f);
            }
        }
        return constraintWidget.Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x010d -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x010f -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0115 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0117 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void r2(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.e.r2(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    private void s2(ConstraintWidget[] constraintWidgetArr, int i4, int i5, int i6, int[] iArr) {
        int i7;
        int i8;
        int i9;
        ConstraintAnchor constraintAnchor;
        int F1;
        ConstraintAnchor constraintAnchor2;
        int D1;
        int i10;
        if (i4 == 0) {
            return;
        }
        this.D1.clear();
        a aVar = new a(i5, this.Q, this.R, this.S, this.T, i6);
        this.D1.add(aVar);
        if (i5 == 0) {
            i7 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i4) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i12];
                int q22 = q2(constraintWidget, i6);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i13 = i7;
                boolean z4 = (i11 == i6 || (this.w1 + i11) + q22 > i6) && aVar.f3482b != null;
                if (!z4 && i12 > 0 && (i10 = this.B1) > 0 && i12 % i10 == 0) {
                    z4 = true;
                }
                if (z4) {
                    aVar = new a(i5, this.Q, this.R, this.S, this.T, i6);
                    aVar.i(i12);
                    this.D1.add(aVar);
                } else if (i12 > 0) {
                    i11 += this.w1 + q22;
                    aVar.b(constraintWidget);
                    i12++;
                    i7 = i13;
                }
                i11 = q22;
                aVar.b(constraintWidget);
                i12++;
                i7 = i13;
            }
        } else {
            i7 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i15 < i4) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i15];
                int p22 = p2(constraintWidget2, i6);
                if (constraintWidget2.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i16 = i7;
                boolean z5 = (i14 == i6 || (this.f3481x1 + i14) + p22 > i6) && aVar.f3482b != null;
                if (!z5 && i15 > 0 && (i8 = this.B1) > 0 && i15 % i8 == 0) {
                    z5 = true;
                }
                if (z5) {
                    aVar = new a(i5, this.Q, this.R, this.S, this.T, i6);
                    aVar.i(i15);
                    this.D1.add(aVar);
                } else if (i15 > 0) {
                    i14 += this.f3481x1 + p22;
                    aVar.b(constraintWidget2);
                    i15++;
                    i7 = i16;
                }
                i14 = p22;
                aVar.b(constraintWidget2);
                i15++;
                i7 = i16;
            }
        }
        int size = this.D1.size();
        ConstraintAnchor constraintAnchor3 = this.Q;
        ConstraintAnchor constraintAnchor4 = this.R;
        ConstraintAnchor constraintAnchor5 = this.S;
        ConstraintAnchor constraintAnchor6 = this.T;
        int E1 = E1();
        int G1 = G1();
        int F12 = F1();
        int D12 = D1();
        ConstraintWidget.DimensionBehaviour C = C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z6 = C == dimensionBehaviour || V() == dimensionBehaviour;
        if (i7 > 0 && z6) {
            for (int i17 = 0; i17 < size; i17++) {
                a aVar2 = (a) this.D1.get(i17);
                if (i5 == 0) {
                    aVar2.g(i6 - aVar2.f());
                } else {
                    aVar2.g(i6 - aVar2.e());
                }
            }
        }
        int i18 = G1;
        int i19 = F12;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = E1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i24 = D12;
        while (i22 < size) {
            a aVar3 = (a) this.D1.get(i22);
            if (i5 == 0) {
                if (i22 < size - 1) {
                    constraintAnchor2 = ((a) this.D1.get(i22 + 1)).f3482b.R;
                    D1 = 0;
                } else {
                    constraintAnchor2 = this.T;
                    D1 = D1();
                }
                ConstraintAnchor constraintAnchor9 = aVar3.f3482b.T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i25 = i20;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i26 = i21;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i9 = i22;
                aVar3.j(i5, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i23, i18, i19, D1, i6);
                int max = Math.max(i26, aVar3.f());
                i20 = i25 + aVar3.e();
                if (i9 > 0) {
                    i20 += this.f3481x1;
                }
                constraintAnchor8 = constraintAnchor11;
                i21 = max;
                i18 = 0;
                constraintAnchor7 = constraintAnchor9;
                constraintAnchor = constraintAnchor14;
                int i27 = D1;
                constraintAnchor6 = constraintAnchor2;
                i24 = i27;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i28 = i20;
                int i29 = i21;
                i9 = i22;
                if (i9 < size - 1) {
                    constraintAnchor = ((a) this.D1.get(i9 + 1)).f3482b.Q;
                    F1 = 0;
                } else {
                    constraintAnchor = this.S;
                    F1 = F1();
                }
                ConstraintAnchor constraintAnchor16 = aVar3.f3482b.S;
                aVar3.j(i5, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i23, i18, F1, i24, i6);
                i21 = i29 + aVar3.f();
                int max2 = Math.max(i28, aVar3.e());
                if (i9 > 0) {
                    i21 += this.w1;
                }
                i20 = max2;
                i23 = 0;
                i19 = F1;
                constraintAnchor8 = constraintAnchor16;
            }
            i22 = i9 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = i21;
        iArr[1] = i20;
    }

    private void t2(ConstraintWidget[] constraintWidgetArr, int i4, int i5, int i6, int[] iArr) {
        int i7;
        int i8;
        int i9;
        ConstraintAnchor constraintAnchor;
        int F1;
        ConstraintAnchor constraintAnchor2;
        int D1;
        int i10;
        if (i4 == 0) {
            return;
        }
        this.D1.clear();
        a aVar = new a(i5, this.Q, this.R, this.S, this.T, i6);
        this.D1.add(aVar);
        if (i5 == 0) {
            int i11 = 0;
            i7 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i13 < i4) {
                i11++;
                ConstraintWidget constraintWidget = constraintWidgetArr[i13];
                int q22 = q2(constraintWidget, i6);
                if (constraintWidget.C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i14 = i7;
                boolean z4 = (i12 == i6 || (this.w1 + i12) + q22 > i6) && aVar.f3482b != null;
                if (!z4 && i13 > 0 && (i10 = this.B1) > 0 && i11 > i10) {
                    z4 = true;
                }
                if (z4) {
                    aVar = new a(i5, this.Q, this.R, this.S, this.T, i6);
                    aVar.i(i13);
                    this.D1.add(aVar);
                    i12 = q22;
                    i11 = 1;
                } else {
                    i12 = i13 > 0 ? i12 + this.w1 + q22 : q22;
                }
                aVar.b(constraintWidget);
                i13++;
                i7 = i14;
            }
        } else {
            int i15 = 0;
            i7 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i17 < i4) {
                i15++;
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i17];
                int p22 = p2(constraintWidget2, i6);
                if (constraintWidget2.V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i18 = i7;
                boolean z5 = (i16 == i6 || (this.f3481x1 + i16) + p22 > i6) && aVar.f3482b != null;
                if (!z5 && i17 > 0 && (i8 = this.B1) > 0 && i15 > i8) {
                    z5 = true;
                }
                if (z5) {
                    aVar = new a(i5, this.Q, this.R, this.S, this.T, i6);
                    aVar.i(i17);
                    this.D1.add(aVar);
                    i16 = p22;
                    i15 = 1;
                } else {
                    i16 = i17 > 0 ? i16 + this.f3481x1 + p22 : p22;
                }
                aVar.b(constraintWidget2);
                i17++;
                i7 = i18;
            }
        }
        int size = this.D1.size();
        ConstraintAnchor constraintAnchor3 = this.Q;
        ConstraintAnchor constraintAnchor4 = this.R;
        ConstraintAnchor constraintAnchor5 = this.S;
        ConstraintAnchor constraintAnchor6 = this.T;
        int E1 = E1();
        int G1 = G1();
        int F12 = F1();
        int D12 = D1();
        ConstraintWidget.DimensionBehaviour C = C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z6 = C == dimensionBehaviour || V() == dimensionBehaviour;
        if (i7 > 0 && z6) {
            for (int i19 = 0; i19 < size; i19++) {
                a aVar2 = (a) this.D1.get(i19);
                if (i5 == 0) {
                    aVar2.g(i6 - aVar2.f());
                } else {
                    aVar2.g(i6 - aVar2.e());
                }
            }
        }
        int i20 = G1;
        int i21 = F12;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = E1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i26 = D12;
        while (i24 < size) {
            a aVar3 = (a) this.D1.get(i24);
            if (i5 == 0) {
                if (i24 < size - 1) {
                    constraintAnchor2 = ((a) this.D1.get(i24 + 1)).f3482b.R;
                    D1 = 0;
                } else {
                    constraintAnchor2 = this.T;
                    D1 = D1();
                }
                ConstraintAnchor constraintAnchor9 = aVar3.f3482b.T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i27 = i22;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i28 = i23;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i9 = i24;
                aVar3.j(i5, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i25, i20, i21, D1, i6);
                int max = Math.max(i28, aVar3.f());
                i22 = i27 + aVar3.e();
                if (i9 > 0) {
                    i22 += this.f3481x1;
                }
                constraintAnchor8 = constraintAnchor11;
                i23 = max;
                i20 = 0;
                constraintAnchor7 = constraintAnchor9;
                constraintAnchor = constraintAnchor14;
                int i29 = D1;
                constraintAnchor6 = constraintAnchor2;
                i26 = i29;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i30 = i22;
                int i31 = i23;
                i9 = i24;
                if (i9 < size - 1) {
                    constraintAnchor = ((a) this.D1.get(i9 + 1)).f3482b.Q;
                    F1 = 0;
                } else {
                    constraintAnchor = this.S;
                    F1 = F1();
                }
                ConstraintAnchor constraintAnchor16 = aVar3.f3482b.S;
                aVar3.j(i5, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i25, i20, F1, i26, i6);
                i23 = i31 + aVar3.f();
                int max2 = Math.max(i30, aVar3.e());
                if (i9 > 0) {
                    i23 += this.w1;
                }
                i22 = max2;
                i25 = 0;
                i21 = F1;
                constraintAnchor8 = constraintAnchor16;
            }
            i24 = i9 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = i23;
        iArr[1] = i22;
    }

    private void u2(ConstraintWidget[] constraintWidgetArr, int i4, int i5, int i6, int[] iArr) {
        a aVar;
        if (i4 == 0) {
            return;
        }
        if (this.D1.size() == 0) {
            aVar = new a(i5, this.Q, this.R, this.S, this.T, i6);
            this.D1.add(aVar);
        } else {
            a aVar2 = (a) this.D1.get(0);
            aVar2.c();
            aVar = aVar2;
            aVar.j(i5, this.Q, this.R, this.S, this.T, E1(), G1(), F1(), D1(), i6);
        }
        for (int i7 = 0; i7 < i4; i7++) {
            aVar.b(constraintWidgetArr[i7]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void A2(float f4) {
        this.f3475q1 = f4;
    }

    public void B2(int i4) {
        this.w1 = i4;
    }

    public void C2(int i4) {
        this.f3469k1 = i4;
    }

    public void D2(float f4) {
        this.f3479u1 = f4;
    }

    public void E2(int i4) {
        this.f3473o1 = i4;
    }

    public void F2(float f4) {
        this.f3480v1 = f4;
    }

    public void G2(int i4) {
        this.f3474p1 = i4;
    }

    @Override // androidx.constraintlayout.core.widgets.i
    public void H1(int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        int[] iArr;
        boolean z4;
        if (this.W0 > 0 && !J1()) {
            M1(0, 0);
            L1(false);
            return;
        }
        int E1 = E1();
        int F1 = F1();
        int G1 = G1();
        int D1 = D1();
        int[] iArr2 = new int[2];
        int i10 = (i5 - E1) - F1;
        int i11 = this.C1;
        if (i11 == 1) {
            i10 = (i7 - G1) - D1;
        }
        int i12 = i10;
        if (i11 == 0) {
            if (this.f3469k1 == -1) {
                this.f3469k1 = 0;
            }
            if (this.f3470l1 == -1) {
                this.f3470l1 = 0;
            }
        } else {
            if (this.f3469k1 == -1) {
                this.f3469k1 = 0;
            }
            if (this.f3470l1 == -1) {
                this.f3470l1 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr = this.V0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i8 = this.W0;
            if (i13 >= i8) {
                break;
            }
            if (this.V0[i13].X() == 8) {
                i14++;
            }
            i13++;
        }
        if (i14 > 0) {
            constraintWidgetArr = new ConstraintWidget[i8 - i14];
            int i15 = 0;
            for (int i16 = 0; i16 < this.W0; i16++) {
                ConstraintWidget constraintWidget = this.V0[i16];
                if (constraintWidget.X() != 8) {
                    constraintWidgetArr[i15] = constraintWidget;
                    i15++;
                }
            }
            i9 = i15;
        } else {
            i9 = i8;
        }
        this.H1 = constraintWidgetArr;
        this.I1 = i9;
        int i17 = this.A1;
        if (i17 == 0) {
            iArr = iArr2;
            z4 = true;
            u2(constraintWidgetArr, i9, this.C1, i12, iArr2);
        } else if (i17 == 1) {
            z4 = true;
            iArr = iArr2;
            s2(constraintWidgetArr, i9, this.C1, i12, iArr2);
        } else if (i17 == 2) {
            z4 = true;
            iArr = iArr2;
            r2(constraintWidgetArr, i9, this.C1, i12, iArr2);
        } else if (i17 != 3) {
            z4 = true;
            iArr = iArr2;
        } else {
            z4 = true;
            iArr = iArr2;
            t2(constraintWidgetArr, i9, this.C1, i12, iArr2);
        }
        int i18 = iArr[0] + E1 + F1;
        int i19 = iArr[z4 ? 1 : 0] + G1 + D1;
        if (i4 == 1073741824) {
            i18 = i5;
        } else if (i4 == Integer.MIN_VALUE) {
            i18 = Math.min(i18, i5);
        } else if (i4 != 0) {
            i18 = 0;
        }
        if (i6 == 1073741824) {
            i19 = i7;
        } else if (i6 == Integer.MIN_VALUE) {
            i19 = Math.min(i19, i7);
        } else if (i6 != 0) {
            i19 = 0;
        }
        M1(i18, i19);
        p1(i18);
        Q0(i19);
        if (this.W0 <= 0) {
            z4 = false;
        }
        L1(z4);
    }

    public void H2(int i4) {
        this.B1 = i4;
    }

    public void I2(int i4) {
        this.C1 = i4;
    }

    public void J2(int i4) {
        this.z1 = i4;
    }

    public void K2(float f4) {
        this.f3476r1 = f4;
    }

    public void L2(int i4) {
        this.f3481x1 = i4;
    }

    public void M2(int i4) {
        this.f3470l1 = i4;
    }

    public void N2(int i4) {
        this.A1 = i4;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.d dVar, boolean z4) {
        super.g(dVar, z4);
        boolean z5 = M() != null && ((d) M()).V1();
        int i4 = this.A1;
        if (i4 != 0) {
            if (i4 == 1) {
                int size = this.D1.size();
                int i5 = 0;
                while (i5 < size) {
                    ((a) this.D1.get(i5)).d(z5, i5, i5 == size + (-1));
                    i5++;
                }
            } else if (i4 == 2) {
                o2(z5);
            } else if (i4 == 3) {
                int size2 = this.D1.size();
                int i6 = 0;
                while (i6 < size2) {
                    ((a) this.D1.get(i6)).d(z5, i6, i6 == size2 + (-1));
                    i6++;
                }
            }
        } else if (this.D1.size() > 0) {
            ((a) this.D1.get(0)).d(z5, 0, true);
        }
        L1(false);
    }

    @Override // u.b, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        e eVar = (e) constraintWidget;
        this.f3469k1 = eVar.f3469k1;
        this.f3470l1 = eVar.f3470l1;
        this.f3471m1 = eVar.f3471m1;
        this.f3472n1 = eVar.f3472n1;
        this.f3473o1 = eVar.f3473o1;
        this.f3474p1 = eVar.f3474p1;
        this.f3475q1 = eVar.f3475q1;
        this.f3476r1 = eVar.f3476r1;
        this.f3477s1 = eVar.f3477s1;
        this.f3478t1 = eVar.f3478t1;
        this.f3479u1 = eVar.f3479u1;
        this.f3480v1 = eVar.f3480v1;
        this.w1 = eVar.w1;
        this.f3481x1 = eVar.f3481x1;
        this.y1 = eVar.y1;
        this.z1 = eVar.z1;
        this.A1 = eVar.A1;
        this.B1 = eVar.B1;
        this.C1 = eVar.C1;
    }

    public void v2(float f4) {
        this.f3477s1 = f4;
    }

    public void w2(int i4) {
        this.f3471m1 = i4;
    }

    public void x2(float f4) {
        this.f3478t1 = f4;
    }

    public void y2(int i4) {
        this.f3472n1 = i4;
    }

    public void z2(int i4) {
        this.y1 = i4;
    }
}
