package androidx.media3.exoplayer.source;

import androidx.media3.datasource.a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.source.s;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.exoplayer.v2;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g0 implements q, Loader.b {

    /* renamed from: b, reason: collision with root package name */
    private final b1.h f6961b;

    /* renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0050a f6962c;

    /* renamed from: d, reason: collision with root package name */
    private final b1.n f6963d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6964e;

    /* renamed from: f, reason: collision with root package name */
    private final s.a f6965f;

    /* renamed from: g, reason: collision with root package name */
    private final n1.y f6966g;

    /* renamed from: i, reason: collision with root package name */
    private final long f6968i;

    /* renamed from: k, reason: collision with root package name */
    final androidx.media3.common.a f6970k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f6971l;

    /* renamed from: m, reason: collision with root package name */
    boolean f6972m;

    /* renamed from: n, reason: collision with root package name */
    byte[] f6973n;

    /* renamed from: o, reason: collision with root package name */
    int f6974o;

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList f6967h = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    final Loader f6969j = new Loader("SingleSampleMediaPeriod");

    /* loaded from: classes.dex */
    private final class b implements n1.t {

        /* renamed from: b, reason: collision with root package name */
        private int f6975b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6976c;

        private b() {
        }

        private void b() {
            if (this.f6976c) {
                return;
            }
            g0.this.f6965f.h(v0.u.i(g0.this.f6970k.f5726n), g0.this.f6970k, 0, null, 0L);
            this.f6976c = true;
        }

        @Override // n1.t
        public void a() {
            g0 g0Var = g0.this;
            if (g0Var.f6971l) {
                return;
            }
            g0Var.f6969j.a();
        }

        public void c() {
            if (this.f6975b == 2) {
                this.f6975b = 1;
            }
        }

        @Override // n1.t
        public int d(long j2) {
            b();
            if (j2 <= 0 || this.f6975b == 2) {
                return 0;
            }
            this.f6975b = 2;
            return 1;
        }

        @Override // n1.t
        public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
            b();
            g0 g0Var = g0.this;
            boolean z4 = g0Var.f6972m;
            if (z4 && g0Var.f6973n == null) {
                this.f6975b = 2;
            }
            int i5 = this.f6975b;
            if (i5 == 2) {
                decoderInputBuffer.f(4);
                return -4;
            }
            if ((i4 & 2) != 0 || i5 == 0) {
                n1Var.f6694b = g0Var.f6970k;
                this.f6975b = 1;
                return -5;
            }
            if (!z4) {
                return -3;
            }
            y0.a.e(g0Var.f6973n);
            decoderInputBuffer.f(1);
            decoderInputBuffer.f6055g = 0L;
            if ((i4 & 4) == 0) {
                decoderInputBuffer.p(g0.this.f6974o);
                ByteBuffer byteBuffer = decoderInputBuffer.f6053e;
                g0 g0Var2 = g0.this;
                byteBuffer.put(g0Var2.f6973n, 0, g0Var2.f6974o);
            }
            if ((i4 & 1) == 0) {
                this.f6975b = 2;
            }
            return -4;
        }

        @Override // n1.t
        public boolean isReady() {
            return g0.this.f6972m;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c implements Loader.e {
        public final long a = n1.i.a();

        /* renamed from: b, reason: collision with root package name */
        public final b1.h f6978b;

        /* renamed from: c, reason: collision with root package name */
        private final b1.l f6979c;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f6980d;

        public c(b1.h hVar, androidx.media3.datasource.a aVar) {
            this.f6978b = hVar;
            this.f6979c = new b1.l(aVar);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void b() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void load() {
            this.f6979c.n();
            try {
                this.f6979c.open(this.f6978b);
                int i4 = 0;
                while (i4 != -1) {
                    int k4 = (int) this.f6979c.k();
                    byte[] bArr = this.f6980d;
                    if (bArr == null) {
                        this.f6980d = new byte[1024];
                    } else if (k4 == bArr.length) {
                        this.f6980d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    b1.l lVar = this.f6979c;
                    byte[] bArr2 = this.f6980d;
                    i4 = lVar.read(bArr2, k4, bArr2.length - k4);
                }
                b1.g.a(this.f6979c);
            } catch (Throwable th) {
                b1.g.a(this.f6979c);
                throw th;
            }
        }
    }

    public g0(b1.h hVar, a.InterfaceC0050a interfaceC0050a, b1.n nVar, androidx.media3.common.a aVar, long j2, androidx.media3.exoplayer.upstream.b bVar, s.a aVar2, boolean z4) {
        this.f6961b = hVar;
        this.f6962c = interfaceC0050a;
        this.f6963d = nVar;
        this.f6970k = aVar;
        this.f6968i = j2;
        this.f6964e = bVar;
        this.f6965f = aVar2;
        this.f6971l = z4;
        this.f6966g = new n1.y(new v0.c0(aVar));
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        if (this.f6972m || this.f6969j.j() || this.f6969j.i()) {
            return false;
        }
        androidx.media3.datasource.a createDataSource = this.f6962c.createDataSource();
        b1.n nVar = this.f6963d;
        if (nVar != null) {
            createDataSource.addTransferListener(nVar);
        }
        c cVar = new c(this.f6961b, createDataSource);
        this.f6965f.z(new n1.i(cVar.a, this.f6961b, this.f6969j.n(cVar, this, this.f6964e.b(1))), 1, -1, this.f6970k, 0, null, 0L, this.f6968i);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        return j2;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void l(c cVar, long j2, long j4, boolean z4) {
        b1.l lVar = cVar.f6979c;
        n1.i iVar = new n1.i(cVar.a, cVar.f6978b, lVar.l(), lVar.m(), j2, j4, lVar.k());
        this.f6964e.c(cVar.a);
        this.f6965f.q(iVar, 1, -1, null, 0, null, 0L, this.f6968i);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void k(c cVar, long j2, long j4) {
        this.f6974o = (int) cVar.f6979c.k();
        this.f6973n = (byte[]) y0.a.e(cVar.f6980d);
        this.f6972m = true;
        b1.l lVar = cVar.f6979c;
        n1.i iVar = new n1.i(cVar.a, cVar.f6978b, lVar.l(), lVar.m(), j2, j4, this.f6974o);
        this.f6964e.c(cVar.a);
        this.f6965f.t(iVar, 1, -1, this.f6970k, 0, null, 0L, this.f6968i);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(q1.y[] yVarArr, boolean[] zArr, n1.t[] tVarArr, boolean[] zArr2, long j2) {
        for (int i4 = 0; i4 < yVarArr.length; i4++) {
            n1.t tVar = tVarArr[i4];
            if (tVar != null && (yVarArr[i4] == null || !zArr[i4])) {
                this.f6967h.remove(tVar);
                tVarArr[i4] = null;
            }
            if (tVarArr[i4] == null && yVarArr[i4] != null) {
                b bVar = new b();
                this.f6967h.add(bVar);
                tVarArr[i4] = bVar;
                zArr2[i4] = true;
            }
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        return this.f6972m ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        return (this.f6972m || this.f6969j.j()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public n1.y getTrackGroups() {
        return this.f6966g;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Loader.c f(c cVar, long j2, long j4, IOException iOException, int i4) {
        Loader.c h4;
        b1.l lVar = cVar.f6979c;
        n1.i iVar = new n1.i(cVar.a, cVar.f6978b, lVar.l(), lVar.m(), j2, j4, lVar.k());
        long a3 = this.f6964e.a(new b.c(iVar, new n1.j(1, -1, this.f6970k, 0, null, 0L, n0.j1(this.f6968i)), iOException, i4));
        boolean z4 = a3 == -9223372036854775807L || i4 >= this.f6964e.b(1);
        if (this.f6971l && z4) {
            y0.n.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f6972m = true;
            h4 = Loader.f7116f;
        } else {
            h4 = a3 != -9223372036854775807L ? Loader.h(false, a3) : Loader.f7117g;
        }
        Loader.c cVar2 = h4;
        boolean c2 = cVar2.c();
        this.f6965f.v(iVar, 1, -1, this.f6970k, 0, null, 0L, this.f6968i, iOException, !c2);
        if (!c2) {
            this.f6964e.c(cVar.a);
        }
        return cVar2;
    }

    public void i() {
        this.f6969j.l();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return this.f6969j.j();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        aVar.d(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long seekToUs(long j2) {
        for (int i4 = 0; i4 < this.f6967h.size(); i4++) {
            ((b) this.f6967h.get(i4)).c();
        }
        return j2;
    }
}
