package d1;

import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public abstract class i implements g {
    private final Thread a;

    /* renamed from: e, reason: collision with root package name */
    private final DecoderInputBuffer[] f8886e;

    /* renamed from: f, reason: collision with root package name */
    private final h[] f8887f;

    /* renamed from: g, reason: collision with root package name */
    private int f8888g;

    /* renamed from: h, reason: collision with root package name */
    private int f8889h;

    /* renamed from: i, reason: collision with root package name */
    private DecoderInputBuffer f8890i;

    /* renamed from: j, reason: collision with root package name */
    private DecoderException f8891j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8892k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f8893l;

    /* renamed from: m, reason: collision with root package name */
    private int f8894m;

    /* renamed from: b, reason: collision with root package name */
    private final Object f8883b = new Object();

    /* renamed from: n, reason: collision with root package name */
    private long f8895n = -9223372036854775807L;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque f8884c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    private final ArrayDeque f8885d = new ArrayDeque();

    /* loaded from: classes.dex */
    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            i.this.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public i(DecoderInputBuffer[] decoderInputBufferArr, h[] hVarArr) {
        this.f8886e = decoderInputBufferArr;
        this.f8888g = decoderInputBufferArr.length;
        for (int i4 = 0; i4 < this.f8888g; i4++) {
            this.f8886e[i4] = i();
        }
        this.f8887f = hVarArr;
        this.f8889h = hVarArr.length;
        for (int i5 = 0; i5 < this.f8889h; i5++) {
            this.f8887f[i5] = j();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.a = aVar;
        aVar.start();
    }

    private boolean h() {
        return !this.f8884c.isEmpty() && this.f8889h > 0;
    }

    private boolean m() {
        DecoderException k4;
        synchronized (this.f8883b) {
            while (!this.f8893l && !h()) {
                try {
                    this.f8883b.wait();
                } finally {
                }
            }
            if (this.f8893l) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.f8884c.removeFirst();
            h[] hVarArr = this.f8887f;
            int i4 = this.f8889h - 1;
            this.f8889h = i4;
            h hVar = hVarArr[i4];
            boolean z4 = this.f8892k;
            this.f8892k = false;
            if (decoderInputBuffer.j()) {
                hVar.f(4);
            } else {
                hVar.f8880c = decoderInputBuffer.f6055g;
                if (decoderInputBuffer.k()) {
                    hVar.f(134217728);
                }
                if (!p(decoderInputBuffer.f6055g)) {
                    hVar.f8882e = true;
                }
                try {
                    k4 = l(decoderInputBuffer, hVar, z4);
                } catch (OutOfMemoryError e4) {
                    k4 = k(e4);
                } catch (RuntimeException e5) {
                    k4 = k(e5);
                }
                if (k4 != null) {
                    synchronized (this.f8883b) {
                        this.f8891j = k4;
                    }
                    return false;
                }
            }
            synchronized (this.f8883b) {
                try {
                    if (this.f8892k) {
                        hVar.o();
                    } else if (hVar.f8882e) {
                        this.f8894m++;
                        hVar.o();
                    } else {
                        hVar.f8881d = this.f8894m;
                        this.f8894m = 0;
                        this.f8885d.addLast(hVar);
                    }
                    s(decoderInputBuffer);
                } finally {
                }
            }
            return true;
        }
    }

    private void q() {
        if (h()) {
            this.f8883b.notify();
        }
    }

    private void r() {
        DecoderException decoderException = this.f8891j;
        if (decoderException != null) {
            throw decoderException;
        }
    }

    private void s(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.g();
        DecoderInputBuffer[] decoderInputBufferArr = this.f8886e;
        int i4 = this.f8888g;
        this.f8888g = i4 + 1;
        decoderInputBufferArr[i4] = decoderInputBuffer;
    }

    private void u(h hVar) {
        hVar.g();
        h[] hVarArr = this.f8887f;
        int i4 = this.f8889h;
        this.f8889h = i4 + 1;
        hVarArr[i4] = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        do {
            try {
            } catch (InterruptedException e4) {
                throw new IllegalStateException(e4);
            }
        } while (m());
    }

    @Override // d1.g
    public final void d(long j2) {
        boolean z4;
        synchronized (this.f8883b) {
            try {
                if (this.f8888g != this.f8886e.length && !this.f8892k) {
                    z4 = false;
                    y0.a.g(z4);
                    this.f8895n = j2;
                }
                z4 = true;
                y0.a.g(z4);
                this.f8895n = j2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // d1.g
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final void c(DecoderInputBuffer decoderInputBuffer) {
        synchronized (this.f8883b) {
            r();
            y0.a.a(decoderInputBuffer == this.f8890i);
            this.f8884c.addLast(decoderInputBuffer);
            q();
            this.f8890i = null;
        }
    }

    @Override // d1.g
    public final void flush() {
        synchronized (this.f8883b) {
            try {
                this.f8892k = true;
                this.f8894m = 0;
                DecoderInputBuffer decoderInputBuffer = this.f8890i;
                if (decoderInputBuffer != null) {
                    s(decoderInputBuffer);
                    this.f8890i = null;
                }
                while (!this.f8884c.isEmpty()) {
                    s((DecoderInputBuffer) this.f8884c.removeFirst());
                }
                while (!this.f8885d.isEmpty()) {
                    ((h) this.f8885d.removeFirst()).o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract DecoderInputBuffer i();

    protected abstract h j();

    protected abstract DecoderException k(Throwable th);

    protected abstract DecoderException l(DecoderInputBuffer decoderInputBuffer, h hVar, boolean z4);

    @Override // d1.g
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final DecoderInputBuffer e() {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.f8883b) {
            r();
            y0.a.g(this.f8890i == null);
            int i4 = this.f8888g;
            if (i4 == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.f8886e;
                int i5 = i4 - 1;
                this.f8888g = i5;
                decoderInputBuffer = decoderInputBufferArr[i5];
            }
            this.f8890i = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    @Override // d1.g
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final h a() {
        synchronized (this.f8883b) {
            try {
                r();
                if (this.f8885d.isEmpty()) {
                    return null;
                }
                return (h) this.f8885d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean p(long j2) {
        boolean z4;
        synchronized (this.f8883b) {
            long j4 = this.f8895n;
            z4 = j4 == -9223372036854775807L || j2 >= j4;
        }
        return z4;
    }

    @Override // d1.g
    public void release() {
        synchronized (this.f8883b) {
            this.f8893l = true;
            this.f8883b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void t(h hVar) {
        synchronized (this.f8883b) {
            u(hVar);
            q();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void w(int i4) {
        y0.a.g(this.f8888g == this.f8886e.length);
        for (DecoderInputBuffer decoderInputBuffer : this.f8886e) {
            decoderInputBuffer.p(i4);
        }
    }
}
