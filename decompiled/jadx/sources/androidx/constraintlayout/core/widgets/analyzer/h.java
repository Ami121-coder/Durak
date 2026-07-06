package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h extends WidgetRun {
    /* JADX INFO: Access modifiers changed from: package-private */
    public h(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f3305e.f();
        constraintWidget.f3307f.f();
        this.f3378f = ((androidx.constraintlayout.core.widgets.f) constraintWidget).x1();
    }

    private void q(DependencyNode dependencyNode) {
        this.f3380h.f3363k.add(dependencyNode);
        dependencyNode.f3364l.add(this.f3380h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, v.a
    public void a(v.a aVar) {
        DependencyNode dependencyNode = this.f3380h;
        if (dependencyNode.f3355c && !dependencyNode.f3362j) {
            this.f3380h.d((int) ((((DependencyNode) dependencyNode.f3364l.get(0)).f3359g * ((androidx.constraintlayout.core.widgets.f) this.f3374b).A1()) + 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f3374b;
        int y1 = fVar.y1();
        int z1 = fVar.z1();
        fVar.A1();
        if (fVar.x1() == 1) {
            if (y1 != -1) {
                this.f3380h.f3364l.add(this.f3374b.f3302c0.f3305e.f3380h);
                this.f3374b.f3302c0.f3305e.f3380h.f3363k.add(this.f3380h);
                this.f3380h.f3358f = y1;
            } else if (z1 != -1) {
                this.f3380h.f3364l.add(this.f3374b.f3302c0.f3305e.f3381i);
                this.f3374b.f3302c0.f3305e.f3381i.f3363k.add(this.f3380h);
                this.f3380h.f3358f = -z1;
            } else {
                DependencyNode dependencyNode = this.f3380h;
                dependencyNode.f3354b = true;
                dependencyNode.f3364l.add(this.f3374b.f3302c0.f3305e.f3381i);
                this.f3374b.f3302c0.f3305e.f3381i.f3363k.add(this.f3380h);
            }
            q(this.f3374b.f3305e.f3380h);
            q(this.f3374b.f3305e.f3381i);
            return;
        }
        if (y1 != -1) {
            this.f3380h.f3364l.add(this.f3374b.f3302c0.f3307f.f3380h);
            this.f3374b.f3302c0.f3307f.f3380h.f3363k.add(this.f3380h);
            this.f3380h.f3358f = y1;
        } else if (z1 != -1) {
            this.f3380h.f3364l.add(this.f3374b.f3302c0.f3307f.f3381i);
            this.f3374b.f3302c0.f3307f.f3381i.f3363k.add(this.f3380h);
            this.f3380h.f3358f = -z1;
        } else {
            DependencyNode dependencyNode2 = this.f3380h;
            dependencyNode2.f3354b = true;
            dependencyNode2.f3364l.add(this.f3374b.f3302c0.f3307f.f3381i);
            this.f3374b.f3302c0.f3307f.f3381i.f3363k.add(this.f3380h);
        }
        q(this.f3374b.f3307f.f3380h);
        q(this.f3374b.f3307f.f3381i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        if (((androidx.constraintlayout.core.widgets.f) this.f3374b).x1() == 1) {
            this.f3374b.r1(this.f3380h.f3359g);
        } else {
            this.f3374b.s1(this.f3380h.f3359g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3380h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        return false;
    }
}
