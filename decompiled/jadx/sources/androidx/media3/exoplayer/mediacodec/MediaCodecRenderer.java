package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.h;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.q2;
import e1.s3;
import f1.d0;
import f1.n0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import v1.k0;
import y0.f0;
import y0.h0;

/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends androidx.media3.exoplayer.n {
    private static final byte[] H0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private final MediaCodec.BufferInfo A;
    private boolean A0;
    private final ArrayDeque B;
    private boolean B0;
    private final n0 C;
    private ExoPlaybackException C0;
    private androidx.media3.common.a D;
    protected androidx.media3.exoplayer.o D0;
    private androidx.media3.common.a E;
    private e E0;
    private DrmSession F;
    private long F0;
    private DrmSession G;
    private boolean G0;
    private q2.a H;
    private MediaCrypto I;
    private long J;
    private float K;
    private float L;
    private h M;
    private androidx.media3.common.a N;
    private MediaFormat O;
    private boolean P;
    private float Q;
    private ArrayDeque R;
    private DecoderInitializationException S;
    private j T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f6576a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f6577b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f6578c0;

    /* renamed from: d0, reason: collision with root package name */
    private boolean f6579d0;

    /* renamed from: e0, reason: collision with root package name */
    private boolean f6580e0;

    /* renamed from: f0, reason: collision with root package name */
    private boolean f6581f0;

    /* renamed from: g0, reason: collision with root package name */
    private long f6582g0;

    /* renamed from: h0, reason: collision with root package name */
    private int f6583h0;

    /* renamed from: i0, reason: collision with root package name */
    private int f6584i0;

    /* renamed from: j0, reason: collision with root package name */
    private ByteBuffer f6585j0;

    /* renamed from: k0, reason: collision with root package name */
    private boolean f6586k0;

    /* renamed from: l0, reason: collision with root package name */
    private boolean f6587l0;

    /* renamed from: m0, reason: collision with root package name */
    private boolean f6588m0;

    /* renamed from: n0, reason: collision with root package name */
    private boolean f6589n0;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f6590o0;

    /* renamed from: p0, reason: collision with root package name */
    private boolean f6591p0;

    /* renamed from: q0, reason: collision with root package name */
    private int f6592q0;
    private int r0;

    /* renamed from: s, reason: collision with root package name */
    private final h.b f6593s;

    /* renamed from: s0, reason: collision with root package name */
    private int f6594s0;

    /* renamed from: t, reason: collision with root package name */
    private final l f6595t;

    /* renamed from: t0, reason: collision with root package name */
    private boolean f6596t0;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f6597u;

    /* renamed from: u0, reason: collision with root package name */
    private boolean f6598u0;

    /* renamed from: v, reason: collision with root package name */
    private final float f6599v;

    /* renamed from: v0, reason: collision with root package name */
    private boolean f6600v0;

    /* renamed from: w, reason: collision with root package name */
    private final DecoderInputBuffer f6601w;

    /* renamed from: w0, reason: collision with root package name */
    private long f6602w0;

    /* renamed from: x, reason: collision with root package name */
    private final DecoderInputBuffer f6603x;

    /* renamed from: x0, reason: collision with root package name */
    private long f6604x0;

    /* renamed from: y, reason: collision with root package name */
    private final DecoderInputBuffer f6605y;

    /* renamed from: y0, reason: collision with root package name */
    private boolean f6606y0;

    /* renamed from: z, reason: collision with root package name */
    private final f f6607z;

    /* renamed from: z0, reason: collision with root package name */
    private boolean f6608z0;

    /* loaded from: classes.dex */
    public static class DecoderInitializationException extends Exception {
        public final j codecInfo;
        public final String diagnosticInfo;
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(androidx.media3.common.a aVar, Throwable th, boolean z4, int i4) {
            this("Decoder init failed: [" + i4 + "], " + aVar, th, aVar.f5726n, z4, null, b(i4), null);
        }

        public DecoderInitializationException(androidx.media3.common.a aVar, Throwable th, boolean z4, j jVar) {
            this("Decoder init failed: " + jVar.a + ", " + aVar, th, aVar.f5726n, z4, jVar, y0.n0.a >= 21 ? d(th) : null, null);
        }

        private DecoderInitializationException(String str, Throwable th, String str2, boolean z4, j jVar, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z4;
            this.codecInfo = jVar;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }

        private static String b(int i4) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i4 < 0 ? "neg_" : "") + Math.abs(i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DecoderInitializationException c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, decoderInitializationException);
        }

        private static String d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        public static boolean a(h hVar, d dVar) {
            return hVar.d(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        public static void a(h.a aVar, s3 s3Var) {
            LogSessionId logSessionId;
            LogSessionId a = s3Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (d0.a(a, logSessionId)) {
                return;
            }
            aVar.f6657b.setString("log-session-id", k1.j.a(a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class d implements h.c {
        private d() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.c
        public void a() {
            if (MediaCodecRenderer.this.H != null) {
                MediaCodecRenderer.this.H.b();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.c
        public void b() {
            if (MediaCodecRenderer.this.H != null) {
                MediaCodecRenderer.this.H.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: e, reason: collision with root package name */
        public static final e f6609e = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6610b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6611c;

        /* renamed from: d, reason: collision with root package name */
        public final f0 f6612d = new f0();

        public e(long j2, long j4, long j5) {
            this.a = j2;
            this.f6610b = j4;
            this.f6611c = j5;
        }
    }

    public MediaCodecRenderer(int i4, h.b bVar, l lVar, boolean z4, float f4) {
        super(i4);
        this.f6593s = bVar;
        this.f6595t = (l) y0.a.e(lVar);
        this.f6597u = z4;
        this.f6599v = f4;
        this.f6601w = DecoderInputBuffer.s();
        this.f6603x = new DecoderInputBuffer(0);
        this.f6605y = new DecoderInputBuffer(2);
        f fVar = new f();
        this.f6607z = fVar;
        this.A = new MediaCodec.BufferInfo();
        this.K = 1.0f;
        this.L = 1.0f;
        this.J = -9223372036854775807L;
        this.B = new ArrayDeque();
        this.E0 = e.f6609e;
        fVar.p(0);
        fVar.f6053e.order(ByteOrder.nativeOrder());
        this.C = new n0();
        this.Q = -1.0f;
        this.U = 0;
        this.f6592q0 = 0;
        this.f6583h0 = -1;
        this.f6584i0 = -1;
        this.f6582g0 = -9223372036854775807L;
        this.f6602w0 = -9223372036854775807L;
        this.f6604x0 = -9223372036854775807L;
        this.F0 = -9223372036854775807L;
        this.r0 = 0;
        this.f6594s0 = 0;
        this.D0 = new androidx.media3.exoplayer.o();
    }

    private boolean A1(long j2) {
        return this.J == -9223372036854775807L || E().elapsedRealtime() - j2 < this.J;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean F1(androidx.media3.common.a aVar) {
        int i4 = aVar.K;
        return i4 == 0 || i4 == 2;
    }

    private boolean G1(androidx.media3.common.a aVar) {
        if (y0.n0.a >= 23 && this.M != null && this.f6594s0 != 3 && getState() != 0) {
            float C0 = C0(this.L, (androidx.media3.common.a) y0.a.e(aVar), K());
            float f4 = this.Q;
            if (f4 == C0) {
                return true;
            }
            if (C0 == -1.0f) {
                p0();
                return false;
            }
            if (f4 == -1.0f && C0 <= this.f6599v) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", C0);
            ((h) y0.a.e(this.M)).c(bundle);
            this.Q = C0;
        }
        return true;
    }

    private void H1() {
        d1.b c2 = ((DrmSession) y0.a.e(this.G)).c();
        if (c2 instanceof i1.q) {
            try {
                ((MediaCrypto) y0.a.e(this.I)).setMediaDrmSession(((i1.q) c2).f9477b);
            } catch (MediaCryptoException e4) {
                throw C(e4, this.D, 6006);
            }
        }
        v1(this.G);
        this.r0 = 0;
        this.f6594s0 = 0;
    }

    private boolean N0() {
        return this.f6584i0 >= 0;
    }

    private boolean O0() {
        if (!this.f6607z.z()) {
            return true;
        }
        long I = I();
        return U0(I, this.f6607z.x()) == U0(I, this.f6605y.f6055g);
    }

    private void P0(androidx.media3.common.a aVar) {
        n0();
        String str = aVar.f5726n;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f6607z.A(32);
        } else {
            this.f6607z.A(1);
        }
        this.f6588m0 = true;
    }

    private void Q0(j jVar, MediaCrypto mediaCrypto) {
        androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(this.D);
        String str = jVar.a;
        int i4 = y0.n0.a;
        float C0 = i4 < 23 ? -1.0f : C0(this.L, aVar, K());
        float f4 = C0 > this.f6599v ? C0 : -1.0f;
        j1(aVar);
        long elapsedRealtime = E().elapsedRealtime();
        h.a H02 = H0(jVar, aVar, mediaCrypto, f4);
        if (i4 >= 31) {
            c.a(H02, J());
        }
        try {
            h0.a("createCodec:" + str);
            h a3 = this.f6593s.a(H02);
            this.M = a3;
            this.f6581f0 = i4 >= 21 && b.a(a3, new d());
            h0.b();
            long elapsedRealtime2 = E().elapsedRealtime();
            if (!jVar.m(aVar)) {
                y0.n.h("MediaCodecRenderer", y0.n0.F("Format exceeds selected codec's capabilities [%s, %s]", new Object[]{androidx.media3.common.a.g(aVar), str}));
            }
            this.T = jVar;
            this.Q = f4;
            this.N = aVar;
            this.U = e0(str);
            this.V = f0(str, (androidx.media3.common.a) y0.a.e(this.N));
            this.W = k0(str);
            this.X = l0(str);
            this.Y = h0(str);
            this.Z = i0(str);
            this.f6576a0 = g0(str);
            this.f6577b0 = false;
            this.f6580e0 = j0(jVar) || B0();
            if (((h) y0.a.e(this.M)).i()) {
                this.f6591p0 = true;
                this.f6592q0 = 1;
                this.f6578c0 = this.U != 0;
            }
            if (getState() == 2) {
                this.f6582g0 = E().elapsedRealtime() + 1000;
            }
            this.D0.a++;
            b1(str, H02, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Throwable th) {
            h0.b();
            throw th;
        }
    }

    private boolean R0() {
        y0.a.g(this.I == null);
        DrmSession drmSession = this.F;
        d1.b c2 = drmSession.c();
        if (i1.q.f9476d && (c2 instanceof i1.q)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) y0.a.e(drmSession.getError());
                throw C(drmSessionException, this.D, drmSessionException.errorCode);
            }
            if (state != 4) {
                return false;
            }
        }
        if (c2 == null) {
            return drmSession.getError() != null;
        }
        if (c2 instanceof i1.q) {
            i1.q qVar = (i1.q) c2;
            try {
                this.I = new MediaCrypto(qVar.a, qVar.f9477b);
            } catch (MediaCryptoException e4) {
                throw C(e4, this.D, 6006);
            }
        }
        return true;
    }

    private boolean U0(long j2, long j4) {
        androidx.media3.common.a aVar;
        return j4 < j2 && !((aVar = this.E) != null && Objects.equals(aVar.f5726n, "audio/opus") && k0.g(j2, j4));
    }

    private static boolean V0(IllegalStateException illegalStateException) {
        if (y0.n0.a >= 21 && W0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private static boolean W0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean X0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    private void Z0(MediaCrypto mediaCrypto, boolean z4) {
        androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(this.D);
        if (this.R == null) {
            try {
                List x02 = x0(z4);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.R = arrayDeque;
                if (this.f6597u) {
                    arrayDeque.addAll(x02);
                } else if (!x02.isEmpty()) {
                    this.R.add((j) x02.get(0));
                }
                this.S = null;
            } catch (MediaCodecUtil.DecoderQueryException e4) {
                throw new DecoderInitializationException(aVar, e4, z4, -49998);
            }
        }
        if (this.R.isEmpty()) {
            throw new DecoderInitializationException(aVar, (Throwable) null, z4, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) y0.a.e(this.R);
        while (this.M == null) {
            j jVar = (j) y0.a.e((j) arrayDeque2.peekFirst());
            if (!B1(jVar)) {
                return;
            }
            try {
                Q0(jVar, mediaCrypto);
            } catch (Exception e5) {
                y0.n.i("MediaCodecRenderer", "Failed to initialize decoder: " + jVar, e5);
                arrayDeque2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(aVar, e5, z4, jVar);
                a1(decoderInitializationException);
                if (this.S == null) {
                    this.S = decoderInitializationException;
                } else {
                    this.S = this.S.c(decoderInitializationException);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.S;
                }
            }
        }
        this.R = null;
    }

    private void b0() {
        y0.a.g(!this.f6606y0);
        n1 G = G();
        this.f6605y.g();
        do {
            this.f6605y.g();
            int X = X(G, this.f6605y, 0);
            if (X == -5) {
                d1(G);
                return;
            }
            if (X == -4) {
                if (!this.f6605y.j()) {
                    this.f6602w0 = Math.max(this.f6602w0, this.f6605y.f6055g);
                    if (h() || this.f6603x.m()) {
                        this.f6604x0 = this.f6602w0;
                    }
                    if (this.A0) {
                        androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(this.D);
                        this.E = aVar;
                        if (Objects.equals(aVar.f5726n, "audio/opus") && !this.E.f5729q.isEmpty()) {
                            this.E = ((androidx.media3.common.a) y0.a.e(this.E)).a().V(k0.f((byte[]) this.E.f5729q.get(0))).K();
                        }
                        e1(this.E, null);
                        this.A0 = false;
                    }
                    this.f6605y.q();
                    androidx.media3.common.a aVar2 = this.E;
                    if (aVar2 != null && Objects.equals(aVar2.f5726n, "audio/opus")) {
                        if (this.f6605y.i()) {
                            DecoderInputBuffer decoderInputBuffer = this.f6605y;
                            decoderInputBuffer.f6051c = this.E;
                            M0(decoderInputBuffer);
                        }
                        if (k0.g(I(), this.f6605y.f6055g)) {
                            this.C.a(this.f6605y, ((androidx.media3.common.a) y0.a.e(this.E)).f5729q);
                        }
                    }
                    if (!O0()) {
                        break;
                    }
                } else {
                    this.f6606y0 = true;
                    this.f6604x0 = this.f6602w0;
                    return;
                }
            } else {
                if (X != -3) {
                    throw new IllegalStateException();
                }
                if (h()) {
                    this.f6604x0 = this.f6602w0;
                    return;
                }
                return;
            }
        } while (this.f6607z.u(this.f6605y));
        this.f6589n0 = true;
    }

    private boolean c0(long j2, long j4) {
        boolean z4;
        y0.a.g(!this.f6608z0);
        if (this.f6607z.z()) {
            f fVar = this.f6607z;
            if (!l1(j2, j4, null, fVar.f6053e, this.f6584i0, 0, fVar.y(), this.f6607z.w(), U0(I(), this.f6607z.x()), this.f6607z.j(), (androidx.media3.common.a) y0.a.e(this.E))) {
                return false;
            }
            g1(this.f6607z.x());
            this.f6607z.g();
            z4 = false;
        } else {
            z4 = false;
        }
        if (this.f6606y0) {
            this.f6608z0 = true;
            return z4;
        }
        if (this.f6589n0) {
            y0.a.g(this.f6607z.u(this.f6605y));
            this.f6589n0 = z4;
        }
        if (this.f6590o0) {
            if (this.f6607z.z()) {
                return true;
            }
            n0();
            this.f6590o0 = z4;
            Y0();
            if (!this.f6588m0) {
                return z4;
            }
        }
        b0();
        if (this.f6607z.z()) {
            this.f6607z.q();
        }
        if (this.f6607z.z() || this.f6606y0 || this.f6590o0) {
            return true;
        }
        return z4;
    }

    private int e0(String str) {
        int i4 = y0.n0.a;
        if (i4 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = y0.n0.d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i4 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = y0.n0.b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private static boolean f0(String str, androidx.media3.common.a aVar) {
        return y0.n0.a < 21 && aVar.f5729q.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean g0(String str) {
        if (y0.n0.a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(y0.n0.c)) {
            String str2 = y0.n0.b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    private static boolean h0(String str) {
        int i4 = y0.n0.a;
        if (i4 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i4 == 19) {
                String str2 = y0.n0.b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    private static boolean i0(String str) {
        return y0.n0.a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean j0(j jVar) {
        String str = jVar.a;
        int i4 = y0.n0.a;
        return (i4 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i4 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(y0.n0.c) && "AFTS".equals(y0.n0.d) && jVar.f6667g);
    }

    private static boolean k0(String str) {
        return y0.n0.a == 19 && y0.n0.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str));
    }

    private void k1() {
        int i4 = this.f6594s0;
        if (i4 == 1) {
            u0();
            return;
        }
        if (i4 == 2) {
            u0();
            H1();
        } else if (i4 == 3) {
            o1();
        } else {
            this.f6608z0 = true;
            q1();
        }
    }

    private static boolean l0(String str) {
        return y0.n0.a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void m1() {
        this.f6600v0 = true;
        MediaFormat f4 = ((h) y0.a.e(this.M)).f();
        if (this.U != 0 && f4.getInteger("width") == 32 && f4.getInteger("height") == 32) {
            this.f6579d0 = true;
            return;
        }
        if (this.f6577b0) {
            f4.setInteger("channel-count", 1);
        }
        this.O = f4;
        this.P = true;
    }

    private void n0() {
        this.f6590o0 = false;
        this.f6607z.g();
        this.f6605y.g();
        this.f6589n0 = false;
        this.f6588m0 = false;
        this.C.d();
    }

    private boolean n1(int i4) {
        n1 G = G();
        this.f6601w.g();
        int X = X(G, this.f6601w, i4 | 4);
        if (X == -5) {
            d1(G);
            return true;
        }
        if (X != -4 || !this.f6601w.j()) {
            return false;
        }
        this.f6606y0 = true;
        k1();
        return false;
    }

    private boolean o0() {
        if (this.f6596t0) {
            this.r0 = 1;
            if (this.W || this.Y) {
                this.f6594s0 = 3;
                return false;
            }
            this.f6594s0 = 1;
        }
        return true;
    }

    private void o1() {
        p1();
        Y0();
    }

    private void p0() {
        if (!this.f6596t0) {
            o1();
        } else {
            this.r0 = 1;
            this.f6594s0 = 3;
        }
    }

    private boolean q0() {
        if (this.f6596t0) {
            this.r0 = 1;
            if (this.W || this.Y) {
                this.f6594s0 = 3;
                return false;
            }
            this.f6594s0 = 2;
        } else {
            H1();
        }
        return true;
    }

    private boolean r0(long j2, long j4) {
        boolean z4;
        boolean l12;
        ByteBuffer byteBuffer;
        int i4;
        MediaCodec.BufferInfo bufferInfo;
        int l4;
        h hVar = (h) y0.a.e(this.M);
        if (!N0()) {
            if (this.Z && this.f6598u0) {
                try {
                    l4 = hVar.l(this.A);
                } catch (IllegalStateException unused) {
                    k1();
                    if (this.f6608z0) {
                        p1();
                    }
                    return false;
                }
            } else {
                l4 = hVar.l(this.A);
            }
            if (l4 < 0) {
                if (l4 == -2) {
                    m1();
                    return true;
                }
                if (this.f6580e0 && (this.f6606y0 || this.r0 == 2)) {
                    k1();
                }
                return false;
            }
            if (this.f6579d0) {
                this.f6579d0 = false;
                hVar.m(l4, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo2 = this.A;
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                k1();
                return false;
            }
            this.f6584i0 = l4;
            ByteBuffer n4 = hVar.n(l4);
            this.f6585j0 = n4;
            if (n4 != null) {
                n4.position(this.A.offset);
                ByteBuffer byteBuffer2 = this.f6585j0;
                MediaCodec.BufferInfo bufferInfo3 = this.A;
                byteBuffer2.limit(bufferInfo3.offset + bufferInfo3.size);
            }
            if (this.f6576a0) {
                MediaCodec.BufferInfo bufferInfo4 = this.A;
                if (bufferInfo4.presentationTimeUs == 0 && (bufferInfo4.flags & 4) != 0 && this.f6602w0 != -9223372036854775807L) {
                    bufferInfo4.presentationTimeUs = this.f6604x0;
                }
            }
            this.f6586k0 = this.A.presentationTimeUs < I();
            long j5 = this.f6604x0;
            this.f6587l0 = j5 != -9223372036854775807L && j5 <= this.A.presentationTimeUs;
            I1(this.A.presentationTimeUs);
        }
        if (this.Z && this.f6598u0) {
            try {
                byteBuffer = this.f6585j0;
                i4 = this.f6584i0;
                bufferInfo = this.A;
                z4 = false;
            } catch (IllegalStateException unused2) {
                z4 = false;
            }
            try {
                l12 = l1(j2, j4, hVar, byteBuffer, i4, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f6586k0, this.f6587l0, (androidx.media3.common.a) y0.a.e(this.E));
            } catch (IllegalStateException unused3) {
                k1();
                if (this.f6608z0) {
                    p1();
                }
                return z4;
            }
        } else {
            z4 = false;
            ByteBuffer byteBuffer3 = this.f6585j0;
            int i5 = this.f6584i0;
            MediaCodec.BufferInfo bufferInfo5 = this.A;
            l12 = l1(j2, j4, hVar, byteBuffer3, i5, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f6586k0, this.f6587l0, (androidx.media3.common.a) y0.a.e(this.E));
        }
        if (l12) {
            g1(this.A.presentationTimeUs);
            boolean z5 = (this.A.flags & 4) != 0 ? true : z4;
            u1();
            if (!z5) {
                return true;
            }
            k1();
        }
        return z4;
    }

    private boolean s0(j jVar, androidx.media3.common.a aVar, DrmSession drmSession, DrmSession drmSession2) {
        d1.b c2;
        d1.b c4;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (c2 = drmSession2.c()) != null && (c4 = drmSession.c()) != null && c2.getClass().equals(c4.getClass())) {
            if (!(c2 instanceof i1.q)) {
                return false;
            }
            if (!drmSession2.a().equals(drmSession.a()) || y0.n0.a < 23) {
                return true;
            }
            UUID uuid = v0.g.f13928e;
            if (!uuid.equals(drmSession.a()) && !uuid.equals(drmSession2.a())) {
                return !jVar.f6667g && drmSession2.g((String) y0.a.e(aVar.f5726n));
            }
        }
        return true;
    }

    private boolean t0() {
        int i4;
        if (this.M == null || (i4 = this.r0) == 2 || this.f6606y0) {
            return false;
        }
        if (i4 == 0 && C1()) {
            p0();
        }
        h hVar = (h) y0.a.e(this.M);
        if (this.f6583h0 < 0) {
            int k4 = hVar.k();
            this.f6583h0 = k4;
            if (k4 < 0) {
                return false;
            }
            this.f6603x.f6053e = hVar.g(k4);
            this.f6603x.g();
        }
        if (this.r0 == 1) {
            if (!this.f6580e0) {
                this.f6598u0 = true;
                hVar.b(this.f6583h0, 0, 0, 0L, 4);
                t1();
            }
            this.r0 = 2;
            return false;
        }
        if (this.f6578c0) {
            this.f6578c0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) y0.a.e(this.f6603x.f6053e);
            byte[] bArr = H0;
            byteBuffer.put(bArr);
            hVar.b(this.f6583h0, 0, bArr.length, 0L, 0);
            t1();
            this.f6596t0 = true;
            return true;
        }
        if (this.f6592q0 == 1) {
            for (int i5 = 0; i5 < ((androidx.media3.common.a) y0.a.e(this.N)).f5729q.size(); i5++) {
                ((ByteBuffer) y0.a.e(this.f6603x.f6053e)).put((byte[]) this.N.f5729q.get(i5));
            }
            this.f6592q0 = 2;
        }
        int position = ((ByteBuffer) y0.a.e(this.f6603x.f6053e)).position();
        n1 G = G();
        try {
            int X = X(G, this.f6603x, 0);
            if (X == -3) {
                if (h()) {
                    this.f6604x0 = this.f6602w0;
                }
                return false;
            }
            if (X == -5) {
                if (this.f6592q0 == 2) {
                    this.f6603x.g();
                    this.f6592q0 = 1;
                }
                d1(G);
                return true;
            }
            if (this.f6603x.j()) {
                this.f6604x0 = this.f6602w0;
                if (this.f6592q0 == 2) {
                    this.f6603x.g();
                    this.f6592q0 = 1;
                }
                this.f6606y0 = true;
                if (!this.f6596t0) {
                    k1();
                    return false;
                }
                try {
                    if (!this.f6580e0) {
                        this.f6598u0 = true;
                        hVar.b(this.f6583h0, 0, 0, 0L, 4);
                        t1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e4) {
                    throw C(e4, this.D, y0.n0.U(e4.getErrorCode()));
                }
            }
            if (!this.f6596t0 && !this.f6603x.l()) {
                this.f6603x.g();
                if (this.f6592q0 == 2) {
                    this.f6592q0 = 1;
                }
                return true;
            }
            boolean r4 = this.f6603x.r();
            if (r4) {
                this.f6603x.f6052d.b(position);
            }
            if (this.V && !r4) {
                z0.a.b((ByteBuffer) y0.a.e(this.f6603x.f6053e));
                if (((ByteBuffer) y0.a.e(this.f6603x.f6053e)).position() == 0) {
                    return true;
                }
                this.V = false;
            }
            long j2 = this.f6603x.f6055g;
            if (this.A0) {
                if (this.B.isEmpty()) {
                    this.E0.f6612d.a(j2, (androidx.media3.common.a) y0.a.e(this.D));
                } else {
                    ((e) this.B.peekLast()).f6612d.a(j2, (androidx.media3.common.a) y0.a.e(this.D));
                }
                this.A0 = false;
            }
            this.f6602w0 = Math.max(this.f6602w0, j2);
            if (h() || this.f6603x.m()) {
                this.f6604x0 = this.f6602w0;
            }
            this.f6603x.q();
            if (this.f6603x.i()) {
                M0(this.f6603x);
            }
            i1(this.f6603x);
            int z02 = z0(this.f6603x);
            try {
                if (r4) {
                    ((h) y0.a.e(hVar)).a(this.f6583h0, 0, this.f6603x.f6052d, j2, z02);
                } else {
                    ((h) y0.a.e(hVar)).b(this.f6583h0, 0, ((ByteBuffer) y0.a.e(this.f6603x.f6053e)).limit(), j2, z02);
                }
                t1();
                this.f6596t0 = true;
                this.f6592q0 = 0;
                this.D0.f6709c++;
                return true;
            } catch (MediaCodec.CryptoException e5) {
                throw C(e5, this.D, y0.n0.U(e5.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e6) {
            a1(e6);
            n1(0);
            u0();
            return true;
        }
    }

    private void t1() {
        this.f6583h0 = -1;
        this.f6603x.f6053e = null;
    }

    private void u0() {
        try {
            ((h) y0.a.i(this.M)).flush();
        } finally {
            r1();
        }
    }

    private void u1() {
        this.f6584i0 = -1;
        this.f6585j0 = null;
    }

    private void v1(DrmSession drmSession) {
        i1.d.a(this.F, drmSession);
        this.F = drmSession;
    }

    private void w1(e eVar) {
        this.E0 = eVar;
        long j2 = eVar.f6611c;
        if (j2 != -9223372036854775807L) {
            this.G0 = true;
            f1(j2);
        }
    }

    private List x0(boolean z4) {
        androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(this.D);
        List E0 = E0(this.f6595t, aVar, z4);
        if (E0.isEmpty() && z4) {
            E0 = E0(this.f6595t, aVar, false);
            if (!E0.isEmpty()) {
                y0.n.h("MediaCodecRenderer", "Drm session requires secure decoder for " + aVar.f5726n + ", but no secure decoder available. Trying to proceed with " + E0 + ".");
            }
        }
        return E0;
    }

    private void z1(DrmSession drmSession) {
        i1.d.a(this.G, drmSession);
        this.G = drmSession;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final j A0() {
        return this.T;
    }

    protected boolean B0() {
        return false;
    }

    protected boolean B1(j jVar) {
        return true;
    }

    protected abstract float C0(float f4, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr);

    protected boolean C1() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MediaFormat D0() {
        return this.O;
    }

    protected boolean D1(androidx.media3.common.a aVar) {
        return false;
    }

    protected abstract List E0(l lVar, androidx.media3.common.a aVar, boolean z4);

    protected abstract int E1(l lVar, androidx.media3.common.a aVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public long F0(boolean z4, long j2, long j4) {
        return super.p(j2, j4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long G0() {
        return this.f6604x0;
    }

    protected abstract h.a H0(j jVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f4);

    /* JADX INFO: Access modifiers changed from: protected */
    public final long I0() {
        return this.E0.f6611c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void I1(long j2) {
        androidx.media3.common.a aVar = (androidx.media3.common.a) this.E0.f6612d.j(j2);
        if (aVar == null && this.G0 && this.O != null) {
            aVar = (androidx.media3.common.a) this.E0.f6612d.i();
        }
        if (aVar != null) {
            this.E = aVar;
        } else if (!this.P || this.E == null) {
            return;
        }
        e1((androidx.media3.common.a) y0.a.e(this.E), this.O);
        this.P = false;
        this.G0 = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long J0() {
        return this.E0.f6610b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float K0() {
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final q2.a L0() {
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void M() {
        this.D = null;
        w1(e.f6609e);
        this.B.clear();
        w0();
    }

    protected abstract void M0(DecoderInputBuffer decoderInputBuffer);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void N(boolean z4, boolean z5) {
        this.D0 = new androidx.media3.exoplayer.o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void P(long j2, boolean z4) {
        this.f6606y0 = false;
        this.f6608z0 = false;
        this.B0 = false;
        if (this.f6588m0) {
            this.f6607z.g();
            this.f6605y.g();
            this.f6589n0 = false;
            this.C.d();
        } else {
            v0();
        }
        if (this.E0.f6612d.l() > 0) {
            this.A0 = true;
        }
        this.E0.f6612d.c();
        this.B.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void S() {
        try {
            n0();
            p1();
        } finally {
            z1(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean S0() {
        return this.f6588m0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void T() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean T0(androidx.media3.common.a aVar) {
        return this.G == null && D1(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void U() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r5 >= r1) goto L13;
     */
    @Override // androidx.media3.exoplayer.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void V(androidx.media3.common.a[] r13, long r14, long r16, androidx.media3.exoplayer.source.r.b r18) {
        /*
            r12 = this;
            r0 = r12
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e r1 = r0.E0
            long r1 = r1.f6611c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L20
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e r1 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.w1(r1)
            goto L65
        L20:
            java.util.ArrayDeque r1 = r0.B
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L55
            long r1 = r0.f6602w0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L38
            long r5 = r0.F0
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L55
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 < 0) goto L55
        L38:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e r1 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.w1(r1)
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e r1 = r0.E0
            long r1 = r1.f6611c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L65
            r12.h1()
            goto L65
        L55:
            java.util.ArrayDeque r1 = r0.B
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e r9 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$e
            long r3 = r0.f6602w0
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.V(androidx.media3.common.a[], long, long, androidx.media3.exoplayer.source.r$b):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Y0() {
        androidx.media3.common.a aVar;
        if (this.M != null || this.f6588m0 || (aVar = this.D) == null) {
            return;
        }
        if (T0(aVar)) {
            P0(aVar);
            return;
        }
        v1(this.G);
        if (this.F == null || R0()) {
            try {
                DrmSession drmSession = this.F;
                Z0(this.I, drmSession != null && drmSession.g((String) y0.a.i(aVar.f5726n)));
            } catch (DecoderInitializationException e4) {
                throw C(e4, aVar, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.I;
        if (mediaCrypto == null || this.M != null) {
            return;
        }
        mediaCrypto.release();
        this.I = null;
    }

    @Override // androidx.media3.exoplayer.s2
    public final int a(androidx.media3.common.a aVar) {
        try {
            return E1(this.f6595t, aVar);
        } catch (MediaCodecUtil.DecoderQueryException e4) {
            throw C(e4, aVar, 4002);
        }
    }

    protected abstract void a1(Exception exc);

    protected abstract void b1(String str, h.a aVar, long j2, long j4);

    protected abstract void c1(String str);

    protected abstract androidx.media3.exoplayer.p d0(j jVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a9, code lost:
    
        if (q0() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00dc, code lost:
    
        if (q0() == false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.media3.exoplayer.p d1(androidx.media3.exoplayer.n1 r12) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.d1(androidx.media3.exoplayer.n1):androidx.media3.exoplayer.p");
    }

    @Override // androidx.media3.exoplayer.q2
    public void e(long j2, long j4) {
        boolean z4 = false;
        if (this.B0) {
            this.B0 = false;
            k1();
        }
        ExoPlaybackException exoPlaybackException = this.C0;
        if (exoPlaybackException != null) {
            this.C0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f6608z0) {
                q1();
                return;
            }
            if (this.D != null || n1(2)) {
                Y0();
                if (this.f6588m0) {
                    h0.a("bypassRender");
                    do {
                    } while (c0(j2, j4));
                    h0.b();
                } else if (this.M != null) {
                    long elapsedRealtime = E().elapsedRealtime();
                    h0.a("drainAndFeed");
                    while (r0(j2, j4) && A1(elapsedRealtime)) {
                    }
                    while (t0() && A1(elapsedRealtime)) {
                    }
                    h0.b();
                } else {
                    this.D0.f6710d += Z(j2);
                    n1(1);
                }
                this.D0.c();
            }
        } catch (IllegalStateException e4) {
            if (!V0(e4)) {
                throw e4;
            }
            a1(e4);
            if (y0.n0.a >= 21 && X0(e4)) {
                z4 = true;
            }
            if (z4) {
                p1();
            }
            MediaCodecDecoderException m02 = m0(e4, A0());
            throw D(m02, this.D, z4, m02.errorCode == 1101 ? 4006 : 4003);
        }
    }

    protected abstract void e1(androidx.media3.common.a aVar, MediaFormat mediaFormat);

    protected void f1(long j2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g1(long j2) {
        this.F0 = j2;
        while (!this.B.isEmpty() && j2 >= ((e) this.B.peek()).a) {
            w1((e) y0.a.e((e) this.B.poll()));
            h1();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h1() {
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.n2.b
    public void handleMessage(int i4, Object obj) {
        if (i4 == 11) {
            this.H = (q2.a) obj;
        } else {
            super.handleMessage(i4, obj);
        }
    }

    protected void i1(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isEnded() {
        return this.f6608z0;
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isReady() {
        return this.D != null && (L() || N0() || (this.f6582g0 != -9223372036854775807L && E().elapsedRealtime() < this.f6582g0));
    }

    protected void j1(androidx.media3.common.a aVar) {
    }

    protected abstract boolean l1(long j2, long j4, h hVar, ByteBuffer byteBuffer, int i4, int i5, int i6, long j5, boolean z4, boolean z5, androidx.media3.common.a aVar);

    protected MediaCodecDecoderException m0(Throwable th, j jVar) {
        return new MediaCodecDecoderException(th, jVar);
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.q2
    public final long p(long j2, long j4) {
        return F0(this.f6581f0, j2, j4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public void p1() {
        try {
            h hVar = this.M;
            if (hVar != null) {
                hVar.release();
                this.D0.f6708b++;
                c1(((j) y0.a.e(this.T)).a);
            }
            this.M = null;
            try {
                MediaCrypto mediaCrypto = this.I;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.M = null;
            try {
                MediaCrypto mediaCrypto2 = this.I;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    protected void q1() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r1() {
        t1();
        u1();
        this.f6582g0 = -9223372036854775807L;
        this.f6598u0 = false;
        this.f6596t0 = false;
        this.f6578c0 = false;
        this.f6579d0 = false;
        this.f6586k0 = false;
        this.f6587l0 = false;
        this.f6602w0 = -9223372036854775807L;
        this.f6604x0 = -9223372036854775807L;
        this.F0 = -9223372036854775807L;
        this.r0 = 0;
        this.f6594s0 = 0;
        this.f6592q0 = this.f6591p0 ? 1 : 0;
    }

    protected void s1() {
        r1();
        this.C0 = null;
        this.R = null;
        this.T = null;
        this.N = null;
        this.O = null;
        this.P = false;
        this.f6600v0 = false;
        this.Q = -1.0f;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f6576a0 = false;
        this.f6577b0 = false;
        this.f6580e0 = false;
        this.f6581f0 = false;
        this.f6591p0 = false;
        this.f6592q0 = 0;
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.q2
    public void v(float f4, float f5) {
        this.K = f4;
        this.L = f5;
        G1(this.N);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean v0() {
        boolean w02 = w0();
        if (w02) {
            Y0();
        }
        return w02;
    }

    protected boolean w0() {
        if (this.M == null) {
            return false;
        }
        int i4 = this.f6594s0;
        if (i4 == 3 || this.W || ((this.X && !this.f6600v0) || (this.Y && this.f6598u0))) {
            p1();
            return true;
        }
        if (i4 == 2) {
            int i5 = y0.n0.a;
            y0.a.g(i5 >= 23);
            if (i5 >= 23) {
                try {
                    H1();
                } catch (ExoPlaybackException e4) {
                    y0.n.i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e4);
                    p1();
                    return true;
                }
            }
        }
        u0();
        return false;
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.s2
    public final int x() {
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void x1() {
        this.B0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final h y0() {
        return this.M;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void y1(ExoPlaybackException exoPlaybackException) {
        this.C0 = exoPlaybackException;
    }

    protected int z0(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }
}
