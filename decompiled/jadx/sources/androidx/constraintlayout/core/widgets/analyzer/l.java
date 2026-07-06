package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;

/* loaded from: classes.dex */
public class l extends WidgetRun {

    /* renamed from: k, reason: collision with root package name */
    public DependencyNode f3423k;

    /* renamed from: l, reason: collision with root package name */
    e f3424l;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f3423k = dependencyNode;
        this.f3424l = null;
        this.f3380h.f3357e = DependencyNode.Type.TOP;
        this.f3381i.f3357e = DependencyNode.Type.BOTTOM;
        dependencyNode.f3357e = DependencyNode.Type.BASELINE;
        this.f3378f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, v.a
    public void a(v.a aVar) {
        float f4;
        float x4;
        float f5;
        int i4;
        int i5 = a.a[this.f3382j.ordinal()];
        if (i5 == 1) {
            p(aVar);
        } else if (i5 == 2) {
            o(aVar);
        } else if (i5 == 3) {
            ConstraintWidget constraintWidget = this.f3374b;
            n(aVar, constraintWidget.R, constraintWidget.T, 1);
            return;
        }
        e eVar = this.f3377e;
        if (eVar.f3355c && !eVar.f3362j && this.f3376d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f3374b;
            int i6 = constraintWidget2.f3342x;
            if (i6 == 2) {
                ConstraintWidget M = constraintWidget2.M();
                if (M != null) {
                    if (M.f3307f.f3377e.f3362j) {
                        this.f3377e.d((int) ((r7.f3359g * this.f3374b.E) + 0.5f));
                    }
                }
            } else if (i6 == 3 && constraintWidget2.f3305e.f3377e.f3362j) {
                int y4 = constraintWidget2.y();
                if (y4 == -1) {
                    ConstraintWidget constraintWidget3 = this.f3374b;
                    f4 = constraintWidget3.f3305e.f3377e.f3359g;
                    x4 = constraintWidget3.x();
                } else if (y4 == 0) {
                    f5 = r7.f3305e.f3377e.f3359g * this.f3374b.x();
                    i4 = (int) (f5 + 0.5f);
                    this.f3377e.d(i4);
                } else if (y4 != 1) {
                    i4 = 0;
                    this.f3377e.d(i4);
                } else {
                    ConstraintWidget constraintWidget4 = this.f3374b;
                    f4 = constraintWidget4.f3305e.f3377e.f3359g;
                    x4 = constraintWidget4.x();
                }
                f5 = f4 / x4;
                i4 = (int) (f5 + 0.5f);
                this.f3377e.d(i4);
            }
        }
        DependencyNode dependencyNode = this.f3380h;
        if (dependencyNode.f3355c) {
            DependencyNode dependencyNode2 = this.f3381i;
            if (dependencyNode2.f3355c) {
                if (dependencyNode.f3362j && dependencyNode2.f3362j && this.f3377e.f3362j) {
                    return;
                }
                if (!this.f3377e.f3362j && this.f3376d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget5 = this.f3374b;
                    if (constraintWidget5.f3340w == 0 && !constraintWidget5.m0()) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.f3380h.f3364l.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) this.f3381i.f3364l.get(0);
                        int i7 = dependencyNode3.f3359g;
                        DependencyNode dependencyNode5 = this.f3380h;
                        int i8 = i7 + dependencyNode5.f3358f;
                        int i9 = dependencyNode4.f3359g + this.f3381i.f3358f;
                        dependencyNode5.d(i8);
                        this.f3381i.d(i9);
                        this.f3377e.d(i9 - i8);
                        return;
                    }
                }
                if (!this.f3377e.f3362j && this.f3376d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.a == 1 && this.f3380h.f3364l.size() > 0 && this.f3381i.f3364l.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) this.f3380h.f3364l.get(0);
                    int i10 = (((DependencyNode) this.f3381i.f3364l.get(0)).f3359g + this.f3381i.f3358f) - (dependencyNode6.f3359g + this.f3380h.f3358f);
                    e eVar2 = this.f3377e;
                    int i11 = eVar2.f3412m;
                    if (i10 < i11) {
                        eVar2.d(i10);
                    } else {
                        eVar2.d(i11);
                    }
                }
                if (this.f3377e.f3362j && this.f3380h.f3364l.size() > 0 && this.f3381i.f3364l.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) this.f3380h.f3364l.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) this.f3381i.f3364l.get(0);
                    int i12 = dependencyNode7.f3359g + this.f3380h.f3358f;
                    int i13 = dependencyNode8.f3359g + this.f3381i.f3358f;
                    float T = this.f3374b.T();
                    if (dependencyNode7 == dependencyNode8) {
                        i12 = dependencyNode7.f3359g;
                        i13 = dependencyNode8.f3359g;
                        T = 0.5f;
                    }
                    this.f3380h.d((int) (i12 + 0.5f + (((i13 - i12) - this.f3377e.f3359g) * T)));
                    this.f3381i.d(this.f3380h.f3359g + this.f3377e.f3359g);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget M;
        ConstraintWidget M2;
        ConstraintWidget constraintWidget = this.f3374b;
        if (constraintWidget.a) {
            this.f3377e.d(constraintWidget.z());
        }
        if (!this.f3377e.f3362j) {
            this.f3376d = this.f3374b.V();
            if (this.f3374b.b0()) {
                this.f3424l = new androidx.constraintlayout.core.widgets.analyzer.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f3376d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (M2 = this.f3374b.M()) != null && M2.V() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int z4 = (M2.z() - this.f3374b.R.f()) - this.f3374b.T.f();
                    b(this.f3380h, M2.f3307f.f3380h, this.f3374b.R.f());
                    b(this.f3381i, M2.f3307f.f3381i, -this.f3374b.T.f());
                    this.f3377e.d(z4);
                    return;
                }
                if (this.f3376d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3377e.d(this.f3374b.z());
                }
            }
        } else if (this.f3376d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (M = this.f3374b.M()) != null && M.V() == ConstraintWidget.DimensionBehaviour.FIXED) {
            b(this.f3380h, M.f3307f.f3380h, this.f3374b.R.f());
            b(this.f3381i, M.f3307f.f3381i, -this.f3374b.T.f());
            return;
        }
        e eVar = this.f3377e;
        boolean z5 = eVar.f3362j;
        if (z5) {
            ConstraintWidget constraintWidget2 = this.f3374b;
            if (constraintWidget2.a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f3284f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f3284f != null) {
                    if (constraintWidget2.m0()) {
                        this.f3380h.f3358f = this.f3374b.Y[2].f();
                        this.f3381i.f3358f = -this.f3374b.Y[3].f();
                    } else {
                        DependencyNode h4 = h(this.f3374b.Y[2]);
                        if (h4 != null) {
                            b(this.f3380h, h4, this.f3374b.Y[2].f());
                        }
                        DependencyNode h5 = h(this.f3374b.Y[3]);
                        if (h5 != null) {
                            b(this.f3381i, h5, -this.f3374b.Y[3].f());
                        }
                        this.f3380h.f3354b = true;
                        this.f3381i.f3354b = true;
                    }
                    if (this.f3374b.b0()) {
                        b(this.f3423k, this.f3380h, this.f3374b.r());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode h6 = h(constraintAnchor);
                    if (h6 != null) {
                        b(this.f3380h, h6, this.f3374b.Y[2].f());
                        b(this.f3381i, this.f3380h, this.f3377e.f3359g);
                        if (this.f3374b.b0()) {
                            b(this.f3423k, this.f3380h, this.f3374b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f3284f != null) {
                    DependencyNode h7 = h(constraintAnchor3);
                    if (h7 != null) {
                        b(this.f3381i, h7, -this.f3374b.Y[3].f());
                        b(this.f3380h, this.f3381i, -this.f3377e.f3359g);
                    }
                    if (this.f3374b.b0()) {
                        b(this.f3423k, this.f3380h, this.f3374b.r());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f3284f != null) {
                    DependencyNode h8 = h(constraintAnchor4);
                    if (h8 != null) {
                        b(this.f3423k, h8, 0);
                        b(this.f3380h, this.f3423k, -this.f3374b.r());
                        b(this.f3381i, this.f3380h, this.f3377e.f3359g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof u.a) || constraintWidget2.M() == null || this.f3374b.q(ConstraintAnchor.Type.CENTER).f3284f != null) {
                    return;
                }
                b(this.f3380h, this.f3374b.M().f3307f.f3380h, this.f3374b.a0());
                b(this.f3381i, this.f3380h, this.f3377e.f3359g);
                if (this.f3374b.b0()) {
                    b(this.f3423k, this.f3380h, this.f3374b.r());
                    return;
                }
                return;
            }
        }
        if (z5 || this.f3376d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            eVar.b(this);
        } else {
            ConstraintWidget constraintWidget3 = this.f3374b;
            int i4 = constraintWidget3.f3342x;
            if (i4 == 2) {
                ConstraintWidget M3 = constraintWidget3.M();
                if (M3 != null) {
                    e eVar2 = M3.f3307f.f3377e;
                    this.f3377e.f3364l.add(eVar2);
                    eVar2.f3363k.add(this.f3377e);
                    e eVar3 = this.f3377e;
                    eVar3.f3354b = true;
                    eVar3.f3363k.add(this.f3380h);
                    this.f3377e.f3363k.add(this.f3381i);
                }
            } else if (i4 == 3 && !constraintWidget3.m0()) {
                ConstraintWidget constraintWidget4 = this.f3374b;
                if (constraintWidget4.f3340w != 3) {
                    e eVar4 = constraintWidget4.f3305e.f3377e;
                    this.f3377e.f3364l.add(eVar4);
                    eVar4.f3363k.add(this.f3377e);
                    e eVar5 = this.f3377e;
                    eVar5.f3354b = true;
                    eVar5.f3363k.add(this.f3380h);
                    this.f3377e.f3363k.add(this.f3381i);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f3374b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.Y;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f3284f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f3284f != null) {
            if (constraintWidget5.m0()) {
                this.f3380h.f3358f = this.f3374b.Y[2].f();
                this.f3381i.f3358f = -this.f3374b.Y[3].f();
            } else {
                DependencyNode h9 = h(this.f3374b.Y[2]);
                DependencyNode h10 = h(this.f3374b.Y[3]);
                if (h9 != null) {
                    h9.b(this);
                }
                if (h10 != null) {
                    h10.b(this);
                }
                this.f3382j = WidgetRun.RunType.CENTER;
            }
            if (this.f3374b.b0()) {
                c(this.f3423k, this.f3380h, 1, this.f3424l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode h11 = h(constraintAnchor5);
            if (h11 != null) {
                b(this.f3380h, h11, this.f3374b.Y[2].f());
                c(this.f3381i, this.f3380h, 1, this.f3377e);
                if (this.f3374b.b0()) {
                    c(this.f3423k, this.f3380h, 1, this.f3424l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f3376d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f3374b.x() > 0.0f) {
                    j jVar = this.f3374b.f3305e;
                    if (jVar.f3376d == dimensionBehaviour3) {
                        jVar.f3377e.f3363k.add(this.f3377e);
                        this.f3377e.f3364l.add(this.f3374b.f3305e.f3377e);
                        this.f3377e.a = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f3284f != null) {
                DependencyNode h12 = h(constraintAnchor7);
                if (h12 != null) {
                    b(this.f3381i, h12, -this.f3374b.Y[3].f());
                    c(this.f3380h, this.f3381i, -1, this.f3377e);
                    if (this.f3374b.b0()) {
                        c(this.f3423k, this.f3380h, 1, this.f3424l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f3284f != null) {
                    DependencyNode h13 = h(constraintAnchor8);
                    if (h13 != null) {
                        b(this.f3423k, h13, 0);
                        c(this.f3380h, this.f3423k, -1, this.f3424l);
                        c(this.f3381i, this.f3380h, 1, this.f3377e);
                    }
                } else if (!(constraintWidget5 instanceof u.a) && constraintWidget5.M() != null) {
                    b(this.f3380h, this.f3374b.M().f3307f.f3380h, this.f3374b.a0());
                    c(this.f3381i, this.f3380h, 1, this.f3377e);
                    if (this.f3374b.b0()) {
                        c(this.f3423k, this.f3380h, 1, this.f3424l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f3376d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f3374b.x() > 0.0f) {
                        j jVar2 = this.f3374b.f3305e;
                        if (jVar2.f3376d == dimensionBehaviour5) {
                            jVar2.f3377e.f3363k.add(this.f3377e);
                            this.f3377e.f3364l.add(this.f3374b.f3305e.f3377e);
                            this.f3377e.a = this;
                        }
                    }
                }
            }
        }
        if (this.f3377e.f3364l.size() == 0) {
            this.f3377e.f3355c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f3380h;
        if (dependencyNode.f3362j) {
            this.f3374b.s1(dependencyNode.f3359g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3375c = null;
        this.f3380h.c();
        this.f3381i.c();
        this.f3423k.c();
        this.f3377e.c();
        this.f3379g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        return this.f3376d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3374b.f3342x == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        this.f3379g = false;
        this.f3380h.c();
        this.f3380h.f3362j = false;
        this.f3381i.c();
        this.f3381i.f3362j = false;
        this.f3423k.c();
        this.f3423k.f3362j = false;
        this.f3377e.f3362j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f3374b.v();
    }
}
