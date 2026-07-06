package androidx.media3.exoplayer.video;

import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import v0.h0;
import y0.c0;

/* loaded from: classes.dex */
public interface VideoSink {

    /* loaded from: classes.dex */
    public static final class VideoSinkException extends Exception {
        public final androidx.media3.common.a format;

        public VideoSinkException(Throwable th, androidx.media3.common.a aVar) {
            super(th);
            this.format = aVar;
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        public static final a a = new C0061a();

        /* renamed from: androidx.media3.exoplayer.video.VideoSink$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0061a implements a {
            C0061a() {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void a(VideoSink videoSink) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void b(VideoSink videoSink, h0 h0Var) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.a
            public void c(VideoSink videoSink) {
            }
        }

        void a(VideoSink videoSink);

        void b(VideoSink videoSink, h0 h0Var);

        void c(VideoSink videoSink);
    }

    void a(Surface surface, c0 c0Var);

    void b();

    long c(long j2, boolean z4);

    void d();

    void e(long j2, long j4);

    void f(List list);

    void g(int i4, androidx.media3.common.a aVar);

    void h(long j2, long j4);

    boolean i();

    boolean isEnded();

    boolean isInitialized();

    boolean isReady();

    void j(androidx.media3.common.a aVar);

    void k(boolean z4);

    Surface l();

    void m();

    void o();

    void p(t1.i iVar);

    void q(float f4);

    void r();

    void release();

    void t(boolean z4);

    void v(a aVar, Executor executor);
}
