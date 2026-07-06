package j1;

import android.graphics.Bitmap;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.n;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.r2;
import j1.c;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import y0.h0;

/* loaded from: classes.dex */
public class f extends n {
    private int A;
    private int B;
    private androidx.media3.common.a C;
    private c D;
    private DecoderInputBuffer E;
    private d F;
    private Bitmap G;
    private boolean H;
    private b I;
    private b J;
    private int K;

    /* renamed from: s, reason: collision with root package name */
    private final c.a f12523s;

    /* renamed from: t, reason: collision with root package name */
    private final DecoderInputBuffer f12524t;

    /* renamed from: u, reason: collision with root package name */
    private final ArrayDeque f12525u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f12526v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f12527w;

    /* renamed from: x, reason: collision with root package name */
    private a f12528x;

    /* renamed from: y, reason: collision with root package name */
    private long f12529y;

    /* renamed from: z, reason: collision with root package name */
    private long f12530z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: c, reason: collision with root package name */
        public static final a f12531c = new a(-9223372036854775807L, -9223372036854775807L);
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f12532b;

        public a(long j2, long j4) {
            this.a = j2;
            this.f12532b = j4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final long f12533b;

        /* renamed from: c, reason: collision with root package name */
        private Bitmap f12534c;

        public b(int i4, long j2) {
            this.a = i4;
            this.f12533b = j2;
        }

        public long a() {
            return this.f12533b;
        }

        public Bitmap b() {
            return this.f12534c;
        }

        public int c() {
            return this.a;
        }

        public boolean d() {
            return this.f12534c != null;
        }

        public void e(Bitmap bitmap) {
            this.f12534c = bitmap;
        }
    }

    public f(c.a aVar, d dVar) {
        super(4);
        this.f12523s = aVar;
        this.F = e0(dVar);
        this.f12524t = DecoderInputBuffer.s();
        this.f12528x = a.f12531c;
        this.f12525u = new ArrayDeque();
        this.f12530z = -9223372036854775807L;
        this.f12529y = -9223372036854775807L;
        this.A = 0;
        this.B = 1;
    }

    private boolean a0(androidx.media3.common.a aVar) {
        int a3 = this.f12523s.a(aVar);
        return a3 == r2.a(4) || a3 == r2.a(3);
    }

    private Bitmap b0(int i4) {
        y0.a.i(this.G);
        int width = this.G.getWidth() / ((androidx.media3.common.a) y0.a.i(this.C)).I;
        int height = this.G.getHeight() / ((androidx.media3.common.a) y0.a.i(this.C)).J;
        int i5 = this.C.I;
        return Bitmap.createBitmap(this.G, (i4 % i5) * width, (i4 / i5) * height, width, height);
    }

    private boolean c0(long j2, long j4) {
        if (this.G != null && this.I == null) {
            return false;
        }
        if (this.B == 0 && getState() != 2) {
            return false;
        }
        if (this.G == null) {
            y0.a.i(this.D);
            e a3 = this.D.a();
            if (a3 == null) {
                return false;
            }
            if (((e) y0.a.i(a3)).j()) {
                if (this.A == 3) {
                    l0();
                    y0.a.i(this.C);
                    f0();
                } else {
                    ((e) y0.a.i(a3)).o();
                    if (this.f12525u.isEmpty()) {
                        this.f12527w = true;
                    }
                }
                return false;
            }
            y0.a.j(a3.f12522f, "Non-EOS buffer came back from the decoder without bitmap.");
            this.G = a3.f12522f;
            ((e) y0.a.i(a3)).o();
        }
        if (!this.H || this.G == null || this.I == null) {
            return false;
        }
        y0.a.i(this.C);
        androidx.media3.common.a aVar = this.C;
        int i4 = aVar.I;
        boolean z4 = ((i4 == 1 && aVar.J == 1) || i4 == -1 || aVar.J == -1) ? false : true;
        if (!this.I.d()) {
            b bVar = this.I;
            bVar.e(z4 ? b0(bVar.c()) : (Bitmap) y0.a.i(this.G));
        }
        if (!k0(j2, j4, (Bitmap) y0.a.i(this.I.b()), this.I.a())) {
            return false;
        }
        j0(((b) y0.a.i(this.I)).a());
        this.B = 3;
        if (!z4 || ((b) y0.a.i(this.I)).c() == (((androidx.media3.common.a) y0.a.i(this.C)).J * ((androidx.media3.common.a) y0.a.i(this.C)).I) - 1) {
            this.G = null;
        }
        this.I = this.J;
        this.J = null;
        return true;
    }

    private boolean d0(long j2) {
        if (this.H && this.I != null) {
            return false;
        }
        n1 G = G();
        c cVar = this.D;
        if (cVar == null || this.A == 3 || this.f12526v) {
            return false;
        }
        if (this.E == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) cVar.e();
            this.E = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.A == 2) {
            y0.a.i(this.E);
            this.E.n(4);
            ((c) y0.a.i(this.D)).f(this.E);
            this.E = null;
            this.A = 3;
            return false;
        }
        int X = X(G, this.E, 0);
        if (X == -5) {
            this.C = (androidx.media3.common.a) y0.a.i(G.f6694b);
            this.A = 2;
            return true;
        }
        if (X != -4) {
            if (X == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.E.q();
        boolean z4 = ((ByteBuffer) y0.a.i(this.E.f6053e)).remaining() > 0 || ((DecoderInputBuffer) y0.a.i(this.E)).j();
        if (z4) {
            ((c) y0.a.i(this.D)).f((DecoderInputBuffer) y0.a.i(this.E));
            this.K = 0;
        }
        i0(j2, (DecoderInputBuffer) y0.a.i(this.E));
        if (((DecoderInputBuffer) y0.a.i(this.E)).j()) {
            this.f12526v = true;
            this.E = null;
            return false;
        }
        this.f12530z = Math.max(this.f12530z, ((DecoderInputBuffer) y0.a.i(this.E)).f6055g);
        if (z4) {
            this.E = null;
        } else {
            ((DecoderInputBuffer) y0.a.i(this.E)).g();
        }
        return !this.H;
    }

    private static d e0(d dVar) {
        return dVar == null ? d.a : dVar;
    }

    private void f0() {
        if (!a0(this.C)) {
            throw C(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.C, 4005);
        }
        c cVar = this.D;
        if (cVar != null) {
            cVar.release();
        }
        this.D = this.f12523s.b();
    }

    private boolean g0(b bVar) {
        return ((androidx.media3.common.a) y0.a.i(this.C)).I == -1 || this.C.J == -1 || bVar.c() == (((androidx.media3.common.a) y0.a.i(this.C)).J * this.C.I) - 1;
    }

    private void h0(int i4) {
        this.B = Math.min(this.B, i4);
    }

    private void i0(long j2, DecoderInputBuffer decoderInputBuffer) {
        boolean z4 = true;
        if (decoderInputBuffer.j()) {
            this.H = true;
            return;
        }
        b bVar = new b(this.K, decoderInputBuffer.f6055g);
        this.J = bVar;
        this.K++;
        if (!this.H) {
            long a3 = bVar.a();
            boolean z5 = a3 - 30000 <= j2 && j2 <= 30000 + a3;
            b bVar2 = this.I;
            boolean z6 = bVar2 != null && bVar2.a() <= j2 && j2 < a3;
            boolean g02 = g0((b) y0.a.i(this.J));
            if (!z5 && !z6 && !g02) {
                z4 = false;
            }
            this.H = z4;
            if (z6 && !z5) {
                return;
            }
        }
        this.I = this.J;
        this.J = null;
    }

    private void j0(long j2) {
        this.f12529y = j2;
        while (!this.f12525u.isEmpty() && j2 >= ((a) this.f12525u.peek()).a) {
            this.f12528x = (a) this.f12525u.removeFirst();
        }
    }

    private void l0() {
        this.E = null;
        this.A = 0;
        this.f12530z = -9223372036854775807L;
        c cVar = this.D;
        if (cVar != null) {
            cVar.release();
            this.D = null;
        }
    }

    private void m0(d dVar) {
        this.F = e0(dVar);
    }

    private boolean n0() {
        boolean z4 = getState() == 2;
        int i4 = this.B;
        if (i4 == 0) {
            return z4;
        }
        if (i4 == 1) {
            return true;
        }
        if (i4 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.n
    protected void M() {
        this.C = null;
        this.f12528x = a.f12531c;
        this.f12525u.clear();
        l0();
        this.F.a();
    }

    @Override // androidx.media3.exoplayer.n
    protected void N(boolean z4, boolean z5) {
        this.B = z5 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.n
    protected void P(long j2, boolean z4) {
        h0(1);
        this.f12527w = false;
        this.f12526v = false;
        this.G = null;
        this.I = null;
        this.J = null;
        this.H = false;
        this.E = null;
        c cVar = this.D;
        if (cVar != null) {
            cVar.flush();
        }
        this.f12525u.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void Q() {
        l0();
    }

    @Override // androidx.media3.exoplayer.n
    protected void S() {
        l0();
        h0(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r2 >= r5) goto L14;
     */
    @Override // androidx.media3.exoplayer.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void V(androidx.media3.common.a[] r5, long r6, long r8, androidx.media3.exoplayer.source.r.b r10) {
        /*
            r4 = this;
            super.V(r5, r6, r8, r10)
            j1.f$a r5 = r4.f12528x
            long r5 = r5.f12532b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L36
            java.util.ArrayDeque r5 = r4.f12525u
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L29
            long r5 = r4.f12530z
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L36
            long r2 = r4.f12529y
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L29
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            goto L36
        L29:
            java.util.ArrayDeque r5 = r4.f12525u
            j1.f$a r6 = new j1.f$a
            long r0 = r4.f12530z
            r6.<init>(r0, r8)
            r5.add(r6)
            goto L3d
        L36:
            j1.f$a r5 = new j1.f$a
            r5.<init>(r0, r8)
            r4.f12528x = r5
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.f.V(androidx.media3.common.a[], long, long, androidx.media3.exoplayer.source.r$b):void");
    }

    @Override // androidx.media3.exoplayer.s2
    public int a(androidx.media3.common.a aVar) {
        return this.f12523s.a(aVar);
    }

    @Override // androidx.media3.exoplayer.q2
    public void e(long j2, long j4) {
        if (this.f12527w) {
            return;
        }
        if (this.C == null) {
            n1 G = G();
            this.f12524t.g();
            int X = X(G, this.f12524t, 2);
            if (X != -5) {
                if (X == -4) {
                    y0.a.g(this.f12524t.j());
                    this.f12526v = true;
                    this.f12527w = true;
                    return;
                }
                return;
            }
            this.C = (androidx.media3.common.a) y0.a.i(G.f6694b);
            f0();
        }
        try {
            h0.a("drainAndFeedDecoder");
            do {
            } while (c0(j2, j4));
            do {
            } while (d0(j2));
            h0.b();
        } catch (ImageDecoderException e4) {
            throw C(e4, null, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.q2, androidx.media3.exoplayer.s2
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.n2.b
    public void handleMessage(int i4, Object obj) {
        if (i4 != 15) {
            super.handleMessage(i4, obj);
        } else {
            m0(obj instanceof d ? (d) obj : null);
        }
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isEnded() {
        return this.f12527w;
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isReady() {
        int i4 = this.B;
        return i4 == 3 || (i4 == 0 && this.H);
    }

    protected boolean k0(long j2, long j4, Bitmap bitmap, long j5) {
        long j6 = j5 - j2;
        if (!n0() && j6 >= 30000) {
            return false;
        }
        this.F.b(j5 - this.f12528x.f12532b, bitmap);
        return true;
    }
}
