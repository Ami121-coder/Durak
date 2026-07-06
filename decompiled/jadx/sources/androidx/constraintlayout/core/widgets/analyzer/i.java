package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends WidgetRun {
    /* JADX INFO: Access modifiers changed from: package-private */
    public i(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    private void q(DependencyNode dependencyNode) {
        this.f3380h.f3363k.add(dependencyNode);
        dependencyNode.f3364l.add(this.f3380h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, v.a
    public void a(v.a aVar) {
        androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) this.f3374b;
        int A1 = aVar2.A1();
        Iterator it = this.f3380h.f3364l.iterator();
        int i4 = 0;
        int i5 = -1;
        while (it.hasNext()) {
            int i6 = ((DependencyNode) it.next()).f3359g;
            if (i5 == -1 || i6 < i5) {
                i5 = i6;
            }
            if (i4 < i6) {
                i4 = i6;
            }
        }
        if (A1 == 0 || A1 == 2) {
            this.f3380h.d(i5 + aVar2.B1());
        } else {
            this.f3380h.d(i4 + aVar2.B1());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        ConstraintWidget constraintWidget = this.f3374b;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            this.f3380h.f3354b = true;
            androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) constraintWidget;
            int A1 = aVar.A1();
            boolean z1 = aVar.z1();
            int i4 = 0;
            if (A1 == 0) {
                this.f3380h.f3357e = DependencyNode.Type.LEFT;
                while (i4 < aVar.W0) {
                    ConstraintWidget constraintWidget2 = aVar.V0[i4];
                    if (z1 || constraintWidget2.X() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f3305e.f3380h;
                        dependencyNode.f3363k.add(this.f3380h);
                        this.f3380h.f3364l.add(dependencyNode);
                    }
                    i4++;
                }
                q(this.f3374b.f3305e.f3380h);
                q(this.f3374b.f3305e.f3381i);
                return;
            }
            if (A1 == 1) {
                this.f3380h.f3357e = DependencyNode.Type.RIGHT;
                while (i4 < aVar.W0) {
                    ConstraintWidget constraintWidget3 = aVar.V0[i4];
                    if (z1 || constraintWidget3.X() != 8) {
                        DependencyNode dependencyNode2 = constraintWidget3.f3305e.f3381i;
                        dependencyNode2.f3363k.add(this.f3380h);
                        this.f3380h.f3364l.add(dependencyNode2);
                    }
                    i4++;
                }
                q(this.f3374b.f3305e.f3380h);
                q(this.f3374b.f3305e.f3381i);
                return;
            }
            if (A1 == 2) {
                this.f3380h.f3357e = DependencyNode.Type.TOP;
                while (i4 < aVar.W0) {
                    ConstraintWidget constraintWidget4 = aVar.V0[i4];
                    if (z1 || constraintWidget4.X() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget4.f3307f.f3380h;
                        dependencyNode3.f3363k.add(this.f3380h);
                        this.f3380h.f3364l.add(dependencyNode3);
                    }
                    i4++;
                }
                q(this.f3374b.f3307f.f3380h);
                q(this.f3374b.f3307f.f3381i);
                return;
            }
            if (A1 != 3) {
                return;
            }
            this.f3380h.f3357e = DependencyNode.Type.BOTTOM;
            while (i4 < aVar.W0) {
                ConstraintWidget constraintWidget5 = aVar.V0[i4];
                if (z1 || constraintWidget5.X() != 8) {
                    DependencyNode dependencyNode4 = constraintWidget5.f3307f.f3381i;
                    dependencyNode4.f3363k.add(this.f3380h);
                    this.f3380h.f3364l.add(dependencyNode4);
                }
                i4++;
            }
            q(this.f3374b.f3307f.f3380h);
            q(this.f3374b.f3307f.f3381i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        ConstraintWidget constraintWidget = this.f3374b;
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            int A1 = ((androidx.constraintlayout.core.widgets.a) constraintWidget).A1();
            if (A1 == 0 || A1 == 1) {
                this.f3374b.r1(this.f3380h.f3359g);
            } else {
                this.f3374b.s1(this.f3380h.f3359g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3375c = null;
        this.f3380h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        return false;
    }
}
