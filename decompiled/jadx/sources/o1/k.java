package o1;

import o1.f;

/* loaded from: classes.dex */
public final class k extends e {

    /* renamed from: j, reason: collision with root package name */
    private final f f13003j;

    /* renamed from: k, reason: collision with root package name */
    private f.b f13004k;

    /* renamed from: l, reason: collision with root package name */
    private long f13005l;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f13006m;

    public k(androidx.media3.datasource.a aVar, b1.h hVar, androidx.media3.common.a aVar2, int i4, Object obj, f fVar) {
        super(aVar, hVar, 2, aVar2, i4, obj, -9223372036854775807L, -9223372036854775807L);
        this.f13003j = fVar;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void b() {
        this.f13006m = true;
    }

    public void e(f.b bVar) {
        this.f13004k = bVar;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void load() {
        if (this.f13005l == 0) {
            this.f13003j.f(this.f13004k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            b1.h e4 = this.f12960b.e(this.f13005l);
            b1.l lVar = this.f12967i;
            v1.j jVar = new v1.j(lVar, e4.f8690g, lVar.open(e4));
            while (!this.f13006m && this.f13003j.a(jVar)) {
                try {
                } finally {
                    this.f13005l = jVar.getPosition() - this.f12960b.f8690g;
                }
            }
        } finally {
            b1.g.a(this.f12967i);
        }
    }
}
