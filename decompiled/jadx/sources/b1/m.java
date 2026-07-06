package b1;

import android.net.Uri;
import androidx.media3.datasource.a;
import java.util.Map;

/* loaded from: classes.dex */
public final class m implements a {
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private final d f8709b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8710c;

    /* renamed from: d, reason: collision with root package name */
    private long f8711d;

    public m(a aVar, d dVar) {
        this.a = (a) y0.a.e(aVar);
        this.f8709b = (d) y0.a.e(dVar);
    }

    @Override // androidx.media3.datasource.a
    public void addTransferListener(n nVar) {
        y0.a.e(nVar);
        this.a.addTransferListener(nVar);
    }

    @Override // androidx.media3.datasource.a
    public void close() {
        try {
            this.a.close();
        } finally {
            if (this.f8710c) {
                this.f8710c = false;
                this.f8709b.close();
            }
        }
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
    public long open(h hVar) {
        long open = this.a.open(hVar);
        this.f8711d = open;
        if (open == 0) {
            return 0L;
        }
        if (hVar.f8691h == -1 && open != -1) {
            hVar = hVar.f(0L, open);
        }
        this.f8710c = true;
        this.f8709b.open(hVar);
        return this.f8711d;
    }

    @Override // v0.i
    public int read(byte[] bArr, int i4, int i5) {
        if (this.f8711d == 0) {
            return -1;
        }
        int read = this.a.read(bArr, i4, i5);
        if (read > 0) {
            this.f8709b.write(bArr, i4, read);
            long j2 = this.f8711d;
            if (j2 != -1) {
                this.f8711d = j2 - read;
            }
        }
        return read;
    }
}
