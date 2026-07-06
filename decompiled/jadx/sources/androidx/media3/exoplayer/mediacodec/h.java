package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface h {

    /* loaded from: classes.dex */
    public static final class a {
        public final j a;

        /* renamed from: b, reason: collision with root package name */
        public final MediaFormat f6657b;

        /* renamed from: c, reason: collision with root package name */
        public final androidx.media3.common.a f6658c;

        /* renamed from: d, reason: collision with root package name */
        public final Surface f6659d;

        /* renamed from: e, reason: collision with root package name */
        public final MediaCrypto f6660e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6661f;

        private a(j jVar, MediaFormat mediaFormat, androidx.media3.common.a aVar, Surface surface, MediaCrypto mediaCrypto, int i4) {
            this.a = jVar;
            this.f6657b = mediaFormat;
            this.f6658c = aVar;
            this.f6659d = surface;
            this.f6660e = mediaCrypto;
            this.f6661f = i4;
        }

        public static a a(j jVar, MediaFormat mediaFormat, androidx.media3.common.a aVar, MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, aVar, null, mediaCrypto, 0);
        }

        public static a b(j jVar, MediaFormat mediaFormat, androidx.media3.common.a aVar, Surface surface, MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, aVar, surface, mediaCrypto, 0);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        h a(a aVar);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(h hVar, long j2, long j4);
    }

    void a(int i4, int i5, d1.c cVar, long j2, int i6);

    void b(int i4, int i5, int i6, long j2, int i7);

    void c(Bundle bundle);

    boolean d(c cVar);

    void e(d dVar, Handler handler);

    MediaFormat f();

    void flush();

    ByteBuffer g(int i4);

    void h(Surface surface);

    boolean i();

    void j(int i4, long j2);

    int k();

    int l(MediaCodec.BufferInfo bufferInfo);

    void m(int i4, boolean z4);

    ByteBuffer n(int i4);

    void release();

    void setVideoScalingMode(int i4);
}
