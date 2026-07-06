package e1;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.o;
import androidx.media3.exoplayer.p;
import androidx.media3.exoplayer.source.r;
import com.badlogic.gdx.graphics.GL20;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import e1.c;
import e1.r3;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import n1.i;
import n1.j;
import v0.b0;
import v0.e0;
import v0.g;
import v0.h0;
import v0.l;
import v0.r;
import v0.v;
import v0.w;
import y0.n0;
import y0.s;

/* loaded from: classes.dex */
public final class q3 implements c, r3.a {
    private boolean A;
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final r3 f8973b;

    /* renamed from: c, reason: collision with root package name */
    private final PlaybackSession f8974c;

    /* renamed from: i, reason: collision with root package name */
    private String f8980i;

    /* renamed from: j, reason: collision with root package name */
    private PlaybackMetrics.Builder f8981j;

    /* renamed from: k, reason: collision with root package name */
    private int f8982k;

    /* renamed from: n, reason: collision with root package name */
    private PlaybackException f8985n;

    /* renamed from: o, reason: collision with root package name */
    private b f8986o;

    /* renamed from: p, reason: collision with root package name */
    private b f8987p;

    /* renamed from: q, reason: collision with root package name */
    private b f8988q;

    /* renamed from: r, reason: collision with root package name */
    private androidx.media3.common.a f8989r;

    /* renamed from: s, reason: collision with root package name */
    private androidx.media3.common.a f8990s;

    /* renamed from: t, reason: collision with root package name */
    private androidx.media3.common.a f8991t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f8992u;

    /* renamed from: v, reason: collision with root package name */
    private int f8993v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f8994w;

    /* renamed from: x, reason: collision with root package name */
    private int f8995x;

    /* renamed from: y, reason: collision with root package name */
    private int f8996y;

    /* renamed from: z, reason: collision with root package name */
    private int f8997z;

    /* renamed from: e, reason: collision with root package name */
    private final b0.c f8976e = new b0.c();

    /* renamed from: f, reason: collision with root package name */
    private final b0.b f8977f = new b0.b();

    /* renamed from: h, reason: collision with root package name */
    private final HashMap f8979h = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap f8978g = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final long f8975d = SystemClock.elapsedRealtime();

    /* renamed from: l, reason: collision with root package name */
    private int f8983l = 0;

    /* renamed from: m, reason: collision with root package name */
    private int f8984m = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f8998b;

        public a(int i4, int i5) {
            this.a = i4;
            this.f8998b = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        public final androidx.media3.common.a a;

        /* renamed from: b, reason: collision with root package name */
        public final int f8999b;

        /* renamed from: c, reason: collision with root package name */
        public final String f9000c;

        public b(androidx.media3.common.a aVar, int i4, String str) {
            this.a = aVar;
            this.f8999b = i4;
            this.f9000c = str;
        }
    }

    private q3(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.f8974c = playbackSession;
        o1 o1Var = new o1();
        this.f8973b = o1Var;
        o1Var.b(this);
    }

    private static int A0(Context context) {
        switch (s.d(context).f()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int B0(r rVar) {
        r.h hVar = rVar.f13986b;
        if (hVar == null) {
            return 0;
        }
        int r0 = n0.r0(hVar.a, hVar.f14071b);
        if (r0 == 0) {
            return 3;
        }
        if (r0 != 1) {
            return r0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int C0(int i4) {
        if (i4 == 1) {
            return 2;
        }
        if (i4 != 2) {
            return i4 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void D0(c.b bVar) {
        for (int i4 = 0; i4 < bVar.d(); i4++) {
            int b2 = bVar.b(i4);
            c.a c2 = bVar.c(b2);
            if (b2 == 0) {
                this.f8973b.c(c2);
            } else if (b2 == 11) {
                this.f8973b.e(c2, this.f8982k);
            } else {
                this.f8973b.f(c2);
            }
        }
    }

    private void E0(long j2) {
        int A0 = A0(this.a);
        if (A0 != this.f8984m) {
            this.f8984m = A0;
            h2.a(this.f8974c, g2.a(f2.a(e2.a(a2.a(), A0), j2 - this.f8975d)));
        }
    }

    private void F0(long j2) {
        PlaybackException playbackException = this.f8985n;
        if (playbackException == null) {
            return;
        }
        a x02 = x0(playbackException, this.a, this.f8993v == 4);
        s2.a(this.f8974c, r2.a(q2.a(p2.a(o2.a(n2.a(w2.a(), j2 - this.f8975d), x02.a), x02.f8998b), playbackException)));
        this.A = true;
        this.f8985n = null;
    }

    private void G0(w wVar, c.b bVar, long j2) {
        if (wVar.s() != 2) {
            this.f8992u = false;
        }
        if (wVar.c() == null) {
            this.f8994w = false;
        } else if (bVar.a(10)) {
            this.f8994w = true;
        }
        int O0 = O0(wVar);
        if (this.f8983l != O0) {
            this.f8983l = O0;
            this.A = true;
            f3.a(this.f8974c, e3.a(d3.a(c3.a(h3.a(), this.f8983l), j2 - this.f8975d)));
        }
    }

    private void H0(w wVar, c.b bVar, long j2) {
        if (bVar.a(2)) {
            e0 e4 = wVar.e();
            boolean b2 = e4.b(2);
            boolean b5 = e4.b(1);
            boolean b6 = e4.b(3);
            if (b2 || b5 || b6) {
                if (!b2) {
                    M0(j2, null, 0);
                }
                if (!b5) {
                    I0(j2, null, 0);
                }
                if (!b6) {
                    K0(j2, null, 0);
                }
            }
        }
        if (r0(this.f8986o)) {
            b bVar2 = this.f8986o;
            androidx.media3.common.a aVar = bVar2.a;
            if (aVar.f5733u != -1) {
                M0(j2, aVar, bVar2.f8999b);
                this.f8986o = null;
            }
        }
        if (r0(this.f8987p)) {
            b bVar3 = this.f8987p;
            I0(j2, bVar3.a, bVar3.f8999b);
            this.f8987p = null;
        }
        if (r0(this.f8988q)) {
            b bVar4 = this.f8988q;
            K0(j2, bVar4.a, bVar4.f8999b);
            this.f8988q = null;
        }
    }

    private void I0(long j2, androidx.media3.common.a aVar, int i4) {
        if (n0.c(this.f8990s, aVar)) {
            return;
        }
        if (this.f8990s == null && i4 == 0) {
            i4 = 1;
        }
        this.f8990s = aVar;
        N0(0, j2, aVar, i4);
    }

    private void J0(w wVar, c.b bVar) {
        DrmInitData v02;
        if (bVar.a(0)) {
            c.a c2 = bVar.c(0);
            if (this.f8981j != null) {
                L0(c2.f8943b, c2.f8945d);
            }
        }
        if (bVar.a(2) && this.f8981j != null && (v02 = v0(wVar.e().a())) != null) {
            j2.a(i2.a(n0.h(this.f8981j)), w0(v02));
        }
        if (bVar.a(1011)) {
            this.f8997z++;
        }
    }

    private void K0(long j2, androidx.media3.common.a aVar, int i4) {
        if (n0.c(this.f8991t, aVar)) {
            return;
        }
        if (this.f8991t == null && i4 == 0) {
            i4 = 1;
        }
        this.f8991t = aVar;
        N0(2, j2, aVar, i4);
    }

    private void L0(b0 b0Var, r.b bVar) {
        int b2;
        PlaybackMetrics.Builder builder = this.f8981j;
        if (bVar == null || (b2 = b0Var.b(bVar.a)) == -1) {
            return;
        }
        b0Var.f(b2, this.f8977f);
        b0Var.n(this.f8977f.f13811c, this.f8976e);
        i3.a(builder, B0(this.f8976e.f13827c));
        b0.c cVar = this.f8976e;
        if (cVar.f13837m != -9223372036854775807L && !cVar.f13835k && !cVar.f13833i && !cVar.f()) {
            j3.a(builder, this.f8976e.d());
        }
        k3.a(builder, this.f8976e.f() ? 2 : 1);
        this.A = true;
    }

    private void M0(long j2, androidx.media3.common.a aVar, int i4) {
        if (n0.c(this.f8989r, aVar)) {
            return;
        }
        if (this.f8989r == null && i4 == 0) {
            i4 = 1;
        }
        this.f8989r = aVar;
        N0(1, j2, aVar, i4);
    }

    private void N0(int i4, long j2, androidx.media3.common.a aVar, int i5) {
        TrackChangeEvent.Builder a3 = n3.a(p1.a(i4), j2 - this.f8975d);
        if (aVar != null) {
            s1.a(a3, 1);
            v1.a(a3, C0(i5));
            String str = aVar.f5725m;
            if (str != null) {
                w1.a(a3, str);
            }
            String str2 = aVar.f5726n;
            if (str2 != null) {
                x1.a(a3, str2);
            }
            String str3 = aVar.f5722j;
            if (str3 != null) {
                y1.a(a3, str3);
            }
            int i6 = aVar.f5721i;
            if (i6 != -1) {
                z1.a(a3, i6);
            }
            int i7 = aVar.f5732t;
            if (i7 != -1) {
                b2.a(a3, i7);
            }
            int i8 = aVar.f5733u;
            if (i8 != -1) {
                c2.a(a3, i8);
            }
            int i9 = aVar.B;
            if (i9 != -1) {
                d2.a(a3, i9);
            }
            int i10 = aVar.C;
            if (i10 != -1) {
                o3.a(a3, i10);
            }
            String str4 = aVar.f5716d;
            if (str4 != null) {
                Pair y02 = y0(str4);
                p3.a(a3, (String) y02.first);
                Object obj = y02.second;
                if (obj != null) {
                    q1.a(a3, (String) obj);
                }
            }
            float f4 = aVar.f5734v;
            if (f4 != -1.0f) {
                r1.a(a3, f4);
            }
        } else {
            s1.a(a3, 0);
        }
        this.A = true;
        u1.a(this.f8974c, t1.a(a3));
    }

    private int O0(w wVar) {
        int s4 = wVar.s();
        if (this.f8992u) {
            return 5;
        }
        if (this.f8994w) {
            return 13;
        }
        if (s4 == 4) {
            return 11;
        }
        if (s4 == 2) {
            int i4 = this.f8983l;
            if (i4 == 0 || i4 == 2 || i4 == 12) {
                return 2;
            }
            if (wVar.l()) {
                return wVar.i() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (s4 == 3) {
            if (wVar.l()) {
                return wVar.i() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (s4 != 1 || this.f8983l == 0) {
            return this.f8983l;
        }
        return 12;
    }

    private boolean r0(b bVar) {
        return bVar != null && bVar.f9000c.equals(this.f8973b.a());
    }

    public static q3 s0(Context context) {
        MediaMetricsManager a3 = l3.a(context.getSystemService("media_metrics"));
        if (a3 == null) {
            return null;
        }
        return new q3(context, m3.a(a3));
    }

    private void t0() {
        PlaybackMetrics.Builder builder = this.f8981j;
        if (builder != null && this.A) {
            t2.a(builder, this.f8997z);
            u2.a(this.f8981j, this.f8995x);
            v2.a(this.f8981j, this.f8996y);
            Long l4 = (Long) this.f8978g.get(this.f8980i);
            x2.a(this.f8981j, l4 == null ? 0L : l4.longValue());
            Long l5 = (Long) this.f8979h.get(this.f8980i);
            y2.a(this.f8981j, l5 == null ? 0L : l5.longValue());
            z2.a(this.f8981j, (l5 == null || l5.longValue() <= 0) ? 0 : 1);
            b3.a(this.f8974c, a3.a(this.f8981j));
        }
        this.f8981j = null;
        this.f8980i = null;
        this.f8997z = 0;
        this.f8995x = 0;
        this.f8996y = 0;
        this.f8989r = null;
        this.f8990s = null;
        this.f8991t = null;
        this.A = false;
    }

    private static int u0(int i4) {
        switch (n0.U(i4)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    private static DrmInitData v0(ImmutableList immutableList) {
        DrmInitData drmInitData;
        UnmodifiableIterator it = immutableList.iterator();
        while (it.hasNext()) {
            e0.a aVar = (e0.a) it.next();
            for (int i4 = 0; i4 < aVar.a; i4++) {
                if (aVar.d(i4) && (drmInitData = aVar.a(i4).f5730r) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int w0(DrmInitData drmInitData) {
        for (int i4 = 0; i4 < drmInitData.f5675e; i4++) {
            UUID uuid = drmInitData.e(i4).f5677c;
            if (uuid.equals(g.f13927d)) {
                return 3;
            }
            if (uuid.equals(g.f13928e)) {
                return 2;
            }
            if (uuid.equals(g.f13926c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a x0(PlaybackException playbackException, Context context, boolean z4) {
        int i4;
        boolean z5;
        if (playbackException.errorCode == 1001) {
            return new a(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z5 = exoPlaybackException.type == 1;
            i4 = exoPlaybackException.rendererFormatSupport;
        } else {
            i4 = 0;
            z5 = false;
        }
        Throwable th = (Throwable) y0.a.e(playbackException.getCause());
        if (!(th instanceof IOException)) {
            if (z5 && (i4 == 0 || i4 == 1)) {
                return new a(35, 0);
            }
            if (z5 && i4 == 3) {
                return new a(15, 0);
            }
            if (z5 && i4 == 2) {
                return new a(23, 0);
            }
            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new a(13, n0.V(((MediaCodecRenderer.DecoderInitializationException) th).diagnosticInfo));
            }
            if (th instanceof MediaCodecDecoderException) {
                return new a(14, ((MediaCodecDecoderException) th).errorCode);
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof AudioSink.InitializationException) {
                return new a(17, ((AudioSink.InitializationException) th).audioTrackState);
            }
            if (th instanceof AudioSink.WriteException) {
                return new a(18, ((AudioSink.WriteException) th).errorCode);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(u0(errorCode), errorCode);
        }
        if (th instanceof HttpDataSource$InvalidResponseCodeException) {
            return new a(5, ((HttpDataSource$InvalidResponseCodeException) th).responseCode);
        }
        if ((th instanceof HttpDataSource$InvalidContentTypeException) || (th instanceof ParserException)) {
            return new a(z4 ? 10 : 11, 0);
        }
        boolean z6 = th instanceof HttpDataSource$HttpDataSourceException;
        if (z6 || (th instanceof UdpDataSource.UdpDataSourceException)) {
            if (s.d(context).f() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            return cause instanceof UnknownHostException ? new a(6, 0) : cause instanceof SocketTimeoutException ? new a(7, 0) : (z6 && ((HttpDataSource$HttpDataSourceException) th).type == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (playbackException.errorCode == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof DrmSession.DrmSessionException)) {
            if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) y0.a.e(th.getCause())).getCause();
            return (n0.a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) y0.a.e(th.getCause());
        int i5 = n0.a;
        if (i5 < 21 || !(th2 instanceof MediaDrm.MediaDrmStateException)) {
            return (i5 < 23 || !(th2 instanceof MediaDrmResetException)) ? th2 instanceof NotProvisionedException ? new a(24, 0) : th2 instanceof DeniedByServerException ? new a(29, 0) : th2 instanceof UnsupportedDrmException ? new a(23, 0) : th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new a(28, 0) : new a(30, 0) : new a(27, 0);
        }
        int V = n0.V(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
        return new a(u0(V), V);
    }

    private static Pair y0(String str) {
        String[] Z0 = n0.Z0(str, "-");
        return Pair.create(Z0[0], Z0.length >= 2 ? Z0[1] : null);
    }

    @Override // e1.c
    public /* synthetic */ void A(c.a aVar, int i4, long j2) {
        e1.b.y(this, aVar, i4, j2);
    }

    @Override // e1.c
    public /* synthetic */ void B(c.a aVar, Metadata metadata) {
        e1.b.H(this, aVar, metadata);
    }

    @Override // e1.c
    public /* synthetic */ void C(c.a aVar, x0.b bVar) {
        e1.b.o(this, aVar, bVar);
    }

    @Override // e1.c
    public /* synthetic */ void D(c.a aVar, w.b bVar) {
        e1.b.m(this, aVar, bVar);
    }

    @Override // e1.c
    public /* synthetic */ void E(c.a aVar, boolean z4) {
        e1.b.A(this, aVar, z4);
    }

    @Override // e1.c
    public /* synthetic */ void F(c.a aVar, int i4, boolean z4) {
        e1.b.q(this, aVar, i4, z4);
    }

    @Override // e1.r3.a
    public void G(c.a aVar, String str) {
    }

    @Override // e1.c
    public void H(c.a aVar, int i4, long j2, long j4) {
        r.b bVar = aVar.f8945d;
        if (bVar != null) {
            String d3 = this.f8973b.d(aVar.f8943b, (r.b) y0.a.e(bVar));
            Long l4 = (Long) this.f8979h.get(d3);
            Long l5 = (Long) this.f8978g.get(d3);
            this.f8979h.put(d3, Long.valueOf((l4 == null ? 0L : l4.longValue()) + j2));
            this.f8978g.put(d3, Long.valueOf((l5 != null ? l5.longValue() : 0L) + i4));
        }
    }

    @Override // e1.c
    public /* synthetic */ void I(c.a aVar, l lVar) {
        e1.b.p(this, aVar, lVar);
    }

    @Override // e1.c
    public /* synthetic */ void J(c.a aVar) {
        e1.b.t(this, aVar);
    }

    @Override // e1.c
    public /* synthetic */ void K(c.a aVar, int i4) {
        e1.b.P(this, aVar, i4);
    }

    @Override // e1.c
    public /* synthetic */ void L(c.a aVar, String str, long j2) {
        e1.b.b(this, aVar, str, j2);
    }

    @Override // e1.c
    public /* synthetic */ void M(c.a aVar, boolean z4) {
        e1.b.z(this, aVar, z4);
    }

    @Override // e1.c
    public /* synthetic */ void N(c.a aVar, androidx.media3.common.a aVar2, p pVar) {
        e1.b.g(this, aVar, aVar2, pVar);
    }

    @Override // e1.r3.a
    public void O(c.a aVar, String str) {
        r.b bVar = aVar.f8945d;
        if (bVar == null || !bVar.b()) {
            t0();
            this.f8980i = str;
            this.f8981j = m2.a(k2.a(l2.a(), "AndroidXMedia3"), "1.4.1");
            L0(aVar.f8943b, aVar.f8945d);
        }
    }

    @Override // e1.c
    public /* synthetic */ void P(c.a aVar, boolean z4, int i4) {
        e1.b.O(this, aVar, z4, i4);
    }

    @Override // e1.c
    public void Q(c.a aVar, PlaybackException playbackException) {
        this.f8985n = playbackException;
    }

    @Override // e1.c
    public /* synthetic */ void R(c.a aVar) {
        e1.b.u(this, aVar);
    }

    @Override // e1.c
    public /* synthetic */ void S(c.a aVar, long j2, int i4) {
        e1.b.b0(this, aVar, j2, i4);
    }

    @Override // e1.c
    public /* synthetic */ void T(c.a aVar, androidx.media3.common.a aVar2, p pVar) {
        e1.b.c0(this, aVar, aVar2, pVar);
    }

    @Override // e1.c
    public /* synthetic */ void U(c.a aVar, i iVar, j jVar) {
        e1.b.C(this, aVar, iVar, jVar);
    }

    @Override // e1.c
    public /* synthetic */ void V(c.a aVar, List list) {
        e1.b.n(this, aVar, list);
    }

    @Override // e1.c
    public /* synthetic */ void W(c.a aVar, boolean z4) {
        e1.b.R(this, aVar, z4);
    }

    @Override // e1.c
    public /* synthetic */ void X(c.a aVar, v vVar) {
        e1.b.J(this, aVar, vVar);
    }

    @Override // e1.c
    public /* synthetic */ void Y(c.a aVar, int i4, int i5, int i6, float f4) {
        e1.b.d0(this, aVar, i4, i5, i6, f4);
    }

    @Override // e1.c
    public /* synthetic */ void Z(c.a aVar, o oVar) {
        e1.b.a0(this, aVar, oVar);
    }

    @Override // e1.c
    public /* synthetic */ void a(c.a aVar, AudioSink.a aVar2) {
        e1.b.j(this, aVar, aVar2);
    }

    @Override // e1.c
    public /* synthetic */ void a0(c.a aVar, long j2) {
        e1.b.h(this, aVar, j2);
    }

    @Override // e1.c
    public /* synthetic */ void b(c.a aVar) {
        e1.b.x(this, aVar);
    }

    @Override // e1.c
    public /* synthetic */ void b0(c.a aVar, int i4) {
        e1.b.T(this, aVar, i4);
    }

    @Override // e1.c
    public /* synthetic */ void c(c.a aVar, int i4) {
        e1.b.L(this, aVar, i4);
    }

    @Override // e1.c
    public void c0(c.a aVar, j jVar) {
        if (aVar.f8945d == null) {
            return;
        }
        b bVar = new b((androidx.media3.common.a) y0.a.e(jVar.f12826c), jVar.f12827d, this.f8973b.d(aVar.f8943b, (r.b) y0.a.e(aVar.f8945d)));
        int i4 = jVar.f12825b;
        if (i4 != 0) {
            if (i4 == 1) {
                this.f8987p = bVar;
                return;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    return;
                }
                this.f8988q = bVar;
                return;
            }
        }
        this.f8986o = bVar;
    }

    @Override // e1.c
    public /* synthetic */ void d(c.a aVar, String str) {
        e1.b.Z(this, aVar, str);
    }

    @Override // e1.c
    public /* synthetic */ void d0(c.a aVar, String str, long j2, long j4) {
        e1.b.c(this, aVar, str, j2, j4);
    }

    @Override // e1.c
    public /* synthetic */ void e(c.a aVar, String str, long j2, long j4) {
        e1.b.Y(this, aVar, str, j2, j4);
    }

    @Override // e1.c
    public void e0(w wVar, c.b bVar) {
        if (bVar.d() == 0) {
            return;
        }
        D0(bVar);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        J0(wVar, bVar);
        F0(elapsedRealtime);
        H0(wVar, bVar, elapsedRealtime);
        E0(elapsedRealtime);
        G0(wVar, bVar, elapsedRealtime);
        if (bVar.a(GL20.GL_FRONT)) {
            this.f8973b.g(bVar.c(GL20.GL_FRONT));
        }
    }

    @Override // e1.c
    public /* synthetic */ void f(c.a aVar) {
        e1.b.N(this, aVar);
    }

    @Override // e1.c
    public /* synthetic */ void f0(c.a aVar, String str, long j2) {
        e1.b.X(this, aVar, str, j2);
    }

    @Override // e1.c
    public /* synthetic */ void g(c.a aVar, Object obj, long j2) {
        e1.b.Q(this, aVar, obj, j2);
    }

    @Override // e1.r3.a
    public void g0(c.a aVar, String str, String str2) {
    }

    @Override // e1.c
    public /* synthetic */ void h(c.a aVar, int i4) {
        e1.b.v(this, aVar, i4);
    }

    @Override // e1.c
    public /* synthetic */ void h0(c.a aVar, float f4) {
        e1.b.e0(this, aVar, f4);
    }

    @Override // e1.c
    public /* synthetic */ void i(c.a aVar, String str) {
        e1.b.d(this, aVar, str);
    }

    @Override // e1.c
    public /* synthetic */ void i0(c.a aVar, o oVar) {
        e1.b.e(this, aVar, oVar);
    }

    @Override // e1.c
    public void j(c.a aVar, w.e eVar, w.e eVar2, int i4) {
        if (i4 == 1) {
            this.f8992u = true;
        }
        this.f8982k = i4;
    }

    @Override // e1.c
    public /* synthetic */ void j0(c.a aVar, Exception exc) {
        e1.b.W(this, aVar, exc);
    }

    @Override // e1.c
    public /* synthetic */ void k(c.a aVar) {
        e1.b.r(this, aVar);
    }

    @Override // e1.c
    public /* synthetic */ void k0(c.a aVar, int i4) {
        e1.b.K(this, aVar, i4);
    }

    @Override // e1.c
    public /* synthetic */ void l(c.a aVar, e0 e0Var) {
        e1.b.U(this, aVar, e0Var);
    }

    @Override // e1.c
    public /* synthetic */ void l0(c.a aVar) {
        e1.b.s(this, aVar);
    }

    @Override // e1.c
    public /* synthetic */ void m(c.a aVar, i iVar, j jVar) {
        e1.b.D(this, aVar, iVar, jVar);
    }

    @Override // e1.c
    public void m0(c.a aVar, h0 h0Var) {
        b bVar = this.f8986o;
        if (bVar != null) {
            androidx.media3.common.a aVar2 = bVar.a;
            if (aVar2.f5733u == -1) {
                this.f8986o = new b(aVar2.a().v0(h0Var.a).Y(h0Var.f13953b).K(), bVar.f8999b, bVar.f9000c);
            }
        }
    }

    @Override // e1.c
    public /* synthetic */ void n(c.a aVar, Exception exc) {
        e1.b.w(this, aVar, exc);
    }

    @Override // e1.c
    public /* synthetic */ void n0(c.a aVar, Exception exc) {
        e1.b.i(this, aVar, exc);
    }

    @Override // e1.c
    public /* synthetic */ void o(c.a aVar, v0.r rVar, int i4) {
        e1.b.F(this, aVar, rVar, i4);
    }

    @Override // e1.c
    public void o0(c.a aVar, i iVar, j jVar, IOException iOException, boolean z4) {
        this.f8993v = jVar.a;
    }

    @Override // e1.c
    public /* synthetic */ void p(c.a aVar, o oVar) {
        e1.b.f(this, aVar, oVar);
    }

    @Override // e1.c
    public /* synthetic */ void p0(c.a aVar, i iVar, j jVar) {
        e1.b.B(this, aVar, iVar, jVar);
    }

    @Override // e1.c
    public /* synthetic */ void q(c.a aVar, int i4, int i5) {
        e1.b.S(this, aVar, i4, i5);
    }

    @Override // e1.c
    public /* synthetic */ void q0(c.a aVar, androidx.media3.common.b bVar) {
        e1.b.G(this, aVar, bVar);
    }

    @Override // e1.c
    public /* synthetic */ void r(c.a aVar, boolean z4) {
        e1.b.E(this, aVar, z4);
    }

    @Override // e1.c
    public /* synthetic */ void s(c.a aVar, AudioSink.a aVar2) {
        e1.b.k(this, aVar, aVar2);
    }

    @Override // e1.c
    public /* synthetic */ void t(c.a aVar, int i4, long j2, long j4) {
        e1.b.l(this, aVar, i4, j2, j4);
    }

    @Override // e1.r3.a
    public void u(c.a aVar, String str, boolean z4) {
        r.b bVar = aVar.f8945d;
        if ((bVar == null || !bVar.b()) && str.equals(this.f8980i)) {
            t0();
        }
        this.f8978g.remove(str);
        this.f8979h.remove(str);
    }

    @Override // e1.c
    public /* synthetic */ void v(c.a aVar, j jVar) {
        e1.b.V(this, aVar, jVar);
    }

    @Override // e1.c
    public /* synthetic */ void w(c.a aVar, boolean z4, int i4) {
        e1.b.I(this, aVar, z4, i4);
    }

    @Override // e1.c
    public /* synthetic */ void x(c.a aVar, Exception exc) {
        e1.b.a(this, aVar, exc);
    }

    @Override // e1.c
    public /* synthetic */ void y(c.a aVar, PlaybackException playbackException) {
        e1.b.M(this, aVar, playbackException);
    }

    @Override // e1.c
    public void z(c.a aVar, o oVar) {
        this.f8995x += oVar.f6713g;
        this.f8996y += oVar.f6711e;
    }

    public LogSessionId z0() {
        return g3.a(this.f8974c);
    }
}
