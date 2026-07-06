package l2;

import v1.i0;

/* loaded from: classes.dex */
final class a extends v1.i implements g {

    /* renamed from: h, reason: collision with root package name */
    private final int f12663h;

    /* renamed from: i, reason: collision with root package name */
    private final long f12664i;

    public a(long j2, long j4, int i4, int i5, boolean z4) {
        super(j2, j4, i4, i5, z4);
        this.f12663h = i4;
        this.f12664i = j2 == -1 ? -1L : j2;
    }

    public a(long j2, long j4, i0.a aVar, boolean z4) {
        this(j2, j4, aVar.f14231f, aVar.f14228c, z4);
    }

    @Override // l2.g
    public long a(long j2) {
        return c(j2);
    }

    @Override // l2.g
    public long g() {
        return this.f12664i;
    }

    @Override // l2.g
    public int j() {
        return this.f12663h;
    }
}
