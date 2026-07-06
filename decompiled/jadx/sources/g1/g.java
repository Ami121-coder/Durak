package g1;

import h1.i;
import v1.h;

/* loaded from: classes.dex */
public final class g implements e {
    private final h a;

    /* renamed from: b, reason: collision with root package name */
    private final long f9301b;

    public g(h hVar, long j2) {
        this.a = hVar;
        this.f9301b = j2;
    }

    @Override // g1.e
    public long a(long j2) {
        return this.a.f14210e[(int) j2] - this.f9301b;
    }

    @Override // g1.e
    public long b(long j2, long j4) {
        return this.a.f14209d[(int) j2];
    }

    @Override // g1.e
    public long c(long j2, long j4) {
        return 0L;
    }

    @Override // g1.e
    public long d(long j2, long j4) {
        return -9223372036854775807L;
    }

    @Override // g1.e
    public i e(long j2) {
        return new i(null, this.a.f14208c[(int) j2], r0.f14207b[r8]);
    }

    @Override // g1.e
    public long f(long j2, long j4) {
        return this.a.b(j2 + this.f9301b);
    }

    @Override // g1.e
    public long g(long j2) {
        return this.a.a;
    }

    @Override // g1.e
    public boolean h() {
        return true;
    }

    @Override // g1.e
    public long i() {
        return 0L;
    }

    @Override // g1.e
    public long j(long j2, long j4) {
        return this.a.a;
    }
}
