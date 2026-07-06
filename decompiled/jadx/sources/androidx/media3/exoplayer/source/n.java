package androidx.media3.exoplayer.source;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes.dex */
final class n implements androidx.media3.datasource.a {
    private final androidx.media3.datasource.a a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7033b;

    /* renamed from: c, reason: collision with root package name */
    private final a f7034c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f7035d;

    /* renamed from: e, reason: collision with root package name */
    private int f7036e;

    /* loaded from: classes.dex */
    public interface a {
        void a(y0.b0 b0Var);
    }

    public n(androidx.media3.datasource.a aVar, int i4, a aVar2) {
        y0.a.a(i4 > 0);
        this.a = aVar;
        this.f7033b = i4;
        this.f7034c = aVar2;
        this.f7035d = new byte[1];
        this.f7036e = i4;
    }

    private boolean k() {
        if (this.a.read(this.f7035d, 0, 1) == -1) {
            return false;
        }
        int i4 = (this.f7035d[0] & 255) << 4;
        if (i4 == 0) {
            return true;
        }
        byte[] bArr = new byte[i4];
        int i5 = i4;
        int i6 = 0;
        while (i5 > 0) {
            int read = this.a.read(bArr, i6, i5);
            if (read == -1) {
                return false;
            }
            i6 += read;
            i5 -= read;
        }
        while (i4 > 0 && bArr[i4 - 1] == 0) {
            i4--;
        }
        if (i4 > 0) {
            this.f7034c.a(new y0.b0(bArr, i4));
        }
        return true;
    }

    @Override // androidx.media3.datasource.a
    public void addTransferListener(b1.n nVar) {
        y0.a.e(nVar);
        this.a.addTransferListener(nVar);
    }

    @Override // androidx.media3.datasource.a
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.a
    public Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.a
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // androidx.media3.datasource.a
    public long open(b1.h hVar) {
        throw new UnsupportedOperationException();
    }

    @Override // v0.i
    public int read(byte[] bArr, int i4, int i5) {
        if (this.f7036e == 0) {
            if (!k()) {
                return -1;
            }
            this.f7036e = this.f7033b;
        }
        int read = this.a.read(bArr, i4, Math.min(this.f7036e, i5));
        if (read != -1) {
            this.f7036e -= read;
        }
        return read;
    }
}
