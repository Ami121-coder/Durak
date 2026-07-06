package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.media3.common.a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.e;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.h;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.p;
import androidx.media3.exoplayer.q2;
import androidx.media3.exoplayer.r2;
import androidx.media3.exoplayer.s1;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import v0.u;
import v0.v;
import v1.v0;
import y0.n0;
import y0.q;

/* loaded from: classes.dex */
public class l extends MediaCodecRenderer implements s1 {
    private final Context I0;
    private final e.a J0;
    private final AudioSink K0;
    private int L0;
    private boolean M0;
    private boolean N0;
    private androidx.media3.common.a O0;
    private androidx.media3.common.a P0;
    private long Q0;
    private boolean R0;
    private boolean S0;
    private boolean T0;
    private int U0;
    private boolean V0;
    private long W0;

    /* loaded from: classes.dex */
    private static final class b {
        public static void a(AudioSink audioSink, Object obj) {
            audioSink.c((AudioDeviceInfo) obj);
        }
    }

    /* loaded from: classes.dex */
    private final class c implements AudioSink.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void a(AudioSink.a aVar) {
            l.this.J0.o(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void b(AudioSink.a aVar) {
            l.this.J0.p(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void c(Exception exc) {
            y0.n.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            l.this.J0.n(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void d(long j2) {
            l.this.J0.H(j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void e() {
            l.this.T0 = true;
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void f() {
            q2.a L0 = l.this.L0();
            if (L0 != null) {
                L0.a();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void g(int i4, long j2, long j4) {
            l.this.J0.J(i4, j2, j4);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void h() {
            l.this.R();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void i() {
            l.this.W1();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void j() {
            q2.a L0 = l.this.L0();
            if (L0 != null) {
                L0.b();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void onSkipSilenceEnabledChanged(boolean z4) {
            l.this.J0.I(z4);
        }
    }

    public l(Context context, h.b bVar, androidx.media3.exoplayer.mediacodec.l lVar, boolean z4, Handler handler, e eVar, AudioSink audioSink) {
        super(1, bVar, lVar, z4, 44100.0f);
        this.I0 = context.getApplicationContext();
        this.K0 = audioSink;
        this.U0 = -1000;
        this.J0 = new e.a(handler, eVar);
        this.W0 = -9223372036854775807L;
        audioSink.g(new c());
    }

    private static boolean O1(String str) {
        if (n0.a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(n0.c)) {
            String str2 = n0.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    private static boolean P1(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean Q1() {
        if (n0.a == 23) {
            String str = n0.d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int R1(androidx.media3.common.a aVar) {
        d b2 = this.K0.b(aVar);
        if (!b2.a) {
            return 0;
        }
        int i4 = b2.f6169b ? 1536 : 512;
        return b2.f6170c ? i4 | GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT : i4;
    }

    private int S1(androidx.media3.exoplayer.mediacodec.j jVar, androidx.media3.common.a aVar) {
        int i4;
        if (!"OMX.google.raw.decoder".equals(jVar.a) || (i4 = n0.a) >= 24 || (i4 == 23 && n0.B0(this.I0))) {
            return aVar.f5727o;
        }
        return -1;
    }

    private static List U1(androidx.media3.exoplayer.mediacodec.l lVar, androidx.media3.common.a aVar, boolean z4, AudioSink audioSink) {
        androidx.media3.exoplayer.mediacodec.j x4;
        return aVar.f5726n == null ? ImmutableList.of() : (!audioSink.a(aVar) || (x4 = MediaCodecUtil.x()) == null) ? MediaCodecUtil.v(lVar, aVar, z4, false) : ImmutableList.of(x4);
    }

    private void X1() {
        androidx.media3.exoplayer.mediacodec.h y02 = y0();
        if (y02 != null && n0.a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.U0));
            y02.c(bundle);
        }
    }

    private void Y1() {
        long r4 = this.K0.r(isEnded());
        if (r4 != Long.MIN_VALUE) {
            if (!this.R0) {
                r4 = Math.max(this.Q0, r4);
            }
            this.Q0 = r4;
            this.R0 = false;
        }
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.q2
    public s1 B() {
        return this;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float C0(float f4, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int i4 = -1;
        for (androidx.media3.common.a aVar2 : aVarArr) {
            int i5 = aVar2.C;
            if (i5 != -1) {
                i4 = Math.max(i4, i5);
            }
        }
        if (i4 == -1) {
            return -1.0f;
        }
        return f4 * i4;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean D1(androidx.media3.common.a aVar) {
        if (F().a != 0) {
            int R1 = R1(aVar);
            if ((R1 & 512) != 0) {
                if (F().a == 2 || (R1 & 1024) != 0) {
                    return true;
                }
                if (aVar.E == 0 && aVar.F == 0) {
                    return true;
                }
            }
        }
        return this.K0.a(aVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List E0(androidx.media3.exoplayer.mediacodec.l lVar, androidx.media3.common.a aVar, boolean z4) {
        return MediaCodecUtil.w(U1(lVar, aVar, z4, this.K0), aVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int E1(androidx.media3.exoplayer.mediacodec.l lVar, androidx.media3.common.a aVar) {
        int i4;
        boolean z4;
        if (!u.m(aVar.f5726n)) {
            return r2.a(0);
        }
        int i5 = n0.a >= 21 ? 32 : 0;
        boolean z5 = true;
        boolean z6 = aVar.K != 0;
        boolean F1 = MediaCodecRenderer.F1(aVar);
        if (!F1 || (z6 && MediaCodecUtil.x() == null)) {
            i4 = 0;
        } else {
            int R1 = R1(aVar);
            if (this.K0.a(aVar)) {
                return r2.b(4, 8, i5, R1);
            }
            i4 = R1;
        }
        if ((!"audio/raw".equals(aVar.f5726n) || this.K0.a(aVar)) && this.K0.a(n0.d0(2, aVar.B, aVar.C))) {
            List U1 = U1(lVar, aVar, false, this.K0);
            if (U1.isEmpty()) {
                return r2.a(1);
            }
            if (!F1) {
                return r2.a(2);
            }
            androidx.media3.exoplayer.mediacodec.j jVar = (androidx.media3.exoplayer.mediacodec.j) U1.get(0);
            boolean m4 = jVar.m(aVar);
            if (!m4) {
                for (int i6 = 1; i6 < U1.size(); i6++) {
                    androidx.media3.exoplayer.mediacodec.j jVar2 = (androidx.media3.exoplayer.mediacodec.j) U1.get(i6);
                    if (jVar2.m(aVar)) {
                        z4 = false;
                        jVar = jVar2;
                        break;
                    }
                }
            }
            z4 = true;
            z5 = m4;
            return r2.d(z5 ? 4 : 3, (z5 && jVar.p(aVar)) ? 16 : 8, i5, jVar.f6668h ? 64 : 0, z4 ? 128 : 0, i4);
        }
        return r2.a(1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public long F0(boolean z4, long j2, long j4) {
        long j5 = this.W0;
        if (j5 == -9223372036854775807L) {
            return super.F0(z4, j2, j4);
        }
        long j6 = (((float) (j5 - j2)) / (getPlaybackParameters() != null ? getPlaybackParameters().a : 1.0f)) / 2.0f;
        if (this.V0) {
            j6 -= n0.G0(E().elapsedRealtime()) - j4;
        }
        return Math.max(10000L, j6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected h.a H0(androidx.media3.exoplayer.mediacodec.j jVar, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, float f4) {
        this.L0 = T1(jVar, aVar, K());
        this.M0 = O1(jVar.a);
        this.N0 = P1(jVar.a);
        MediaFormat V1 = V1(aVar, jVar.f6663c, this.L0, f4);
        this.P0 = (!"audio/raw".equals(jVar.f6662b) || "audio/raw".equals(aVar.f5726n)) ? null : aVar;
        return h.a.a(jVar, V1, aVar, mediaCrypto);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void M() {
        this.S0 = true;
        this.O0 = null;
        try {
            this.K0.flush();
            try {
                super.M();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.M();
                throw th;
            } finally {
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void M0(DecoderInputBuffer decoderInputBuffer) {
        androidx.media3.common.a aVar;
        if (n0.a < 29 || (aVar = decoderInputBuffer.f6051c) == null || !Objects.equals(aVar.f5726n, "audio/opus") || !S0()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) y0.a.e(decoderInputBuffer.f6056h);
        int i4 = ((androidx.media3.common.a) y0.a.e(decoderInputBuffer.f6051c)).E;
        if (byteBuffer.remaining() == 8) {
            this.K0.q(i4, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void N(boolean z4, boolean z5) {
        super.N(z4, z5);
        this.J0.t(this.D0);
        if (F().f7104b) {
            this.K0.u();
        } else {
            this.K0.i();
        }
        this.K0.o(J());
        this.K0.m(E());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void P(long j2, boolean z4) {
        super.P(j2, z4);
        this.K0.flush();
        this.Q0 = j2;
        this.T0 = false;
        this.R0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void Q() {
        this.K0.release();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void S() {
        this.T0 = false;
        try {
            super.S();
        } finally {
            if (this.S0) {
                this.S0 = false;
                this.K0.reset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void T() {
        super.T();
        this.K0.play();
        this.V0 = true;
    }

    protected int T1(androidx.media3.exoplayer.mediacodec.j jVar, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int S1 = S1(jVar, aVar);
        if (aVarArr.length == 1) {
            return S1;
        }
        for (androidx.media3.common.a aVar2 : aVarArr) {
            if (jVar.e(aVar, aVar2).f6747d != 0) {
                S1 = Math.max(S1, S1(jVar, aVar2));
            }
        }
        return S1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n
    public void U() {
        Y1();
        this.V0 = false;
        this.K0.pause();
        super.U();
    }

    protected MediaFormat V1(androidx.media3.common.a aVar, String str, int i4, float f4) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", aVar.B);
        mediaFormat.setInteger("sample-rate", aVar.C);
        q.e(mediaFormat, aVar.f5729q);
        q.d(mediaFormat, "max-input-size", i4);
        int i5 = n0.a;
        if (i5 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f4 != -1.0f && !Q1()) {
                mediaFormat.setFloat("operating-rate", f4);
            }
        }
        if (i5 <= 28 && "audio/ac4".equals(aVar.f5726n)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i5 >= 24 && this.K0.v(n0.d0(4, aVar.B, aVar.C)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i5 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i5 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.U0));
        }
        return mediaFormat;
    }

    protected void W1() {
        this.R0 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void a1(Exception exc) {
        y0.n.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.J0.m(exc);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void b1(String str, h.a aVar, long j2, long j4) {
        this.J0.q(str, j2, j4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void c1(String str) {
        this.J0.r(str);
    }

    @Override // androidx.media3.exoplayer.s1
    public void d(v vVar) {
        this.K0.d(vVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected p d0(androidx.media3.exoplayer.mediacodec.j jVar, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        p e4 = jVar.e(aVar, aVar2);
        int i4 = e4.f6748e;
        if (T0(aVar2)) {
            i4 |= GL20.GL_COVERAGE_BUFFER_BIT_NV;
        }
        if (S1(jVar, aVar2) > this.L0) {
            i4 |= 64;
        }
        int i5 = i4;
        return new p(jVar.a, aVar, aVar2, i5 != 0 ? 0 : e4.f6747d, i5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public p d1(n1 n1Var) {
        androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(n1Var.f6694b);
        this.O0 = aVar;
        p d12 = super.d1(n1Var);
        this.J0.u(aVar, d12);
        return d12;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void e1(androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        int i4;
        androidx.media3.common.a aVar2 = this.P0;
        int[] iArr = null;
        if (aVar2 != null) {
            aVar = aVar2;
        } else if (y0() != null) {
            y0.a.e(mediaFormat);
            androidx.media3.common.a K = new a.b().o0("audio/raw").i0("audio/raw".equals(aVar.f5726n) ? aVar.D : (n0.a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? n0.c0(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding")).V(aVar.E).W(aVar.F).h0(aVar.f5723k).T(aVar.f5724l).a0(aVar.a).c0(aVar.f5714b).d0(aVar.f5715c).e0(aVar.f5716d).q0(aVar.f5717e).m0(aVar.f5718f).N(mediaFormat.getInteger("channel-count")).p0(mediaFormat.getInteger("sample-rate")).K();
            if (this.M0 && K.B == 6 && (i4 = aVar.B) < 6) {
                iArr = new int[i4];
                for (int i5 = 0; i5 < aVar.B; i5++) {
                    iArr[i5] = i5;
                }
            } else if (this.N0) {
                iArr = v0.a(K.B);
            }
            aVar = K;
        }
        try {
            if (n0.a >= 29) {
                if (!S0() || F().a == 0) {
                    this.K0.h(0);
                } else {
                    this.K0.h(F().a);
                }
            }
            this.K0.n(aVar, 0, iArr);
        } catch (AudioSink.ConfigurationException e4) {
            throw C(e4, e4.format, 5001);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void f1(long j2) {
        this.K0.s(j2);
    }

    @Override // androidx.media3.exoplayer.q2, androidx.media3.exoplayer.s2
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.s1
    public v getPlaybackParameters() {
        return this.K0.getPlaybackParameters();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public void h1() {
        super.h1();
        this.K0.t();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.n, androidx.media3.exoplayer.n2.b
    public void handleMessage(int i4, Object obj) {
        if (i4 == 2) {
            this.K0.setVolume(((Float) y0.a.e(obj)).floatValue());
            return;
        }
        if (i4 == 3) {
            this.K0.j((v0.b) y0.a.e((v0.b) obj));
            return;
        }
        if (i4 == 6) {
            this.K0.l((v0.e) y0.a.e((v0.e) obj));
            return;
        }
        if (i4 == 12) {
            if (n0.a >= 23) {
                b.a(this.K0, obj);
            }
        } else if (i4 == 16) {
            this.U0 = ((Integer) y0.a.e(obj)).intValue();
            X1();
        } else if (i4 == 9) {
            this.K0.w(((Boolean) y0.a.e(obj)).booleanValue());
        } else if (i4 != 10) {
            super.handleMessage(i4, obj);
        } else {
            this.K0.f(((Integer) y0.a.e(obj)).intValue());
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.q2
    public boolean isEnded() {
        return super.isEnded() && this.K0.isEnded();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.q2
    public boolean isReady() {
        return this.K0.e() || super.isReady();
    }

    @Override // androidx.media3.exoplayer.s1
    public boolean k() {
        boolean z4 = this.T0;
        this.T0 = false;
        return z4;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean l1(long j2, long j4, androidx.media3.exoplayer.mediacodec.h hVar, ByteBuffer byteBuffer, int i4, int i5, int i6, long j5, boolean z4, boolean z5, androidx.media3.common.a aVar) {
        y0.a.e(byteBuffer);
        this.W0 = -9223372036854775807L;
        if (this.P0 != null && (i5 & 2) != 0) {
            ((androidx.media3.exoplayer.mediacodec.h) y0.a.e(hVar)).m(i4, false);
            return true;
        }
        if (z4) {
            if (hVar != null) {
                hVar.m(i4, false);
            }
            this.D0.f6712f += i6;
            this.K0.t();
            return true;
        }
        try {
            if (!this.K0.k(byteBuffer, j5, i6)) {
                this.W0 = j5;
                return false;
            }
            if (hVar != null) {
                hVar.m(i4, false);
            }
            this.D0.f6711e += i6;
            return true;
        } catch (AudioSink.InitializationException e4) {
            throw D(e4, this.O0, e4.isRecoverable, (!S0() || F().a == 0) ? 5001 : 5004);
        } catch (AudioSink.WriteException e5) {
            throw D(e5, aVar, e5.isRecoverable, (!S0() || F().a == 0) ? 5002 : 5003);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void q1() {
        try {
            this.K0.p();
            if (G0() != -9223372036854775807L) {
                this.W0 = G0();
            }
        } catch (AudioSink.WriteException e4) {
            throw D(e4, e4.format, e4.isRecoverable, S0() ? 5003 : 5002);
        }
    }

    @Override // androidx.media3.exoplayer.s1
    public long u() {
        if (getState() == 2) {
            Y1();
        }
        return this.Q0;
    }
}
