package androidx.media3.exoplayer.source;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.v2;

/* loaded from: classes.dex */
final class j0 implements q, q.a {

    /* renamed from: b, reason: collision with root package name */
    private final q f7015b;

    /* renamed from: c, reason: collision with root package name */
    private final long f7016c;

    /* renamed from: d, reason: collision with root package name */
    private q.a f7017d;

    /* loaded from: classes.dex */
    private static final class a implements n1.t {

        /* renamed from: b, reason: collision with root package name */
        private final n1.t f7018b;

        /* renamed from: c, reason: collision with root package name */
        private final long f7019c;

        public a(n1.t tVar, long j2) {
            this.f7018b = tVar;
            this.f7019c = j2;
        }

        @Override // n1.t
        public void a() {
            this.f7018b.a();
        }

        public n1.t b() {
            return this.f7018b;
        }

        @Override // n1.t
        public int d(long j2) {
            return this.f7018b.d(j2 - this.f7019c);
        }

        @Override // n1.t
        public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
            int e4 = this.f7018b.e(n1Var, decoderInputBuffer, i4);
            if (e4 == -4) {
                decoderInputBuffer.f6055g += this.f7019c;
            }
            return e4;
        }

        @Override // n1.t
        public boolean isReady() {
            return this.f7018b.isReady();
        }
    }

    public j0(q qVar, long j2) {
        this.f7015b = qVar;
        this.f7016c = j2;
    }

    public q a() {
        return this.f7015b;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        return this.f7015b.b(q1Var.a().f(q1Var.a - this.f7016c).d());
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        return this.f7015b.c(j2 - this.f7016c, v2Var) + this.f7016c;
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void d(q qVar) {
        ((q.a) y0.a.e(this.f7017d)).d(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
        this.f7015b.discardBuffer(j2 - this.f7016c, z4);
    }

    @Override // androidx.media3.exoplayer.source.f0.a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void e(q qVar) {
        ((q.a) y0.a.e(this.f7017d)).e(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(q1.y[] yVarArr, boolean[] zArr, n1.t[] tVarArr, boolean[] zArr2, long j2) {
        n1.t[] tVarArr2 = new n1.t[tVarArr.length];
        int i4 = 0;
        while (true) {
            n1.t tVar = null;
            if (i4 >= tVarArr.length) {
                break;
            }
            a aVar = (a) tVarArr[i4];
            if (aVar != null) {
                tVar = aVar.b();
            }
            tVarArr2[i4] = tVar;
            i4++;
        }
        long g4 = this.f7015b.g(yVarArr, zArr, tVarArr2, zArr2, j2 - this.f7016c);
        for (int i5 = 0; i5 < tVarArr.length; i5++) {
            n1.t tVar2 = tVarArr2[i5];
            if (tVar2 == null) {
                tVarArr[i5] = null;
            } else {
                n1.t tVar3 = tVarArr[i5];
                if (tVar3 == null || ((a) tVar3).b() != tVar2) {
                    tVarArr[i5] = new a(tVar2, this.f7016c);
                }
            }
        }
        return g4 + this.f7016c;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f7015b.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f7016c + bufferedPositionUs;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f7015b.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f7016c + nextLoadPositionUs;
    }

    @Override // androidx.media3.exoplayer.source.q
    public n1.y getTrackGroups() {
        return this.f7015b.getTrackGroups();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return this.f7015b.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        this.f7017d = aVar;
        this.f7015b.j(this, j2 - this.f7016c);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
        this.f7015b.maybeThrowPrepareError();
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        long readDiscontinuity = this.f7015b.readDiscontinuity();
        if (readDiscontinuity == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f7016c + readDiscontinuity;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
        this.f7015b.reevaluateBuffer(j2 - this.f7016c);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long seekToUs(long j2) {
        return this.f7015b.seekToUs(j2 - this.f7016c) + this.f7016c;
    }
}
