package d2;

import v1.c0;
import v1.s;
import y0.a;

/* loaded from: classes.dex */
final class d extends c0 {

    /* renamed from: b, reason: collision with root package name */
    private final long f8901b;

    public d(s sVar, long j2) {
        super(sVar);
        a.a(sVar.getPosition() >= j2);
        this.f8901b = j2;
    }

    @Override // v1.c0, v1.s
    public long e() {
        return super.e() - this.f8901b;
    }

    @Override // v1.c0, v1.s
    public long getLength() {
        return super.getLength() - this.f8901b;
    }

    @Override // v1.c0, v1.s
    public long getPosition() {
        return super.getPosition() - this.f8901b;
    }
}
