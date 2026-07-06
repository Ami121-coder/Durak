package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import y0.n0;

/* loaded from: classes.dex */
class c implements i {

    /* renamed from: g, reason: collision with root package name */
    private static final ArrayDeque f6625g = new ArrayDeque();

    /* renamed from: h, reason: collision with root package name */
    private static final Object f6626h = new Object();
    private final MediaCodec a;

    /* renamed from: b, reason: collision with root package name */
    private final HandlerThread f6627b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f6628c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicReference f6629d;

    /* renamed from: e, reason: collision with root package name */
    private final y0.g f6630e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6631f;

    /* loaded from: classes.dex */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            c.this.j(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        public int f6632b;

        /* renamed from: c, reason: collision with root package name */
        public int f6633c;

        /* renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f6634d = new MediaCodec.CryptoInfo();

        /* renamed from: e, reason: collision with root package name */
        public long f6635e;

        /* renamed from: f, reason: collision with root package name */
        public int f6636f;

        b() {
        }

        public void a(int i4, int i5, int i6, long j2, int i7) {
            this.a = i4;
            this.f6632b = i5;
            this.f6633c = i6;
            this.f6635e = j2;
            this.f6636f = i7;
        }
    }

    public c(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new y0.g());
    }

    c(MediaCodec mediaCodec, HandlerThread handlerThread, y0.g gVar) {
        this.a = mediaCodec;
        this.f6627b = handlerThread;
        this.f6630e = gVar;
        this.f6629d = new AtomicReference();
    }

    private void f() {
        this.f6630e.c();
        ((Handler) y0.a.e(this.f6628c)).obtainMessage(3).sendToTarget();
        this.f6630e.a();
    }

    private static void g(d1.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f8874f;
        cryptoInfo.numBytesOfClearData = i(cVar.f8872d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = i(cVar.f8873e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) y0.a.e(h(cVar.f8870b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) y0.a.e(h(cVar.a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f8871c;
        if (n0.a >= 24) {
            k1.c.a();
            d1.f.a(cryptoInfo, d1.d.a(cVar.f8875g, cVar.f8876h));
        }
    }

    private static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Message message) {
        b bVar;
        int i4 = message.what;
        if (i4 == 1) {
            bVar = (b) message.obj;
            k(bVar.a, bVar.f6632b, bVar.f6633c, bVar.f6635e, bVar.f6636f);
        } else if (i4 != 2) {
            bVar = null;
            if (i4 == 3) {
                this.f6630e.e();
            } else if (i4 != 4) {
                androidx.lifecycle.k.a(this.f6629d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                m((Bundle) message.obj);
            }
        } else {
            bVar = (b) message.obj;
            l(bVar.a, bVar.f6632b, bVar.f6634d, bVar.f6635e, bVar.f6636f);
        }
        if (bVar != null) {
            p(bVar);
        }
    }

    private void k(int i4, int i5, int i6, long j2, int i7) {
        try {
            this.a.queueInputBuffer(i4, i5, i6, j2, i7);
        } catch (RuntimeException e4) {
            androidx.lifecycle.k.a(this.f6629d, null, e4);
        }
    }

    private void l(int i4, int i5, MediaCodec.CryptoInfo cryptoInfo, long j2, int i6) {
        try {
            synchronized (f6626h) {
                this.a.queueSecureInputBuffer(i4, i5, cryptoInfo, j2, i6);
            }
        } catch (RuntimeException e4) {
            androidx.lifecycle.k.a(this.f6629d, null, e4);
        }
    }

    private void m(Bundle bundle) {
        try {
            this.a.setParameters(bundle);
        } catch (RuntimeException e4) {
            androidx.lifecycle.k.a(this.f6629d, null, e4);
        }
    }

    private void n() {
        ((Handler) y0.a.e(this.f6628c)).removeCallbacksAndMessages(null);
        f();
    }

    private static b o() {
        ArrayDeque arrayDeque = f6625g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return (b) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void p(b bVar) {
        ArrayDeque arrayDeque = f6625g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void a(int i4, int i5, d1.c cVar, long j2, int i6) {
        d();
        b o2 = o();
        o2.a(i4, i5, 0, j2, i6);
        g(cVar, o2.f6634d);
        ((Handler) n0.h(this.f6628c)).obtainMessage(2, o2).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void b(int i4, int i5, int i6, long j2, int i7) {
        d();
        b o2 = o();
        o2.a(i4, i5, i6, j2, i7);
        ((Handler) n0.h(this.f6628c)).obtainMessage(1, o2).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void c(Bundle bundle) {
        d();
        ((Handler) n0.h(this.f6628c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void d() {
        RuntimeException runtimeException = (RuntimeException) this.f6629d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void flush() {
        if (this.f6631f) {
            try {
                n();
            } catch (InterruptedException e4) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e4);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void shutdown() {
        if (this.f6631f) {
            flush();
            this.f6627b.quit();
        }
        this.f6631f = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void start() {
        if (this.f6631f) {
            return;
        }
        this.f6627b.start();
        this.f6628c = new a(this.f6627b.getLooper());
        this.f6631f = true;
    }
}
