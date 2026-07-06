package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioRouting$OnRoutingChangedListener;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.g;
import androidx.media3.exoplayer.audio.k;
import androidx.media3.exoplayer.v;
import com.badlogic.gdx.graphics.GL31;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import e1.s3;
import f1.a0;
import f1.b0;
import f1.c0;
import f1.d0;
import f1.e0;
import f1.f0;
import f1.g0;
import f1.h0;
import f1.i0;
import f1.j0;
import f1.k0;
import f1.l0;
import f1.m0;
import f1.o0;
import f1.t;
import f1.w;
import f1.x;
import f1.y;
import f1.z;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import v0.u;
import v0.v;
import v1.p;
import y0.n0;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: n0, reason: collision with root package name */
    public static boolean f6078n0;

    /* renamed from: o0, reason: collision with root package name */
    private static final Object f6079o0 = new Object();

    /* renamed from: p0, reason: collision with root package name */
    private static ExecutorService f6080p0;

    /* renamed from: q0, reason: collision with root package name */
    private static int f6081q0;
    private j A;
    private v0.b B;
    private i C;
    private i D;
    private v E;
    private boolean F;
    private ByteBuffer G;
    private int H;
    private long I;
    private long J;
    private long K;
    private long L;
    private int M;
    private boolean N;
    private boolean O;
    private long P;
    private float Q;
    private ByteBuffer R;
    private int S;
    private ByteBuffer T;
    private byte[] U;
    private int V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private final Context a;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f6082a0;

    /* renamed from: b, reason: collision with root package name */
    private final w0.a f6083b;

    /* renamed from: b0, reason: collision with root package name */
    private int f6084b0;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6085c;

    /* renamed from: c0, reason: collision with root package name */
    private v0.e f6086c0;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.audio.h f6087d;

    /* renamed from: d0, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.c f6088d0;

    /* renamed from: e, reason: collision with root package name */
    private final n f6089e;

    /* renamed from: e0, reason: collision with root package name */
    private boolean f6090e0;

    /* renamed from: f, reason: collision with root package name */
    private final ImmutableList f6091f;

    /* renamed from: f0, reason: collision with root package name */
    private long f6092f0;

    /* renamed from: g, reason: collision with root package name */
    private final ImmutableList f6093g;

    /* renamed from: g0, reason: collision with root package name */
    private long f6094g0;

    /* renamed from: h, reason: collision with root package name */
    private final y0.g f6095h;

    /* renamed from: h0, reason: collision with root package name */
    private boolean f6096h0;

    /* renamed from: i, reason: collision with root package name */
    private final androidx.media3.exoplayer.audio.g f6097i;

    /* renamed from: i0, reason: collision with root package name */
    private boolean f6098i0;

    /* renamed from: j, reason: collision with root package name */
    private final ArrayDeque f6099j;

    /* renamed from: j0, reason: collision with root package name */
    private Looper f6100j0;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f6101k;

    /* renamed from: k0, reason: collision with root package name */
    private long f6102k0;

    /* renamed from: l, reason: collision with root package name */
    private int f6103l;

    /* renamed from: l0, reason: collision with root package name */
    private long f6104l0;

    /* renamed from: m, reason: collision with root package name */
    private m f6105m;

    /* renamed from: m0, reason: collision with root package name */
    private Handler f6106m0;

    /* renamed from: n, reason: collision with root package name */
    private final k f6107n;

    /* renamed from: o, reason: collision with root package name */
    private final k f6108o;

    /* renamed from: p, reason: collision with root package name */
    private final e f6109p;

    /* renamed from: q, reason: collision with root package name */
    private final d f6110q;

    /* renamed from: r, reason: collision with root package name */
    private final v.a f6111r;

    /* renamed from: s, reason: collision with root package name */
    private s3 f6112s;

    /* renamed from: t, reason: collision with root package name */
    private AudioSink.b f6113t;

    /* renamed from: u, reason: collision with root package name */
    private g f6114u;

    /* renamed from: v, reason: collision with root package name */
    private g f6115v;

    /* renamed from: w, reason: collision with root package name */
    private androidx.media3.common.audio.a f6116w;

    /* renamed from: x, reason: collision with root package name */
    private AudioTrack f6117x;

    /* renamed from: y, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.a f6118y;

    /* renamed from: z, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.b f6119z;

    /* loaded from: classes.dex */
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        public static void a(AudioTrack audioTrack, androidx.media3.exoplayer.audio.c cVar) {
            audioTrack.setPreferredDevice(cVar == null ? null : cVar.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        public static void a(AudioTrack audioTrack, s3 s3Var) {
            LogSessionId logSessionId;
            LogSessionId a = s3Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (d0.a(a, logSessionId)) {
                return;
            }
            e0.a(audioTrack, a);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        androidx.media3.exoplayer.audio.d a(androidx.media3.common.a aVar, v0.b bVar);
    }

    /* loaded from: classes.dex */
    public interface e {
        public static final e a = new k.a().h();

        int a(int i4, int i5, int i6, int i7, int i8, int i9, double d3);
    }

    /* loaded from: classes.dex */
    public static final class f {
        private final Context a;

        /* renamed from: c, reason: collision with root package name */
        private w0.a f6121c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6122d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f6123e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f6124f;

        /* renamed from: h, reason: collision with root package name */
        private d f6126h;

        /* renamed from: i, reason: collision with root package name */
        private v.a f6127i;

        /* renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.audio.a f6120b = androidx.media3.exoplayer.audio.a.f6150c;

        /* renamed from: g, reason: collision with root package name */
        private e f6125g = e.a;

        public f(Context context) {
            this.a = context;
        }

        public DefaultAudioSink i() {
            y0.a.g(!this.f6124f);
            this.f6124f = true;
            if (this.f6121c == null) {
                this.f6121c = new h(new AudioProcessor[0]);
            }
            if (this.f6126h == null) {
                this.f6126h = new androidx.media3.exoplayer.audio.i(this.a);
            }
            return new DefaultAudioSink(this);
        }

        public f j(boolean z4) {
            this.f6123e = z4;
            return this;
        }

        public f k(boolean z4) {
            this.f6122d = z4;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class g {
        public final androidx.media3.common.a a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6128b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6129c;

        /* renamed from: d, reason: collision with root package name */
        public final int f6130d;

        /* renamed from: e, reason: collision with root package name */
        public final int f6131e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6132f;

        /* renamed from: g, reason: collision with root package name */
        public final int f6133g;

        /* renamed from: h, reason: collision with root package name */
        public final int f6134h;

        /* renamed from: i, reason: collision with root package name */
        public final androidx.media3.common.audio.a f6135i;

        /* renamed from: j, reason: collision with root package name */
        public final boolean f6136j;

        /* renamed from: k, reason: collision with root package name */
        public final boolean f6137k;

        /* renamed from: l, reason: collision with root package name */
        public final boolean f6138l;

        public g(androidx.media3.common.a aVar, int i4, int i5, int i6, int i7, int i8, int i9, int i10, androidx.media3.common.audio.a aVar2, boolean z4, boolean z5, boolean z6) {
            this.a = aVar;
            this.f6128b = i4;
            this.f6129c = i5;
            this.f6130d = i6;
            this.f6131e = i7;
            this.f6132f = i8;
            this.f6133g = i9;
            this.f6134h = i10;
            this.f6135i = aVar2;
            this.f6136j = z4;
            this.f6137k = z5;
            this.f6138l = z6;
        }

        private AudioTrack e(v0.b bVar, int i4) {
            int i5 = n0.a;
            return i5 >= 29 ? g(bVar, i4) : i5 >= 21 ? f(bVar, i4) : h(bVar, i4);
        }

        private AudioTrack f(v0.b bVar, int i4) {
            return new AudioTrack(j(bVar, this.f6138l), n0.K(this.f6131e, this.f6132f, this.f6133g), this.f6134h, 1, i4);
        }

        private AudioTrack g(v0.b bVar, int i4) {
            return f0.a(new AudioTrack.Builder().setAudioAttributes(j(bVar, this.f6138l)).setAudioFormat(n0.K(this.f6131e, this.f6132f, this.f6133g)).setTransferMode(1).setBufferSizeInBytes(this.f6134h).setSessionId(i4), this.f6129c == 1).build();
        }

        private AudioTrack h(v0.b bVar, int i4) {
            int i02 = n0.i0(bVar.f13794c);
            return i4 == 0 ? new AudioTrack(i02, this.f6131e, this.f6132f, this.f6133g, this.f6134h, 1) : new AudioTrack(i02, this.f6131e, this.f6132f, this.f6133g, this.f6134h, 1, i4);
        }

        private static AudioAttributes j(v0.b bVar, boolean z4) {
            return z4 ? k() : bVar.a().a;
        }

        private static AudioAttributes k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack a(v0.b bVar, int i4) {
            try {
                AudioTrack e4 = e(bVar, i4);
                int state = e4.getState();
                if (state == 1) {
                    return e4;
                }
                try {
                    e4.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f6131e, this.f6132f, this.f6134h, this.a, m(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e5) {
                throw new AudioSink.InitializationException(0, this.f6131e, this.f6132f, this.f6134h, this.a, m(), e5);
            }
        }

        public AudioSink.a b() {
            return new AudioSink.a(this.f6133g, this.f6131e, this.f6132f, this.f6138l, this.f6129c == 1, this.f6134h);
        }

        public boolean c(g gVar) {
            return gVar.f6129c == this.f6129c && gVar.f6133g == this.f6133g && gVar.f6131e == this.f6131e && gVar.f6132f == this.f6132f && gVar.f6130d == this.f6130d && gVar.f6136j == this.f6136j && gVar.f6137k == this.f6137k;
        }

        public g d(int i4) {
            return new g(this.a, this.f6128b, this.f6129c, this.f6130d, this.f6131e, this.f6132f, this.f6133g, i4, this.f6135i, this.f6136j, this.f6137k, this.f6138l);
        }

        public long i(long j2) {
            return n0.R0(j2, this.f6131e);
        }

        public long l(long j2) {
            return n0.R0(j2, this.a.C);
        }

        public boolean m() {
            return this.f6129c == 1;
        }
    }

    /* loaded from: classes.dex */
    public static class h implements w0.a {
        private final AudioProcessor[] a;

        /* renamed from: b, reason: collision with root package name */
        private final o0 f6139b;

        /* renamed from: c, reason: collision with root package name */
        private final androidx.media3.common.audio.d f6140c;

        public h(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new o0(), new androidx.media3.common.audio.d());
        }

        public h(AudioProcessor[] audioProcessorArr, o0 o0Var, androidx.media3.common.audio.d dVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f6139b = o0Var;
            this.f6140c = dVar;
            audioProcessorArr2[audioProcessorArr.length] = o0Var;
            audioProcessorArr2[audioProcessorArr.length + 1] = dVar;
        }

        @Override // w0.a
        public v0.v a(v0.v vVar) {
            this.f6140c.g(vVar.a);
            this.f6140c.f(vVar.f14112b);
            return vVar;
        }

        @Override // w0.a
        public long b(long j2) {
            return this.f6140c.isActive() ? this.f6140c.e(j2) : j2;
        }

        @Override // w0.a
        public AudioProcessor[] c() {
            return this.a;
        }

        @Override // w0.a
        public long d() {
            return this.f6139b.s();
        }

        @Override // w0.a
        public boolean e(boolean z4) {
            this.f6139b.B(z4);
            return z4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class i {
        public final v0.v a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6141b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6142c;

        private i(v0.v vVar, long j2, long j4) {
            this.a = vVar;
            this.f6141b = j2;
            this.f6142c = j4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class j {
        private final AudioTrack a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.audio.b f6143b;

        /* renamed from: c, reason: collision with root package name */
        private AudioRouting$OnRoutingChangedListener f6144c = new AudioRouting$OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.j
            public final void onRoutingChanged(AudioRouting audioRouting) {
                DefaultAudioSink.j.this.b(audioRouting);
            }
        };

        public j(AudioTrack audioTrack, androidx.media3.exoplayer.audio.b bVar) {
            this.a = audioTrack;
            this.f6143b = bVar;
            g0.a(audioTrack, this.f6144c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(AudioRouting audioRouting) {
            if (this.f6144c == null || j0.a(audioRouting) == null) {
                return;
            }
            this.f6143b.i(j0.a(audioRouting));
        }

        public void c() {
            i0.a(this.a, h0.a(y0.a.e(this.f6144c)));
            this.f6144c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class k {
        private final long a;

        /* renamed from: b, reason: collision with root package name */
        private Exception f6145b;

        /* renamed from: c, reason: collision with root package name */
        private long f6146c;

        public k(long j2) {
            this.a = j2;
        }

        public void a() {
            this.f6145b = null;
        }

        public void b(Exception exc) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f6145b == null) {
                this.f6145b = exc;
                this.f6146c = this.a + elapsedRealtime;
            }
            if (elapsedRealtime >= this.f6146c) {
                Exception exc2 = this.f6145b;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f6145b;
                a();
                throw exc3;
            }
        }
    }

    /* loaded from: classes.dex */
    private final class l implements g.a {
        private l() {
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void a(int i4, long j2) {
            if (DefaultAudioSink.this.f6113t != null) {
                DefaultAudioSink.this.f6113t.g(i4, j2, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f6094g0);
            }
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void b(long j2) {
            y0.n.h("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j2);
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void c(long j2, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j2 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + DefaultAudioSink.this.P() + ", " + DefaultAudioSink.this.Q();
            if (DefaultAudioSink.f6078n0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            y0.n.h("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void d(long j2) {
            if (DefaultAudioSink.this.f6113t != null) {
                DefaultAudioSink.this.f6113t.d(j2);
            }
        }

        @Override // androidx.media3.exoplayer.audio.g.a
        public void e(long j2, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j2 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + DefaultAudioSink.this.P() + ", " + DefaultAudioSink.this.Q();
            if (DefaultAudioSink.f6078n0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            y0.n.h("DefaultAudioSink", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class m {
        private final Handler a = new Handler(Looper.myLooper());

        /* renamed from: b, reason: collision with root package name */
        private final AudioTrack$StreamEventCallback f6147b;

        /* loaded from: classes.dex */
        class a extends AudioTrack$StreamEventCallback {
            final /* synthetic */ DefaultAudioSink a;

            a(DefaultAudioSink defaultAudioSink) {
                this.a = defaultAudioSink;
            }

            public void onDataRequest(AudioTrack audioTrack, int i4) {
                if (audioTrack.equals(DefaultAudioSink.this.f6117x) && DefaultAudioSink.this.f6113t != null && DefaultAudioSink.this.Z) {
                    DefaultAudioSink.this.f6113t.j();
                }
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f6117x)) {
                    DefaultAudioSink.this.Y = true;
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f6117x) && DefaultAudioSink.this.f6113t != null && DefaultAudioSink.this.Z) {
                    DefaultAudioSink.this.f6113t.j();
                }
            }
        }

        public m() {
            this.f6147b = new a(DefaultAudioSink.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.a;
            Objects.requireNonNull(handler);
            l0.a(audioTrack, new m0(handler), this.f6147b);
        }

        public void b(AudioTrack audioTrack) {
            k0.a(audioTrack, this.f6147b);
            this.a.removeCallbacksAndMessages(null);
        }
    }

    private DefaultAudioSink(f fVar) {
        Context context = fVar.a;
        this.a = context;
        v0.b bVar = v0.b.f13787g;
        this.B = bVar;
        this.f6118y = context != null ? androidx.media3.exoplayer.audio.a.e(context, bVar, null) : fVar.f6120b;
        this.f6083b = fVar.f6121c;
        int i4 = n0.a;
        this.f6085c = i4 >= 21 && fVar.f6122d;
        this.f6101k = i4 >= 23 && fVar.f6123e;
        this.f6103l = 0;
        this.f6109p = fVar.f6125g;
        this.f6110q = (d) y0.a.e(fVar.f6126h);
        y0.g gVar = new y0.g(y0.d.a);
        this.f6095h = gVar;
        gVar.e();
        this.f6097i = new androidx.media3.exoplayer.audio.g(new l());
        androidx.media3.exoplayer.audio.h hVar = new androidx.media3.exoplayer.audio.h();
        this.f6087d = hVar;
        n nVar = new n();
        this.f6089e = nVar;
        this.f6091f = ImmutableList.of(new androidx.media3.common.audio.e(), hVar, nVar);
        this.f6093g = ImmutableList.of(new androidx.media3.exoplayer.audio.m());
        this.Q = 1.0f;
        this.f6084b0 = 0;
        this.f6086c0 = new v0.e(0, 0.0f);
        v0.v vVar = v0.v.f14109d;
        this.D = new i(vVar, 0L, 0L);
        this.E = vVar;
        this.F = false;
        this.f6099j = new ArrayDeque();
        this.f6107n = new k(100L);
        this.f6108o = new k(100L);
        this.f6111r = fVar.f6127i;
    }

    private void H(long j2) {
        v0.v vVar;
        if (p0()) {
            vVar = v0.v.f14109d;
        } else {
            vVar = n0() ? this.f6083b.a(this.E) : v0.v.f14109d;
            this.E = vVar;
        }
        v0.v vVar2 = vVar;
        this.F = n0() ? this.f6083b.e(this.F) : false;
        this.f6099j.add(new i(vVar2, Math.max(0L, j2), this.f6115v.i(Q())));
        m0();
        AudioSink.b bVar = this.f6113t;
        if (bVar != null) {
            bVar.onSkipSilenceEnabledChanged(this.F);
        }
    }

    private long I(long j2) {
        while (!this.f6099j.isEmpty() && j2 >= ((i) this.f6099j.getFirst()).f6142c) {
            this.D = (i) this.f6099j.remove();
        }
        long j4 = j2 - this.D.f6142c;
        if (this.f6099j.isEmpty()) {
            return this.D.f6141b + this.f6083b.b(j4);
        }
        i iVar = (i) this.f6099j.getFirst();
        return iVar.f6141b - n0.a0(iVar.f6142c - j2, this.D.a.a);
    }

    private long J(long j2) {
        long d3 = this.f6083b.d();
        long i4 = j2 + this.f6115v.i(d3);
        long j4 = this.f6102k0;
        if (d3 > j4) {
            long i5 = this.f6115v.i(d3 - j4);
            this.f6102k0 = d3;
            R(i5);
        }
        return i4;
    }

    private AudioTrack K(g gVar) {
        try {
            AudioTrack a3 = gVar.a(this.B, this.f6084b0);
            v.a aVar = this.f6111r;
            if (aVar != null) {
                aVar.z(V(a3));
            }
            return a3;
        } catch (AudioSink.InitializationException e4) {
            AudioSink.b bVar = this.f6113t;
            if (bVar != null) {
                bVar.c(e4);
            }
            throw e4;
        }
    }

    private AudioTrack L() {
        try {
            return K((g) y0.a.e(this.f6115v));
        } catch (AudioSink.InitializationException e4) {
            g gVar = this.f6115v;
            if (gVar.f6134h > 1000000) {
                g d3 = gVar.d(1000000);
                try {
                    AudioTrack K = K(d3);
                    this.f6115v = d3;
                    return K;
                } catch (AudioSink.InitializationException e5) {
                    e4.addSuppressed(e5);
                    Y();
                    throw e4;
                }
            }
            Y();
            throw e4;
        }
    }

    private boolean M() {
        if (!this.f6116w.f()) {
            ByteBuffer byteBuffer = this.T;
            if (byteBuffer == null) {
                return true;
            }
            q0(byteBuffer, Long.MIN_VALUE);
            return this.T == null;
        }
        this.f6116w.h();
        d0(Long.MIN_VALUE);
        if (!this.f6116w.e()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.T;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    private static int N(int i4, int i5, int i6) {
        int minBufferSize = AudioTrack.getMinBufferSize(i4, i5, i6);
        y0.a.g(minBufferSize != -2);
        return minBufferSize;
    }

    private static int O(int i4, ByteBuffer byteBuffer) {
        if (i4 == 20) {
            return v1.k0.h(byteBuffer);
        }
        if (i4 != 30) {
            switch (i4) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int m4 = v1.i0.m(n0.N(byteBuffer, byteBuffer.position()));
                    if (m4 != -1) {
                        return m4;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
                default:
                    switch (i4) {
                        case 14:
                            int b2 = v1.b.b(byteBuffer);
                            if (b2 == -1) {
                                return 0;
                            }
                            return v1.b.i(byteBuffer, b2) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return v1.c.c(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i4);
                    }
            }
            return v1.b.e(byteBuffer);
        }
        return p.f(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long P() {
        return this.f6115v.f6129c == 0 ? this.I / r0.f6128b : this.J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long Q() {
        return this.f6115v.f6129c == 0 ? n0.k(this.K, r0.f6130d) : this.L;
    }

    private void R(long j2) {
        this.f6104l0 += j2;
        if (this.f6106m0 == null) {
            this.f6106m0 = new Handler(Looper.myLooper());
        }
        this.f6106m0.removeCallbacksAndMessages(null);
        this.f6106m0.postDelayed(new a0(this), 100L);
    }

    private boolean S() {
        androidx.media3.exoplayer.audio.b bVar;
        s3 s3Var;
        if (!this.f6095h.d()) {
            return false;
        }
        AudioTrack L = L();
        this.f6117x = L;
        if (V(L)) {
            e0(this.f6117x);
            g gVar = this.f6115v;
            if (gVar.f6137k) {
                AudioTrack audioTrack = this.f6117x;
                androidx.media3.common.a aVar = gVar.a;
                x.a(audioTrack, aVar.E, aVar.F);
            }
        }
        int i4 = n0.a;
        if (i4 >= 31 && (s3Var = this.f6112s) != null) {
            c.a(this.f6117x, s3Var);
        }
        this.f6084b0 = this.f6117x.getAudioSessionId();
        androidx.media3.exoplayer.audio.g gVar2 = this.f6097i;
        AudioTrack audioTrack2 = this.f6117x;
        g gVar3 = this.f6115v;
        gVar2.s(audioTrack2, gVar3.f6129c == 2, gVar3.f6133g, gVar3.f6130d, gVar3.f6134h);
        j0();
        int i5 = this.f6086c0.a;
        if (i5 != 0) {
            this.f6117x.attachAuxEffect(i5);
            this.f6117x.setAuxEffectSendLevel(this.f6086c0.f13914b);
        }
        androidx.media3.exoplayer.audio.c cVar = this.f6088d0;
        if (cVar != null && i4 >= 23) {
            b.a(this.f6117x, cVar);
            androidx.media3.exoplayer.audio.b bVar2 = this.f6119z;
            if (bVar2 != null) {
                bVar2.i(this.f6088d0.a);
            }
        }
        if (i4 >= 24 && (bVar = this.f6119z) != null) {
            this.A = new j(this.f6117x, bVar);
        }
        this.O = true;
        AudioSink.b bVar3 = this.f6113t;
        if (bVar3 != null) {
            bVar3.a(this.f6115v.b());
        }
        return true;
    }

    private static boolean T(int i4) {
        return (n0.a >= 24 && i4 == -6) || i4 == -32;
    }

    private boolean U() {
        return this.f6117x != null;
    }

    private static boolean V(AudioTrack audioTrack) {
        return n0.a >= 29 && y.a(audioTrack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X(AudioTrack audioTrack, AudioSink.b bVar, Handler handler, AudioSink.a aVar, y0.g gVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new c0(bVar, aVar));
            }
            gVar.e();
            synchronized (f6079o0) {
                try {
                    int i4 = f6081q0 - 1;
                    f6081q0 = i4;
                    if (i4 == 0) {
                        f6080p0.shutdown();
                        f6080p0 = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new c0(bVar, aVar));
            }
            gVar.e();
            synchronized (f6079o0) {
                try {
                    int i5 = f6081q0 - 1;
                    f6081q0 = i5;
                    if (i5 == 0) {
                        f6080p0.shutdown();
                        f6080p0 = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    private void Y() {
        if (this.f6115v.m()) {
            this.f6096h0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        if (this.f6104l0 >= 300000) {
            this.f6113t.e();
            this.f6104l0 = 0L;
        }
    }

    private void a0() {
        if (this.f6119z != null || this.a == null) {
            return;
        }
        this.f6100j0 = Looper.myLooper();
        androidx.media3.exoplayer.audio.b bVar = new androidx.media3.exoplayer.audio.b(this.a, new b0(this), this.B, this.f6088d0);
        this.f6119z = bVar;
        this.f6118y = bVar.g();
    }

    private void c0() {
        if (this.X) {
            return;
        }
        this.X = true;
        this.f6097i.g(Q());
        if (V(this.f6117x)) {
            this.Y = false;
        }
        this.f6117x.stop();
        this.H = 0;
    }

    private void d0(long j2) {
        ByteBuffer d3;
        if (!this.f6116w.f()) {
            ByteBuffer byteBuffer = this.R;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.a;
            }
            q0(byteBuffer, j2);
            return;
        }
        while (!this.f6116w.e()) {
            do {
                d3 = this.f6116w.d();
                if (d3.hasRemaining()) {
                    q0(d3, j2);
                } else {
                    ByteBuffer byteBuffer2 = this.R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f6116w.i(this.R);
                    }
                }
            } while (!d3.hasRemaining());
            return;
        }
    }

    private void e0(AudioTrack audioTrack) {
        if (this.f6105m == null) {
            this.f6105m = new m();
        }
        this.f6105m.a(audioTrack);
    }

    private static void f0(AudioTrack audioTrack, y0.g gVar, AudioSink.b bVar, AudioSink.a aVar) {
        gVar.c();
        Handler handler = new Handler(Looper.myLooper());
        synchronized (f6079o0) {
            try {
                if (f6080p0 == null) {
                    f6080p0 = n0.H0("ExoPlayer:AudioTrackReleaseThread");
                }
                f6081q0++;
                f6080p0.execute(new z(audioTrack, bVar, handler, aVar, gVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g0() {
        this.I = 0L;
        this.J = 0L;
        this.K = 0L;
        this.L = 0L;
        this.f6098i0 = false;
        this.M = 0;
        this.D = new i(this.E, 0L, 0L);
        this.P = 0L;
        this.C = null;
        this.f6099j.clear();
        this.R = null;
        this.S = 0;
        this.T = null;
        this.X = false;
        this.W = false;
        this.Y = false;
        this.G = null;
        this.H = 0;
        this.f6089e.l();
        m0();
    }

    private void h0(v0.v vVar) {
        i iVar = new i(vVar, -9223372036854775807L, -9223372036854775807L);
        if (U()) {
            this.C = iVar;
        } else {
            this.D = iVar;
        }
    }

    private void i0() {
        if (U()) {
            try {
                this.f6117x.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.E.a).setPitch(this.E.f14112b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e4) {
                y0.n.i("DefaultAudioSink", "Failed to set playback params", e4);
            }
            v0.v vVar = new v0.v(this.f6117x.getPlaybackParams().getSpeed(), this.f6117x.getPlaybackParams().getPitch());
            this.E = vVar;
            this.f6097i.t(vVar.a);
        }
    }

    private void j0() {
        if (U()) {
            if (n0.a >= 21) {
                k0(this.f6117x, this.Q);
            } else {
                l0(this.f6117x, this.Q);
            }
        }
    }

    private static void k0(AudioTrack audioTrack, float f4) {
        audioTrack.setVolume(f4);
    }

    private static void l0(AudioTrack audioTrack, float f4) {
        audioTrack.setStereoVolume(f4, f4);
    }

    private void m0() {
        androidx.media3.common.audio.a aVar = this.f6115v.f6135i;
        this.f6116w = aVar;
        aVar.b();
    }

    private boolean n0() {
        if (!this.f6090e0) {
            g gVar = this.f6115v;
            if (gVar.f6129c == 0 && !o0(gVar.a.D)) {
                return true;
            }
        }
        return false;
    }

    private boolean o0(int i4) {
        return this.f6085c && n0.w0(i4);
    }

    private boolean p0() {
        g gVar = this.f6115v;
        return gVar != null && gVar.f6136j && n0.a >= 23;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q0(java.nio.ByteBuffer r13, long r14) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.DefaultAudioSink.q0(java.nio.ByteBuffer, long):void");
    }

    private static int r0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i4) {
        return audioTrack.write(byteBuffer, i4, 1);
    }

    private int s0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i4, long j2) {
        if (n0.a >= 26) {
            return audioTrack.write(byteBuffer, i4, 1, j2 * 1000);
        }
        if (this.G == null) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            this.G = allocate;
            allocate.order(ByteOrder.BIG_ENDIAN);
            this.G.putInt(1431633921);
        }
        if (this.H == 0) {
            this.G.putInt(4, i4);
            this.G.putLong(8, j2 * 1000);
            this.G.position(0);
            this.H = i4;
        }
        int remaining = this.G.remaining();
        if (remaining > 0) {
            int write = audioTrack.write(this.G, remaining, 1);
            if (write < 0) {
                this.H = 0;
                return write;
            }
            if (write < remaining) {
                return 0;
            }
        }
        int r0 = r0(audioTrack, byteBuffer, i4);
        if (r0 < 0) {
            this.H = 0;
            return r0;
        }
        this.H -= r0;
        return r0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean a(androidx.media3.common.a aVar) {
        return v(aVar) != 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public androidx.media3.exoplayer.audio.d b(androidx.media3.common.a aVar) {
        return this.f6096h0 ? androidx.media3.exoplayer.audio.d.f6168d : this.f6110q.a(aVar, this.B);
    }

    public void b0(androidx.media3.exoplayer.audio.a aVar) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f6100j0;
        if (looper == myLooper) {
            if (aVar.equals(this.f6118y)) {
                return;
            }
            this.f6118y = aVar;
            AudioSink.b bVar = this.f6113t;
            if (bVar != null) {
                bVar.h();
                return;
            }
            return;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        throw new IllegalStateException("Current looper (" + (myLooper != null ? myLooper.getThread().getName() : "null") + ") is not the playback looper (" + name + ")");
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void c(AudioDeviceInfo audioDeviceInfo) {
        this.f6088d0 = audioDeviceInfo == null ? null : new androidx.media3.exoplayer.audio.c(audioDeviceInfo);
        androidx.media3.exoplayer.audio.b bVar = this.f6119z;
        if (bVar != null) {
            bVar.i(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f6117x;
        if (audioTrack != null) {
            b.a(audioTrack, this.f6088d0);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void d(v0.v vVar) {
        this.E = new v0.v(n0.n(vVar.a, 0.1f, 8.0f), n0.n(vVar.f14112b, 0.1f, 8.0f));
        if (p0()) {
            i0();
        } else {
            h0(vVar);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean e() {
        return U() && !(n0.a >= 29 && y.a(this.f6117x) && this.Y) && this.f6097i.h(Q());
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void f(int i4) {
        if (this.f6084b0 != i4) {
            this.f6084b0 = i4;
            this.f6082a0 = i4 != 0;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        j jVar;
        if (U()) {
            g0();
            if (this.f6097i.i()) {
                this.f6117x.pause();
            }
            if (V(this.f6117x)) {
                ((m) y0.a.e(this.f6105m)).b(this.f6117x);
            }
            int i4 = n0.a;
            if (i4 < 21 && !this.f6082a0) {
                this.f6084b0 = 0;
            }
            AudioSink.a b2 = this.f6115v.b();
            g gVar = this.f6114u;
            if (gVar != null) {
                this.f6115v = gVar;
                this.f6114u = null;
            }
            this.f6097i.q();
            if (i4 >= 24 && (jVar = this.A) != null) {
                jVar.c();
                this.A = null;
            }
            f0(this.f6117x, this.f6095h, this.f6113t, b2);
            this.f6117x = null;
        }
        this.f6108o.a();
        this.f6107n.a();
        this.f6102k0 = 0L;
        this.f6104l0 = 0L;
        Handler handler = this.f6106m0;
        if (handler != null) {
            ((Handler) y0.a.e(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void g(AudioSink.b bVar) {
        this.f6113t = bVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public v0.v getPlaybackParameters() {
        return this.E;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void h(int i4) {
        y0.a.g(n0.a >= 29);
        this.f6103l = i4;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void i() {
        if (this.f6090e0) {
            this.f6090e0 = false;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean isEnded() {
        return !U() || (this.W && !e());
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void j(v0.b bVar) {
        if (this.B.equals(bVar)) {
            return;
        }
        this.B = bVar;
        if (this.f6090e0) {
            return;
        }
        androidx.media3.exoplayer.audio.b bVar2 = this.f6119z;
        if (bVar2 != null) {
            bVar2.h(bVar);
        }
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean k(ByteBuffer byteBuffer, long j2, int i4) {
        ByteBuffer byteBuffer2 = this.R;
        y0.a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f6114u != null) {
            if (!M()) {
                return false;
            }
            if (this.f6114u.c(this.f6115v)) {
                this.f6115v = this.f6114u;
                this.f6114u = null;
                AudioTrack audioTrack = this.f6117x;
                if (audioTrack != null && V(audioTrack) && this.f6115v.f6137k) {
                    if (this.f6117x.getPlayState() == 3) {
                        w.a(this.f6117x);
                        this.f6097i.a();
                    }
                    AudioTrack audioTrack2 = this.f6117x;
                    androidx.media3.common.a aVar = this.f6115v.a;
                    x.a(audioTrack2, aVar.E, aVar.F);
                    this.f6098i0 = true;
                }
            } else {
                c0();
                if (e()) {
                    return false;
                }
                flush();
            }
            H(j2);
        }
        if (!U()) {
            try {
                if (!S()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e4) {
                if (e4.isRecoverable) {
                    throw e4;
                }
                this.f6107n.b(e4);
                return false;
            }
        }
        this.f6107n.a();
        if (this.O) {
            this.P = Math.max(0L, j2);
            this.N = false;
            this.O = false;
            if (p0()) {
                i0();
            }
            H(j2);
            if (this.Z) {
                play();
            }
        }
        if (!this.f6097i.k(Q())) {
            return false;
        }
        if (this.R == null) {
            y0.a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            g gVar = this.f6115v;
            if (gVar.f6129c != 0 && this.M == 0) {
                int O = O(gVar.f6133g, byteBuffer);
                this.M = O;
                if (O == 0) {
                    return true;
                }
            }
            if (this.C != null) {
                if (!M()) {
                    return false;
                }
                H(j2);
                this.C = null;
            }
            long l4 = this.P + this.f6115v.l(P() - this.f6089e.k());
            if (!this.N && Math.abs(l4 - j2) > 200000) {
                AudioSink.b bVar = this.f6113t;
                if (bVar != null) {
                    bVar.c(new AudioSink.UnexpectedDiscontinuityException(j2, l4));
                }
                this.N = true;
            }
            if (this.N) {
                if (!M()) {
                    return false;
                }
                long j4 = j2 - l4;
                this.P += j4;
                this.N = false;
                H(j2);
                AudioSink.b bVar2 = this.f6113t;
                if (bVar2 != null && j4 != 0) {
                    bVar2.i();
                }
            }
            if (this.f6115v.f6129c == 0) {
                this.I += byteBuffer.remaining();
            } else {
                this.J += this.M * i4;
            }
            this.R = byteBuffer;
            this.S = i4;
        }
        d0(j2);
        if (!this.R.hasRemaining()) {
            this.R = null;
            this.S = 0;
            return true;
        }
        if (!this.f6097i.j(Q())) {
            return false;
        }
        y0.n.h("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void l(v0.e eVar) {
        if (this.f6086c0.equals(eVar)) {
            return;
        }
        int i4 = eVar.a;
        float f4 = eVar.f13914b;
        AudioTrack audioTrack = this.f6117x;
        if (audioTrack != null) {
            if (this.f6086c0.a != i4) {
                audioTrack.attachAuxEffect(i4);
            }
            if (i4 != 0) {
                this.f6117x.setAuxEffectSendLevel(f4);
            }
        }
        this.f6086c0 = eVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void m(y0.d dVar) {
        this.f6097i.u(dVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void n(androidx.media3.common.a aVar, int i4, int[] iArr) {
        androidx.media3.common.audio.a aVar2;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int intValue;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int a3;
        int[] iArr2;
        a0();
        if ("audio/raw".equals(aVar.f5726n)) {
            y0.a.a(n0.x0(aVar.D));
            i5 = n0.e0(aVar.D, aVar.B);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            if (o0(aVar.D)) {
                builder.addAll(this.f6093g);
            } else {
                builder.addAll(this.f6091f);
                builder.add(this.f6083b.c());
            }
            androidx.media3.common.audio.a aVar3 = new androidx.media3.common.audio.a(builder.build());
            if (aVar3.equals(this.f6116w)) {
                aVar3 = this.f6116w;
            }
            this.f6089e.m(aVar.E, aVar.F);
            if (n0.a < 21 && aVar.B == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i14 = 0; i14 < 6; i14++) {
                    iArr2[i14] = i14;
                }
            } else {
                iArr2 = iArr;
            }
            this.f6087d.k(iArr2);
            try {
                AudioProcessor.a a5 = aVar3.a(new AudioProcessor.a(aVar));
                int i15 = a5.f5766c;
                int i16 = a5.a;
                int L = n0.L(a5.f5765b);
                i9 = 0;
                z4 = false;
                i6 = n0.e0(i15, a5.f5765b);
                aVar2 = aVar3;
                i7 = i16;
                intValue = L;
                z5 = this.f6101k;
                i8 = i15;
            } catch (AudioProcessor.UnhandledAudioFormatException e4) {
                throw new AudioSink.ConfigurationException(e4, aVar);
            }
        } else {
            androidx.media3.common.audio.a aVar4 = new androidx.media3.common.audio.a(ImmutableList.of());
            int i17 = aVar.C;
            androidx.media3.exoplayer.audio.d b2 = this.f6103l != 0 ? b(aVar) : androidx.media3.exoplayer.audio.d.f6168d;
            if (this.f6103l == 0 || !b2.a) {
                Pair i18 = this.f6118y.i(aVar, this.B);
                if (i18 == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + aVar, aVar);
                }
                int intValue2 = ((Integer) i18.first).intValue();
                aVar2 = aVar4;
                i5 = -1;
                i6 = -1;
                z4 = false;
                i7 = i17;
                intValue = ((Integer) i18.second).intValue();
                i8 = intValue2;
                z5 = this.f6101k;
                i9 = 2;
            } else {
                int d3 = u.d((String) y0.a.e(aVar.f5726n), aVar.f5722j);
                int L2 = n0.L(aVar.B);
                aVar2 = aVar4;
                i5 = -1;
                i6 = -1;
                i9 = 1;
                z5 = true;
                i7 = i17;
                z4 = b2.f6169b;
                i8 = d3;
                intValue = L2;
            }
        }
        if (i8 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i9 + ") for: " + aVar, aVar);
        }
        if (intValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i9 + ") for: " + aVar, aVar);
        }
        int i19 = aVar.f5721i;
        if ("audio/vnd.dts.hd;profile=lbr".equals(aVar.f5726n) && i19 == -1) {
            i19 = 768000;
        }
        int i20 = i19;
        if (i4 != 0) {
            a3 = i4;
            i10 = i8;
            i11 = intValue;
            i12 = i6;
            i13 = i7;
        } else {
            i10 = i8;
            i11 = intValue;
            i12 = i6;
            i13 = i7;
            a3 = this.f6109p.a(N(i7, intValue, i8), i8, i9, i6 != -1 ? i6 : 1, i7, i20, z5 ? 8.0d : 1.0d);
        }
        this.f6096h0 = false;
        g gVar = new g(aVar, i5, i9, i12, i13, i11, i10, a3, aVar2, z5, z4, this.f6090e0);
        if (U()) {
            this.f6114u = gVar;
        } else {
            this.f6115v = gVar;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void o(s3 s3Var) {
        this.f6112s = s3Var;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void p() {
        if (!this.W && U() && M()) {
            c0();
            this.W = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.Z = false;
        if (U()) {
            if (this.f6097i.p() || V(this.f6117x)) {
                this.f6117x.pause();
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void play() {
        this.Z = true;
        if (U()) {
            this.f6097i.v();
            this.f6117x.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void q(int i4, int i5) {
        g gVar;
        AudioTrack audioTrack = this.f6117x;
        if (audioTrack == null || !V(audioTrack) || (gVar = this.f6115v) == null || !gVar.f6137k) {
            return;
        }
        x.a(this.f6117x, i4, i5);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long r(boolean z4) {
        if (!U() || this.O) {
            return Long.MIN_VALUE;
        }
        return J(I(Math.min(this.f6097i.d(z4), this.f6115v.i(Q()))));
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void release() {
        androidx.media3.exoplayer.audio.b bVar = this.f6119z;
        if (bVar != null) {
            bVar.j();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        flush();
        UnmodifiableIterator it = this.f6091f.iterator();
        while (it.hasNext()) {
            ((AudioProcessor) it.next()).reset();
        }
        UnmodifiableIterator it2 = this.f6093g.iterator();
        while (it2.hasNext()) {
            ((AudioProcessor) it2.next()).reset();
        }
        androidx.media3.common.audio.a aVar = this.f6116w;
        if (aVar != null) {
            aVar.j();
        }
        this.Z = false;
        this.f6096h0 = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public /* synthetic */ void s(long j2) {
        t.a(this, j2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setVolume(float f4) {
        if (this.Q != f4) {
            this.Q = f4;
            j0();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void t() {
        this.N = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void u() {
        y0.a.g(n0.a >= 21);
        y0.a.g(this.f6082a0);
        if (this.f6090e0) {
            return;
        }
        this.f6090e0 = true;
        flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public int v(androidx.media3.common.a aVar) {
        a0();
        if (!"audio/raw".equals(aVar.f5726n)) {
            return this.f6118y.k(aVar, this.B) ? 2 : 0;
        }
        if (n0.x0(aVar.D)) {
            int i4 = aVar.D;
            return (i4 == 2 || (this.f6085c && i4 == 4)) ? 2 : 1;
        }
        y0.n.h("DefaultAudioSink", "Invalid PCM encoding: " + aVar.D);
        return 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void w(boolean z4) {
        this.F = z4;
        h0(p0() ? v0.v.f14109d : this.E);
    }
}
