package p1;

import p2.j;
import p2.k;
import p2.s;

/* loaded from: classes.dex */
final class b extends j {

    /* renamed from: p, reason: collision with root package name */
    private final s f13078p;

    public b(String str, s sVar) {
        super(str);
        this.f13078p = sVar;
    }

    @Override // p2.j
    protected k C(byte[] bArr, int i4, boolean z4) {
        if (z4) {
            this.f13078p.reset();
        }
        return this.f13078p.b(bArr, 0, i4);
    }
}
