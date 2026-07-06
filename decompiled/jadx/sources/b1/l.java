package b1;

import android.net.Uri;
import androidx.media3.datasource.a;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class l implements a {
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private long f8706b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f8707c = Uri.EMPTY;

    /* renamed from: d, reason: collision with root package name */
    private Map f8708d = Collections.emptyMap();

    public l(a aVar) {
        this.a = (a) y0.a.e(aVar);
    }

    @Override // androidx.media3.datasource.a
    public void addTransferListener(n nVar) {
        y0.a.e(nVar);
        this.a.addTransferListener(nVar);
    }

    @Override // androidx.media3.datasource.a
    public void close() {
        this.a.close();
    }

    @Override // androidx.media3.datasource.a
    public Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.a
    public Uri getUri() {
        return this.a.getUri();
    }

    public long k() {
        return this.f8706b;
    }

    public Uri l() {
        return this.f8707c;
    }

    public Map m() {
        return this.f8708d;
    }

    public void n() {
        this.f8706b = 0L;
    }

    @Override // androidx.media3.datasource.a
    public long open(h hVar) {
        this.f8707c = hVar.a;
        this.f8708d = Collections.emptyMap();
        long open = this.a.open(hVar);
        this.f8707c = (Uri) y0.a.e(getUri());
        this.f8708d = getResponseHeaders();
        return open;
    }

    @Override // v0.i
    public int read(byte[] bArr, int i4, int i5) {
        int read = this.a.read(bArr, i4, i5);
        if (read != -1) {
            this.f8706b += read;
        }
        return read;
    }
}
