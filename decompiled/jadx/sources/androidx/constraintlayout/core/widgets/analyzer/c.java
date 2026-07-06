package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class c extends WidgetRun {

    /* renamed from: k, reason: collision with root package name */
    ArrayList f3402k;

    /* renamed from: l, reason: collision with root package name */
    private int f3403l;

    public c(ConstraintWidget constraintWidget, int i4) {
        super(constraintWidget);
        this.f3402k = new ArrayList();
        this.f3378f = i4;
        q();
    }

    private void q() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f3374b;
        ConstraintWidget N = constraintWidget2.N(this.f3378f);
        while (true) {
            ConstraintWidget constraintWidget3 = N;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                N = constraintWidget2.N(this.f3378f);
            }
        }
        this.f3374b = constraintWidget;
        this.f3402k.add(constraintWidget.P(this.f3378f));
        ConstraintWidget L = constraintWidget.L(this.f3378f);
        while (L != null) {
            this.f3402k.add(L.P(this.f3378f));
            L = L.L(this.f3378f);
        }
        Iterator it = this.f3402k.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            int i4 = this.f3378f;
            if (i4 == 0) {
                widgetRun.f3374b.f3301c = this;
            } else if (i4 == 1) {
                widgetRun.f3374b.f3303d = this;
            }
        }
        if (this.f3378f == 0 && ((androidx.constraintlayout.core.widgets.d) this.f3374b.M()).V1() && this.f3402k.size() > 1) {
            ArrayList arrayList = this.f3402k;
            this.f3374b = ((WidgetRun) arrayList.get(arrayList.size() - 1)).f3374b;
        }
        this.f3403l = this.f3378f == 0 ? this.f3374b.B() : this.f3374b.U();
    }

    private ConstraintWidget r() {
        for (int i4 = 0; i4 < this.f3402k.size(); i4++) {
            WidgetRun widgetRun = (WidgetRun) this.f3402k.get(i4);
            if (widgetRun.f3374b.X() != 8) {
                return widgetRun.f3374b;
            }
        }
        return null;
    }

    private ConstraintWidget s() {
        for (int size = this.f3402k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.f3402k.get(size);
            if (widgetRun.f3374b.X() != 8) {
                return widgetRun.f3374b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:288:0x03fe, code lost:
    
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e9  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, v.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(v.a r27) {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.c.a(v.a):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        Iterator it = this.f3402k.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).d();
        }
        int size = this.f3402k.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.f3402k.get(0)).f3374b;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.f3402k.get(size - 1)).f3374b;
        if (this.f3378f == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.Q;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.S;
            DependencyNode i4 = i(constraintAnchor, 0);
            int f4 = constraintAnchor.f();
            ConstraintWidget r4 = r();
            if (r4 != null) {
                f4 = r4.Q.f();
            }
            if (i4 != null) {
                b(this.f3380h, i4, f4);
            }
            DependencyNode i5 = i(constraintAnchor2, 0);
            int f5 = constraintAnchor2.f();
            ConstraintWidget s4 = s();
            if (s4 != null) {
                f5 = s4.S.f();
            }
            if (i5 != null) {
                b(this.f3381i, i5, -f5);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.R;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.T;
            DependencyNode i6 = i(constraintAnchor3, 1);
            int f6 = constraintAnchor3.f();
            ConstraintWidget r5 = r();
            if (r5 != null) {
                f6 = r5.R.f();
            }
            if (i6 != null) {
                b(this.f3380h, i6, f6);
            }
            DependencyNode i7 = i(constraintAnchor4, 1);
            int f7 = constraintAnchor4.f();
            ConstraintWidget s5 = s();
            if (s5 != null) {
                f7 = s5.T.f();
            }
            if (i7 != null) {
                b(this.f3381i, i7, -f7);
            }
        }
        this.f3380h.a = this;
        this.f3381i.a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        for (int i4 = 0; i4 < this.f3402k.size(); i4++) {
            ((WidgetRun) this.f3402k.get(i4)).e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.f3375c = null;
        Iterator it = this.f3402k.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long j() {
        int size = this.f3402k.size();
        long j2 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            j2 = j2 + r4.f3380h.f3358f + ((WidgetRun) this.f3402k.get(i4)).j() + r4.f3381i.f3358f;
        }
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        int size = this.f3402k.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!((WidgetRun) this.f3402k.get(i4)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f3378f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.f3402k.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            sb.append("<");
            sb.append(widgetRun);
            sb.append("> ");
        }
        return sb.toString();
    }
}
