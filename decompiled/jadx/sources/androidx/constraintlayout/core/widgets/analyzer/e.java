package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e extends DependencyNode {

    /* renamed from: m, reason: collision with root package name */
    public int f3412m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof j) {
            this.f3357e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f3357e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    public void d(int i4) {
        if (this.f3362j) {
            return;
        }
        this.f3362j = true;
        this.f3359g = i4;
        for (v.a aVar : this.f3363k) {
            aVar.a(aVar);
        }
    }
}
