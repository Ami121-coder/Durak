package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.h;
import androidx.media3.exoplayer.mediacodec.j;
import androidx.media3.exoplayer.mediacodec.l;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.o;
import androidx.media3.exoplayer.p;
import androidx.media3.exoplayer.r2;
import androidx.media3.exoplayer.video.VideoSink;
import androidx.media3.exoplayer.video.a;
import androidx.media3.exoplayer.video.g;
import androidx.media3.exoplayer.video.i;
import com.badlogic.gdx.graphics.GL20;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.MoreExecutors;
import java.nio.ByteBuffer;
import java.util.List;
import t1.v;
import v0.h0;
import v0.u;
import y0.c0;
import y0.n;
import y0.n0;
import y0.q;

/* loaded from: classes.dex */
public class f extends MediaCodecRenderer implements g.b {

    /* renamed from: p1, reason: collision with root package name */
    private static final int[] f7245p1 = {1920, 1600, 1440, GL20.GL_INVALID_ENUM, 960, 854, 640, 540, 480};

    /* renamed from: q1, reason: collision with root package name */
    private static boolean f7246q1;

    /* renamed from: r1, reason: collision with root package name */
    private static boolean f7247r1;
    private final Context I0;
    private final v J0;
    private final boolean K0;
    private final i.a L0;
    private final int M0;
    private final boolean N0;
    private final g O0;
    private final g.a P0;
    private c Q0;
    private boolean R0;
    private boolean S0;
    private VideoSink T0;
    private boolean U0;
    private List V0;
    private Surface W0;
    private PlaceholderSurface X0;
    private c0 Y0;
    private boolean Z0;

    /* renamed from: a1, reason: collision with root package name */
    private int f7248a1;

    /* renamed from: b1, reason: collision with root package name */
    private long f7249b1;

    /* renamed from: c1, reason: collision with root package name */
    private int f7250c1;

    /* renamed from: d1, reason: collision with root package name */
    private int f7251d1;

    /* renamed from: e1, reason: collision with root package name */
    private int f7252e1;

    /* renamed from: f1, reason: collision with root package name */
    private long f7253f1;

    /* renamed from: g1, reason: collision with root package name */
    private int f7254g1;

    /* renamed from: h1, reason: collision with root package name */
    private long f7255h1;

    /* renamed from: i1, reason: collision with root package name */
    private h0 f7256i1;

    /* renamed from: j1, reason: collision with root package name */
    private h0 f7257j1;

    /* renamed from: k1, reason: collision with root package name */
    private int f7258k1;

    /* renamed from: l1, reason: collision with root package name */
    private boolean f7259l1;

    /* renamed from: m1, reason: collision with root package name */
    private int f7260m1;

    /* renamed from: n1, reason: collision with root package name */
    d f7261n1;

    /* renamed from: o1, reason: collision with root package name */
    private t1.i f7262o1;

    /* loaded from: classes.dex */
    class a implements VideoSink.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.a
        public void a(VideoSink videoSink) {
            y0.a.i(f.this.W0);
            f.this.n2();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.a
        public void b(VideoSink videoSink, h0 h0Var) {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.a
        public void c(VideoSink videoSink) {
            f.this.G2(0, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        public static boolean a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !t1.e.a(display)) {
                return false;
            }
            for (int i4 : t1.g.a(t1.f.a(display))) {
                if (i4 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class c {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7264b;

        /* renamed from: c, reason: collision with root package name */
        public final int f7265c;

        public c(int i4, int i5, int i6) {
            this.a = i4;
            this.f7264b = i5;
            this.f7265c = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class d implements h.d, Handler.Callback {

        /* renamed from: b, reason: collision with root package name */
        private final Handler f7266b;

        public d(androidx.media3.exoplayer.mediacodec.h hVar) {
            Handler A = n0.A(this);
            this.f7266b = A;
            hVar.e(this, A);
        }

        private void b(long j2) {
            f fVar = f.this;
            if (this != fVar.f7261n1 || fVar.y0() == null) {
                return;
            }
            if (j2 == Long.MAX_VALUE) {
                f.this.p2();
                return;
            }
            try {
                f.this.o2(j2);
            } catch (ExoPlaybackException e4) {
                f.this.y1(e4);
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.d
        public void a(androidx.media3.exoplayer.mediacodec.h hVar, long j2, long j4) {
            if (n0.a >= 30) {
                b(j2);
            } else {
                this.f7266b.sendMessageAtFrontOfQueue(Message.obtain(this.f7266b, 0, (int) (j2 >> 32), (int) j2));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(n0.g1(message.arg1, message.arg2));
            return true;
        }
    }

    public f(Context context, h.b bVar, l lVar, long j2, boolean z4, Handler handler, i iVar, int i4) {
        this(context, bVar, lVar, j2, z4, handler, iVar, i4, 30.0f);
    }

    public f(Context context, h.b bVar, l lVar, long j2, boolean z4, Handler handler, i iVar, int i4, float f4) {
        this(context, bVar, lVar, j2, z4, handler, iVar, i4, f4, null);
    }

    public f(Context context, h.b bVar, l lVar, long j2, boolean z4, Handler handler, i iVar, int i4, float f4, v vVar) {
        super(2, bVar, lVar, z4, f4);
        Context applicationContext = context.getApplicationContext();
        this.I0 = applicationContext;
        this.M0 = i4;
        this.J0 = vVar;
        this.L0 = new i.a(handler, iVar);
        this.K0 = vVar == null;
        if (vVar == null) {
            this.O0 = new g(applicationContext, this, j2);
        } else {
            this.O0 = vVar.a();
        }
        this.P0 = new g.a();
        this.N0 = R1();
        this.Y0 = c0.f14575c;
        this.f7248a1 = 1;
        this.f7256i1 = h0.f13948e;
        this.f7260m1 = 0;
        this.f7257j1 = null;
        this.f7258k1 = -1000;
    }

    private boolean D2(j jVar) {
        return n0.a >= 23 && !this.f7259l1 && !P1(jVar.a) && (!jVar.f6667g || PlaceholderSurface.b(this.I0));
    }

    private void F2() {
        androidx.media3.exoplayer.mediacodec.h y02 = y0();
        if (y02 != null && n0.a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f7258k1));
            y02.c(bundle);
        }
    }

    private static boolean O1() {
        return n0.a >= 21;
    }

    private static void Q1(MediaFormat mediaFormat, int i4) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i4);
    }

    private static boolean R1() {
        return "NVIDIA".equals(n0.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x073c, code lost:
    
        if (r11.equals("A10-70L") == false) goto L89;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:45:0x089a. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean T1() {
        /*
            Method dump skipped, instructions count: 3180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.f.T1():boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0080, code lost:
    
        if (r8.equals("video/av01") == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int V1(androidx.media3.exoplayer.mediacodec.j r10, androidx.media3.common.a r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.f.V1(androidx.media3.exoplayer.mediacodec.j, androidx.media3.common.a):int");
    }

    private static Point W1(j jVar, androidx.media3.common.a aVar) {
        int i4 = aVar.f5733u;
        int i5 = aVar.f5732t;
        boolean z4 = i4 > i5;
        int i6 = z4 ? i4 : i5;
        if (z4) {
            i4 = i5;
        }
        float f4 = i4 / i6;
        for (int i7 : f7245p1) {
            int i8 = (int) (i7 * f4);
            if (i7 <= i6 || i8 <= i4) {
                break;
            }
            if (n0.a >= 21) {
                int i9 = z4 ? i8 : i7;
                if (!z4) {
                    i7 = i8;
                }
                Point b2 = jVar.b(i9, i7);
                float f5 = aVar.f5734v;
                if (b2 != null && jVar.u(b2.x, b2.y, f5)) {
                    return b2;
                }
            } else {
                try {
                    int j2 = n0.j(i7, 16) * 16;
                    int j4 = n0.j(i8, 16) * 16;
                    if (j2 * j4 <= MediaCodecUtil.P()) {
                        int i10 = z4 ? j4 : j2;
                        if (!z4) {
                            j2 = j4;
                        }
                        return new Point(i10, j2);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    private static List Y1(Context context, l lVar, androidx.media3.common.a aVar, boolean z4, boolean z5) {
        String str = aVar.f5726n;
        if (str == null) {
            return ImmutableList.of();
        }
        if (n0.a >= 26 && "video/dolby-vision".equals(str) && !b.a(context)) {
            List n4 = MediaCodecUtil.n(lVar, aVar, z4, z5);
            if (!n4.isEmpty()) {
                return n4;
            }
        }
        return MediaCodecUtil.v(lVar, aVar, z4, z5);
    }

    protected static int Z1(j jVar, androidx.media3.common.a aVar) {
        if (aVar.f5727o == -1) {
            return V1(jVar, aVar);
        }
        int size = aVar.f5729q.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += ((byte[]) aVar.f5729q.get(i5)).length;
        }
        return aVar.f5727o + i4;
    }

    private static int a2(int i4, int i5) {
        return (i4 * 3) / (i5 * 2);
    }

    private void d2() {
        if (this.f7250c1 > 0) {
            long elapsedRealtime = E().elapsedRealtime();
            this.L0.n(this.f7250c1, elapsedRealtime - this.f7249b1);
            this.f7250c1 = 0;
            this.f7249b1 = elapsedRealtime;
        }
    }

    private void e2() {
        if (!this.O0.i() || this.W0 == null) {
            return;
        }
        n2();
    }

    private void f2() {
        int i4 = this.f7254g1;
        if (i4 != 0) {
            this.L0.B(this.f7253f1, i4);
            this.f7253f1 = 0L;
            this.f7254g1 = 0;
        }
    }

    private void g2(h0 h0Var) {
        if (h0Var.equals(h0.f13948e) || h0Var.equals(this.f7257j1)) {
            return;
        }
        this.f7257j1 = h0Var;
        this.L0.D(h0Var);
    }

    private boolean h2(androidx.media3.exoplayer.mediacodec.h hVar, int i4, long j2, androidx.media3.common.a aVar) {
        long g4 = this.P0.g();
        long f4 = this.P0.f();
        if (n0.a >= 21) {
            if (C2() && g4 == this.f7255h1) {
                E2(hVar, i4, j2);
            } else {
                m2(j2, g4, aVar);
                u2(hVar, i4, j2, g4);
            }
            H2(f4);
            this.f7255h1 = g4;
            return true;
        }
        if (f4 >= 30000) {
            return false;
        }
        if (f4 > 11000) {
            try {
                Thread.sleep((f4 - 10000) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        m2(j2, g4, aVar);
        s2(hVar, i4, j2);
        H2(f4);
        return true;
    }

    private void i2() {
        Surface surface = this.W0;
        if (surface == null || !this.Z0) {
            return;
        }
        this.L0.A(surface);
    }

    private void j2() {
        h0 h0Var = this.f7257j1;
        if (h0Var != null) {
            this.L0.D(h0Var);
        }
    }

    private void k2(MediaFormat mediaFormat) {
        VideoSink videoSink = this.T0;
        if (videoSink == null || videoSink.i()) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void l2() {
        int i4;
        androidx.media3.exoplayer.mediacodec.h y02;
        if (!this.f7259l1 || (i4 = n0.a) < 23 || (y02 = y0()) == null) {
            return;
        }
        this.f7261n1 = new d(y02);
        if (i4 >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            y02.c(bundle);
        }
    }

    private void m2(long j2, long j4, androidx.media3.common.a aVar) {
        t1.i iVar = this.f7262o1;
        if (iVar != null) {
            iVar.a(j2, j4, aVar, D0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n2() {
        this.L0.A(this.W0);
        this.Z0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p2() {
        x1();
    }

    private void r2() {
        Surface surface = this.W0;
        PlaceholderSurface placeholderSurface = this.X0;
        if (surface == placeholderSurface) {
            this.W0 = null;
        }
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.X0 = null;
        }
    }

    private void t2(androidx.media3.exoplayer.mediacodec.h hVar, int i4, long j2, long j4) {
        if (n0.a >= 21) {
            u2(hVar, i4, j2, j4);
        } else {
            s2(hVar, i4, j2);
        }
    }

    private static void v2(androidx.media3.exoplayer.mediacodec.h hVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        hVar.c(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n, androidx.media3.exoplayer.video.f] */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.Surface] */
    private void w2(Object obj) {
        PlaceholderSurface placeholderSurface = obj instanceof Surface ? (Surface) obj : null;
        if (placeholderSurface == null) {
            PlaceholderSurface placeholderSurface2 = this.X0;
            if (placeholderSurface2 != null) {
                placeholderSurface = placeholderSurface2;
            } else {
                j A0 = A0();
                if (A0 != null && D2(A0)) {
                    placeholderSurface = PlaceholderSurface.c(this.I0, A0.f6667g);
                    this.X0 = placeholderSurface;
                }
            }
        }
        if (this.W0 == placeholderSurface) {
            if (placeholderSurface == null || placeholderSurface == this.X0) {
                return;
            }
            j2();
            i2();
            return;
        }
        this.W0 = placeholderSurface;
        if (this.T0 == null) {
            this.O0.q(placeholderSurface);
        }
        this.Z0 = false;
        int state = getState();
        androidx.media3.exoplayer.mediacodec.h y02 = y0();
        if (y02 != null && this.T0 == null) {
            if (n0.a < 23 || placeholderSurface == null || this.R0) {
                p1();
                Y0();
            } else {
                x2(y02, placeholderSurface);
            }
        }
        if (placeholderSurface == null || placeholderSurface == this.X0) {
            this.f7257j1 = null;
            VideoSink videoSink = this.T0;
            if (videoSink != null) {
                videoSink.r();
            }
        } else {
            j2();
            if (state == 2) {
                this.O0.e(true);
            }
        }
        l2();
    }

    protected boolean A2(long j2, long j4, boolean z4) {
        return j2 < -30000 && !z4;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean B0() {
        return this.f7259l1 && n0.a < 23;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean B1(j jVar) {
        return this.W0 != null || D2(jVar);
    }

    protected boolean B2(long j2, long j4) {
        return j2 < -30000 && j4 > 100000;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float C0(float f4, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        float f5 = -1.0f;
        for (androidx.media3.common.a aVar2 : aVarArr) {
            float f6 = aVar2.f5734v;
            if (f6 != -1.0f) {
                f5 = Math.max(f5, f6);
            }
        }
        if (f5 == -1.0f) {
            return -1.0f;
        }
        return f5 * f4;
    }

    protected boolean C2() {
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List E0(l lVar, androidx.media3.common.a aVar, boolean z4) {
        return MediaCodecUtil.w(Y1(this.I0, lVar, aVar, z4, this.f7259l1), aVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int E1(l lVar, androidx.media3.common.a aVar) {
        boolean z4;
        int i4 = 0;
        if (!u.q(aVar.f5726n)) {
            return r2.a(0);
        }
        boolean z5 = aVar.f5730r != null;
        List Y1 = Y1(this.I0, lVar, aVar, z5, false);
        if (z5 && Y1.isEmpty()) {
            Y1 = Y1(this.I0, lVar, aVar, false, false);
        }
        if (Y1.isEmpty()) {
            return r2.a(1);
        }
        if (!MediaCodecRenderer.F1(aVar)) {
            return r2.a(2);
        }
        j jVar = (j) Y1.get(0);
        boolean m4 = jVar.m(aVar);
        if (!m4) {
            for (int i5 = 1; i5 < Y1.size(); i5++) {
                j jVar2 = (j) Y1.get(i5);
                if (jVar2.m(aVar)) {
                    z4 = false;
                    m4 = true;
                    jVar = jVar2;
                    break;
                }
            }
        }
        z4 = true;
        int i6 = m4 ? 4 : 3;
        int i7 = jVar.p(aVar) ? 16 : 8;
        int i8 = jVar.f6668h ? 64 : 0;
        int i9 = z4 ? 128 : 0;
        if (n0.a >= 26 && "video/dolby-vision".equals(aVar.f5726n) && !b.a(this.I0)) {
            i9 = 256;
        }
        if (m4) {
            List Y12 = Y1(this.I0, lVar, aVar, z5, true);
            if (!Y12.isEmpty()) {
                j jVar3 = (j) MediaCodecUtil.w(Y12, aVar).get(0);
                if (jVar3.m(aVar) && jVar3.p(aVar)) {
                    i4 = 32;
                }
            }
        }
        return r2.c(i6, i7, i4, i8, i9);
    }

    protected void E2(androidx.media3.exoplayer.mediacodec.h hVar, int i4, long j2) {
        y0.h0.a("skipVideoBuffer");
        hVar.m(i4, false);
        y0.h0.b();
        this.D0.f6712f++;
    }

    protected void G2(int i4, int i5) {
        o oVar = this.D0;
        oVar.f6714h += i4;
        int i6 = i4 + i5;
        oVar.f6713g += i6;
        this.f7250c1 += i6;
        int i7 = this.f7251d1 + i6;
        this.f7251d1 = i7;
        oVar.f6715i = Math.max(i7, oVar.f6715i);
        int i8 = this.M0;
        if (i8 <= 0 || this.f7250c1 < i8) {
            return;
        }
        d2();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected h.a H0(j jVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f4) {
        PlaceholderSurface placeholderSurface = this.X0;
        if (placeholderSurface != null && placeholderSurface.f7181b != jVar.f6667g) {
            r2();
        }
        String str = jVar.f6663c;
        c X1 = X1(jVar, aVar, K());
        this.Q0 = X1;
        MediaFormat b2 = b2(aVar, str, X1, f4, this.N0, this.f7259l1 ? this.f7260m1 : 0);
        if (this.W0 == null) {
            if (!D2(jVar)) {
                throw new IllegalStateException();
            }
            if (this.X0 == null) {
                this.X0 = PlaceholderSurface.c(this.I0, jVar.f6667g);
            }
            this.W0 = this.X0;
        }
        k2(b2);
        VideoSink videoSink = this.T0;
        return h.a.b(jVar, b2, aVar, videoSink != null ? videoSink.l() : this.W0, mediaCrypto);
    }

    protected void H2(long j2) {
        this.D0.a(j2);
        this.f7253f1 += j2;
        this.f7254g1++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void M() {
        this.f7257j1 = null;
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.o();
        } else {
            this.O0.g();
        }
        l2();
        this.Z0 = false;
        this.f7261n1 = null;
        try {
            super.M();
        } finally {
            this.L0.m(this.D0);
            this.L0.D(h0.f13948e);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void M0(DecoderInputBuffer decoderInputBuffer) {
        if (this.S0) {
            ByteBuffer byteBuffer = (ByteBuffer) y0.a.e(decoderInputBuffer.f6056h);
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s4 = byteBuffer.getShort();
                short s5 = byteBuffer.getShort();
                byte b5 = byteBuffer.get();
                byte b6 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s4 == 60 && s5 == 1 && b5 == 4) {
                    if (b6 == 0 || b6 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        v2((androidx.media3.exoplayer.mediacodec.h) y0.a.e(y0()), bArr);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void N(boolean z4, boolean z5) {
        super.N(z4, z5);
        boolean z6 = F().f7104b;
        y0.a.g((z6 && this.f7260m1 == 0) ? false : true);
        if (this.f7259l1 != z6) {
            this.f7259l1 = z6;
            p1();
        }
        this.L0.o(this.D0);
        if (!this.U0) {
            if ((this.V0 != null || !this.K0) && this.T0 == null) {
                v vVar = this.J0;
                if (vVar == null) {
                    vVar = new a.b(this.I0, this.O0).f(E()).e();
                }
                this.T0 = vVar.b();
            }
            this.U0 = true;
        }
        VideoSink videoSink = this.T0;
        if (videoSink == null) {
            this.O0.o(E());
            this.O0.h(z5);
            return;
        }
        videoSink.v(new a(), MoreExecutors.directExecutor());
        t1.i iVar = this.f7262o1;
        if (iVar != null) {
            this.T0.p(iVar);
        }
        if (this.W0 != null && !this.Y0.equals(c0.f14575c)) {
            this.T0.a(this.W0, this.Y0);
        }
        this.T0.q(K0());
        List list = this.V0;
        if (list != null) {
            this.T0.f(list);
        }
        this.T0.k(z5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void O() {
        super.O();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void P(long j2, boolean z4) {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.t(true);
            this.T0.h(I0(), U1());
        }
        super.P(j2, z4);
        if (this.T0 == null) {
            this.O0.m();
        }
        if (z4) {
            this.O0.e(false);
        }
        l2();
        this.f7251d1 = 0;
    }

    protected boolean P1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (f.class) {
            try {
                if (!f7246q1) {
                    f7247r1 = T1();
                    f7246q1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f7247r1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void Q() {
        super.Q();
        VideoSink videoSink = this.T0;
        if (videoSink == null || !this.K0) {
            return;
        }
        videoSink.release();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void S() {
        try {
            super.S();
        } finally {
            this.U0 = false;
            if (this.X0 != null) {
                r2();
            }
        }
    }

    protected void S1(androidx.media3.exoplayer.mediacodec.h hVar, int i4, long j2) {
        y0.h0.a("dropVideoBuffer");
        hVar.m(i4, false);
        y0.h0.b();
        G2(0, 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void T() {
        super.T();
        this.f7250c1 = 0;
        this.f7249b1 = E().elapsedRealtime();
        this.f7253f1 = 0L;
        this.f7254g1 = 0;
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.m();
        } else {
            this.O0.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void U() {
        d2();
        f2();
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.d();
        } else {
            this.O0.l();
        }
        super.U();
    }

    protected long U1() {
        return 0L;
    }

    protected c X1(j jVar, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int V1;
        int i4 = aVar.f5732t;
        int i5 = aVar.f5733u;
        int Z1 = Z1(jVar, aVar);
        if (aVarArr.length == 1) {
            if (Z1 != -1 && (V1 = V1(jVar, aVar)) != -1) {
                Z1 = Math.min((int) (Z1 * 1.5f), V1);
            }
            return new c(i4, i5, Z1);
        }
        int length = aVarArr.length;
        boolean z4 = false;
        for (int i6 = 0; i6 < length; i6++) {
            androidx.media3.common.a aVar2 = aVarArr[i6];
            if (aVar.A != null && aVar2.A == null) {
                aVar2 = aVar2.a().P(aVar.A).K();
            }
            if (jVar.e(aVar, aVar2).f6747d != 0) {
                int i7 = aVar2.f5732t;
                z4 |= i7 == -1 || aVar2.f5733u == -1;
                i4 = Math.max(i4, i7);
                i5 = Math.max(i5, aVar2.f5733u);
                Z1 = Math.max(Z1, Z1(jVar, aVar2));
            }
        }
        if (z4) {
            n.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i4 + "x" + i5);
            Point W1 = W1(jVar, aVar);
            if (W1 != null) {
                i4 = Math.max(i4, W1.x);
                i5 = Math.max(i5, W1.y);
                Z1 = Math.max(Z1, V1(jVar, aVar.a().v0(i4).Y(i5).K()));
                n.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i4 + "x" + i5);
            }
        }
        return new c(i4, i5, Z1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void a1(Exception exc) {
        n.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.L0.C(exc);
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.q2
    public void b() {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.b();
        } else {
            this.O0.a();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void b1(String str, h.a aVar, long j2, long j4) {
        this.L0.k(str, j2, j4);
        this.R0 = P1(str);
        this.S0 = ((j) y0.a.e(A0())).n();
        l2();
    }

    protected MediaFormat b2(androidx.media3.common.a aVar, String str, c cVar, float f4, boolean z4, int i4) {
        Pair r4;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", aVar.f5732t);
        mediaFormat.setInteger("height", aVar.f5733u);
        q.e(mediaFormat, aVar.f5729q);
        q.c(mediaFormat, "frame-rate", aVar.f5734v);
        q.d(mediaFormat, "rotation-degrees", aVar.f5735w);
        q.b(mediaFormat, aVar.A);
        if ("video/dolby-vision".equals(aVar.f5726n) && (r4 = MediaCodecUtil.r(aVar)) != null) {
            q.d(mediaFormat, "profile", ((Integer) r4.first).intValue());
        }
        mediaFormat.setInteger("max-width", cVar.a);
        mediaFormat.setInteger("max-height", cVar.f7264b);
        q.d(mediaFormat, "max-input-size", cVar.f7265c);
        int i5 = n0.a;
        if (i5 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f4 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f4);
            }
        }
        if (z4) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i4 != 0) {
            Q1(mediaFormat, i4);
        }
        if (i5 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f7258k1));
        }
        return mediaFormat;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void c1(String str) {
        this.L0.l(str);
    }

    protected boolean c2(long j2, boolean z4) {
        int Z = Z(j2);
        if (Z == 0) {
            return false;
        }
        if (z4) {
            o oVar = this.D0;
            oVar.f6710d += Z;
            oVar.f6712f += this.f7252e1;
        } else {
            this.D0.f6716j++;
            G2(Z, this.f7252e1);
        }
        v0();
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.t(false);
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected p d0(j jVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        p e4 = jVar.e(aVar, aVar2);
        int i4 = e4.f6748e;
        c cVar = (c) y0.a.e(this.Q0);
        if (aVar2.f5732t > cVar.a || aVar2.f5733u > cVar.f7264b) {
            i4 |= 256;
        }
        if (Z1(jVar, aVar2) > cVar.f7265c) {
            i4 |= 64;
        }
        int i5 = i4;
        return new p(jVar.a, aVar, aVar2, i5 != 0 ? 0 : e4.f6747d, i5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public p d1(n1 n1Var) {
        p d12 = super.d1(n1Var);
        this.L0.p((androidx.media3.common.a) y0.a.e(n1Var.f6694b), d12);
        return d12;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.q2
    public void e(long j2, long j4) {
        super.e(j2, j4);
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            try {
                videoSink.e(j2, j4);
            } catch (VideoSink.VideoSinkException e4) {
                throw C(e4, e4.format, 7001);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void e1(androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        int integer;
        int i4;
        androidx.media3.exoplayer.mediacodec.h y02 = y0();
        if (y02 != null) {
            y02.setVideoScalingMode(this.f7248a1);
        }
        int i5 = 0;
        if (this.f7259l1) {
            i4 = aVar.f5732t;
            integer = aVar.f5733u;
        } else {
            y0.a.e(mediaFormat);
            boolean z4 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z4 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z4 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i4 = integer2;
        }
        float f4 = aVar.f5736x;
        if (O1()) {
            int i6 = aVar.f5735w;
            if (i6 == 90 || i6 == 270) {
                f4 = 1.0f / f4;
                int i7 = integer;
                integer = i4;
                i4 = i7;
            }
        } else if (this.T0 == null) {
            i5 = aVar.f5735w;
        }
        this.f7256i1 = new h0(i4, integer, i5, f4);
        if (this.T0 == null) {
            this.O0.p(aVar.f5734v);
        } else {
            q2();
            this.T0.g(1, aVar.a().v0(i4).Y(integer).n0(i5).k0(f4).K());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public void g1(long j2) {
        super.g1(j2);
        if (this.f7259l1) {
            return;
        }
        this.f7252e1--;
    }

    @Override // androidx.media3.exoplayer.q2, androidx.media3.exoplayer.s2
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public void h1() {
        super.h1();
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.h(I0(), U1());
        } else {
            this.O0.j();
        }
        l2();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n, androidx.media3.exoplayer.n2.b
    public void handleMessage(int i4, Object obj) {
        if (i4 == 1) {
            w2(obj);
            return;
        }
        if (i4 == 7) {
            t1.i iVar = (t1.i) y0.a.e(obj);
            this.f7262o1 = iVar;
            VideoSink videoSink = this.T0;
            if (videoSink != null) {
                videoSink.p(iVar);
                return;
            }
            return;
        }
        if (i4 == 10) {
            int intValue = ((Integer) y0.a.e(obj)).intValue();
            if (this.f7260m1 != intValue) {
                this.f7260m1 = intValue;
                if (this.f7259l1) {
                    p1();
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 16) {
            this.f7258k1 = ((Integer) y0.a.e(obj)).intValue();
            F2();
            return;
        }
        if (i4 == 4) {
            this.f7248a1 = ((Integer) y0.a.e(obj)).intValue();
            androidx.media3.exoplayer.mediacodec.h y02 = y0();
            if (y02 != null) {
                y02.setVideoScalingMode(this.f7248a1);
                return;
            }
            return;
        }
        if (i4 == 5) {
            this.O0.n(((Integer) y0.a.e(obj)).intValue());
            return;
        }
        if (i4 == 13) {
            y2((List) y0.a.e(obj));
            return;
        }
        if (i4 != 14) {
            super.handleMessage(i4, obj);
            return;
        }
        c0 c0Var = (c0) y0.a.e(obj);
        if (c0Var.b() == 0 || c0Var.a() == 0) {
            return;
        }
        this.Y0 = c0Var;
        VideoSink videoSink2 = this.T0;
        if (videoSink2 != null) {
            videoSink2.a((Surface) y0.a.i(this.W0), c0Var);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void i1(DecoderInputBuffer decoderInputBuffer) {
        boolean z4 = this.f7259l1;
        if (!z4) {
            this.f7252e1++;
        }
        if (n0.a >= 23 || !z4) {
            return;
        }
        o2(decoderInputBuffer.f6055g);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.q2
    public boolean isEnded() {
        VideoSink videoSink;
        return super.isEnded() && ((videoSink = this.T0) == null || videoSink.isEnded());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.q2
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        VideoSink videoSink;
        boolean z4 = super.isReady() && ((videoSink = this.T0) == null || videoSink.isReady());
        if (z4 && (((placeholderSurface = this.X0) != null && this.W0 == placeholderSurface) || y0() == null || this.f7259l1)) {
            return true;
        }
        return this.O0.d(z4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void j1(androidx.media3.common.a aVar) {
        VideoSink videoSink = this.T0;
        if (videoSink == null || videoSink.isInitialized()) {
            return;
        }
        try {
            this.T0.j(aVar);
        } catch (VideoSink.VideoSinkException e4) {
            throw C(e4, aVar, 7000);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean l1(long j2, long j4, androidx.media3.exoplayer.mediacodec.h hVar, ByteBuffer byteBuffer, int i4, int i5, int i6, long j5, boolean z4, boolean z5, androidx.media3.common.a aVar) {
        y0.a.e(hVar);
        long I0 = j5 - I0();
        int c2 = this.O0.c(j5, j2, j4, J0(), z5, this.P0);
        if (c2 == 4) {
            return false;
        }
        if (z4 && !z5) {
            E2(hVar, i4, I0);
            return true;
        }
        if (this.W0 == this.X0 && this.T0 == null) {
            if (this.P0.f() >= 30000) {
                return false;
            }
            E2(hVar, i4, I0);
            H2(this.P0.f());
            return true;
        }
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            try {
                videoSink.e(j2, j4);
                long c4 = this.T0.c(j5 + U1(), z5);
                if (c4 == -9223372036854775807L) {
                    return false;
                }
                t2(hVar, i4, I0, c4);
                return true;
            } catch (VideoSink.VideoSinkException e4) {
                throw C(e4, e4.format, 7001);
            }
        }
        if (c2 == 0) {
            long nanoTime = E().nanoTime();
            m2(I0, nanoTime, aVar);
            t2(hVar, i4, I0, nanoTime);
            H2(this.P0.f());
            return true;
        }
        if (c2 == 1) {
            return h2((androidx.media3.exoplayer.mediacodec.h) y0.a.i(hVar), i4, I0, aVar);
        }
        if (c2 == 2) {
            S1(hVar, i4, I0);
            H2(this.P0.f());
            return true;
        }
        if (c2 != 3) {
            if (c2 == 5) {
                return false;
            }
            throw new IllegalStateException(String.valueOf(c2));
        }
        E2(hVar, i4, I0);
        H2(this.P0.f());
        return true;
    }

    @Override // androidx.media3.exoplayer.video.g.b
    public boolean m(long j2, long j4) {
        return B2(j2, j4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException m0(Throwable th, j jVar) {
        return new MediaCodecVideoDecoderException(th, jVar, this.W0);
    }

    @Override // androidx.media3.exoplayer.video.g.b
    public boolean o(long j2, long j4, long j5, boolean z4, boolean z5) {
        return z2(j2, j5, z4) && c2(j4, z5);
    }

    protected void o2(long j2) {
        I1(j2);
        g2(this.f7256i1);
        this.D0.f6711e++;
        e2();
        g1(j2);
    }

    protected void q2() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public void r1() {
        super.r1();
        this.f7252e1 = 0;
    }

    protected void s2(androidx.media3.exoplayer.mediacodec.h hVar, int i4, long j2) {
        y0.h0.a("releaseOutputBuffer");
        hVar.m(i4, true);
        y0.h0.b();
        this.D0.f6711e++;
        this.f7251d1 = 0;
        if (this.T0 == null) {
            g2(this.f7256i1);
            e2();
        }
    }

    protected void u2(androidx.media3.exoplayer.mediacodec.h hVar, int i4, long j2, long j4) {
        y0.h0.a("releaseOutputBuffer");
        hVar.j(i4, j4);
        y0.h0.b();
        this.D0.f6711e++;
        this.f7251d1 = 0;
        if (this.T0 == null) {
            g2(this.f7256i1);
            e2();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n, androidx.media3.exoplayer.q2
    public void v(float f4, float f5) {
        super.v(f4, f5);
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.q(f4);
        } else {
            this.O0.r(f4);
        }
    }

    @Override // androidx.media3.exoplayer.video.g.b
    public boolean w(long j2, long j4, boolean z4) {
        return A2(j2, j4, z4);
    }

    protected void x2(androidx.media3.exoplayer.mediacodec.h hVar, Surface surface) {
        hVar.h(surface);
    }

    public void y2(List list) {
        this.V0 = list;
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.f(list);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int z0(DecoderInputBuffer decoderInputBuffer) {
        return (n0.a < 34 || !this.f7259l1 || decoderInputBuffer.f6055g >= I()) ? 0 : 32;
    }

    protected boolean z2(long j2, long j4, boolean z4) {
        return j2 < -500000 && !z4;
    }
}
