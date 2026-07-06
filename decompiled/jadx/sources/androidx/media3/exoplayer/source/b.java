package androidx.media3.exoplayer.source;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.ClippingMediaSource;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.v2;
import y0.n0;

/* loaded from: classes.dex */
public final class b implements q, q.a {

    /* renamed from: b, reason: collision with root package name */
    public final q f6883b;

    /* renamed from: c, reason: collision with root package name */
    private q.a f6884c;

    /* renamed from: d, reason: collision with root package name */
    private a[] f6885d = new a[0];

    /* renamed from: e, reason: collision with root package name */
    private long f6886e;

    /* renamed from: f, reason: collision with root package name */
    long f6887f;

    /* renamed from: g, reason: collision with root package name */
    long f6888g;

    /* renamed from: h, reason: collision with root package name */
    private ClippingMediaSource.IllegalClippingException f6889h;

    /* loaded from: classes.dex */
    private final class a implements n1.t {

        /* renamed from: b, reason: collision with root package name */
        public final n1.t f6890b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6891c;

        public a(n1.t tVar) {
            this.f6890b = tVar;
        }

        @Override // n1.t
        public void a() {
            this.f6890b.a();
        }

        public void b() {
            this.f6891c = false;
        }

        @Override // n1.t
        public int d(long j2) {
            if (b.this.f()) {
                return -3;
            }
            return this.f6890b.d(j2);
        }

        @Override // n1.t
        public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
            if (b.this.f()) {
                return -3;
            }
            if (this.f6891c) {
                decoderInputBuffer.n(4);
                return -4;
            }
            long bufferedPositionUs = b.this.getBufferedPositionUs();
            int e4 = this.f6890b.e(n1Var, decoderInputBuffer, i4);
            if (e4 == -5) {
                androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(n1Var.f6694b);
                int i5 = aVar.E;
                if (i5 != 0 || aVar.F != 0) {
                    b bVar = b.this;
                    if (bVar.f6887f != 0) {
                        i5 = 0;
                    }
                    n1Var.f6694b = aVar.a().V(i5).W(bVar.f6888g == Long.MIN_VALUE ? aVar.F : 0).K();
                }
                return -5;
            }
            long j2 = b.this.f6888g;
            if (j2 == Long.MIN_VALUE || ((e4 != -4 || decoderInputBuffer.f6055g < j2) && !(e4 == -3 && bufferedPositionUs == Long.MIN_VALUE && !decoderInputBuffer.f6054f))) {
                return e4;
            }
            decoderInputBuffer.g();
            decoderInputBuffer.n(4);
            this.f6891c = true;
            return -4;
        }

        @Override // n1.t
        public boolean isReady() {
            return !b.this.f() && this.f6890b.isReady();
        }
    }

    public b(q qVar, boolean z4, long j2, long j4) {
        this.f6883b = qVar;
        this.f6886e = z4 ? j2 : -9223372036854775807L;
        this.f6887f = j2;
        this.f6888g = j4;
    }

    private v2 a(long j2, v2 v2Var) {
        long p4 = n0.p(v2Var.a, 0L, j2 - this.f6887f);
        long j4 = v2Var.f7178b;
        long j5 = this.f6888g;
        long p5 = n0.p(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j2);
        return (p4 == v2Var.a && p5 == v2Var.f7178b) ? v2Var : new v2(p4, p5);
    }

    private static boolean k(long j2, q1.y[] yVarArr) {
        if (j2 != 0) {
            for (q1.y yVar : yVarArr) {
                if (yVar != null) {
                    androidx.media3.common.a r4 = yVar.r();
                    if (!v0.u.a(r4.f5726n, r4.f5722j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        return this.f6883b.b(q1Var);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        long j4 = this.f6887f;
        if (j2 == j4) {
            return j4;
        }
        return this.f6883b.c(j2, a(j2, v2Var));
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void d(q qVar) {
        if (this.f6889h != null) {
            return;
        }
        ((q.a) y0.a.e(this.f6884c)).d(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
        this.f6883b.discardBuffer(j2, z4);
    }

    boolean f() {
        return this.f6886e != -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r3 > r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    @Override // androidx.media3.exoplayer.source.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long g(q1.y[] r13, boolean[] r14, n1.t[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            androidx.media3.exoplayer.source.b$a[] r2 = new androidx.media3.exoplayer.source.b.a[r2]
            r0.f6885d = r2
            int r2 = r1.length
            n1.t[] r2 = new n1.t[r2]
            r10 = 0
            r3 = r10
        Lc:
            int r4 = r1.length
            r11 = 0
            if (r3 >= r4) goto L21
            androidx.media3.exoplayer.source.b$a[] r4 = r0.f6885d
            r5 = r1[r3]
            androidx.media3.exoplayer.source.b$a r5 = (androidx.media3.exoplayer.source.b.a) r5
            r4[r3] = r5
            if (r5 == 0) goto L1c
            n1.t r11 = r5.f6890b
        L1c:
            r2[r3] = r11
            int r3 = r3 + 1
            goto Lc
        L21:
            androidx.media3.exoplayer.source.q r3 = r0.f6883b
            r4 = r13
            r5 = r14
            r6 = r2
            r7 = r16
            r8 = r17
            long r3 = r3.g(r4, r5, r6, r7, r8)
            boolean r5 = r12.f()
            if (r5 == 0) goto L43
            long r5 = r0.f6887f
            int r7 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r7 != 0) goto L43
            r7 = r13
            boolean r5 = k(r5, r13)
            if (r5 == 0) goto L43
            r5 = r3
            goto L48
        L43:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.f6886e = r5
            int r5 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r5 == 0) goto L63
            long r5 = r0.f6887f
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 < 0) goto L61
            long r5 = r0.f6888g
            r7 = -9223372036854775808
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L63
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 > 0) goto L61
            goto L63
        L61:
            r5 = r10
            goto L64
        L63:
            r5 = 1
        L64:
            y0.a.g(r5)
        L67:
            int r5 = r1.length
            if (r10 >= r5) goto L8d
            r5 = r2[r10]
            if (r5 != 0) goto L73
            androidx.media3.exoplayer.source.b$a[] r5 = r0.f6885d
            r5[r10] = r11
            goto L84
        L73:
            androidx.media3.exoplayer.source.b$a[] r6 = r0.f6885d
            r7 = r6[r10]
            if (r7 == 0) goto L7d
            n1.t r7 = r7.f6890b
            if (r7 == r5) goto L84
        L7d:
            androidx.media3.exoplayer.source.b$a r7 = new androidx.media3.exoplayer.source.b$a
            r7.<init>(r5)
            r6[r10] = r7
        L84:
            androidx.media3.exoplayer.source.b$a[] r5 = r0.f6885d
            r5 = r5[r10]
            r1[r10] = r5
            int r10 = r10 + 1
            goto L67
        L8d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.b.g(q1.y[], boolean[], n1.t[], boolean[], long):long");
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f6883b.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j2 = this.f6888g;
            if (j2 == Long.MIN_VALUE || bufferedPositionUs < j2) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f6883b.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j2 = this.f6888g;
            if (j2 == Long.MIN_VALUE || nextLoadPositionUs < j2) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.q
    public n1.y getTrackGroups() {
        return this.f6883b.getTrackGroups();
    }

    @Override // androidx.media3.exoplayer.source.f0.a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(q qVar) {
        ((q.a) y0.a.e(this.f6884c)).e(this);
    }

    public void i(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f6889h = illegalClippingException;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return this.f6883b.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        this.f6884c = aVar;
        this.f6883b.j(this, j2);
    }

    public void l(long j2, long j4) {
        this.f6887f = j2;
        this.f6888g = j4;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f6889h;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f6883b.maybeThrowPrepareError();
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        if (f()) {
            long j2 = this.f6886e;
            this.f6886e = -9223372036854775807L;
            long readDiscontinuity = readDiscontinuity();
            return readDiscontinuity != -9223372036854775807L ? readDiscontinuity : j2;
        }
        long readDiscontinuity2 = this.f6883b.readDiscontinuity();
        if (readDiscontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        y0.a.g(readDiscontinuity2 >= this.f6887f);
        long j4 = this.f6888g;
        y0.a.g(j4 == Long.MIN_VALUE || readDiscontinuity2 <= j4);
        return readDiscontinuity2;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
        this.f6883b.reevaluateBuffer(j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // androidx.media3.exoplayer.source.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long seekToUs(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f6886e = r0
            androidx.media3.exoplayer.source.b$a[] r0 = r5.f6885d
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.b()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            androidx.media3.exoplayer.source.q r0 = r5.f6883b
            long r0 = r0.seekToUs(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.f6887f
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r6 = r5.f6888g
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L34
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L35
        L34:
            r2 = 1
        L35:
            y0.a.g(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.b.seekToUs(long):long");
    }
}
