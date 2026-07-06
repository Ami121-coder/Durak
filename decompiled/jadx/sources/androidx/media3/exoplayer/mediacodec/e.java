package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.exoplayer.mediacodec.h;
import java.util.ArrayDeque;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e extends MediaCodec.Callback {

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f6638b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f6639c;

    /* renamed from: h, reason: collision with root package name */
    private MediaFormat f6644h;

    /* renamed from: i, reason: collision with root package name */
    private MediaFormat f6645i;

    /* renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f6646j;

    /* renamed from: k, reason: collision with root package name */
    private MediaCodec.CryptoException f6647k;

    /* renamed from: l, reason: collision with root package name */
    private long f6648l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6649m;

    /* renamed from: n, reason: collision with root package name */
    private IllegalStateException f6650n;

    /* renamed from: o, reason: collision with root package name */
    private h.c f6651o;
    private final Object a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final androidx.collection.c f6640d = new androidx.collection.c();

    /* renamed from: e, reason: collision with root package name */
    private final androidx.collection.c f6641e = new androidx.collection.c();

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque f6642f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    private final ArrayDeque f6643g = new ArrayDeque();

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(HandlerThread handlerThread) {
        this.f6638b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f6641e.a(-2);
        this.f6643g.add(mediaFormat);
    }

    private void f() {
        if (!this.f6643g.isEmpty()) {
            this.f6645i = (MediaFormat) this.f6643g.getLast();
        }
        this.f6640d.b();
        this.f6641e.b();
        this.f6642f.clear();
        this.f6643g.clear();
    }

    private boolean i() {
        return this.f6648l > 0 || this.f6649m;
    }

    private void j() {
        k();
        m();
        l();
    }

    private void k() {
        IllegalStateException illegalStateException = this.f6650n;
        if (illegalStateException == null) {
            return;
        }
        this.f6650n = null;
        throw illegalStateException;
    }

    private void l() {
        MediaCodec.CryptoException cryptoException = this.f6647k;
        if (cryptoException == null) {
            return;
        }
        this.f6647k = null;
        throw cryptoException;
    }

    private void m() {
        MediaCodec.CodecException codecException = this.f6646j;
        if (codecException == null) {
            return;
        }
        this.f6646j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.a) {
            try {
                if (this.f6649m) {
                    return;
                }
                long j2 = this.f6648l - 1;
                this.f6648l = j2;
                if (j2 > 0) {
                    return;
                }
                if (j2 < 0) {
                    o(new IllegalStateException());
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(IllegalStateException illegalStateException) {
        synchronized (this.a) {
            this.f6650n = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.a) {
            try {
                j();
                int i4 = -1;
                if (i()) {
                    return -1;
                }
                if (!this.f6640d.d()) {
                    i4 = this.f6640d.e();
                }
                return i4;
            } finally {
            }
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.f6641e.d()) {
                    return -1;
                }
                int e4 = this.f6641e.e();
                if (e4 >= 0) {
                    y0.a.i(this.f6644h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f6642f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (e4 == -2) {
                    this.f6644h = (MediaFormat) this.f6643g.remove();
                }
                return e4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.a) {
            this.f6648l++;
            ((Handler) n0.h(this.f6639c)).post(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.n();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.a) {
            try {
                mediaFormat = this.f6644h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        y0.a.g(this.f6639c == null);
        this.f6638b.start();
        Handler handler = new Handler(this.f6638b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f6639c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.a) {
            this.f6647k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.a) {
            this.f6646j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i4) {
        synchronized (this.a) {
            try {
                this.f6640d.a(i4);
                h.c cVar = this.f6651o;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i4, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.a) {
            try {
                MediaFormat mediaFormat = this.f6645i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f6645i = null;
                }
                this.f6641e.a(i4);
                this.f6642f.add(bufferInfo);
                h.c cVar = this.f6651o;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.a) {
            b(mediaFormat);
            this.f6645i = null;
        }
    }

    public void p(h.c cVar) {
        synchronized (this.a) {
            this.f6651o = cVar;
        }
    }

    public void q() {
        synchronized (this.a) {
            this.f6649m = true;
            this.f6638b.quit();
            f();
        }
    }
}
