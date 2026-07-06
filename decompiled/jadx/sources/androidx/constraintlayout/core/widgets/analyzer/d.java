package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class d {
    private androidx.constraintlayout.core.widgets.d a;

    /* renamed from: d, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.d f3406d;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3404b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3405c = true;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f3407e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f3408f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private b.InterfaceC0012b f3409g = null;

    /* renamed from: h, reason: collision with root package name */
    private b.a f3410h = new b.a();

    /* renamed from: i, reason: collision with root package name */
    ArrayList f3411i = new ArrayList();

    public d(androidx.constraintlayout.core.widgets.d dVar) {
        this.a = dVar;
        this.f3406d = dVar;
    }

    private void a(DependencyNode dependencyNode, int i4, int i5, DependencyNode dependencyNode2, ArrayList arrayList, k kVar) {
        WidgetRun widgetRun = dependencyNode.f3356d;
        if (widgetRun.f3375c == null) {
            androidx.constraintlayout.core.widgets.d dVar = this.a;
            if (widgetRun == dVar.f3305e || widgetRun == dVar.f3307f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(widgetRun, i5);
                arrayList.add(kVar);
            }
            widgetRun.f3375c = kVar;
            kVar.a(widgetRun);
            for (v.a aVar : widgetRun.f3380h.f3363k) {
                if (aVar instanceof DependencyNode) {
                    a((DependencyNode) aVar, i4, 0, dependencyNode2, arrayList, kVar);
                }
            }
            for (v.a aVar2 : widgetRun.f3381i.f3363k) {
                if (aVar2 instanceof DependencyNode) {
                    a((DependencyNode) aVar2, i4, 1, dependencyNode2, arrayList, kVar);
                }
            }
            if (i4 == 1 && (widgetRun instanceof l)) {
                for (v.a aVar3 : ((l) widgetRun).f3423k.f3363k) {
                    if (aVar3 instanceof DependencyNode) {
                        a((DependencyNode) aVar3, i4, 2, dependencyNode2, arrayList, kVar);
                    }
                }
            }
            for (DependencyNode dependencyNode3 : widgetRun.f3380h.f3364l) {
                if (dependencyNode3 == dependencyNode2) {
                    kVar.f3417b = true;
                }
                a(dependencyNode3, i4, 0, dependencyNode2, arrayList, kVar);
            }
            for (DependencyNode dependencyNode4 : widgetRun.f3381i.f3364l) {
                if (dependencyNode4 == dependencyNode2) {
                    kVar.f3417b = true;
                }
                a(dependencyNode4, i4, 1, dependencyNode2, arrayList, kVar);
            }
            if (i4 == 1 && (widgetRun instanceof l)) {
                Iterator it = ((l) widgetRun).f3423k.f3364l.iterator();
                while (it.hasNext()) {
                    a((DependencyNode) it.next(), i4, 2, dependencyNode2, arrayList, kVar);
                }
            }
        }
    }

    private boolean b(androidx.constraintlayout.core.widgets.d dVar) {
        int i4;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int i5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        Iterator it = dVar.V0.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f3300b0;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[1];
            if (constraintWidget.X() == 8) {
                constraintWidget.a = true;
            } else {
                if (constraintWidget.B < 1.0f && dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f3340w = 2;
                }
                if (constraintWidget.E < 1.0f && dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f3342x = 2;
                }
                if (constraintWidget.x() > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour5 == dimensionBehaviour7 && (dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f3340w = 3;
                    } else if (dimensionBehaviour6 == dimensionBehaviour7 && (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f3342x = 3;
                    } else if (dimensionBehaviour5 == dimensionBehaviour7 && dimensionBehaviour6 == dimensionBehaviour7) {
                        if (constraintWidget.f3340w == 0) {
                            constraintWidget.f3340w = 3;
                        }
                        if (constraintWidget.f3342x == 0) {
                            constraintWidget.f3342x = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour5 == dimensionBehaviour8 && constraintWidget.f3340w == 1 && (constraintWidget.Q.f3284f == null || constraintWidget.S.f3284f == null)) {
                    dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dimensionBehaviour5;
                if (dimensionBehaviour6 == dimensionBehaviour8 && constraintWidget.f3342x == 1 && (constraintWidget.R.f3284f == null || constraintWidget.T.f3284f == null)) {
                    dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = dimensionBehaviour6;
                j jVar = constraintWidget.f3305e;
                jVar.f3376d = dimensionBehaviour9;
                int i6 = constraintWidget.f3340w;
                jVar.a = i6;
                l lVar = constraintWidget.f3307f;
                lVar.f3376d = dimensionBehaviour10;
                int i7 = constraintWidget.f3342x;
                lVar.a = i7;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if ((dimensionBehaviour9 == dimensionBehaviour11 || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour10 == dimensionBehaviour11 || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    int Y = constraintWidget.Y();
                    if (dimensionBehaviour9 == dimensionBehaviour11) {
                        i4 = (dVar.Y() - constraintWidget.Q.f3285g) - constraintWidget.S.f3285g;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i4 = Y;
                        dimensionBehaviour = dimensionBehaviour9;
                    }
                    int z4 = constraintWidget.z();
                    if (dimensionBehaviour10 == dimensionBehaviour11) {
                        i5 = (dVar.z() - constraintWidget.R.f3285g) - constraintWidget.T.f3285g;
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        i5 = z4;
                        dimensionBehaviour2 = dimensionBehaviour10;
                    }
                    l(constraintWidget, dimensionBehaviour, i4, dimensionBehaviour2, i5);
                    constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                    constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                    constraintWidget.a = true;
                } else {
                    if (dimensionBehaviour9 == dimensionBehaviour8 && (dimensionBehaviour10 == (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i6 == 3) {
                            if (dimensionBehaviour10 == dimensionBehaviour4) {
                                l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                            }
                            int z5 = constraintWidget.z();
                            int i8 = (int) ((z5 * constraintWidget.f3308f0) + 0.5f);
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                            l(constraintWidget, dimensionBehaviour12, i8, dimensionBehaviour12, z5);
                            constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                            constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                            constraintWidget.a = true;
                        } else if (i6 == 1) {
                            l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                            constraintWidget.f3305e.f3377e.f3412m = constraintWidget.Y();
                        } else if (i6 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = dVar.f3300b0[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour13 == dimensionBehaviour14 || dimensionBehaviour13 == dimensionBehaviour11) {
                                l(constraintWidget, dimensionBehaviour14, (int) ((constraintWidget.B * dVar.Y()) + 0.5f), dimensionBehaviour10, constraintWidget.z());
                                constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                                constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr = constraintWidget.Y;
                            if (constraintAnchorArr[0].f3284f == null || constraintAnchorArr[1].f3284f == null) {
                                l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                                constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                                constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour10 == dimensionBehaviour8 && (dimensionBehaviour9 == (dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i7 == 3) {
                            if (dimensionBehaviour9 == dimensionBehaviour3) {
                                l(constraintWidget, dimensionBehaviour3, 0, dimensionBehaviour3, 0);
                            }
                            int Y2 = constraintWidget.Y();
                            float f4 = constraintWidget.f3308f0;
                            if (constraintWidget.y() == -1) {
                                f4 = 1.0f / f4;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.FIXED;
                            l(constraintWidget, dimensionBehaviour15, Y2, dimensionBehaviour15, (int) ((Y2 * f4) + 0.5f));
                            constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                            constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                            constraintWidget.a = true;
                        } else if (i7 == 1) {
                            l(constraintWidget, dimensionBehaviour9, 0, dimensionBehaviour3, 0);
                            constraintWidget.f3307f.f3377e.f3412m = constraintWidget.z();
                        } else if (i7 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = dVar.f3300b0[1];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour16 == dimensionBehaviour17 || dimensionBehaviour16 == dimensionBehaviour11) {
                                l(constraintWidget, dimensionBehaviour9, constraintWidget.Y(), dimensionBehaviour17, (int) ((constraintWidget.E * dVar.z()) + 0.5f));
                                constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                                constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr2 = constraintWidget.Y;
                            if (constraintAnchorArr2[2].f3284f == null || constraintAnchorArr2[3].f3284f == null) {
                                l(constraintWidget, dimensionBehaviour3, 0, dimensionBehaviour10, 0);
                                constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                                constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour9 == dimensionBehaviour8 && dimensionBehaviour10 == dimensionBehaviour8) {
                        if (i6 == 1 || i7 == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            l(constraintWidget, dimensionBehaviour18, 0, dimensionBehaviour18, 0);
                            constraintWidget.f3305e.f3377e.f3412m = constraintWidget.Y();
                            constraintWidget.f3307f.f3377e.f3412m = constraintWidget.z();
                        } else if (i7 == 2 && i6 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar.f3300b0;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = dimensionBehaviourArr2[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour19 == dimensionBehaviour20 && dimensionBehaviourArr2[1] == dimensionBehaviour20) {
                                l(constraintWidget, dimensionBehaviour20, (int) ((constraintWidget.B * dVar.Y()) + 0.5f), dimensionBehaviour20, (int) ((constraintWidget.E * dVar.z()) + 0.5f));
                                constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                                constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                                constraintWidget.a = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private int e(androidx.constraintlayout.core.widgets.d dVar, int i4) {
        int size = this.f3411i.size();
        long j2 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            j2 = Math.max(j2, ((k) this.f3411i.get(i5)).b(dVar, i4));
        }
        return (int) j2;
    }

    private void i(WidgetRun widgetRun, int i4, ArrayList arrayList) {
        for (v.a aVar : widgetRun.f3380h.f3363k) {
            if (aVar instanceof DependencyNode) {
                a((DependencyNode) aVar, i4, 0, widgetRun.f3381i, arrayList, null);
            } else if (aVar instanceof WidgetRun) {
                a(((WidgetRun) aVar).f3380h, i4, 0, widgetRun.f3381i, arrayList, null);
            }
        }
        for (v.a aVar2 : widgetRun.f3381i.f3363k) {
            if (aVar2 instanceof DependencyNode) {
                a((DependencyNode) aVar2, i4, 1, widgetRun.f3380h, arrayList, null);
            } else if (aVar2 instanceof WidgetRun) {
                a(((WidgetRun) aVar2).f3381i, i4, 1, widgetRun.f3380h, arrayList, null);
            }
        }
        if (i4 == 1) {
            for (v.a aVar3 : ((l) widgetRun).f3423k.f3363k) {
                if (aVar3 instanceof DependencyNode) {
                    a((DependencyNode) aVar3, i4, 2, null, arrayList, null);
                }
            }
        }
    }

    private void l(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i4, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i5) {
        b.a aVar = this.f3410h;
        aVar.a = dimensionBehaviour;
        aVar.f3393b = dimensionBehaviour2;
        aVar.f3394c = i4;
        aVar.f3395d = i5;
        this.f3409g.b(constraintWidget, aVar);
        constraintWidget.p1(this.f3410h.f3396e);
        constraintWidget.Q0(this.f3410h.f3397f);
        constraintWidget.P0(this.f3410h.f3399h);
        constraintWidget.F0(this.f3410h.f3398g);
    }

    public void c() {
        d(this.f3407e);
        this.f3411i.clear();
        k.f3416h = 0;
        i(this.a.f3305e, 0, this.f3411i);
        i(this.a.f3307f, 1, this.f3411i);
        this.f3404b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.f3406d.f3305e.f();
        this.f3406d.f3307f.f();
        arrayList.add(this.f3406d.f3305e);
        arrayList.add(this.f3406d.f3307f);
        Iterator it = this.f3406d.V0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                arrayList.add(new h(constraintWidget));
            } else {
                if (constraintWidget.k0()) {
                    if (constraintWidget.f3301c == null) {
                        constraintWidget.f3301c = new c(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f3301c);
                } else {
                    arrayList.add(constraintWidget.f3305e);
                }
                if (constraintWidget.m0()) {
                    if (constraintWidget.f3303d == null) {
                        constraintWidget.f3303d = new c(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f3303d);
                } else {
                    arrayList.add(constraintWidget.f3307f);
                }
                if (constraintWidget instanceof u.b) {
                    arrayList.add(new i(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((WidgetRun) it2.next()).f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it3.next();
            if (widgetRun.f3374b != this.f3406d) {
                widgetRun.d();
            }
        }
    }

    public boolean f(boolean z4) {
        boolean z5;
        boolean z6 = false;
        if (this.f3404b || this.f3405c) {
            Iterator it = this.a.V0.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                constraintWidget.p();
                constraintWidget.a = false;
                constraintWidget.f3305e.r();
                constraintWidget.f3307f.q();
            }
            this.a.p();
            androidx.constraintlayout.core.widgets.d dVar = this.a;
            dVar.a = false;
            dVar.f3305e.r();
            this.a.f3307f.q();
            this.f3405c = false;
        }
        if (b(this.f3406d)) {
            return false;
        }
        this.a.r1(0);
        this.a.s1(0);
        ConstraintWidget.DimensionBehaviour w2 = this.a.w(0);
        ConstraintWidget.DimensionBehaviour w4 = this.a.w(1);
        if (this.f3404b) {
            c();
        }
        int Z = this.a.Z();
        int a02 = this.a.a0();
        this.a.f3305e.f3380h.d(Z);
        this.a.f3307f.f3380h.d(a02);
        m();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (w2 == dimensionBehaviour || w4 == dimensionBehaviour) {
            if (z4) {
                Iterator it2 = this.f3407e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!((WidgetRun) it2.next()).m()) {
                        z4 = false;
                        break;
                    }
                }
            }
            if (z4 && w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.a.U0(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                dVar2.p1(e(dVar2, 0));
                androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                dVar3.f3305e.f3377e.d(dVar3.Y());
            }
            if (z4 && w4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.a.l1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar4 = this.a;
                dVar4.Q0(e(dVar4, 1));
                androidx.constraintlayout.core.widgets.d dVar5 = this.a;
                dVar5.f3307f.f3377e.d(dVar5.z());
            }
        }
        androidx.constraintlayout.core.widgets.d dVar6 = this.a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar6.f3300b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int Y = dVar6.Y() + Z;
            this.a.f3305e.f3381i.d(Y);
            this.a.f3305e.f3377e.d(Y - Z);
            m();
            androidx.constraintlayout.core.widgets.d dVar7 = this.a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dVar7.f3300b0[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int z7 = dVar7.z() + a02;
                this.a.f3307f.f3381i.d(z7);
                this.a.f3307f.f3377e.d(z7 - a02);
            }
            m();
            z5 = true;
        } else {
            z5 = false;
        }
        Iterator it3 = this.f3407e.iterator();
        while (it3.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it3.next();
            if (widgetRun.f3374b != this.a || widgetRun.f3379g) {
                widgetRun.e();
            }
        }
        Iterator it4 = this.f3407e.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z6 = true;
                break;
            }
            WidgetRun widgetRun2 = (WidgetRun) it4.next();
            if (z5 || widgetRun2.f3374b != this.a) {
                if (!widgetRun2.f3380h.f3362j) {
                    break;
                }
                if (!widgetRun2.f3381i.f3362j) {
                    if (!(widgetRun2 instanceof h)) {
                        break;
                    }
                }
                if (!widgetRun2.f3377e.f3362j && !(widgetRun2 instanceof c) && !(widgetRun2 instanceof h)) {
                    break;
                }
            }
        }
        this.a.U0(w2);
        this.a.l1(w4);
        return z6;
    }

    public boolean g(boolean z4) {
        if (this.f3404b) {
            Iterator it = this.a.V0.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                constraintWidget.p();
                constraintWidget.a = false;
                j jVar = constraintWidget.f3305e;
                jVar.f3377e.f3362j = false;
                jVar.f3379g = false;
                jVar.r();
                l lVar = constraintWidget.f3307f;
                lVar.f3377e.f3362j = false;
                lVar.f3379g = false;
                lVar.q();
            }
            this.a.p();
            androidx.constraintlayout.core.widgets.d dVar = this.a;
            dVar.a = false;
            j jVar2 = dVar.f3305e;
            jVar2.f3377e.f3362j = false;
            jVar2.f3379g = false;
            jVar2.r();
            l lVar2 = this.a.f3307f;
            lVar2.f3377e.f3362j = false;
            lVar2.f3379g = false;
            lVar2.q();
            c();
        }
        if (b(this.f3406d)) {
            return false;
        }
        this.a.r1(0);
        this.a.s1(0);
        this.a.f3305e.f3380h.d(0);
        this.a.f3307f.f3380h.d(0);
        return true;
    }

    public boolean h(boolean z4, int i4) {
        boolean z5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z6 = false;
        ConstraintWidget.DimensionBehaviour w2 = this.a.w(0);
        ConstraintWidget.DimensionBehaviour w4 = this.a.w(1);
        int Z = this.a.Z();
        int a02 = this.a.a0();
        if (z4 && (w2 == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || w4 == dimensionBehaviour)) {
            Iterator it = this.f3407e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WidgetRun widgetRun = (WidgetRun) it.next();
                if (widgetRun.f3378f == i4 && !widgetRun.m()) {
                    z4 = false;
                    break;
                }
            }
            if (i4 == 0) {
                if (z4 && w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.a.U0(ConstraintWidget.DimensionBehaviour.FIXED);
                    androidx.constraintlayout.core.widgets.d dVar = this.a;
                    dVar.p1(e(dVar, 0));
                    androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                    dVar2.f3305e.f3377e.d(dVar2.Y());
                }
            } else if (z4 && w4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.a.l1(ConstraintWidget.DimensionBehaviour.FIXED);
                androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                dVar3.Q0(e(dVar3, 1));
                androidx.constraintlayout.core.widgets.d dVar4 = this.a;
                dVar4.f3307f.f3377e.d(dVar4.z());
            }
        }
        if (i4 == 0) {
            androidx.constraintlayout.core.widgets.d dVar5 = this.a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dVar5.f3300b0[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int Y = dVar5.Y() + Z;
                this.a.f3305e.f3381i.d(Y);
                this.a.f3305e.f3377e.d(Y - Z);
                z5 = true;
            }
            z5 = false;
        } else {
            androidx.constraintlayout.core.widgets.d dVar6 = this.a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dVar6.f3300b0[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int z7 = dVar6.z() + a02;
                this.a.f3307f.f3381i.d(z7);
                this.a.f3307f.f3377e.d(z7 - a02);
                z5 = true;
            }
            z5 = false;
        }
        m();
        Iterator it2 = this.f3407e.iterator();
        while (it2.hasNext()) {
            WidgetRun widgetRun2 = (WidgetRun) it2.next();
            if (widgetRun2.f3378f == i4 && (widgetRun2.f3374b != this.a || widgetRun2.f3379g)) {
                widgetRun2.e();
            }
        }
        Iterator it3 = this.f3407e.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z6 = true;
                break;
            }
            WidgetRun widgetRun3 = (WidgetRun) it3.next();
            if (widgetRun3.f3378f == i4 && (z5 || widgetRun3.f3374b != this.a)) {
                if (!widgetRun3.f3380h.f3362j) {
                    break;
                }
                if (!widgetRun3.f3381i.f3362j) {
                    break;
                }
                if (!(widgetRun3 instanceof c) && !widgetRun3.f3377e.f3362j) {
                    break;
                }
            }
        }
        this.a.U0(w2);
        this.a.l1(w4);
        return z6;
    }

    public void j() {
        this.f3404b = true;
    }

    public void k() {
        this.f3405c = true;
    }

    public void m() {
        e eVar;
        Iterator it = this.a.V0.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (!constraintWidget.a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f3300b0;
                boolean z4 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i4 = constraintWidget.f3340w;
                int i5 = constraintWidget.f3342x;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z5 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i4 == 1);
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i5 == 1)) {
                    z4 = true;
                }
                e eVar2 = constraintWidget.f3305e.f3377e;
                boolean z6 = eVar2.f3362j;
                e eVar3 = constraintWidget.f3307f.f3377e;
                boolean z7 = eVar3.f3362j;
                if (z6 && z7) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    l(constraintWidget, dimensionBehaviour4, eVar2.f3359g, dimensionBehaviour4, eVar3.f3359g);
                    constraintWidget.a = true;
                } else if (z6 && z4) {
                    l(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, eVar2.f3359g, dimensionBehaviour3, eVar3.f3359g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f3307f.f3377e.f3412m = constraintWidget.z();
                    } else {
                        constraintWidget.f3307f.f3377e.d(constraintWidget.z());
                        constraintWidget.a = true;
                    }
                } else if (z7 && z5) {
                    l(constraintWidget, dimensionBehaviour3, eVar2.f3359g, ConstraintWidget.DimensionBehaviour.FIXED, eVar3.f3359g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f3305e.f3377e.f3412m = constraintWidget.Y();
                    } else {
                        constraintWidget.f3305e.f3377e.d(constraintWidget.Y());
                        constraintWidget.a = true;
                    }
                }
                if (constraintWidget.a && (eVar = constraintWidget.f3307f.f3424l) != null) {
                    eVar.d(constraintWidget.r());
                }
            }
        }
    }

    public void n(b.InterfaceC0012b interfaceC0012b) {
        this.f3409g = interfaceC0012b;
    }
}
