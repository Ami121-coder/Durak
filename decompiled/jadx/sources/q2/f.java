package q2;

import java.util.Collections;
import java.util.List;
import p2.k;

/* loaded from: classes.dex */
final class f implements k {

    /* renamed from: b, reason: collision with root package name */
    private final List f13322b;

    public f(List list) {
        this.f13322b = list;
    }

    @Override // p2.k
    public int a(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // p2.k
    public List b(long j2) {
        return j2 >= 0 ? this.f13322b : Collections.emptyList();
    }

    @Override // p2.k
    public long c(int i4) {
        y0.a.a(i4 == 0);
        return 0L;
    }

    @Override // p2.k
    public int e() {
        return 1;
    }
}
