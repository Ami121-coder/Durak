package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.v2;
import java.io.IOException;
import y0.n0;

/* loaded from: classes.dex */
public final class o implements q, q.a {

    /* renamed from: b, reason: collision with root package name */
    public final r.b f7037b;

    /* renamed from: c, reason: collision with root package name */
    private final long f7038c;

    /* renamed from: d, reason: collision with root package name */
    private final r1.b f7039d;

    /* renamed from: e, reason: collision with root package name */
    private r f7040e;

    /* renamed from: f, reason: collision with root package name */
    private q f7041f;

    /* renamed from: g, reason: collision with root package name */
    private q.a f7042g;

    /* renamed from: h, reason: collision with root package name */
    private a f7043h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7044i;

    /* renamed from: j, reason: collision with root package name */
    private long f7045j = -9223372036854775807L;

    /* loaded from: classes.dex */
    public interface a {
        void a(r.b bVar, IOException iOException);

        void b(r.b bVar);
    }

    public o(r.b bVar, r1.b bVar2, long j2) {
        this.f7037b = bVar;
        this.f7039d = bVar2;
        this.f7038c = j2;
    }

    private long i(long j2) {
        long j4 = this.f7045j;
        return j4 != -9223372036854775807L ? j4 : j2;
    }

    public void a(r.b bVar) {
        long i4 = i(this.f7038c);
        q d3 = ((r) y0.a.e(this.f7040e)).d(bVar, this.f7039d, i4);
        this.f7041f = d3;
        if (this.f7042g != null) {
            d3.j(this, i4);
        }
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        q qVar = this.f7041f;
        return qVar != null && qVar.b(q1Var);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        return ((q) n0.h(this.f7041f)).c(j2, v2Var);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void d(q qVar) {
        ((q.a) n0.h(this.f7042g)).d(this);
        a aVar = this.f7043h;
        if (aVar != null) {
            aVar.b(this.f7037b);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
        ((q) n0.h(this.f7041f)).discardBuffer(j2, z4);
    }

    public long f() {
        return this.f7045j;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(q1.y[] yVarArr, boolean[] zArr, n1.t[] tVarArr, boolean[] zArr2, long j2) {
        long j4 = this.f7045j;
        long j5 = (j4 == -9223372036854775807L || j2 != this.f7038c) ? j2 : j4;
        this.f7045j = -9223372036854775807L;
        return ((q) n0.h(this.f7041f)).g(yVarArr, zArr, tVarArr, zArr2, j5);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        return ((q) n0.h(this.f7041f)).getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        return ((q) n0.h(this.f7041f)).getNextLoadPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.q
    public n1.y getTrackGroups() {
        return ((q) n0.h(this.f7041f)).getTrackGroups();
    }

    public long h() {
        return this.f7038c;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        q qVar = this.f7041f;
        return qVar != null && qVar.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        this.f7042g = aVar;
        q qVar = this.f7041f;
        if (qVar != null) {
            qVar.j(this, i(this.f7038c));
        }
    }

    @Override // androidx.media3.exoplayer.source.f0.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void e(q qVar) {
        ((q.a) n0.h(this.f7042g)).e(this);
    }

    public void l(long j2) {
        this.f7045j = j2;
    }

    public void m() {
        if (this.f7041f != null) {
            ((r) y0.a.e(this.f7040e)).h(this.f7041f);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
        try {
            q qVar = this.f7041f;
            if (qVar != null) {
                qVar.maybeThrowPrepareError();
            } else {
                r rVar = this.f7040e;
                if (rVar != null) {
                    rVar.m();
                }
            }
        } catch (IOException e4) {
            a aVar = this.f7043h;
            if (aVar == null) {
                throw e4;
            }
            if (this.f7044i) {
                return;
            }
            this.f7044i = true;
            aVar.a(this.f7037b, e4);
        }
    }

    public void n(r rVar) {
        y0.a.g(this.f7040e == null);
        this.f7040e = rVar;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        return ((q) n0.h(this.f7041f)).readDiscontinuity();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
        ((q) n0.h(this.f7041f)).reevaluateBuffer(j2);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long seekToUs(long j2) {
        return ((q) n0.h(this.f7041f)).seekToUs(j2);
    }
}
