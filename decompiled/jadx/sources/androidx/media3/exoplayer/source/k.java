package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.v2;
import com.google.common.base.Charsets;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
final class k implements q {

    /* renamed from: b, reason: collision with root package name */
    private final Uri f7020b;

    /* renamed from: c, reason: collision with root package name */
    private final n1.y f7021c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f7022d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f7023e = new AtomicBoolean();

    /* renamed from: f, reason: collision with root package name */
    private final AtomicReference f7024f = new AtomicReference();

    /* renamed from: g, reason: collision with root package name */
    private ListenableFuture f7025g;

    /* loaded from: classes.dex */
    private final class a implements n1.t {

        /* renamed from: b, reason: collision with root package name */
        private int f7026b = 0;

        public a() {
        }

        @Override // n1.t
        public void a() {
            Throwable th = (Throwable) k.this.f7024f.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // n1.t
        public int d(long j2) {
            return 0;
        }

        @Override // n1.t
        public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
            int i5 = this.f7026b;
            if (i5 == 2) {
                decoderInputBuffer.f(4);
                return -4;
            }
            if ((i4 & 2) != 0 || i5 == 0) {
                n1Var.f6694b = k.this.f7021c.b(0).a(0);
                this.f7026b = 1;
                return -5;
            }
            if (!k.this.f7023e.get()) {
                return -3;
            }
            int length = k.this.f7022d.length;
            decoderInputBuffer.f(1);
            decoderInputBuffer.f6055g = 0L;
            if ((i4 & 4) == 0) {
                decoderInputBuffer.p(length);
                decoderInputBuffer.f6053e.put(k.this.f7022d, 0, length);
            }
            if ((i4 & 1) == 0) {
                this.f7026b = 2;
            }
            return -4;
        }

        @Override // n1.t
        public boolean isReady() {
            return k.this.f7023e.get();
        }
    }

    public k(Uri uri, String str, j jVar) {
        this.f7020b = uri;
        this.f7021c = new n1.y(new v0.c0(new a.b().o0(str).K()));
        this.f7022d = uri.toString().getBytes(Charsets.UTF_8);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        return !this.f7023e.get();
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(q1.y[] yVarArr, boolean[] zArr, n1.t[] tVarArr, boolean[] zArr2, long j2) {
        for (int i4 = 0; i4 < yVarArr.length; i4++) {
            if (tVarArr[i4] != null && (yVarArr[i4] == null || !zArr[i4])) {
                tVarArr[i4] = null;
            }
            if (tVarArr[i4] == null && yVarArr[i4] != null) {
                tVarArr[i4] = new a();
                zArr2[i4] = true;
            }
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        return this.f7023e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        return this.f7023e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public n1.y getTrackGroups() {
        return this.f7021c;
    }

    public void h() {
        ListenableFuture listenableFuture = this.f7025g;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
        }
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return !this.f7023e.get();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        aVar.d(this);
        new j.a(this.f7020b);
        throw null;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long seekToUs(long j2) {
        return j2;
    }
}
