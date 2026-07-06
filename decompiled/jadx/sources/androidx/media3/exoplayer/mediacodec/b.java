package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.h;
import com.google.common.base.Supplier;
import java.nio.ByteBuffer;
import v0.u;
import y0.h0;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b implements h {
    private final MediaCodec a;

    /* renamed from: b, reason: collision with root package name */
    private final e f6619b;

    /* renamed from: c, reason: collision with root package name */
    private final i f6620c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6621d;

    /* renamed from: e, reason: collision with root package name */
    private int f6622e;

    /* renamed from: androidx.media3.exoplayer.mediacodec.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0058b implements h.b {
        private final Supplier a;

        /* renamed from: b, reason: collision with root package name */
        private final Supplier f6623b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6624c;

        public C0058b(int i4) {
            this(new k1.a(i4), new k1.b(i4));
        }

        C0058b(Supplier supplier, Supplier supplier2) {
            this.a = supplier;
            this.f6623b = supplier2;
            this.f6624c = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread f(int i4) {
            return new HandlerThread(b.s(i4));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread g(int i4) {
            return new HandlerThread(b.t(i4));
        }

        private static boolean h(androidx.media3.common.a aVar) {
            int i4 = n0.a;
            if (i4 < 34) {
                return false;
            }
            return i4 >= 35 || u.q(aVar.f5726n);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.mediacodec.b$a] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.mediacodec.b] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4 */
        @Override // androidx.media3.exoplayer.mediacodec.h.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a(h.a aVar) {
            MediaCodec mediaCodec;
            i cVar;
            String str = aVar.a.a;
            ?? r12 = 0;
            r12 = 0;
            try {
                h0.a("createCodec:" + str);
                mediaCodec = MediaCodec.createByCodecName(str);
                try {
                    int i4 = aVar.f6661f;
                    if (this.f6624c && h(aVar.f6658c)) {
                        cVar = new r(mediaCodec);
                        i4 |= 4;
                    } else {
                        cVar = new c(mediaCodec, (HandlerThread) this.f6623b.get());
                    }
                    b bVar = new b(mediaCodec, (HandlerThread) this.a.get(), cVar);
                    try {
                        h0.b();
                        bVar.v(aVar.f6657b, aVar.f6659d, aVar.f6660e, i4);
                        return bVar;
                    } catch (Exception e4) {
                        e = e4;
                        r12 = bVar;
                        if (r12 != 0) {
                            r12.release();
                        } else if (mediaCodec != null) {
                            mediaCodec.release();
                        }
                        throw e;
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            } catch (Exception e6) {
                e = e6;
                mediaCodec = null;
            }
        }

        public void e(boolean z4) {
            this.f6624c = z4;
        }
    }

    private b(MediaCodec mediaCodec, HandlerThread handlerThread, i iVar) {
        this.a = mediaCodec;
        this.f6619b = new e(handlerThread);
        this.f6620c = iVar;
        this.f6622e = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(int i4) {
        return u(i4, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(int i4) {
        return u(i4, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String u(int i4, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i4 == 1) {
            sb.append("Audio");
        } else if (i4 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i4);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i4) {
        this.f6619b.h(this.a);
        h0.a("configureCodec");
        this.a.configure(mediaFormat, surface, mediaCrypto, i4);
        h0.b();
        this.f6620c.start();
        h0.a("startCodec");
        this.a.start();
        h0.b();
        this.f6622e = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(h.d dVar, MediaCodec mediaCodec, long j2, long j4) {
        dVar.a(this, j2, j4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void a(int i4, int i5, d1.c cVar, long j2, int i6) {
        this.f6620c.a(i4, i5, cVar, j2, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void b(int i4, int i5, int i6, long j2, int i7) {
        this.f6620c.b(i4, i5, i6, j2, i7);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void c(Bundle bundle) {
        this.f6620c.c(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean d(h.c cVar) {
        this.f6619b.p(cVar);
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void e(final h.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j2, long j4) {
                b.this.w(dVar, mediaCodec, j2, j4);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public MediaFormat f() {
        return this.f6619b.g();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void flush() {
        this.f6620c.flush();
        this.a.flush();
        this.f6619b.e();
        this.a.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer g(int i4) {
        return this.a.getInputBuffer(i4);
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
        this.f6620c.d();
        return this.f6619b.c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int l(MediaCodec.BufferInfo bufferInfo) {
        this.f6620c.d();
        return this.f6619b.d(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void m(int i4, boolean z4) {
        this.a.releaseOutputBuffer(i4, z4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer n(int i4) {
        return this.a.getOutputBuffer(i4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void release() {
        try {
            if (this.f6622e == 1) {
                this.f6620c.shutdown();
                this.f6619b.q();
            }
            this.f6622e = 2;
            if (this.f6621d) {
                return;
            }
            try {
                int i4 = n0.a;
                if (i4 >= 30 && i4 < 33) {
                    this.a.stop();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (!this.f6621d) {
                try {
                    int i5 = n0.a;
                    if (i5 >= 30 && i5 < 33) {
                        this.a.stop();
                    }
                } finally {
                }
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void setVideoScalingMode(int i4) {
        this.a.setVideoScalingMode(i4);
    }
}
