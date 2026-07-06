package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.a;
import b1.h;
import b1.k;
import b1.n;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public final class f implements a {
    public static final f a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final a.InterfaceC0050a f6050b = new k();

    private f() {
    }

    public static /* synthetic */ f k() {
        return new f();
    }

    @Override // androidx.media3.datasource.a
    public void addTransferListener(n nVar) {
    }

    @Override // androidx.media3.datasource.a
    public void close() {
    }

    @Override // androidx.media3.datasource.a
    public /* synthetic */ Map getResponseHeaders() {
        return b1.e.a(this);
    }

    @Override // androidx.media3.datasource.a
    public Uri getUri() {
        return null;
    }

    @Override // androidx.media3.datasource.a
    public long open(h hVar) {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // v0.i
    public int read(byte[] bArr, int i4, int i5) {
        throw new UnsupportedOperationException();
    }
}
