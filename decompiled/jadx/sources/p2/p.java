package p2;

import java.util.List;
import y0.a;

/* loaded from: classes.dex */
public abstract class p extends d1.h implements k {

    /* renamed from: f, reason: collision with root package name */
    private k f13100f;

    /* renamed from: g, reason: collision with root package name */
    private long f13101g;

    @Override // p2.k
    public int a(long j2) {
        return ((k) a.e(this.f13100f)).a(j2 - this.f13101g);
    }

    @Override // p2.k
    public List b(long j2) {
        return ((k) a.e(this.f13100f)).b(j2 - this.f13101g);
    }

    @Override // p2.k
    public long c(int i4) {
        return ((k) a.e(this.f13100f)).c(i4) + this.f13101g;
    }

    @Override // p2.k
    public int e() {
        return ((k) a.e(this.f13100f)).e();
    }

    @Override // d1.h, d1.a
    public void g() {
        super.g();
        this.f13100f = null;
    }

    public void p(long j2, k kVar, long j4) {
        this.f8880c = j2;
        this.f13100f = kVar;
        if (j4 != Long.MAX_VALUE) {
            j2 = j4;
        }
        this.f13101g = j2;
    }
}
