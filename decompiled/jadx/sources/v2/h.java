package v2;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p2.k;
import y0.n0;

/* loaded from: classes.dex */
final class h implements k {

    /* renamed from: b, reason: collision with root package name */
    private final c f14336b;

    /* renamed from: c, reason: collision with root package name */
    private final long[] f14337c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f14338d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f14339e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f14340f;

    public h(c cVar, Map map, Map map2, Map map3) {
        this.f14336b = cVar;
        this.f14339e = map2;
        this.f14340f = map3;
        this.f14338d = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f14337c = cVar.j();
    }

    @Override // p2.k
    public int a(long j2) {
        int d3 = n0.d(this.f14337c, j2, false, false);
        if (d3 < this.f14337c.length) {
            return d3;
        }
        return -1;
    }

    @Override // p2.k
    public List b(long j2) {
        return this.f14336b.h(j2, this.f14338d, this.f14339e, this.f14340f);
    }

    @Override // p2.k
    public long c(int i4) {
        return this.f14337c[i4];
    }

    @Override // p2.k
    public int e() {
        return this.f14337c.length;
    }
}
