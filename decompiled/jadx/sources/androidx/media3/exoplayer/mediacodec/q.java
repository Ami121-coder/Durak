package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.h;
import java.io.IOException;
import java.nio.ByteBuffer;
import y0.h0;
import y0.n0;

/* loaded from: classes.dex */
public final class q implements h {
    private final MediaCodec a;

    /* renamed from: b, reason: collision with root package name */
    private ByteBuffer[] f6673b;

    /* renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f6674c;

    /* loaded from: classes.dex */
    public static class b implements h.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.media3.exoplayer.mediacodec.q$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // androidx.media3.exoplayer.mediacodec.h.b
        public h a(h.a aVar) {
            MediaCodec b2;
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                b2 = b(aVar);
            } catch (IOException e4) {
                e = e4;
            } catch (RuntimeException e5) {
                e = e5;
            }
            try {
                h0.a("configureCodec");
                b2.configure(aVar.f6657b, aVar.f6659d, aVar.f6660e, aVar.f6661f);
                h0.b();
                h0.a("startCodec");
                b2.start();
                h0.b();
                return new q(b2);
            } catch (IOException | RuntimeException e6) {
                e = e6;
                mediaCodec = b2;
                if (mediaCodec != 0) {
                    mediaCodec.release();
                }
                throw e;
            }
        }

        protected MediaCodec b(h.a aVar) {
            y0.a.e(aVar.a);
            String str = aVar.a.a;
            h0.a("createCodec:" + str);
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            h0.b();
            return createByCodecName;
        }
    }

    private q(MediaCodec mediaCodec) {
        this.a = mediaCodec;
        if (n0.a < 21) {
            this.f6673b = mediaCodec.getInputBuffers();
            this.f6674c = mediaCodec.getOutputBuffers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(h.d dVar, MediaCodec mediaCodec, long j2, long j4) {
        dVar.a(this, j2, j4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void a(int i4, int i5, d1.c cVar, long j2, int i6) {
        this.a.queueSecureInputBuffer(i4, i5, cVar.a(), j2, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void b(int i4, int i5, int i6, long j2, int i7) {
        this.a.queueInputBuffer(i4, i5, i6, j2, i7);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void c(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public /* synthetic */ boolean d(h.c cVar) {
        return k1.d.a(this, cVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void e(h.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new k1.p(this, dVar), handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public MediaFormat f() {
        return this.a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void flush() {
        this.a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer g(int i4) {
        return n0.a >= 21 ? this.a.getInputBuffer(i4) : ((ByteBuffer[]) n0.h(this.f6673b))[i4];
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void h(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean i() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void j(int i4, long j2) {
        this.a.releaseOutputBuffer(i4, j2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int k() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int l(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && n0.a < 21) {
                this.f6674c = this.a.getOutputBuffers();
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void m(int i4, boolean z4) {
        this.a.releaseOutputBuffer(i4, z4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer n(int i4) {
        return n0.a >= 21 ? this.a.getOutputBuffer(i4) : ((ByteBuffer[]) n0.h(this.f6674c))[i4];
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void release() {
        this.f6673b = null;
        this.f6674c = null;
        try {
            int i4 = n0.a;
            if (i4 >= 30 && i4 < 33) {
                this.a.stop();
            }
        } finally {
            this.a.release();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void setVideoScalingMode(int i4) {
        this.a.setVideoScalingMode(i4);
    }
}
