package o1;

import v1.s0;

/* loaded from: classes.dex */
public final class n extends a {

    /* renamed from: o, reason: collision with root package name */
    private final int f13008o;

    /* renamed from: p, reason: collision with root package name */
    private final androidx.media3.common.a f13009p;

    /* renamed from: q, reason: collision with root package name */
    private long f13010q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f13011r;

    public n(androidx.media3.datasource.a aVar, b1.h hVar, androidx.media3.common.a aVar2, int i4, Object obj, long j2, long j4, long j5, int i5, androidx.media3.common.a aVar3) {
        super(aVar, hVar, aVar2, i4, obj, j2, j4, -9223372036854775807L, -9223372036854775807L, j5);
        this.f13008o = i5;
        this.f13009p = aVar3;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void b() {
    }

    @Override // o1.l
    public boolean f() {
        return this.f13011r;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void load() {
        c h4 = h();
        h4.b(0L);
        s0 d3 = h4.d(0, this.f13008o);
        d3.b(this.f13009p);
        try {
            long open = this.f12967i.open(this.f12960b.e(this.f13010q));
            if (open != -1) {
                open += this.f13010q;
            }
            v1.j jVar = new v1.j(this.f12967i, this.f13010q, open);
            for (int i4 = 0; i4 != -1; i4 = d3.d(jVar, Integer.MAX_VALUE, true)) {
                this.f13010q += i4;
            }
            d3.a(this.f12965g, 1, (int) this.f13010q, 0, null);
            b1.g.a(this.f12967i);
            this.f13011r = true;
        } catch (Throwable th) {
            b1.g.a(this.f12967i);
            throw th;
        }
    }
}
