package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c {
    protected ConstraintWidget a;

    /* renamed from: b, reason: collision with root package name */
    protected ConstraintWidget f3425b;

    /* renamed from: c, reason: collision with root package name */
    protected ConstraintWidget f3426c;

    /* renamed from: d, reason: collision with root package name */
    protected ConstraintWidget f3427d;

    /* renamed from: e, reason: collision with root package name */
    protected ConstraintWidget f3428e;

    /* renamed from: f, reason: collision with root package name */
    protected ConstraintWidget f3429f;

    /* renamed from: g, reason: collision with root package name */
    protected ConstraintWidget f3430g;

    /* renamed from: h, reason: collision with root package name */
    protected ArrayList f3431h;

    /* renamed from: i, reason: collision with root package name */
    protected int f3432i;

    /* renamed from: j, reason: collision with root package name */
    protected int f3433j;

    /* renamed from: k, reason: collision with root package name */
    protected float f3434k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    int f3435l;

    /* renamed from: m, reason: collision with root package name */
    int f3436m;

    /* renamed from: n, reason: collision with root package name */
    int f3437n;

    /* renamed from: o, reason: collision with root package name */
    boolean f3438o;

    /* renamed from: p, reason: collision with root package name */
    private int f3439p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3440q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f3441r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f3442s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f3443t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f3444u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f3445v;

    public c(ConstraintWidget constraintWidget, int i4, boolean z4) {
        this.a = constraintWidget;
        this.f3439p = i4;
        this.f3440q = z4;
    }

    private void b() {
        int i4 = this.f3439p * 2;
        ConstraintWidget constraintWidget = this.a;
        this.f3438o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z4 = false;
        while (!z4) {
            this.f3432i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.P0;
            int i5 = this.f3439p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i5] = null;
            constraintWidget.O0[i5] = null;
            if (constraintWidget.X() != 8) {
                this.f3435l++;
                ConstraintWidget.DimensionBehaviour w2 = constraintWidget.w(this.f3439p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (w2 != dimensionBehaviour) {
                    this.f3436m += constraintWidget.G(this.f3439p);
                }
                int f4 = this.f3436m + constraintWidget.Y[i4].f();
                this.f3436m = f4;
                int i6 = i4 + 1;
                this.f3436m = f4 + constraintWidget.Y[i6].f();
                int f5 = this.f3437n + constraintWidget.Y[i4].f();
                this.f3437n = f5;
                this.f3437n = f5 + constraintWidget.Y[i6].f();
                if (this.f3425b == null) {
                    this.f3425b = constraintWidget;
                }
                this.f3427d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f3300b0;
                int i7 = this.f3439p;
                if (dimensionBehaviourArr[i7] == dimensionBehaviour) {
                    int i8 = constraintWidget.f3344y[i7];
                    if (i8 == 0 || i8 == 3 || i8 == 2) {
                        this.f3433j++;
                        float f6 = constraintWidget.N0[i7];
                        if (f6 > 0.0f) {
                            this.f3434k += f6;
                        }
                        if (c(constraintWidget, i7)) {
                            if (f6 < 0.0f) {
                                this.f3441r = true;
                            } else {
                                this.f3442s = true;
                            }
                            if (this.f3431h == null) {
                                this.f3431h = new ArrayList();
                            }
                            this.f3431h.add(constraintWidget);
                        }
                        if (this.f3429f == null) {
                            this.f3429f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f3430g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.O0[this.f3439p] = constraintWidget;
                        }
                        this.f3430g = constraintWidget;
                    }
                    if (this.f3439p == 0) {
                        if (constraintWidget.f3340w != 0) {
                            this.f3438o = false;
                        } else if (constraintWidget.f3346z != 0 || constraintWidget.A != 0) {
                            this.f3438o = false;
                        }
                    } else if (constraintWidget.f3342x != 0) {
                        this.f3438o = false;
                    } else if (constraintWidget.C != 0 || constraintWidget.D != 0) {
                        this.f3438o = false;
                    }
                    if (constraintWidget.f3308f0 != 0.0f) {
                        this.f3438o = false;
                        this.f3444u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.P0[this.f3439p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.Y[i4 + 1].f3284f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f3282d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.Y[i4].f3284f;
                if (constraintAnchor2 != null && constraintAnchor2.f3282d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z4 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.f3425b;
        if (constraintWidget6 != null) {
            this.f3436m -= constraintWidget6.Y[i4].f();
        }
        ConstraintWidget constraintWidget7 = this.f3427d;
        if (constraintWidget7 != null) {
            this.f3436m -= constraintWidget7.Y[i4 + 1].f();
        }
        this.f3426c = constraintWidget;
        if (this.f3439p == 0 && this.f3440q) {
            this.f3428e = constraintWidget;
        } else {
            this.f3428e = this.a;
        }
        this.f3443t = this.f3442s && this.f3441r;
    }

    private static boolean c(ConstraintWidget constraintWidget, int i4) {
        int i5;
        return constraintWidget.X() != 8 && constraintWidget.f3300b0[i4] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && ((i5 = constraintWidget.f3344y[i4]) == 0 || i5 == 3);
    }

    public void a() {
        if (!this.f3445v) {
            b();
        }
        this.f3445v = true;
    }
}
