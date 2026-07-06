package o1;

import o1.f;
import v0.u;
import v1.s0;
import y0.b0;

/* loaded from: classes.dex */
public class j extends a {

    /* renamed from: o, reason: collision with root package name */
    private final int f12997o;

    /* renamed from: p, reason: collision with root package name */
    private final long f12998p;

    /* renamed from: q, reason: collision with root package name */
    private final f f12999q;

    /* renamed from: r, reason: collision with root package name */
    private long f13000r;

    /* renamed from: s, reason: collision with root package name */
    private volatile boolean f13001s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f13002t;

    public j(androidx.media3.datasource.a aVar, b1.h hVar, androidx.media3.common.a aVar2, int i4, Object obj, long j2, long j4, long j5, long j6, long j7, int i5, long j8, f fVar) {
        super(aVar, hVar, aVar2, i4, obj, j2, j4, j5, j6, j7);
        this.f12997o = i5;
        this.f12998p = j8;
        this.f12999q = fVar;
    }

    private void k(c cVar) {
        if (u.n(this.f12962d.f5725m)) {
            androidx.media3.common.a aVar = this.f12962d;
            int i4 = aVar.I;
            if ((i4 <= 1 && aVar.J <= 1) || i4 == -1 || aVar.J == -1) {
                return;
            }
            s0 d3 = cVar.d(0, 4);
            androidx.media3.common.a aVar2 = this.f12962d;
            int i5 = aVar2.J * aVar2.I;
            long j2 = (this.f12966h - this.f12965g) / i5;
            for (int i6 = 1; i6 < i5; i6++) {
                d3.e(new b0(), 0);
                d3.a(i6 * j2, 0, 0, 0, null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void b() {
        this.f13001s = true;
    }

    @Override // o1.l
    public long e() {
        return this.f13007j + this.f12997o;
    }

    @Override // o1.l
    public boolean f() {
        return this.f13002t;
    }

    protected f.b j(c cVar) {
        return cVar;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void load() {
        c h4 = h();
        if (this.f13000r == 0) {
            h4.b(this.f12998p);
            f fVar = this.f12999q;
            f.b j2 = j(h4);
            long j4 = this.f12934k;
            long j5 = j4 == -9223372036854775807L ? -9223372036854775807L : j4 - this.f12998p;
            long j6 = this.f12935l;
            fVar.f(j2, j5, j6 == -9223372036854775807L ? -9223372036854775807L : j6 - this.f12998p);
        }
        try {
            b1.h e4 = this.f12960b.e(this.f13000r);
            b1.l lVar = this.f12967i;
            v1.j jVar = new v1.j(lVar, e4.f8690g, lVar.open(e4));
            do {
                try {
                    if (this.f13001s) {
                        break;
                    }
                } finally {
                    this.f13000r = jVar.getPosition() - this.f12960b.f8690g;
                }
            } while (this.f12999q.a(jVar));
            k(h4);
            this.f13000r = jVar.getPosition() - this.f12960b.f8690g;
            b1.g.a(this.f12967i);
            this.f13002t = !this.f13001s;
        } catch (Throwable th) {
            b1.g.a(this.f12967i);
            throw th;
        }
    }
}
