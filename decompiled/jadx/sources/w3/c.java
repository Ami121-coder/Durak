package w3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import z3.p;

/* loaded from: classes.dex */
public abstract class c implements v3.a {
    private final List a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private Object f14361b;

    /* renamed from: c, reason: collision with root package name */
    private x3.d f14362c;

    /* renamed from: d, reason: collision with root package name */
    private a f14363d;

    /* loaded from: classes.dex */
    public interface a {
        void a(List list);

        void b(List list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(x3.d dVar) {
        this.f14362c = dVar;
    }

    private void h(a aVar, Object obj) {
        if (this.a.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || c(obj)) {
            aVar.b(this.a);
        } else {
            aVar.a(this.a);
        }
    }

    @Override // v3.a
    public void a(Object obj) {
        this.f14361b = obj;
        h(this.f14363d, obj);
    }

    abstract boolean b(p pVar);

    abstract boolean c(Object obj);

    public boolean d(String str) {
        Object obj = this.f14361b;
        return obj != null && c(obj) && this.a.contains(str);
    }

    public void e(Iterable iterable) {
        this.a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (b(pVar)) {
                this.a.add(pVar.a);
            }
        }
        if (this.a.isEmpty()) {
            this.f14362c.c(this);
        } else {
            this.f14362c.a(this);
        }
        h(this.f14363d, this.f14361b);
    }

    public void f() {
        if (this.a.isEmpty()) {
            return;
        }
        this.a.clear();
        this.f14362c.c(this);
    }

    public void g(a aVar) {
        if (this.f14363d != aVar) {
            this.f14363d = aVar;
            h(aVar, this.f14361b);
        }
    }
}
