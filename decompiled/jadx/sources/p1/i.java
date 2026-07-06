package p1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.n;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.r2;
import androidx.media3.exoplayer.source.r;
import androidx.media3.extractor.text.SubtitleDecoderException;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.Objects;
import p2.l;
import p2.o;
import p2.p;
import v0.u;
import y0.n0;

/* loaded from: classes.dex */
public final class i extends n implements Handler.Callback {
    private p A;
    private p B;
    private int C;
    private final Handler D;
    private final h E;
    private final n1 F;
    private boolean G;
    private boolean H;
    private androidx.media3.common.a I;
    private long J;
    private long K;
    private long L;
    private boolean M;

    /* renamed from: s, reason: collision with root package name */
    private final p2.b f13081s;

    /* renamed from: t, reason: collision with root package name */
    private final DecoderInputBuffer f13082t;

    /* renamed from: u, reason: collision with root package name */
    private a f13083u;

    /* renamed from: v, reason: collision with root package name */
    private final g f13084v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f13085w;

    /* renamed from: x, reason: collision with root package name */
    private int f13086x;

    /* renamed from: y, reason: collision with root package name */
    private l f13087y;

    /* renamed from: z, reason: collision with root package name */
    private o f13088z;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.a);
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.E = (h) y0.a.e(hVar);
        this.D = looper == null ? null : n0.y(looper, this);
        this.f13084v = gVar;
        this.f13081s = new p2.b();
        this.f13082t = new DecoderInputBuffer(1);
        this.F = new n1();
        this.L = -9223372036854775807L;
        this.J = -9223372036854775807L;
        this.K = -9223372036854775807L;
        this.M = false;
    }

    private void a0() {
        y0.a.h(this.M || Objects.equals(this.I.f5726n, "application/cea-608") || Objects.equals(this.I.f5726n, "application/x-mp4-cea-608") || Objects.equals(this.I.f5726n, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.I.f5726n + " samples (expected application/x-media3-cues).");
    }

    private void b0() {
        q0(new x0.b(ImmutableList.of(), e0(this.K)));
    }

    private long c0(long j2) {
        int a = this.A.a(j2);
        if (a == 0 || this.A.e() == 0) {
            return this.A.f8880c;
        }
        if (a != -1) {
            return this.A.c(a - 1);
        }
        return this.A.c(r2.e() - 1);
    }

    private long d0() {
        if (this.C == -1) {
            return Long.MAX_VALUE;
        }
        y0.a.e(this.A);
        if (this.C >= this.A.e()) {
            return Long.MAX_VALUE;
        }
        return this.A.c(this.C);
    }

    private long e0(long j2) {
        y0.a.g(j2 != -9223372036854775807L);
        y0.a.g(this.J != -9223372036854775807L);
        return j2 - this.J;
    }

    private void f0(SubtitleDecoderException subtitleDecoderException) {
        y0.n.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.I, subtitleDecoderException);
        b0();
        o0();
    }

    private void g0() {
        this.f13085w = true;
        l b2 = this.f13084v.b((androidx.media3.common.a) y0.a.e(this.I));
        this.f13087y = b2;
        b2.d(I());
    }

    private void h0(x0.b bVar) {
        this.E.onCues(bVar.a);
        this.E.u(bVar);
    }

    private static boolean i0(androidx.media3.common.a aVar) {
        return Objects.equals(aVar.f5726n, "application/x-media3-cues");
    }

    private boolean j0(long j2) {
        if (this.G || X(this.F, this.f13082t, 0) != -4) {
            return false;
        }
        if (this.f13082t.j()) {
            this.G = true;
            return false;
        }
        this.f13082t.q();
        ByteBuffer byteBuffer = (ByteBuffer) y0.a.e(this.f13082t.f6053e);
        p2.e a = this.f13081s.a(this.f13082t.f6055g, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f13082t.g();
        return this.f13083u.a(a, j2);
    }

    private void k0() {
        this.f13088z = null;
        this.C = -1;
        p pVar = this.A;
        if (pVar != null) {
            pVar.o();
            this.A = null;
        }
        p pVar2 = this.B;
        if (pVar2 != null) {
            pVar2.o();
            this.B = null;
        }
    }

    private void l0() {
        k0();
        ((l) y0.a.e(this.f13087y)).release();
        this.f13087y = null;
        this.f13086x = 0;
    }

    private void m0(long j2) {
        boolean j02 = j0(j2);
        long d3 = this.f13083u.d(this.K);
        if (d3 == Long.MIN_VALUE && this.G && !j02) {
            this.H = true;
        }
        if (d3 != Long.MIN_VALUE && d3 <= j2) {
            j02 = true;
        }
        if (j02) {
            ImmutableList b2 = this.f13083u.b(j2);
            long c2 = this.f13083u.c(j2);
            q0(new x0.b(b2, e0(c2)));
            this.f13083u.e(c2);
        }
        this.K = j2;
    }

    private void n0(long j2) {
        boolean z4;
        this.K = j2;
        if (this.B == null) {
            ((l) y0.a.e(this.f13087y)).b(j2);
            try {
                this.B = (p) ((l) y0.a.e(this.f13087y)).a();
            } catch (SubtitleDecoderException e4) {
                f0(e4);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.A != null) {
            long d02 = d0();
            z4 = false;
            while (d02 <= j2) {
                this.C++;
                d02 = d0();
                z4 = true;
            }
        } else {
            z4 = false;
        }
        p pVar = this.B;
        if (pVar != null) {
            if (pVar.j()) {
                if (!z4 && d0() == Long.MAX_VALUE) {
                    if (this.f13086x == 2) {
                        o0();
                    } else {
                        k0();
                        this.H = true;
                    }
                }
            } else if (pVar.f8880c <= j2) {
                p pVar2 = this.A;
                if (pVar2 != null) {
                    pVar2.o();
                }
                this.C = pVar.a(j2);
                this.A = pVar;
                this.B = null;
                z4 = true;
            }
        }
        if (z4) {
            y0.a.e(this.A);
            q0(new x0.b(this.A.b(j2), e0(c0(j2))));
        }
        if (this.f13086x == 2) {
            return;
        }
        while (!this.G) {
            try {
                o oVar = this.f13088z;
                if (oVar == null) {
                    oVar = (o) ((l) y0.a.e(this.f13087y)).e();
                    if (oVar == null) {
                        return;
                    } else {
                        this.f13088z = oVar;
                    }
                }
                if (this.f13086x == 1) {
                    oVar.n(4);
                    ((l) y0.a.e(this.f13087y)).c(oVar);
                    this.f13088z = null;
                    this.f13086x = 2;
                    return;
                }
                int X = X(this.F, oVar, 0);
                if (X == -4) {
                    if (oVar.j()) {
                        this.G = true;
                        this.f13085w = false;
                    } else {
                        androidx.media3.common.a aVar = this.F.f6694b;
                        if (aVar == null) {
                            return;
                        }
                        oVar.f13099k = aVar.f5731s;
                        oVar.q();
                        this.f13085w &= !oVar.l();
                    }
                    if (!this.f13085w) {
                        ((l) y0.a.e(this.f13087y)).c(oVar);
                        this.f13088z = null;
                    }
                } else if (X == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e5) {
                f0(e5);
                return;
            }
        }
    }

    private void o0() {
        l0();
        g0();
    }

    private void q0(x0.b bVar) {
        Handler handler = this.D;
        if (handler != null) {
            handler.obtainMessage(1, bVar).sendToTarget();
        } else {
            h0(bVar);
        }
    }

    @Override // androidx.media3.exoplayer.n
    protected void M() {
        this.I = null;
        this.L = -9223372036854775807L;
        b0();
        this.J = -9223372036854775807L;
        this.K = -9223372036854775807L;
        if (this.f13087y != null) {
            l0();
        }
    }

    @Override // androidx.media3.exoplayer.n
    protected void P(long j2, boolean z4) {
        this.K = j2;
        a aVar = this.f13083u;
        if (aVar != null) {
            aVar.clear();
        }
        b0();
        this.G = false;
        this.H = false;
        this.L = -9223372036854775807L;
        androidx.media3.common.a aVar2 = this.I;
        if (aVar2 == null || i0(aVar2)) {
            return;
        }
        if (this.f13086x != 0) {
            o0();
            return;
        }
        k0();
        l lVar = (l) y0.a.e(this.f13087y);
        lVar.flush();
        lVar.d(I());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void V(androidx.media3.common.a[] aVarArr, long j2, long j4, r.b bVar) {
        this.J = j4;
        androidx.media3.common.a aVar = aVarArr[0];
        this.I = aVar;
        if (i0(aVar)) {
            this.f13083u = this.I.H == 1 ? new e() : new f();
            return;
        }
        a0();
        if (this.f13087y != null) {
            this.f13086x = 1;
        } else {
            g0();
        }
    }

    @Override // androidx.media3.exoplayer.s2
    public int a(androidx.media3.common.a aVar) {
        if (i0(aVar) || this.f13084v.a(aVar)) {
            return r2.a(aVar.K == 0 ? 4 : 2);
        }
        return u.p(aVar.f5726n) ? r2.a(1) : r2.a(0);
    }

    @Override // androidx.media3.exoplayer.q2
    public void e(long j2, long j4) {
        if (n()) {
            long j5 = this.L;
            if (j5 != -9223372036854775807L && j2 >= j5) {
                k0();
                this.H = true;
            }
        }
        if (this.H) {
            return;
        }
        if (i0((androidx.media3.common.a) y0.a.e(this.I))) {
            y0.a.e(this.f13083u);
            m0(j2);
        } else {
            a0();
            n0(j2);
        }
    }

    @Override // androidx.media3.exoplayer.q2, androidx.media3.exoplayer.s2
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        h0((x0.b) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isEnded() {
        return this.H;
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isReady() {
        return true;
    }

    public void p0(long j2) {
        y0.a.g(n());
        this.L = j2;
    }
}
