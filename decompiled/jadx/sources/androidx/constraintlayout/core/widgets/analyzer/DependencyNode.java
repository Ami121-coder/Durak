package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class DependencyNode implements v.a {

    /* renamed from: d, reason: collision with root package name */
    WidgetRun f3356d;

    /* renamed from: f, reason: collision with root package name */
    int f3358f;

    /* renamed from: g, reason: collision with root package name */
    public int f3359g;
    public v.a a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3354b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3355c = false;

    /* renamed from: e, reason: collision with root package name */
    Type f3357e = Type.UNKNOWN;

    /* renamed from: h, reason: collision with root package name */
    int f3360h = 1;

    /* renamed from: i, reason: collision with root package name */
    e f3361i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3362j = false;

    /* renamed from: k, reason: collision with root package name */
    List f3363k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    List f3364l = new ArrayList();

    /* loaded from: classes.dex */
    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f3356d = widgetRun;
    }

    @Override // v.a
    public void a(v.a aVar) {
        Iterator it = this.f3364l.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f3362j) {
                return;
            }
        }
        this.f3355c = true;
        v.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.a(this);
        }
        if (this.f3354b) {
            this.f3356d.a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i4 = 0;
        for (DependencyNode dependencyNode2 : this.f3364l) {
            if (!(dependencyNode2 instanceof e)) {
                i4++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i4 == 1 && dependencyNode.f3362j) {
            e eVar = this.f3361i;
            if (eVar != null) {
                if (!eVar.f3362j) {
                    return;
                } else {
                    this.f3358f = this.f3360h * eVar.f3359g;
                }
            }
            d(dependencyNode.f3359g + this.f3358f);
        }
        v.a aVar3 = this.a;
        if (aVar3 != null) {
            aVar3.a(this);
        }
    }

    public void b(v.a aVar) {
        this.f3363k.add(aVar);
        if (this.f3362j) {
            aVar.a(aVar);
        }
    }

    public void c() {
        this.f3364l.clear();
        this.f3363k.clear();
        this.f3362j = false;
        this.f3359g = 0;
        this.f3355c = false;
        this.f3354b = false;
    }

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

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3356d.f3374b.v());
        sb.append(":");
        sb.append(this.f3357e);
        sb.append("(");
        sb.append(this.f3362j ? Integer.valueOf(this.f3359g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f3364l.size());
        sb.append(":d=");
        sb.append(this.f3363k.size());
        sb.append(">");
        return sb.toString();
    }
}
