package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.Metadata;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.b;
import androidx.media3.exoplayer.l2;
import androidx.media3.exoplayer.m;
import androidx.media3.exoplayer.m1;
import androidx.media3.exoplayer.n2;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.v;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.exoplayer.y0;
import androidx.media3.exoplayer.y2;
import com.google.common.collect.ImmutableList;
import e1.q3;
import e1.s3;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import n1.u;
import v0.b0;
import v0.l;
import v0.w;
import y0.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y0 extends v0.f implements v {
    private final androidx.media3.exoplayer.b A;
    private final m B;
    private final y2 C;
    private final a3 D;
    private final b3 E;
    private final long F;
    private AudioManager G;
    private final boolean H;
    private int I;
    private boolean J;
    private int K;
    private int L;
    private boolean M;
    private v2 N;
    private n1.u O;
    private v.c P;
    private boolean Q;
    private w.b R;
    private androidx.media3.common.b S;
    private androidx.media3.common.b T;
    private androidx.media3.common.a U;
    private androidx.media3.common.a V;
    private AudioTrack W;
    private Object X;
    private Surface Y;
    private SurfaceHolder Z;

    /* renamed from: a0, reason: collision with root package name */
    private SphericalGLSurfaceView f7387a0;

    /* renamed from: b, reason: collision with root package name */
    final q1.e0 f7388b;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f7389b0;

    /* renamed from: c, reason: collision with root package name */
    final w.b f7390c;

    /* renamed from: c0, reason: collision with root package name */
    private TextureView f7391c0;

    /* renamed from: d, reason: collision with root package name */
    private final y0.g f7392d;

    /* renamed from: d0, reason: collision with root package name */
    private int f7393d0;

    /* renamed from: e, reason: collision with root package name */
    private final Context f7394e;

    /* renamed from: e0, reason: collision with root package name */
    private int f7395e0;

    /* renamed from: f, reason: collision with root package name */
    private final v0.w f7396f;

    /* renamed from: f0, reason: collision with root package name */
    private y0.c0 f7397f0;

    /* renamed from: g, reason: collision with root package name */
    private final q2[] f7398g;

    /* renamed from: g0, reason: collision with root package name */
    private o f7399g0;

    /* renamed from: h, reason: collision with root package name */
    private final q1.d0 f7400h;

    /* renamed from: h0, reason: collision with root package name */
    private o f7401h0;

    /* renamed from: i, reason: collision with root package name */
    private final y0.j f7402i;

    /* renamed from: i0, reason: collision with root package name */
    private int f7403i0;

    /* renamed from: j, reason: collision with root package name */
    private final m1.f f7404j;

    /* renamed from: j0, reason: collision with root package name */
    private v0.b f7405j0;

    /* renamed from: k, reason: collision with root package name */
    private final m1 f7406k;

    /* renamed from: k0, reason: collision with root package name */
    private float f7407k0;

    /* renamed from: l, reason: collision with root package name */
    private final y0.m f7408l;

    /* renamed from: l0, reason: collision with root package name */
    private boolean f7409l0;

    /* renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArraySet f7410m;

    /* renamed from: m0, reason: collision with root package name */
    private x0.b f7411m0;

    /* renamed from: n, reason: collision with root package name */
    private final b0.b f7412n;

    /* renamed from: n0, reason: collision with root package name */
    private boolean f7413n0;

    /* renamed from: o, reason: collision with root package name */
    private final List f7414o;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f7415o0;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f7416p;

    /* renamed from: p0, reason: collision with root package name */
    private int f7417p0;

    /* renamed from: q, reason: collision with root package name */
    private final r.a f7418q;

    /* renamed from: q0, reason: collision with root package name */
    private boolean f7419q0;

    /* renamed from: r, reason: collision with root package name */
    private final e1.a f7420r;
    private boolean r0;

    /* renamed from: s, reason: collision with root package name */
    private final Looper f7421s;

    /* renamed from: s0, reason: collision with root package name */
    private v0.l f7422s0;

    /* renamed from: t, reason: collision with root package name */
    private final r1.e f7423t;

    /* renamed from: t0, reason: collision with root package name */
    private v0.h0 f7424t0;

    /* renamed from: u, reason: collision with root package name */
    private final long f7425u;

    /* renamed from: u0, reason: collision with root package name */
    private androidx.media3.common.b f7426u0;

    /* renamed from: v, reason: collision with root package name */
    private final long f7427v;

    /* renamed from: v0, reason: collision with root package name */
    private m2 f7428v0;

    /* renamed from: w, reason: collision with root package name */
    private final long f7429w;

    /* renamed from: w0, reason: collision with root package name */
    private int f7430w0;

    /* renamed from: x, reason: collision with root package name */
    private final y0.d f7431x;

    /* renamed from: x0, reason: collision with root package name */
    private int f7432x0;

    /* renamed from: y, reason: collision with root package name */
    private final d f7433y;

    /* renamed from: y0, reason: collision with root package name */
    private long f7434y0;

    /* renamed from: z, reason: collision with root package name */
    private final e f7435z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        public static boolean a(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!y0.n0.C0(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i4 = y0.n0.a;
                if (i4 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i4 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i4 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i4 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        public static void b(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    /* loaded from: classes.dex */
    private static final class c {
        public static s3 a(Context context, y0 y0Var, boolean z4, String str) {
            LogSessionId logSessionId;
            q3 s02 = q3.s0(context);
            if (s02 == null) {
                y0.n.h("ExoPlayerImpl", "MediaMetricsService unavailable.");
                logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
                return new s3(logSessionId, str);
            }
            if (z4) {
                y0Var.C0(s02);
            }
            return new s3(s02.z0(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class d implements androidx.media3.exoplayer.video.i, androidx.media3.exoplayer.audio.e, p1.h, l1.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, m.b, b.InterfaceC0055b, y2.b, v.a {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void P(w.d dVar) {
            dVar.F(y0.this.S);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void A(Surface surface) {
            y0.this.H1(surface);
        }

        @Override // androidx.media3.exoplayer.y2.b
        public void B(final int i4, final boolean z4) {
            y0.this.f7408l.l(30, new m.a() { // from class: androidx.media3.exoplayer.f1
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).E(i4, z4);
                }
            });
        }

        @Override // androidx.media3.exoplayer.v.a
        public void C(boolean z4) {
            y0.this.O1();
        }

        @Override // androidx.media3.exoplayer.m.b
        public void D(float f4) {
            y0.this.C1();
        }

        @Override // androidx.media3.exoplayer.m.b
        public void E(int i4) {
            y0.this.K1(y0.this.l(), i4, y0.Q0(i4));
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void a(AudioSink.a aVar) {
            y0.this.f7420r.a(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void b(AudioSink.a aVar) {
            y0.this.f7420r.b(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void c(Exception exc) {
            y0.this.f7420r.c(exc);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void d(String str) {
            y0.this.f7420r.d(str);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void e(String str, long j2, long j4) {
            y0.this.f7420r.e(str, j2, j4);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void f(String str) {
            y0.this.f7420r.f(str);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void g(String str, long j2, long j4) {
            y0.this.f7420r.g(str, j2, j4);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void h(o oVar) {
            y0.this.f7401h0 = oVar;
            y0.this.f7420r.h(oVar);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void i(o oVar) {
            y0.this.f7399g0 = oVar;
            y0.this.f7420r.i(oVar);
        }

        @Override // androidx.media3.exoplayer.y2.b
        public void j(int i4) {
            final v0.l I0 = y0.I0(y0.this.C);
            if (I0.equals(y0.this.f7422s0)) {
                return;
            }
            y0.this.f7422s0 = I0;
            y0.this.f7408l.l(29, new m.a() { // from class: androidx.media3.exoplayer.e1
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).T(v0.l.this);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void k(long j2) {
            y0.this.f7420r.k(j2);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void l(androidx.media3.common.a aVar, p pVar) {
            y0.this.V = aVar;
            y0.this.f7420r.l(aVar, pVar);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void m(Exception exc) {
            y0.this.f7420r.m(exc);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void n(o oVar) {
            y0.this.f7420r.n(oVar);
            y0.this.V = null;
            y0.this.f7401h0 = null;
        }

        @Override // androidx.media3.exoplayer.video.i
        public void o(int i4, long j2) {
            y0.this.f7420r.o(i4, j2);
        }

        @Override // p1.h
        public void onCues(final List list) {
            y0.this.f7408l.l(27, new m.a() { // from class: androidx.media3.exoplayer.d1
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).onCues(list);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void onSkipSilenceEnabledChanged(final boolean z4) {
            if (y0.this.f7409l0 == z4) {
                return;
            }
            y0.this.f7409l0 = z4;
            y0.this.f7408l.l(23, new m.a() { // from class: androidx.media3.exoplayer.i1
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).onSkipSilenceEnabledChanged(z4);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
            y0.this.G1(surfaceTexture);
            y0.this.w1(i4, i5);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            y0.this.H1(null);
            y0.this.w1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
            y0.this.w1(i4, i5);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // androidx.media3.exoplayer.video.i
        public void onVideoSizeChanged(final v0.h0 h0Var) {
            y0.this.f7424t0 = h0Var;
            y0.this.f7408l.l(25, new m.a() { // from class: androidx.media3.exoplayer.g1
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).onVideoSizeChanged(v0.h0.this);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.i
        public void p(Object obj, long j2) {
            y0.this.f7420r.p(obj, j2);
            if (y0.this.X == obj) {
                y0.this.f7408l.l(26, new m.a() { // from class: androidx.media3.exoplayer.h1
                    @Override // y0.m.a
                    public final void invoke(Object obj2) {
                        ((w.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // l1.b
        public void q(final Metadata metadata) {
            y0 y0Var = y0.this;
            y0Var.f7426u0 = y0Var.f7426u0.a().L(metadata).I();
            androidx.media3.common.b F0 = y0.this.F0();
            if (!F0.equals(y0.this.S)) {
                y0.this.S = F0;
                y0.this.f7408l.i(14, new m.a() { // from class: androidx.media3.exoplayer.b1
                    @Override // y0.m.a
                    public final void invoke(Object obj) {
                        y0.d.this.P((w.d) obj);
                    }
                });
            }
            y0.this.f7408l.i(28, new m.a() { // from class: androidx.media3.exoplayer.c1
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).q(Metadata.this);
                }
            });
            y0.this.f7408l.f();
        }

        @Override // androidx.media3.exoplayer.video.i
        public void r(androidx.media3.common.a aVar, p pVar) {
            y0.this.U = aVar;
            y0.this.f7420r.r(aVar, pVar);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void s(o oVar) {
            y0.this.f7420r.s(oVar);
            y0.this.U = null;
            y0.this.f7399g0 = null;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i4, int i5, int i6) {
            y0.this.w1(i5, i6);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (y0.this.f7389b0) {
                y0.this.H1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (y0.this.f7389b0) {
                y0.this.H1(null);
            }
            y0.this.w1(0, 0);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void t(Exception exc) {
            y0.this.f7420r.t(exc);
        }

        @Override // p1.h
        public void u(final x0.b bVar) {
            y0.this.f7411m0 = bVar;
            y0.this.f7408l.l(27, new m.a() { // from class: androidx.media3.exoplayer.a1
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).u(x0.b.this);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void v(int i4, long j2, long j4) {
            y0.this.f7420r.v(i4, j2, j4);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void w(long j2, int i4) {
            y0.this.f7420r.w(j2, i4);
        }

        @Override // androidx.media3.exoplayer.b.InterfaceC0055b
        public void x() {
            y0.this.K1(false, -1, 3);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void y(Surface surface) {
            y0.this.H1(null);
        }

        @Override // androidx.media3.exoplayer.v.a
        public /* synthetic */ void z(boolean z4) {
            u.a(this, z4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e implements t1.i, u1.a, n2.b {

        /* renamed from: b, reason: collision with root package name */
        private t1.i f7437b;

        /* renamed from: c, reason: collision with root package name */
        private u1.a f7438c;

        /* renamed from: d, reason: collision with root package name */
        private t1.i f7439d;

        /* renamed from: e, reason: collision with root package name */
        private u1.a f7440e;

        private e() {
        }

        @Override // t1.i
        public void a(long j2, long j4, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
            t1.i iVar = this.f7439d;
            if (iVar != null) {
                iVar.a(j2, j4, aVar, mediaFormat);
            }
            t1.i iVar2 = this.f7437b;
            if (iVar2 != null) {
                iVar2.a(j2, j4, aVar, mediaFormat);
            }
        }

        @Override // androidx.media3.exoplayer.n2.b
        public void handleMessage(int i4, Object obj) {
            if (i4 == 7) {
                this.f7437b = (t1.i) obj;
                return;
            }
            if (i4 == 8) {
                this.f7438c = (u1.a) obj;
                return;
            }
            if (i4 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f7439d = null;
                this.f7440e = null;
            } else {
                this.f7439d = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f7440e = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }

        @Override // u1.a
        public void onCameraMotion(long j2, float[] fArr) {
            u1.a aVar = this.f7440e;
            if (aVar != null) {
                aVar.onCameraMotion(j2, fArr);
            }
            u1.a aVar2 = this.f7438c;
            if (aVar2 != null) {
                aVar2.onCameraMotion(j2, fArr);
            }
        }

        @Override // u1.a
        public void onCameraMotionReset() {
            u1.a aVar = this.f7440e;
            if (aVar != null) {
                aVar.onCameraMotionReset();
            }
            u1.a aVar2 = this.f7438c;
            if (aVar2 != null) {
                aVar2.onCameraMotionReset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class f implements x1 {
        private final Object a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.source.r f7441b;

        /* renamed from: c, reason: collision with root package name */
        private v0.b0 f7442c;

        public f(Object obj, androidx.media3.exoplayer.source.p pVar) {
            this.a = obj;
            this.f7441b = pVar;
            this.f7442c = pVar.V();
        }

        @Override // androidx.media3.exoplayer.x1
        public v0.b0 a() {
            return this.f7442c;
        }

        public void b(v0.b0 b0Var) {
            this.f7442c = b0Var;
        }

        @Override // androidx.media3.exoplayer.x1
        public Object getUid() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    private final class g extends AudioDeviceCallback {
        private g() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (y0.this.W0() && y0.this.f7428v0.f6569n == 3) {
                y0 y0Var = y0.this;
                y0Var.M1(y0Var.f7428v0.f6567l, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (y0.this.W0()) {
                return;
            }
            y0 y0Var = y0.this;
            y0Var.M1(y0Var.f7428v0.f6567l, 1, 3);
        }
    }

    static {
        v0.s.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y0(v.b bVar, v0.w wVar) {
        boolean z4;
        y2 y2Var;
        y0.g gVar = new y0.g();
        this.f7392d = gVar;
        try {
            y0.n.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + y0.n0.e + "]");
            Context applicationContext = bVar.a.getApplicationContext();
            this.f7394e = applicationContext;
            e1.a aVar = (e1.a) bVar.f7151i.apply(bVar.f7144b);
            this.f7420r = aVar;
            this.f7417p0 = bVar.f7153k;
            this.f7405j0 = bVar.f7154l;
            this.f7393d0 = bVar.f7160r;
            this.f7395e0 = bVar.f7161s;
            this.f7409l0 = bVar.f7158p;
            this.F = bVar.A;
            d dVar = new d();
            this.f7433y = dVar;
            e eVar = new e();
            this.f7435z = eVar;
            Handler handler = new Handler(bVar.f7152j);
            q2[] a3 = ((u2) bVar.f7146d.get()).a(handler, dVar, dVar, dVar, dVar);
            this.f7398g = a3;
            y0.a.g(a3.length > 0);
            q1.d0 d0Var = (q1.d0) bVar.f7148f.get();
            this.f7400h = d0Var;
            this.f7418q = (r.a) bVar.f7147e.get();
            r1.e eVar2 = (r1.e) bVar.f7150h.get();
            this.f7423t = eVar2;
            this.f7416p = bVar.f7162t;
            this.N = bVar.f7163u;
            this.f7425u = bVar.f7164v;
            this.f7427v = bVar.f7165w;
            this.f7429w = bVar.f7166x;
            this.Q = bVar.B;
            Looper looper = bVar.f7152j;
            this.f7421s = looper;
            y0.d dVar2 = bVar.f7144b;
            this.f7431x = dVar2;
            v0.w wVar2 = wVar == null ? this : wVar;
            this.f7396f = wVar2;
            boolean z5 = bVar.F;
            this.H = z5;
            this.f7408l = new y0.m(looper, dVar2, new m.b() { // from class: androidx.media3.exoplayer.l0
                @Override // y0.m.b
                public final void a(Object obj, v0.o oVar) {
                    y0.this.a1((w.d) obj, oVar);
                }
            });
            this.f7410m = new CopyOnWriteArraySet();
            this.f7414o = new ArrayList();
            this.O = new u.a(0);
            this.P = v.c.f7169b;
            q1.e0 e0Var = new q1.e0(new t2[a3.length], new q1.y[a3.length], v0.e0.f13915b, null);
            this.f7388b = e0Var;
            this.f7412n = new b0.b();
            w.b e4 = new w.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).d(29, d0Var.g()).d(23, bVar.f7159q).d(25, bVar.f7159q).d(33, bVar.f7159q).d(26, bVar.f7159q).d(34, bVar.f7159q).e();
            this.f7390c = e4;
            this.R = new w.b.a().b(e4).a(4).a(10).e();
            this.f7402i = dVar2.a(looper, null);
            m1.f fVar = new m1.f() { // from class: androidx.media3.exoplayer.m0
                @Override // androidx.media3.exoplayer.m1.f
                public final void a(m1.e eVar3) {
                    y0.this.c1(eVar3);
                }
            };
            this.f7404j = fVar;
            this.f7428v0 = m2.k(e0Var);
            aVar.U(wVar2, looper);
            int i4 = y0.n0.a;
            m1 m1Var = new m1(a3, d0Var, e0Var, (p1) bVar.f7149g.get(), eVar2, this.I, this.J, aVar, this.N, bVar.f7167y, bVar.f7168z, this.Q, bVar.H, looper, dVar2, fVar, i4 < 31 ? new s3(bVar.G) : c.a(applicationContext, this, bVar.C, bVar.G), bVar.D, this.P);
            this.f7406k = m1Var;
            this.f7407k0 = 1.0f;
            this.I = 0;
            androidx.media3.common.b bVar2 = androidx.media3.common.b.H;
            this.S = bVar2;
            this.T = bVar2;
            this.f7426u0 = bVar2;
            this.f7430w0 = -1;
            if (i4 < 21) {
                z4 = false;
                this.f7403i0 = X0(0);
            } else {
                z4 = false;
                this.f7403i0 = y0.n0.I(applicationContext);
            }
            this.f7411m0 = x0.b.f14460c;
            this.f7413n0 = true;
            w(aVar);
            eVar2.e(new Handler(looper), aVar);
            D0(dVar);
            long j2 = bVar.f7145c;
            if (j2 > 0) {
                m1Var.z(j2);
            }
            androidx.media3.exoplayer.b bVar3 = new androidx.media3.exoplayer.b(bVar.a, handler, dVar);
            this.A = bVar3;
            bVar3.b(bVar.f7157o);
            m mVar = new m(bVar.a, handler, dVar);
            this.B = mVar;
            mVar.m(bVar.f7155m ? this.f7405j0 : null);
            if (!z5 || i4 < 23) {
                y2Var = null;
            } else {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.G = audioManager;
                y2Var = null;
                b.b(audioManager, new g(), new Handler(looper));
            }
            if (bVar.f7159q) {
                y2 y2Var2 = new y2(bVar.a, handler, dVar);
                this.C = y2Var2;
                y2Var2.h(y0.n0.i0(this.f7405j0.f13794c));
            } else {
                this.C = y2Var;
            }
            a3 a3Var = new a3(bVar.a);
            this.D = a3Var;
            a3Var.a(bVar.f7156n != 0 ? true : z4);
            b3 b3Var = new b3(bVar.a);
            this.E = b3Var;
            b3Var.a(bVar.f7156n == 2 ? true : z4);
            this.f7422s0 = I0(this.C);
            this.f7424t0 = v0.h0.f13948e;
            this.f7397f0 = y0.c0.f14575c;
            d0Var.k(this.f7405j0);
            A1(1, 10, Integer.valueOf(this.f7403i0));
            A1(2, 10, Integer.valueOf(this.f7403i0));
            A1(1, 3, this.f7405j0);
            A1(2, 4, Integer.valueOf(this.f7393d0));
            A1(2, 5, Integer.valueOf(this.f7395e0));
            A1(1, 9, Boolean.valueOf(this.f7409l0));
            A1(2, 7, eVar);
            A1(6, 8, eVar);
            B1(16, Integer.valueOf(this.f7417p0));
            gVar.e();
        } catch (Throwable th) {
            this.f7392d.e();
            throw th;
        }
    }

    private void A1(int i4, int i5, Object obj) {
        for (q2 q2Var : this.f7398g) {
            if (i4 == -1 || q2Var.c() == i4) {
                K0(q2Var).n(i5).m(obj).l();
            }
        }
    }

    private void B1(int i4, Object obj) {
        A1(-1, i4, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1() {
        A1(1, 2, Float.valueOf(this.f7407k0 * this.B.g()));
    }

    private List E0(int i4, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            l2.c cVar = new l2.c((androidx.media3.exoplayer.source.r) list.get(i5), this.f7416p);
            arrayList.add(cVar);
            this.f7414o.add(i5 + i4, new f(cVar.f6500b, cVar.a));
        }
        this.O = this.O.g(i4, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public androidx.media3.common.b F0() {
        v0.b0 j2 = j();
        if (j2.q()) {
            return this.f7426u0;
        }
        return this.f7426u0.a().K(j2.n(t(), this.a).f13827c.f13989e).I();
    }

    private void F1(List list, int i4, long j2, boolean z4) {
        int i5;
        long j4;
        int P0 = P0(this.f7428v0);
        long currentPosition = getCurrentPosition();
        this.K++;
        if (!this.f7414o.isEmpty()) {
            y1(0, this.f7414o.size());
        }
        List E0 = E0(0, list);
        v0.b0 J0 = J0();
        if (!J0.q() && i4 >= J0.p()) {
            throw new IllegalSeekPositionException(J0, i4, j2);
        }
        if (z4) {
            j4 = -9223372036854775807L;
            i5 = J0.a(this.J);
        } else if (i4 == -1) {
            i5 = P0;
            j4 = currentPosition;
        } else {
            i5 = i4;
            j4 = j2;
        }
        m2 u12 = u1(this.f7428v0, J0, v1(J0, i5, j4));
        int i6 = u12.f6560e;
        if (i5 != -1 && i6 != 1) {
            i6 = (J0.q() || i5 >= J0.p()) ? 4 : 2;
        }
        m2 h4 = u12.h(i6);
        this.f7406k.U0(E0, i5, y0.n0.G0(j4), this.O);
        L1(h4, 0, (this.f7428v0.f6557b.a.equals(h4.f6557b.a) || this.f7428v0.a.q()) ? false : true, 4, O0(h4), -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        H1(surface);
        this.Y = surface;
    }

    private int H0(boolean z4, int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (!this.H) {
            return 0;
        }
        if (!z4 || W0()) {
            return (z4 || this.f7428v0.f6569n != 3) ? 0 : 3;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z4 = false;
        for (q2 q2Var : this.f7398g) {
            if (q2Var.c() == 2) {
                arrayList.add(K0(q2Var).n(1).m(obj).l());
            }
        }
        Object obj2 = this.X;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n2) it.next()).a(this.F);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z4 = true;
            }
            Object obj3 = this.X;
            Surface surface = this.Y;
            if (obj3 == surface) {
                surface.release();
                this.Y = null;
            }
        }
        this.X = obj;
        if (z4) {
            I1(ExoPlaybackException.e(new ExoTimeoutException(3), 1003));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v0.l I0(y2 y2Var) {
        return new l.b(0).g(y2Var != null ? y2Var.d() : 0).f(y2Var != null ? y2Var.c() : 0).e();
    }

    private void I1(ExoPlaybackException exoPlaybackException) {
        m2 m2Var = this.f7428v0;
        m2 c2 = m2Var.c(m2Var.f6557b);
        c2.f6572q = c2.f6574s;
        c2.f6573r = 0L;
        m2 h4 = c2.h(1);
        if (exoPlaybackException != null) {
            h4 = h4.f(exoPlaybackException);
        }
        this.K++;
        this.f7406k.m1();
        L1(h4, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private v0.b0 J0() {
        return new o2(this.f7414o, this.O);
    }

    private void J1() {
        w.b bVar = this.R;
        w.b M = y0.n0.M(this.f7396f, this.f7390c);
        this.R = M;
        if (M.equals(bVar)) {
            return;
        }
        this.f7408l.i(13, new m.a() { // from class: androidx.media3.exoplayer.p0
            @Override // y0.m.a
            public final void invoke(Object obj) {
                y0.this.f1((w.d) obj);
            }
        });
    }

    private n2 K0(n2.b bVar) {
        int P0 = P0(this.f7428v0);
        m1 m1Var = this.f7406k;
        v0.b0 b0Var = this.f7428v0.a;
        if (P0 == -1) {
            P0 = 0;
        }
        return new n2(m1Var, bVar, b0Var, P0, this.f7431x, m1Var.G());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K1(boolean z4, int i4, int i5) {
        boolean z5 = z4 && i4 != -1;
        int H0 = H0(z5, i4);
        m2 m2Var = this.f7428v0;
        if (m2Var.f6567l == z5 && m2Var.f6569n == H0 && m2Var.f6568m == i5) {
            return;
        }
        M1(z5, i5, H0);
    }

    private Pair L0(m2 m2Var, m2 m2Var2, boolean z4, int i4, boolean z5, boolean z6) {
        v0.b0 b0Var = m2Var2.a;
        v0.b0 b0Var2 = m2Var.a;
        if (b0Var2.q() && b0Var.q()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i5 = 3;
        if (b0Var2.q() != b0Var.q()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (b0Var.n(b0Var.h(m2Var2.f6557b.a, this.f7412n).f13811c, this.a).a.equals(b0Var2.n(b0Var2.h(m2Var.f6557b.a, this.f7412n).f13811c, this.a).a)) {
            return (z4 && i4 == 0 && m2Var2.f6557b.f7060d < m2Var.f6557b.f7060d) ? new Pair(Boolean.TRUE, 0) : (z4 && i4 == 1 && z6) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z4 && i4 == 0) {
            i5 = 1;
        } else if (z4 && i4 == 1) {
            i5 = 2;
        } else if (!z5) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i5));
    }

    private void L1(final m2 m2Var, final int i4, boolean z4, final int i5, long j2, int i6, boolean z5) {
        m2 m2Var2 = this.f7428v0;
        this.f7428v0 = m2Var;
        boolean equals = m2Var2.a.equals(m2Var.a);
        Pair L0 = L0(m2Var, m2Var2, z4, i5, !equals, z5);
        boolean booleanValue = ((Boolean) L0.first).booleanValue();
        final int intValue = ((Integer) L0.second).intValue();
        if (booleanValue) {
            r2 = m2Var.a.q() ? null : m2Var.a.n(m2Var.a.h(m2Var.f6557b.a, this.f7412n).f13811c, this.a).f13827c;
            this.f7426u0 = androidx.media3.common.b.H;
        }
        if (booleanValue || !m2Var2.f6565j.equals(m2Var.f6565j)) {
            this.f7426u0 = this.f7426u0.a().M(m2Var.f6565j).I();
        }
        androidx.media3.common.b F0 = F0();
        boolean equals2 = F0.equals(this.S);
        this.S = F0;
        boolean z6 = m2Var2.f6567l != m2Var.f6567l;
        boolean z7 = m2Var2.f6560e != m2Var.f6560e;
        if (z7 || z6) {
            O1();
        }
        boolean z8 = m2Var2.f6562g;
        boolean z9 = m2Var.f6562g;
        boolean z10 = z8 != z9;
        if (z10) {
            N1(z9);
        }
        if (!equals) {
            this.f7408l.i(0, new m.a() { // from class: androidx.media3.exoplayer.d0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.g1(m2.this, i4, (w.d) obj);
                }
            });
        }
        if (z4) {
            final w.e T0 = T0(i5, m2Var2, i6);
            final w.e S0 = S0(j2);
            this.f7408l.i(11, new m.a() { // from class: androidx.media3.exoplayer.t0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.h1(i5, T0, S0, (w.d) obj);
                }
            });
        }
        if (booleanValue) {
            this.f7408l.i(1, new m.a() { // from class: androidx.media3.exoplayer.u0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).Y(v0.r.this, intValue);
                }
            });
        }
        if (m2Var2.f6561f != m2Var.f6561f) {
            this.f7408l.i(10, new m.a() { // from class: androidx.media3.exoplayer.v0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.j1(m2.this, (w.d) obj);
                }
            });
            if (m2Var.f6561f != null) {
                this.f7408l.i(10, new m.a() { // from class: androidx.media3.exoplayer.w0
                    @Override // y0.m.a
                    public final void invoke(Object obj) {
                        y0.k1(m2.this, (w.d) obj);
                    }
                });
            }
        }
        q1.e0 e0Var = m2Var2.f6564i;
        q1.e0 e0Var2 = m2Var.f6564i;
        if (e0Var != e0Var2) {
            this.f7400h.h(e0Var2.f13164e);
            this.f7408l.i(2, new m.a() { // from class: androidx.media3.exoplayer.x0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.l1(m2.this, (w.d) obj);
                }
            });
        }
        if (!equals2) {
            final androidx.media3.common.b bVar = this.S;
            this.f7408l.i(14, new m.a() { // from class: androidx.media3.exoplayer.e0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    ((w.d) obj).F(androidx.media3.common.b.this);
                }
            });
        }
        if (z10) {
            this.f7408l.i(3, new m.a() { // from class: androidx.media3.exoplayer.f0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.n1(m2.this, (w.d) obj);
                }
            });
        }
        if (z7 || z6) {
            this.f7408l.i(-1, new m.a() { // from class: androidx.media3.exoplayer.g0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.o1(m2.this, (w.d) obj);
                }
            });
        }
        if (z7) {
            this.f7408l.i(4, new m.a() { // from class: androidx.media3.exoplayer.h0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.p1(m2.this, (w.d) obj);
                }
            });
        }
        if (z6 || m2Var2.f6568m != m2Var.f6568m) {
            this.f7408l.i(5, new m.a() { // from class: androidx.media3.exoplayer.o0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.q1(m2.this, (w.d) obj);
                }
            });
        }
        if (m2Var2.f6569n != m2Var.f6569n) {
            this.f7408l.i(6, new m.a() { // from class: androidx.media3.exoplayer.q0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.r1(m2.this, (w.d) obj);
                }
            });
        }
        if (m2Var2.n() != m2Var.n()) {
            this.f7408l.i(7, new m.a() { // from class: androidx.media3.exoplayer.r0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.s1(m2.this, (w.d) obj);
                }
            });
        }
        if (!m2Var2.f6570o.equals(m2Var.f6570o)) {
            this.f7408l.i(12, new m.a() { // from class: androidx.media3.exoplayer.s0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.t1(m2.this, (w.d) obj);
                }
            });
        }
        J1();
        this.f7408l.f();
        if (m2Var2.f6571p != m2Var.f6571p) {
            Iterator it = this.f7410m.iterator();
            while (it.hasNext()) {
                ((v.a) it.next()).C(m2Var.f6571p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M1(boolean z4, int i4, int i5) {
        this.K++;
        m2 m2Var = this.f7428v0;
        if (m2Var.f6571p) {
            m2Var = m2Var.a();
        }
        m2 e4 = m2Var.e(z4, i4, i5);
        this.f7406k.X0(z4, i4, i5);
        L1(e4, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private long N0(m2 m2Var) {
        if (!m2Var.f6557b.b()) {
            return y0.n0.j1(O0(m2Var));
        }
        m2Var.a.h(m2Var.f6557b.a, this.f7412n);
        return m2Var.f6558c == -9223372036854775807L ? m2Var.a.n(P0(m2Var), this.a).b() : this.f7412n.m() + y0.n0.j1(m2Var.f6558c);
    }

    private void N1(boolean z4) {
    }

    private long O0(m2 m2Var) {
        if (m2Var.a.q()) {
            return y0.n0.G0(this.f7434y0);
        }
        long m4 = m2Var.f6571p ? m2Var.m() : m2Var.f6574s;
        return m2Var.f6557b.b() ? m4 : x1(m2Var.a, m2Var.f6557b, m4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O1() {
        int s4 = s();
        if (s4 != 1) {
            if (s4 == 2 || s4 == 3) {
                this.D.b(l() && !Y0());
                this.E.b(l());
                return;
            } else if (s4 != 4) {
                throw new IllegalStateException();
            }
        }
        this.D.b(false);
        this.E.b(false);
    }

    private int P0(m2 m2Var) {
        return m2Var.a.q() ? this.f7430w0 : m2Var.a.h(m2Var.f6557b.a, this.f7412n).f13811c;
    }

    private void P1() {
        this.f7392d.b();
        if (Thread.currentThread() != M0().getThread()) {
            String F = y0.n0.F("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", new Object[]{Thread.currentThread().getName(), M0().getThread().getName()});
            if (this.f7413n0) {
                throw new IllegalStateException(F);
            }
            y0.n.i("ExoPlayerImpl", F, this.f7415o0 ? null : new IllegalStateException());
            this.f7415o0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int Q0(int i4) {
        return i4 == -1 ? 2 : 1;
    }

    private w.e S0(long j2) {
        v0.r rVar;
        Object obj;
        int i4;
        Object obj2;
        int t4 = t();
        if (this.f7428v0.a.q()) {
            rVar = null;
            obj = null;
            i4 = -1;
            obj2 = null;
        } else {
            m2 m2Var = this.f7428v0;
            Object obj3 = m2Var.f6557b.a;
            m2Var.a.h(obj3, this.f7412n);
            i4 = this.f7428v0.a.b(obj3);
            obj = obj3;
            obj2 = this.f7428v0.a.n(t4, this.a).a;
            rVar = this.a.f13827c;
        }
        long j12 = y0.n0.j1(j2);
        long j13 = this.f7428v0.f6557b.b() ? y0.n0.j1(U0(this.f7428v0)) : j12;
        r.b bVar = this.f7428v0.f6557b;
        return new w.e(obj2, t4, rVar, obj, i4, j12, j13, bVar.f7058b, bVar.f7059c);
    }

    private w.e T0(int i4, m2 m2Var, int i5) {
        int i6;
        Object obj;
        v0.r rVar;
        Object obj2;
        int i7;
        long j2;
        long U0;
        b0.b bVar = new b0.b();
        if (m2Var.a.q()) {
            i6 = i5;
            obj = null;
            rVar = null;
            obj2 = null;
            i7 = -1;
        } else {
            Object obj3 = m2Var.f6557b.a;
            m2Var.a.h(obj3, bVar);
            int i8 = bVar.f13811c;
            int b2 = m2Var.a.b(obj3);
            Object obj4 = m2Var.a.n(i8, this.a).a;
            rVar = this.a.f13827c;
            obj2 = obj3;
            i7 = b2;
            obj = obj4;
            i6 = i8;
        }
        if (i4 == 0) {
            if (m2Var.f6557b.b()) {
                r.b bVar2 = m2Var.f6557b;
                j2 = bVar.b(bVar2.f7058b, bVar2.f7059c);
                U0 = U0(m2Var);
            } else {
                j2 = m2Var.f6557b.f7061e != -1 ? U0(this.f7428v0) : bVar.f13813e + bVar.f13812d;
                U0 = j2;
            }
        } else if (m2Var.f6557b.b()) {
            j2 = m2Var.f6574s;
            U0 = U0(m2Var);
        } else {
            j2 = bVar.f13813e + m2Var.f6574s;
            U0 = j2;
        }
        long j12 = y0.n0.j1(j2);
        long j13 = y0.n0.j1(U0);
        r.b bVar3 = m2Var.f6557b;
        return new w.e(obj, i6, rVar, obj2, i7, j12, j13, bVar3.f7058b, bVar3.f7059c);
    }

    private static long U0(m2 m2Var) {
        b0.c cVar = new b0.c();
        b0.b bVar = new b0.b();
        m2Var.a.h(m2Var.f6557b.a, bVar);
        return m2Var.f6558c == -9223372036854775807L ? m2Var.a.n(bVar.f13811c, cVar).c() : bVar.n() + m2Var.f6558c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public void b1(m1.e eVar) {
        long j2;
        int i4 = this.K - eVar.f6546c;
        this.K = i4;
        boolean z4 = true;
        if (eVar.f6547d) {
            this.L = eVar.f6548e;
            this.M = true;
        }
        if (i4 == 0) {
            v0.b0 b0Var = eVar.f6545b.a;
            if (!this.f7428v0.a.q() && b0Var.q()) {
                this.f7430w0 = -1;
                this.f7434y0 = 0L;
                this.f7432x0 = 0;
            }
            if (!b0Var.q()) {
                List F = ((o2) b0Var).F();
                y0.a.g(F.size() == this.f7414o.size());
                for (int i5 = 0; i5 < F.size(); i5++) {
                    ((f) this.f7414o.get(i5)).b((v0.b0) F.get(i5));
                }
            }
            long j4 = -9223372036854775807L;
            if (this.M) {
                if (eVar.f6545b.f6557b.equals(this.f7428v0.f6557b) && eVar.f6545b.f6559d == this.f7428v0.f6574s) {
                    z4 = false;
                }
                if (z4) {
                    if (b0Var.q() || eVar.f6545b.f6557b.b()) {
                        j2 = eVar.f6545b.f6559d;
                    } else {
                        m2 m2Var = eVar.f6545b;
                        j2 = x1(b0Var, m2Var.f6557b, m2Var.f6559d);
                    }
                    j4 = j2;
                }
            } else {
                z4 = false;
            }
            this.M = false;
            L1(eVar.f6545b, 1, z4, this.L, j4, -1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean W0() {
        AudioManager audioManager = this.G;
        if (audioManager == null || y0.n0.a < 23) {
            return true;
        }
        return b.a(this.f7394e, audioManager.getDevices(2));
    }

    private int X0(int i4) {
        AudioTrack audioTrack = this.W;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i4) {
            this.W.release();
            this.W = null;
        }
        if (this.W == null) {
            this.W = new AudioTrack(3, 4000, 4, 2, 2, 0, i4);
        }
        return this.W.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(w.d dVar, v0.o oVar) {
        dVar.H(this.f7396f, new w.c(oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1(final m1.e eVar) {
        this.f7402i.f(new Runnable() { // from class: androidx.media3.exoplayer.n0
            @Override // java.lang.Runnable
            public final void run() {
                y0.this.b1(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d1(w.d dVar) {
        dVar.onPlayerError(ExoPlaybackException.e(new ExoTimeoutException(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(w.d dVar) {
        dVar.Z(this.R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g1(m2 m2Var, int i4, w.d dVar) {
        dVar.I(m2Var.a, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h1(int i4, w.e eVar, w.e eVar2, w.d dVar) {
        dVar.P(i4);
        dVar.X(eVar, eVar2, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j1(m2 m2Var, w.d dVar) {
        dVar.V(m2Var.f6561f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k1(m2 m2Var, w.d dVar) {
        dVar.onPlayerError(m2Var.f6561f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l1(m2 m2Var, w.d dVar) {
        dVar.D(m2Var.f6564i.f13163d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n1(m2 m2Var, w.d dVar) {
        dVar.x(m2Var.f6562g);
        dVar.onIsLoadingChanged(m2Var.f6562g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o1(m2 m2Var, w.d dVar) {
        dVar.onPlayerStateChanged(m2Var.f6567l, m2Var.f6560e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p1(m2 m2Var, w.d dVar) {
        dVar.onPlaybackStateChanged(m2Var.f6560e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q1(m2 m2Var, w.d dVar) {
        dVar.onPlayWhenReadyChanged(m2Var.f6567l, m2Var.f6568m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r1(m2 m2Var, w.d dVar) {
        dVar.onPlaybackSuppressionReasonChanged(m2Var.f6569n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s1(m2 m2Var, w.d dVar) {
        dVar.onIsPlayingChanged(m2Var.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t1(m2 m2Var, w.d dVar) {
        dVar.j(m2Var.f6570o);
    }

    private m2 u1(m2 m2Var, v0.b0 b0Var, Pair pair) {
        y0.a.a(b0Var.q() || pair != null);
        v0.b0 b0Var2 = m2Var.a;
        long N0 = N0(m2Var);
        m2 j2 = m2Var.j(b0Var);
        if (b0Var.q()) {
            r.b l4 = m2.l();
            long G0 = y0.n0.G0(this.f7434y0);
            m2 c2 = j2.d(l4, G0, G0, G0, 0L, n1.y.f12849d, this.f7388b, ImmutableList.of()).c(l4);
            c2.f6572q = c2.f6574s;
            return c2;
        }
        Object obj = j2.f6557b.a;
        boolean equals = obj.equals(((Pair) y0.n0.h(pair)).first);
        r.b bVar = !equals ? new r.b(pair.first) : j2.f6557b;
        long longValue = ((Long) pair.second).longValue();
        long G02 = y0.n0.G0(N0);
        if (!b0Var2.q()) {
            G02 -= b0Var2.h(obj, this.f7412n).n();
        }
        if (!equals || longValue < G02) {
            y0.a.g(!bVar.b());
            m2 c4 = j2.d(bVar, longValue, longValue, longValue, 0L, !equals ? n1.y.f12849d : j2.f6563h, !equals ? this.f7388b : j2.f6564i, !equals ? ImmutableList.of() : j2.f6565j).c(bVar);
            c4.f6572q = longValue;
            return c4;
        }
        if (longValue == G02) {
            int b2 = b0Var.b(j2.f6566k.a);
            if (b2 == -1 || b0Var.f(b2, this.f7412n).f13811c != b0Var.h(bVar.a, this.f7412n).f13811c) {
                b0Var.h(bVar.a, this.f7412n);
                long b5 = bVar.b() ? this.f7412n.b(bVar.f7058b, bVar.f7059c) : this.f7412n.f13812d;
                j2 = j2.d(bVar, j2.f6574s, j2.f6574s, j2.f6559d, b5 - j2.f6574s, j2.f6563h, j2.f6564i, j2.f6565j).c(bVar);
                j2.f6572q = b5;
            }
        } else {
            y0.a.g(!bVar.b());
            long max = Math.max(0L, j2.f6573r - (longValue - G02));
            long j4 = j2.f6572q;
            if (j2.f6566k.equals(j2.f6557b)) {
                j4 = longValue + max;
            }
            j2 = j2.d(bVar, longValue, longValue, longValue, max, j2.f6563h, j2.f6564i, j2.f6565j);
            j2.f6572q = j4;
        }
        return j2;
    }

    private Pair v1(v0.b0 b0Var, int i4, long j2) {
        if (b0Var.q()) {
            this.f7430w0 = i4;
            if (j2 == -9223372036854775807L) {
                j2 = 0;
            }
            this.f7434y0 = j2;
            this.f7432x0 = 0;
            return null;
        }
        if (i4 == -1 || i4 >= b0Var.p()) {
            i4 = b0Var.a(this.J);
            j2 = b0Var.n(i4, this.a).b();
        }
        return b0Var.j(this.a, this.f7412n, i4, y0.n0.G0(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w1(final int i4, final int i5) {
        if (i4 == this.f7397f0.b() && i5 == this.f7397f0.a()) {
            return;
        }
        this.f7397f0 = new y0.c0(i4, i5);
        this.f7408l.l(24, new m.a() { // from class: androidx.media3.exoplayer.j0
            @Override // y0.m.a
            public final void invoke(Object obj) {
                ((w.d) obj).onSurfaceSizeChanged(i4, i5);
            }
        });
        A1(2, 14, new y0.c0(i4, i5));
    }

    private long x1(v0.b0 b0Var, r.b bVar, long j2) {
        b0Var.h(bVar.a, this.f7412n);
        return j2 + this.f7412n.n();
    }

    private void y1(int i4, int i5) {
        for (int i6 = i5 - 1; i6 >= i4; i6--) {
            this.f7414o.remove(i6);
        }
        this.O = this.O.a(i4, i5);
    }

    private void z1() {
        if (this.f7387a0 != null) {
            K0(this.f7435z).n(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND).m(null).l();
            this.f7387a0.h(this.f7433y);
            this.f7387a0 = null;
        }
        TextureView textureView = this.f7391c0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f7433y) {
                y0.n.h("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f7391c0.setSurfaceTextureListener(null);
            }
            this.f7391c0 = null;
        }
        SurfaceHolder surfaceHolder = this.Z;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f7433y);
            this.Z = null;
        }
    }

    public void C0(e1.c cVar) {
        this.f7420r.S((e1.c) y0.a.e(cVar));
    }

    public void D0(v.a aVar) {
        this.f7410m.add(aVar);
    }

    public void D1(List list) {
        P1();
        E1(list, true);
    }

    public void E1(List list, boolean z4) {
        P1();
        F1(list, -1, -9223372036854775807L, z4);
    }

    public void G0() {
        P1();
        z1();
        H1(null);
        w1(0, 0);
    }

    public Looper M0() {
        return this.f7421s;
    }

    @Override // v0.w
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public ExoPlaybackException c() {
        P1();
        return this.f7428v0.f6561f;
    }

    public boolean Y0() {
        P1();
        return this.f7428v0.f6571p;
    }

    @Override // v0.w
    public long a() {
        P1();
        return y0.n0.j1(this.f7428v0.f6573r);
    }

    @Override // v0.w
    public void b(w.d dVar) {
        P1();
        this.f7408l.k((w.d) y0.a.e(dVar));
    }

    @Override // v0.w
    public void d(boolean z4) {
        P1();
        int p4 = this.B.p(z4, s());
        K1(z4, p4, Q0(p4));
    }

    @Override // v0.w
    public v0.e0 e() {
        P1();
        return this.f7428v0.f6564i.f13163d;
    }

    @Override // v0.w
    public int g() {
        P1();
        if (isPlayingAd()) {
            return this.f7428v0.f6557b.f7058b;
        }
        return -1;
    }

    @Override // v0.w
    public long getCurrentPosition() {
        P1();
        return y0.n0.j1(O0(this.f7428v0));
    }

    @Override // v0.w
    public long getDuration() {
        P1();
        if (!isPlayingAd()) {
            return y();
        }
        m2 m2Var = this.f7428v0;
        r.b bVar = m2Var.f6557b;
        m2Var.a.h(bVar.a, this.f7412n);
        return y0.n0.j1(this.f7412n.b(bVar.f7058b, bVar.f7059c));
    }

    @Override // v0.w
    public float getVolume() {
        P1();
        return this.f7407k0;
    }

    @Override // v0.w
    public int i() {
        P1();
        return this.f7428v0.f6569n;
    }

    @Override // v0.w
    public boolean isPlayingAd() {
        P1();
        return this.f7428v0.f6557b.b();
    }

    @Override // v0.w
    public v0.b0 j() {
        P1();
        return this.f7428v0.a;
    }

    @Override // v0.w
    public void k(TextureView textureView) {
        P1();
        if (textureView == null) {
            G0();
            return;
        }
        z1();
        this.f7391c0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            y0.n.h("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f7433y);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            H1(null);
            w1(0, 0);
        } else {
            G1(surfaceTexture);
            w1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // v0.w
    public boolean l() {
        P1();
        return this.f7428v0.f6567l;
    }

    @Override // v0.w
    public int m() {
        P1();
        if (this.f7428v0.a.q()) {
            return this.f7432x0;
        }
        m2 m2Var = this.f7428v0;
        return m2Var.a.b(m2Var.f6557b.a);
    }

    @Override // v0.w
    public int o() {
        P1();
        if (isPlayingAd()) {
            return this.f7428v0.f6557b.f7059c;
        }
        return -1;
    }

    @Override // v0.w
    public long p() {
        P1();
        return N0(this.f7428v0);
    }

    @Override // v0.w
    public void prepare() {
        P1();
        boolean l4 = l();
        int p4 = this.B.p(l4, 2);
        K1(l4, p4, Q0(p4));
        m2 m2Var = this.f7428v0;
        if (m2Var.f6560e != 1) {
            return;
        }
        m2 f4 = m2Var.f(null);
        m2 h4 = f4.h(f4.a.q() ? 4 : 2);
        this.K++;
        this.f7406k.p0();
        L1(h4, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.exoplayer.v
    public void r(androidx.media3.exoplayer.source.r rVar) {
        P1();
        D1(Collections.singletonList(rVar));
    }

    @Override // androidx.media3.exoplayer.v
    public void release() {
        AudioTrack audioTrack;
        y0.n.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + y0.n0.e + "] [" + v0.s.b() + "]");
        P1();
        if (y0.n0.a < 21 && (audioTrack = this.W) != null) {
            audioTrack.release();
            this.W = null;
        }
        this.A.b(false);
        y2 y2Var = this.C;
        if (y2Var != null) {
            y2Var.g();
        }
        this.D.b(false);
        this.E.b(false);
        this.B.i();
        if (!this.f7406k.r0()) {
            this.f7408l.l(10, new m.a() { // from class: androidx.media3.exoplayer.k0
                @Override // y0.m.a
                public final void invoke(Object obj) {
                    y0.d1((w.d) obj);
                }
            });
        }
        this.f7408l.j();
        this.f7402i.d(null);
        this.f7423t.i(this.f7420r);
        m2 m2Var = this.f7428v0;
        if (m2Var.f6571p) {
            this.f7428v0 = m2Var.a();
        }
        m2 h4 = this.f7428v0.h(1);
        this.f7428v0 = h4;
        m2 c2 = h4.c(h4.f6557b);
        this.f7428v0 = c2;
        c2.f6572q = c2.f6574s;
        this.f7428v0.f6573r = 0L;
        this.f7420r.release();
        this.f7400h.i();
        z1();
        Surface surface = this.Y;
        if (surface != null) {
            surface.release();
            this.Y = null;
        }
        if (this.f7419q0) {
            androidx.appcompat.app.b0.a(y0.a.e(null));
            throw null;
        }
        this.f7411m0 = x0.b.f14460c;
        this.r0 = true;
    }

    @Override // v0.w
    public int s() {
        P1();
        return this.f7428v0.f6560e;
    }

    @Override // v0.w
    public void setVolume(float f4) {
        P1();
        final float n4 = y0.n0.n(f4, 0.0f, 1.0f);
        if (this.f7407k0 == n4) {
            return;
        }
        this.f7407k0 = n4;
        C1();
        this.f7408l.l(22, new m.a() { // from class: androidx.media3.exoplayer.i0
            @Override // y0.m.a
            public final void invoke(Object obj) {
                ((w.d) obj).onVolumeChanged(n4);
            }
        });
    }

    @Override // v0.w
    public void stop() {
        P1();
        this.B.p(l(), 1);
        I1(null);
        this.f7411m0 = new x0.b(ImmutableList.of(), this.f7428v0.f6574s);
    }

    @Override // v0.w
    public int t() {
        P1();
        int P0 = P0(this.f7428v0);
        if (P0 == -1) {
            return 0;
        }
        return P0;
    }

    @Override // v0.w
    public int u() {
        P1();
        return this.I;
    }

    @Override // v0.w
    public boolean v() {
        P1();
        return this.J;
    }

    @Override // v0.w
    public void w(w.d dVar) {
        this.f7408l.c((w.d) y0.a.e(dVar));
    }
}
