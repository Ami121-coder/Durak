package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k {

    /* renamed from: h, reason: collision with root package name */
    public static int f3416h;

    /* renamed from: c, reason: collision with root package name */
    WidgetRun f3418c;

    /* renamed from: d, reason: collision with root package name */
    WidgetRun f3419d;

    /* renamed from: f, reason: collision with root package name */
    int f3421f;

    /* renamed from: g, reason: collision with root package name */
    int f3422g;
    public int a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3417b = false;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f3420e = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(WidgetRun widgetRun, int i4) {
        this.f3418c = null;
        this.f3419d = null;
        int i5 = f3416h;
        this.f3421f = i5;
        f3416h = i5 + 1;
        this.f3418c = widgetRun;
        this.f3419d = widgetRun;
        this.f3422g = i4;
    }

    private long c(DependencyNode dependencyNode, long j2) {
        WidgetRun widgetRun = dependencyNode.f3356d;
        if (widgetRun instanceof i) {
            return j2;
        }
        int size = dependencyNode.f3363k.size();
        long j4 = j2;
        for (int i4 = 0; i4 < size; i4++) {
            v.a aVar = (v.a) dependencyNode.f3363k.get(i4);
            if (aVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) aVar;
                if (dependencyNode2.f3356d != widgetRun) {
                    j4 = Math.min(j4, c(dependencyNode2, dependencyNode2.f3358f + j2));
                }
            }
        }
        if (dependencyNode != widgetRun.f3381i) {
            return j4;
        }
        long j5 = j2 - widgetRun.j();
        return Math.min(Math.min(j4, c(widgetRun.f3380h, j5)), j5 - widgetRun.f3380h.f3358f);
    }

    private long d(DependencyNode dependencyNode, long j2) {
        WidgetRun widgetRun = dependencyNode.f3356d;
        if (widgetRun instanceof i) {
            return j2;
        }
        int size = dependencyNode.f3363k.size();
        long j4 = j2;
        for (int i4 = 0; i4 < size; i4++) {
            v.a aVar = (v.a) dependencyNode.f3363k.get(i4);
            if (aVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) aVar;
                if (dependencyNode2.f3356d != widgetRun) {
                    j4 = Math.max(j4, d(dependencyNode2, dependencyNode2.f3358f + j2));
                }
            }
        }
        if (dependencyNode != widgetRun.f3380h) {
            return j4;
        }
        long j5 = j2 + widgetRun.j();
        return Math.max(Math.max(j4, d(widgetRun.f3381i, j5)), j5 - widgetRun.f3381i.f3358f);
    }

    public void a(WidgetRun widgetRun) {
        this.f3420e.add(widgetRun);
        this.f3419d = widgetRun;
    }

    public long b(androidx.constraintlayout.core.widgets.d dVar, int i4) {
        long j2;
        int i5;
        WidgetRun widgetRun = this.f3418c;
        if (widgetRun instanceof c) {
            if (((c) widgetRun).f3378f != i4) {
                return 0L;
            }
        } else if (i4 == 0) {
            if (!(widgetRun instanceof j)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof l)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i4 == 0 ? dVar.f3305e : dVar.f3307f).f3380h;
        DependencyNode dependencyNode2 = (i4 == 0 ? dVar.f3305e : dVar.f3307f).f3381i;
        boolean contains = widgetRun.f3380h.f3364l.contains(dependencyNode);
        boolean contains2 = this.f3418c.f3381i.f3364l.contains(dependencyNode2);
        long j4 = this.f3418c.j();
        if (contains && contains2) {
            long d3 = d(this.f3418c.f3380h, 0L);
            long c2 = c(this.f3418c.f3381i, 0L);
            long j5 = d3 - j4;
            WidgetRun widgetRun2 = this.f3418c;
            int i6 = widgetRun2.f3381i.f3358f;
            if (j5 >= (-i6)) {
                j5 += i6;
            }
            int i7 = widgetRun2.f3380h.f3358f;
            long j6 = ((-c2) - j4) - i7;
            if (j6 >= i7) {
                j6 -= i7;
            }
            float f4 = (float) (widgetRun2.f3374b.s(i4) > 0.0f ? (((float) j6) / r12) + (((float) j5) / (1.0f - r12)) : 0L);
            long j7 = (f4 * r12) + 0.5f + j4 + (f4 * (1.0f - r12)) + 0.5f;
            j2 = r12.f3380h.f3358f + j7;
            i5 = this.f3418c.f3381i.f3358f;
        } else {
            if (contains) {
                return Math.max(d(this.f3418c.f3380h, r12.f3358f), this.f3418c.f3380h.f3358f + j4);
            }
            if (contains2) {
                return Math.max(-c(this.f3418c.f3381i, r12.f3358f), (-this.f3418c.f3381i.f3358f) + j4);
            }
            j2 = r12.f3380h.f3358f + this.f3418c.j();
            i5 = this.f3418c.f3381i.f3358f;
        }
        return j2 - i5;
    }
}
