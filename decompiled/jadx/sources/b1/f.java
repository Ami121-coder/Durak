package b1;

import androidx.media3.datasource.a;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class f extends InputStream {

    /* renamed from: b, reason: collision with root package name */
    private final a f8679b;

    /* renamed from: c, reason: collision with root package name */
    private final h f8680c;

    /* renamed from: g, reason: collision with root package name */
    private long f8684g;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8682e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8683f = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f8681d = new byte[1];

    public f(a aVar, h hVar) {
        this.f8679b = aVar;
        this.f8680c = hVar;
    }

    private void a() {
        if (this.f8682e) {
            return;
        }
        this.f8679b.open(this.f8680c);
        this.f8682e = true;
    }

    public void b() {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f8683f) {
            return;
        }
        this.f8679b.close();
        this.f8683f = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f8681d) == -1) {
            return -1;
        }
        return this.f8681d[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i4, int i5) {
        y0.a.g(!this.f8683f);
        a();
        int read = this.f8679b.read(bArr, i4, i5);
        if (read == -1) {
            return -1;
        }
        this.f8684g += read;
        return read;
    }
}
