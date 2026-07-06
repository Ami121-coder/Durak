package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import e1.s3;
import java.nio.ByteBuffer;
import v0.v;

/* loaded from: classes.dex */
public interface AudioSink {

    /* loaded from: classes.dex */
    public static final class ConfigurationException extends Exception {
        public final androidx.media3.common.a format;

        public ConfigurationException(String str, androidx.media3.common.a aVar) {
            super(str);
            this.format = aVar;
        }

        public ConfigurationException(Throwable th, androidx.media3.common.a aVar) {
            super(th);
            this.format = aVar;
        }
    }

    /* loaded from: classes.dex */
    public static final class InitializationException extends Exception {
        public final int audioTrackState;
        public final androidx.media3.common.a format;
        public final boolean isRecoverable;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public InitializationException(int r4, int r5, int r6, int r7, androidx.media3.common.a r8, boolean r9, java.lang.Exception r10) {
            /*
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "AudioTrack init failed "
                r0.append(r1)
                r0.append(r4)
                java.lang.String r1 = " "
                r0.append(r1)
                java.lang.String r2 = "Config("
                r0.append(r2)
                r0.append(r5)
                java.lang.String r5 = ", "
                r0.append(r5)
                r0.append(r6)
                r0.append(r5)
                r0.append(r7)
                java.lang.String r5 = ")"
                r0.append(r5)
                r0.append(r1)
                r0.append(r8)
                if (r9 == 0) goto L38
                java.lang.String r5 = " (recoverable)"
                goto L3a
            L38:
                java.lang.String r5 = ""
            L3a:
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                r3.<init>(r5, r10)
                r3.audioTrackState = r4
                r3.isRecoverable = r9
                r3.format = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.AudioSink.InitializationException.<init>(int, int, int, int, androidx.media3.common.a, boolean, java.lang.Exception):void");
        }
    }

    /* loaded from: classes.dex */
    public static final class UnexpectedDiscontinuityException extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        public UnexpectedDiscontinuityException(long j2, long j4) {
            super("Unexpected audio track timestamp discontinuity: expected " + j4 + ", got " + j2);
            this.actualPresentationTimeUs = j2;
            this.expectedPresentationTimeUs = j4;
        }
    }

    /* loaded from: classes.dex */
    public static final class WriteException extends Exception {
        public final int errorCode;
        public final androidx.media3.common.a format;
        public final boolean isRecoverable;

        public WriteException(int i4, androidx.media3.common.a aVar, boolean z4) {
            super("AudioTrack write failed: " + i4);
            this.isRecoverable = z4;
            this.errorCode = i4;
            this.format = aVar;
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6073b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6074c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f6075d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f6076e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6077f;

        public a(int i4, int i5, int i6, boolean z4, boolean z5, int i7) {
            this.a = i4;
            this.f6073b = i5;
            this.f6074c = i6;
            this.f6075d = z4;
            this.f6076e = z5;
            this.f6077f = i7;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(a aVar);

        void b(a aVar);

        void c(Exception exc);

        void d(long j2);

        void e();

        void f();

        void g(int i4, long j2, long j4);

        void h();

        void i();

        void j();

        void onSkipSilenceEnabledChanged(boolean z4);
    }

    boolean a(androidx.media3.common.a aVar);

    d b(androidx.media3.common.a aVar);

    void c(AudioDeviceInfo audioDeviceInfo);

    void d(v vVar);

    boolean e();

    void f(int i4);

    void flush();

    void g(b bVar);

    v getPlaybackParameters();

    void h(int i4);

    void i();

    boolean isEnded();

    void j(v0.b bVar);

    boolean k(ByteBuffer byteBuffer, long j2, int i4);

    void l(v0.e eVar);

    void m(y0.d dVar);

    void n(androidx.media3.common.a aVar, int i4, int[] iArr);

    void o(s3 s3Var);

    void p();

    void pause();

    void play();

    void q(int i4, int i5);

    long r(boolean z4);

    void release();

    void reset();

    void s(long j2);

    void setVolume(float f4);

    void t();

    void u();

    int v(androidx.media3.common.a aVar);

    void w(boolean z4);
}
