package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;

/* loaded from: classes.dex */
public class j extends WidgetRun {

    /* renamed from: k, reason: collision with root package name */
    private static int[] f3415k = new int[2];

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

    public j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f3380h.f3357e = DependencyNode.Type.LEFT;
        this.f3381i.f3357e = DependencyNode.Type.RIGHT;
        this.f3378f = 0;
    }

    private void q(int[] iArr, int i4, int i5, int i6, int i7, float f4, int i8) {
        int i9 = i5 - i4;
        int i10 = i7 - i6;
        if (i8 != -1) {
            if (i8 == 0) {
                iArr[0] = (int) ((i10 * f4) + 0.5f);
                iArr[1] = i10;
                return;
            } else {
                if (i8 != 1) {
                    return;
                }
                iArr[0] = i9;
                iArr[1] = (int) ((i9 * f4) + 0.5f);
                return;
            }
        }
        int i11 = (int) ((i10 * f4) + 0.5f);
        int i12 = (int) ((i9 / f4) + 0.5f);
        if (i11 <= i9) {
            iArr[0] = i11;
            iArr[1] = i10;
        } else if (i12 <= i10) {
            iArr[0] = i9;
            iArr[1] = i12;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x02ba, code lost:
    
        if (r14 != 1) goto L135;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, v.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(v.a r17) {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.j.a(v.a):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget M;
        ConstraintWidget M2;
        ConstraintWidget constraintWidget = this.f3374b;
        if (constraintWidget.a) {
            this.f3377e.d(constraintWidget.Y());
        }
        if (this.f3377e.f3362j) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f3376d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (M = this.f3374b.M()) != null && (M.C() == ConstraintWidget.DimensionBehaviour.FIXED || M.C() == dimensionBehaviour2)) {
                b(this.f3380h, M.f3305e.f3380h, this.f3374b.Q.f());
                b(this.f3381i, M.f3305e.f3381i, -this.f3374b.S.f());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour C = this.f3374b.C();
            this.f3376d = C;
            if (C != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (C == dimensionBehaviour3 && (M2 = this.f3374b.M()) != null && (M2.C() == ConstraintWidget.DimensionBehaviour.FIXED || M2.C() == dimensionBehaviour3)) {
                    int Y = (M2.Y() - this.f3374b.Q.f()) - this.f3374b.S.f();
                    b(this.f3380h, M2.f3305e.f3380h, this.f3374b.Q.f());
                    b(this.f3381i, M2.f3305e.f3381i, -this.f3374b.S.f());
                    this.f3377e.d(Y);
                    return;
                }
                if (this.f3376d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3377e.d(this.f3374b.Y());
                }
            }
        }
        e eVar = this.f3377e;
        if (eVar.f3362j) {
            ConstraintWidget constraintWidget2 = this.f3374b;
            if (constraintWidget2.a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f3284f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f3284f != null) {
                    if (constraintWidget2.k0()) {
                        this.f3380h.f3358f = this.f3374b.Y[0].f();
                        this.f3381i.f3358f = -this.f3374b.Y[1].f();
                        return;
                    }
                    DependencyNode h4 = h(this.f3374b.Y[0]);
                    if (h4 != null) {
                        b(this.f3380h, h4, this.f3374b.Y[0].f());
                    }
                    DependencyNode h5 = h(this.f3374b.Y[1]);
                    if (h5 != null) {
                        b(this.f3381i, h5, -this.f3374b.Y[1].f());
                    }
                    this.f3380h.f3354b = true;
                    this.f3381i.f3354b = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode h6 = h(constraintAnchor);
                    if (h6 != null) {
                        b(this.f3380h, h6, this.f3374b.Y[0].f());
                        b(this.f3381i, this.f3380h, this.f3377e.f3359g);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f3284f != null) {
                    DependencyNode h7 = h(constraintAnchor3);
                    if (h7 != null) {
                        b(this.f3381i, h7, -this.f3374b.Y[1].f());
                        b(this.f3380h, this.f3381i, -this.f3377e.f3359g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof u.a) || constraintWidget2.M() == null || this.f3374b.q(ConstraintAnchor.Type.CENTER).f3284f != null) {
                    return;
                }
                b(this.f3380h, this.f3374b.M().f3305e.f3380h, this.f3374b.Z());
                b(this.f3381i, this.f3380h, this.f3377e.f3359g);
                return;
            }
        }
        if (this.f3376d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f3374b;
            int i4 = constraintWidget3.f3340w;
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
            } else if (i4 == 3) {
                if (constraintWidget3.f3342x == 3) {
                    this.f3380h.a = this;
                    this.f3381i.a = this;
                    l lVar = constraintWidget3.f3307f;
                    lVar.f3380h.a = this;
                    lVar.f3381i.a = this;
                    eVar.a = this;
                    if (constraintWidget3.m0()) {
                        this.f3377e.f3364l.add(this.f3374b.f3307f.f3377e);
                        this.f3374b.f3307f.f3377e.f3363k.add(this.f3377e);
                        l lVar2 = this.f3374b.f3307f;
                        lVar2.f3377e.a = this;
                        this.f3377e.f3364l.add(lVar2.f3380h);
                        this.f3377e.f3364l.add(this.f3374b.f3307f.f3381i);
                        this.f3374b.f3307f.f3380h.f3363k.add(this.f3377e);
                        this.f3374b.f3307f.f3381i.f3363k.add(this.f3377e);
                    } else if (this.f3374b.k0()) {
                        this.f3374b.f3307f.f3377e.f3364l.add(this.f3377e);
                        this.f3377e.f3363k.add(this.f3374b.f3307f.f3377e);
                    } else {
                        this.f3374b.f3307f.f3377e.f3364l.add(this.f3377e);
                    }
                } else {
                    e eVar4 = constraintWidget3.f3307f.f3377e;
                    eVar.f3364l.add(eVar4);
                    eVar4.f3363k.add(this.f3377e);
                    this.f3374b.f3307f.f3380h.f3363k.add(this.f3377e);
                    this.f3374b.f3307f.f3381i.f3363k.add(this.f3377e);
                    e eVar5 = this.f3377e;
                    eVar5.f3354b = true;
                    eVar5.f3363k.add(this.f3380h);
                    this.f3377e.f3363k.add(this.f3381i);
                    this.f3380h.f3364l.add(this.f3377e);
                    this.f3381i.f3364l.add(this.f3377e);
                }
            }
        }
        ConstraintWidget constraintWidget4 = this.f3374b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.Y;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f3284f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f3284f != null) {
            if (constraintWidget4.k0()) {
                this.f3380h.f3358f = this.f3374b.Y[0].f();
                this.f3381i.f3358f = -this.f3374b.Y[1].f();
                return;
            }
            DependencyNode h8 = h(this.f3374b.Y[0]);
            DependencyNode h9 = h(this.f3374b.Y[1]);
            if (h8 != null) {
                h8.b(this);
            }
            if (h9 != null) {
                h9.b(this);
            }
            this.f3382j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode h10 = h(constraintAnchor4);
            if (h10 != null) {
                b(this.f3380h, h10, this.f3374b.Y[0].f());
                c(this.f3381i, this.f3380h, 1, this.f3377e);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f3284f != null) {
            DependencyNode h11 = h(constraintAnchor6);
            if (h11 != null) {
                b(this.f3381i, h11, -this.f3374b.Y[1].f());
                c(this.f3380h, this.f3381i, -1, this.f3377e);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof u.a) || constraintWidget4.M() == null) {
            return;
        }
        b(this.f3380h, this.f3374b.M().f3305e.f3380h, this.f3374b.Z());
        c(this.f3381i, this.f3380h, 1, this.f3377e);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode dependencyNode = this.f3380h;
        if (dependencyNode.f3362j) {
            this.f3374b.r1(dependencyNode.f3359g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3375c = null;
        this.f3380h.c();
        this.f3381i.c();
        this.f3377e.c();
        this.f3379g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        return this.f3376d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3374b.f3340w == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        this.f3379g = false;
        this.f3380h.c();
        this.f3380h.f3362j = false;
        this.f3381i.c();
        this.f3381i.f3362j = false;
        this.f3377e.f3362j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f3374b.v();
    }
}
