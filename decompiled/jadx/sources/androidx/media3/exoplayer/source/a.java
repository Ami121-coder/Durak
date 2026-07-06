package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.source.s;
import e1.s3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a implements r {
    private final ArrayList a = new ArrayList(1);

    /* renamed from: b, reason: collision with root package name */
    private final HashSet f6832b = new HashSet(1);

    /* renamed from: c, reason: collision with root package name */
    private final s.a f6833c = new s.a();

    /* renamed from: d, reason: collision with root package name */
    private final h.a f6834d = new h.a();

    /* renamed from: e, reason: collision with root package name */
    private Looper f6835e;

    /* renamed from: f, reason: collision with root package name */
    private v0.b0 f6836f;

    /* renamed from: g, reason: collision with root package name */
    private s3 f6837g;

    protected abstract void A();

    @Override // androidx.media3.exoplayer.source.r
    public final void a(r.c cVar, b1.n nVar, s3 s3Var) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f6835e;
        y0.a.a(looper == null || looper == myLooper);
        this.f6837g = s3Var;
        v0.b0 b0Var = this.f6836f;
        this.a.add(cVar);
        if (this.f6835e == null) {
            this.f6835e = myLooper;
            this.f6832b.add(cVar);
            y(nVar);
        } else if (b0Var != null) {
            i(cVar);
            cVar.a(this, b0Var);
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void b(Handler handler, s sVar) {
        y0.a.e(handler);
        y0.a.e(sVar);
        this.f6833c.g(handler, sVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void c(s sVar) {
        this.f6833c.B(sVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void f(Handler handler, androidx.media3.exoplayer.drm.h hVar) {
        y0.a.e(handler);
        y0.a.e(hVar);
        this.f6834d.g(handler, hVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void g(androidx.media3.exoplayer.drm.h hVar) {
        this.f6834d.t(hVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void i(r.c cVar) {
        y0.a.e(this.f6835e);
        boolean isEmpty = this.f6832b.isEmpty();
        this.f6832b.add(cVar);
        if (isEmpty) {
            v();
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void j(r.c cVar) {
        this.a.remove(cVar);
        if (!this.a.isEmpty()) {
            k(cVar);
            return;
        }
        this.f6835e = null;
        this.f6836f = null;
        this.f6837g = null;
        this.f6832b.clear();
        A();
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void k(r.c cVar) {
        boolean isEmpty = this.f6832b.isEmpty();
        this.f6832b.remove(cVar);
        if (isEmpty || !this.f6832b.isEmpty()) {
            return;
        }
        u();
    }

    @Override // androidx.media3.exoplayer.source.r
    public /* synthetic */ boolean n() {
        return n1.k.b(this);
    }

    @Override // androidx.media3.exoplayer.source.r
    public /* synthetic */ v0.b0 o() {
        return n1.k.a(this);
    }

    @Override // androidx.media3.exoplayer.source.r
    public /* synthetic */ void p(v0.r rVar) {
        n1.k.c(this, rVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final h.a q(int i4, r.b bVar) {
        return this.f6834d.u(i4, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final h.a r(r.b bVar) {
        return this.f6834d.u(0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final s.a s(int i4, r.b bVar) {
        return this.f6833c.E(i4, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final s.a t(r.b bVar) {
        return this.f6833c.E(0, bVar);
    }

    protected void u() {
    }

    protected void v() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final s3 w() {
        return (s3) y0.a.i(this.f6837g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean x() {
        return !this.f6832b.isEmpty();
    }

    protected abstract void y(b1.n nVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void z(v0.b0 b0Var) {
        this.f6836f = b0Var;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((r.c) it.next()).a(this, b0Var);
        }
    }
}
