package v;

import androidx.constraintlayout.core.d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public class b {

    /* renamed from: g, reason: collision with root package name */
    static int f13747g;

    /* renamed from: b, reason: collision with root package name */
    int f13748b;

    /* renamed from: d, reason: collision with root package name */
    int f13750d;
    ArrayList a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    boolean f13749c = false;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f13751e = null;

    /* renamed from: f, reason: collision with root package name */
    private int f13752f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        WeakReference a;

        /* renamed from: b, reason: collision with root package name */
        int f13753b;

        /* renamed from: c, reason: collision with root package name */
        int f13754c;

        /* renamed from: d, reason: collision with root package name */
        int f13755d;

        /* renamed from: e, reason: collision with root package name */
        int f13756e;

        /* renamed from: f, reason: collision with root package name */
        int f13757f;

        /* renamed from: g, reason: collision with root package name */
        int f13758g;

        a(ConstraintWidget constraintWidget, d dVar, int i4) {
            this.a = new WeakReference(constraintWidget);
            this.f13753b = dVar.y(constraintWidget.Q);
            this.f13754c = dVar.y(constraintWidget.R);
            this.f13755d = dVar.y(constraintWidget.S);
            this.f13756e = dVar.y(constraintWidget.T);
            this.f13757f = dVar.y(constraintWidget.U);
            this.f13758g = i4;
        }
    }

    public b(int i4) {
        int i5 = f13747g;
        f13747g = i5 + 1;
        this.f13748b = i5;
        this.f13750d = i4;
    }

    private String e() {
        int i4 = this.f13750d;
        return i4 == 0 ? "Horizontal" : i4 == 1 ? "Vertical" : i4 == 2 ? "Both" : "Unknown";
    }

    private int j(d dVar, ArrayList arrayList, int i4) {
        int y4;
        int y5;
        androidx.constraintlayout.core.widgets.d dVar2 = (androidx.constraintlayout.core.widgets.d) ((ConstraintWidget) arrayList.get(0)).M();
        dVar.E();
        dVar2.g(dVar, false);
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ((ConstraintWidget) arrayList.get(i5)).g(dVar, false);
        }
        if (i4 == 0 && dVar2.f3452g1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 0);
        }
        if (i4 == 1 && dVar2.f3453h1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar2, dVar, arrayList, 1);
        }
        try {
            dVar.A();
        } catch (Exception e4) {
            System.err.println(e4.toString() + "\n" + Arrays.toString(e4.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f13751e = new ArrayList();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            this.f13751e.add(new a((ConstraintWidget) arrayList.get(i6), dVar, i4));
        }
        if (i4 == 0) {
            y4 = dVar.y(dVar2.Q);
            y5 = dVar.y(dVar2.S);
            dVar.E();
        } else {
            y4 = dVar.y(dVar2.R);
            y5 = dVar.y(dVar2.T);
            dVar.E();
        }
        return y5 - y4;
    }

    public boolean a(ConstraintWidget constraintWidget) {
        if (this.a.contains(constraintWidget)) {
            return false;
        }
        this.a.add(constraintWidget);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.a.size();
        if (this.f13752f != -1 && size > 0) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                b bVar = (b) arrayList.get(i4);
                if (this.f13752f == bVar.f13748b) {
                    g(this.f13750d, bVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f13748b;
    }

    public int d() {
        return this.f13750d;
    }

    public int f(d dVar, int i4) {
        if (this.a.size() == 0) {
            return 0;
        }
        return j(dVar, this.a, i4);
    }

    public void g(int i4, b bVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            bVar.a(constraintWidget);
            if (i4 == 0) {
                constraintWidget.S0 = bVar.c();
            } else {
                constraintWidget.T0 = bVar.c();
            }
        }
        this.f13752f = bVar.f13748b;
    }

    public void h(boolean z4) {
        this.f13749c = z4;
    }

    public void i(int i4) {
        this.f13750d = i4;
    }

    public String toString() {
        String str = e() + " [" + this.f13748b + "] <";
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            str = str + " " + ((ConstraintWidget) it.next()).v();
        }
        return str + " >";
    }
}
