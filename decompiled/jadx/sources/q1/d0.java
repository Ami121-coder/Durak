package q1;

import androidx.media3.exoplayer.q2;
import androidx.media3.exoplayer.s2;
import androidx.media3.exoplayer.source.r;
import v0.b;

/* loaded from: classes.dex */
public abstract class d0 {
    private a a;

    /* renamed from: b, reason: collision with root package name */
    private r1.e f13160b;

    /* loaded from: classes.dex */
    public interface a {
        void a(q2 q2Var);

        void b();
    }

    protected final r1.e b() {
        return (r1.e) y0.a.i(this.f13160b);
    }

    public abstract s2.a c();

    public void d(a aVar, r1.e eVar) {
        this.a = aVar;
        this.f13160b = eVar;
    }

    protected final void e() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.b();
        }
    }

    protected final void f(q2 q2Var) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(q2Var);
        }
    }

    public abstract boolean g();

    public abstract void h(Object obj);

    public void i() {
        this.a = null;
        this.f13160b = null;
    }

    public abstract e0 j(s2[] s2VarArr, n1.y yVar, r.b bVar, v0.b0 b0Var);

    public abstract void k(b bVar);
}
