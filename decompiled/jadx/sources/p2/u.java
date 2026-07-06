package p2;

import android.util.SparseArray;
import p2.s;
import v1.m0;
import v1.s0;
import v1.t;

/* loaded from: classes.dex */
public final class u implements t {

    /* renamed from: b, reason: collision with root package name */
    private final t f13104b;

    /* renamed from: c, reason: collision with root package name */
    private final s.a f13105c;

    /* renamed from: d, reason: collision with root package name */
    private final SparseArray f13106d = new SparseArray();

    public u(t tVar, s.a aVar) {
        this.f13104b = tVar;
        this.f13105c = aVar;
    }

    public void a() {
        for (int i4 = 0; i4 < this.f13106d.size(); i4++) {
            ((w) this.f13106d.valueAt(i4)).k();
        }
    }

    @Override // v1.t
    public s0 d(int i4, int i5) {
        if (i5 != 3) {
            return this.f13104b.d(i4, i5);
        }
        w wVar = (w) this.f13106d.get(i4);
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w(this.f13104b.d(i4, i5), this.f13105c);
        this.f13106d.put(i4, wVar2);
        return wVar2;
    }

    @Override // v1.t
    public void e(m0 m0Var) {
        this.f13104b.e(m0Var);
    }

    @Override // v1.t
    public void i() {
        this.f13104b.i();
    }
}
