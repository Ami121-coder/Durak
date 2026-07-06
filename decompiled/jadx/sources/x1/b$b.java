package x1;

import v1.m0;

/* loaded from: classes.dex */
class b$b implements m0 {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f14476b;

    public b$b(b bVar, long j2) {
        this.f14476b = bVar;
        this.a = j2;
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        m0.a i4 = b.a(this.f14476b)[0].i(j2);
        for (int i5 = 1; i5 < b.a(this.f14476b).length; i5++) {
            m0.a i6 = b.a(this.f14476b)[i5].i(j2);
            if (i6.a.f14244b < i4.a.f14244b) {
                i4 = i6;
            }
        }
        return i4;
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
