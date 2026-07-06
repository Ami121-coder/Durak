package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.r;
import java.io.IOException;
import java.util.ArrayList;
import v0.b0;
import y0.n0;

/* loaded from: classes.dex */
public final class ClippingMediaSource extends k0 {

    /* renamed from: m, reason: collision with root package name */
    private final long f6803m;

    /* renamed from: n, reason: collision with root package name */
    private final long f6804n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f6805o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f6806p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f6807q;

    /* renamed from: r, reason: collision with root package name */
    private final ArrayList f6808r;

    /* renamed from: s, reason: collision with root package name */
    private final b0.c f6809s;

    /* renamed from: t, reason: collision with root package name */
    private a f6810t;

    /* renamed from: u, reason: collision with root package name */
    private IllegalClippingException f6811u;

    /* renamed from: v, reason: collision with root package name */
    private long f6812v;

    /* renamed from: w, reason: collision with root package name */
    private long f6813w;

    /* loaded from: classes.dex */
    public static final class IllegalClippingException extends IOException {
        public final int reason;

        public IllegalClippingException(int i4) {
            super("Illegal clipping: " + a(i4));
            this.reason = i4;
        }

        private static String a(int i4) {
            return i4 != 0 ? i4 != 1 ? i4 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a extends m {

        /* renamed from: f, reason: collision with root package name */
        private final long f6814f;

        /* renamed from: g, reason: collision with root package name */
        private final long f6815g;

        /* renamed from: h, reason: collision with root package name */
        private final long f6816h;

        /* renamed from: i, reason: collision with root package name */
        private final boolean f6817i;

        public a(v0.b0 b0Var, long j2, long j4) {
            super(b0Var);
            boolean z4 = false;
            if (b0Var.i() != 1) {
                throw new IllegalClippingException(0);
            }
            b0.c n4 = b0Var.n(0, new b0.c());
            long max = Math.max(0L, j2);
            if (!n4.f13835k && max != 0 && !n4.f13832h) {
                throw new IllegalClippingException(1);
            }
            long max2 = j4 == Long.MIN_VALUE ? n4.f13837m : Math.max(0L, j4);
            long j5 = n4.f13837m;
            if (j5 != -9223372036854775807L) {
                max2 = max2 > j5 ? j5 : max2;
                if (max > max2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f6814f = max;
            this.f6815g = max2;
            this.f6816h = max2 == -9223372036854775807L ? -9223372036854775807L : max2 - max;
            if (n4.f13833i && (max2 == -9223372036854775807L || (j5 != -9223372036854775807L && max2 == j5))) {
                z4 = true;
            }
            this.f6817i = z4;
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.b g(int i4, b0.b bVar, boolean z4) {
            this.f7032e.g(0, bVar, z4);
            long n4 = bVar.n() - this.f6814f;
            long j2 = this.f6816h;
            return bVar.s(bVar.a, bVar.f13810b, 0, j2 == -9223372036854775807L ? -9223372036854775807L : j2 - n4, n4);
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.c o(int i4, b0.c cVar, long j2) {
            this.f7032e.o(0, cVar, 0L);
            long j4 = cVar.f13840p;
            long j5 = this.f6814f;
            cVar.f13840p = j4 + j5;
            cVar.f13837m = this.f6816h;
            cVar.f13833i = this.f6817i;
            long j6 = cVar.f13836l;
            if (j6 != -9223372036854775807L) {
                long max = Math.max(j6, j5);
                cVar.f13836l = max;
                long j7 = this.f6815g;
                if (j7 != -9223372036854775807L) {
                    max = Math.min(max, j7);
                }
                cVar.f13836l = max - this.f6814f;
            }
            long j12 = n0.j1(this.f6814f);
            long j8 = cVar.f13829e;
            if (j8 != -9223372036854775807L) {
                cVar.f13829e = j8 + j12;
            }
            long j9 = cVar.f13830f;
            if (j9 != -9223372036854775807L) {
                cVar.f13830f = j9 + j12;
            }
            return cVar;
        }
    }

    public ClippingMediaSource(r rVar, long j2, long j4, boolean z4, boolean z5, boolean z6) {
        super((r) y0.a.e(rVar));
        y0.a.a(j2 >= 0);
        this.f6803m = j2;
        this.f6804n = j4;
        this.f6805o = z4;
        this.f6806p = z5;
        this.f6807q = z6;
        this.f6808r = new ArrayList();
        this.f6809s = new b0.c();
    }

    private void S(v0.b0 b0Var) {
        long j2;
        long j4;
        b0Var.n(0, this.f6809s);
        long e4 = this.f6809s.e();
        if (this.f6810t == null || this.f6808r.isEmpty() || this.f6806p) {
            long j5 = this.f6803m;
            long j6 = this.f6804n;
            if (this.f6807q) {
                long c2 = this.f6809s.c();
                j5 += c2;
                j6 += c2;
            }
            this.f6812v = e4 + j5;
            this.f6813w = this.f6804n != Long.MIN_VALUE ? e4 + j6 : Long.MIN_VALUE;
            int size = this.f6808r.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((b) this.f6808r.get(i4)).l(this.f6812v, this.f6813w);
            }
            j2 = j5;
            j4 = j6;
        } else {
            long j7 = this.f6812v - e4;
            j4 = this.f6804n != Long.MIN_VALUE ? this.f6813w - e4 : Long.MIN_VALUE;
            j2 = j7;
        }
        try {
            a aVar = new a(b0Var, j2, j4);
            this.f6810t = aVar;
            z(aVar);
        } catch (IllegalClippingException e5) {
            this.f6811u = e5;
            for (int i5 = 0; i5 < this.f6808r.size(); i5++) {
                ((b) this.f6808r.get(i5)).i(this.f6811u);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public void A() {
        super.A();
        this.f6811u = null;
        this.f6810t = null;
    }

    @Override // androidx.media3.exoplayer.source.k0
    protected void P(v0.b0 b0Var) {
        if (this.f6811u != null) {
            return;
        }
        S(b0Var);
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, r1.b bVar2, long j2) {
        b bVar3 = new b(this.f7029k.d(bVar, bVar2, j2), this.f6805o, this.f6812v, this.f6813w);
        this.f6808r.add(bVar3);
        return bVar3;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        y0.a.g(this.f6808r.remove(qVar));
        this.f7029k.h(((b) qVar).f6883b);
        if (!this.f6808r.isEmpty() || this.f6806p) {
            return;
        }
        S(((a) y0.a.e(this.f6810t)).f7032e);
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.r
    public void m() {
        IllegalClippingException illegalClippingException = this.f6811u;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.m();
    }
}
