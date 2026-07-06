package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public abstract class WidgetRun implements v.a {
    public int a;

    /* renamed from: b, reason: collision with root package name */
    ConstraintWidget f3374b;

    /* renamed from: c, reason: collision with root package name */
    k f3375c;

    /* renamed from: d, reason: collision with root package name */
    protected ConstraintWidget.DimensionBehaviour f3376d;

    /* renamed from: e, reason: collision with root package name */
    e f3377e = new e(this);

    /* renamed from: f, reason: collision with root package name */
    public int f3378f = 0;

    /* renamed from: g, reason: collision with root package name */
    boolean f3379g = false;

    /* renamed from: h, reason: collision with root package name */
    public DependencyNode f3380h = new DependencyNode(this);

    /* renamed from: i, reason: collision with root package name */
    public DependencyNode f3381i = new DependencyNode(this);

    /* renamed from: j, reason: collision with root package name */
    protected RunType f3382j = RunType.NONE;

    /* loaded from: classes.dex */
    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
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
                a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f3374b = constraintWidget;
    }

    private void l(int i4, int i5) {
        int i6 = this.a;
        if (i6 == 0) {
            this.f3377e.d(g(i5, i4));
            return;
        }
        if (i6 == 1) {
            this.f3377e.d(Math.min(g(this.f3377e.f3412m, i4), i5));
            return;
        }
        if (i6 == 2) {
            ConstraintWidget M = this.f3374b.M();
            if (M != null) {
                if ((i4 == 0 ? M.f3305e : M.f3307f).f3377e.f3362j) {
                    this.f3377e.d(g((int) ((r9.f3359g * (i4 == 0 ? this.f3374b.B : this.f3374b.E)) + 0.5f), i4));
                    return;
                }
                return;
            }
            return;
        }
        if (i6 != 3) {
            return;
        }
        ConstraintWidget constraintWidget = this.f3374b;
        WidgetRun widgetRun = constraintWidget.f3305e;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f3376d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.a == 3) {
            l lVar = constraintWidget.f3307f;
            if (lVar.f3376d == dimensionBehaviour2 && lVar.a == 3) {
                return;
            }
        }
        if (i4 == 0) {
            widgetRun = constraintWidget.f3307f;
        }
        if (widgetRun.f3377e.f3362j) {
            float x4 = constraintWidget.x();
            this.f3377e.d(i4 == 1 ? (int) ((widgetRun.f3377e.f3359g / x4) + 0.5f) : (int) ((x4 * widgetRun.f3377e.f3359g) + 0.5f));
        }
    }

    @Override // v.a
    public abstract void a(v.a aVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i4) {
        dependencyNode.f3364l.add(dependencyNode2);
        dependencyNode.f3358f = i4;
        dependencyNode2.f3363k.add(dependencyNode);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i4, e eVar) {
        dependencyNode.f3364l.add(dependencyNode2);
        dependencyNode.f3364l.add(this.f3377e);
        dependencyNode.f3360h = i4;
        dependencyNode.f3361i = eVar;
        dependencyNode2.f3363k.add(dependencyNode);
        eVar.f3363k.add(dependencyNode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void d();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void f();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int g(int i4, int i5) {
        int max;
        if (i5 == 0) {
            ConstraintWidget constraintWidget = this.f3374b;
            int i6 = constraintWidget.A;
            max = Math.max(constraintWidget.f3346z, i4);
            if (i6 > 0) {
                max = Math.min(i6, i4);
            }
            if (max == i4) {
                return i4;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f3374b;
            int i7 = constraintWidget2.D;
            max = Math.max(constraintWidget2.C, i4);
            if (i7 > 0) {
                max = Math.min(i7, i4);
            }
            if (max == i4) {
                return i4;
            }
        }
        return max;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final DependencyNode h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3284f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f3282d;
        int i4 = a.a[constraintAnchor2.f3283e.ordinal()];
        if (i4 == 1) {
            return constraintWidget.f3305e.f3380h;
        }
        if (i4 == 2) {
            return constraintWidget.f3305e.f3381i;
        }
        if (i4 == 3) {
            return constraintWidget.f3307f.f3380h;
        }
        if (i4 == 4) {
            return constraintWidget.f3307f.f3423k;
        }
        if (i4 != 5) {
            return null;
        }
        return constraintWidget.f3307f.f3381i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final DependencyNode i(ConstraintAnchor constraintAnchor, int i4) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3284f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f3282d;
        WidgetRun widgetRun = i4 == 0 ? constraintWidget.f3305e : constraintWidget.f3307f;
        int i5 = a.a[constraintAnchor2.f3283e.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f3381i;
        }
        return widgetRun.f3380h;
    }

    public long j() {
        if (this.f3377e.f3362j) {
            return r0.f3359g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f3379g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean m();

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(v.a aVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i4) {
        DependencyNode h4 = h(constraintAnchor);
        DependencyNode h5 = h(constraintAnchor2);
        if (h4.f3362j && h5.f3362j) {
            int f4 = h4.f3359g + constraintAnchor.f();
            int f5 = h5.f3359g - constraintAnchor2.f();
            int i5 = f5 - f4;
            if (!this.f3377e.f3362j && this.f3376d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                l(i4, i5);
            }
            e eVar = this.f3377e;
            if (eVar.f3362j) {
                if (eVar.f3359g == i5) {
                    this.f3380h.d(f4);
                    this.f3381i.d(f5);
                    return;
                }
                float A = i4 == 0 ? this.f3374b.A() : this.f3374b.T();
                if (h4 == h5) {
                    f4 = h4.f3359g;
                    f5 = h5.f3359g;
                    A = 0.5f;
                }
                this.f3380h.d((int) (f4 + 0.5f + (((f5 - f4) - this.f3377e.f3359g) * A)));
                this.f3381i.d(this.f3380h.f3359g + this.f3377e.f3359g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(v.a aVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(v.a aVar) {
    }
}
