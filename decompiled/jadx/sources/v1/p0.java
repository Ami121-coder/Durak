package v1;

import v1.m0;

/* loaded from: classes.dex */
public final class p0 implements m0 {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final long f14260b;

    public p0(long j2) {
        this(j2, 0L);
    }

    public p0(long j2, long j4) {
        this.a = j2;
        this.f14260b = j4;
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        return new m0.a(new n0(j2, this.f14260b));
    }

    @Override // v1.m0
    public boolean h() {
        return true;
    }

    @Override // v1.m0
    public long k() {
        return this.a;
    }
}
