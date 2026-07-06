package androidx.media3.datasource.cache;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import y0.n0;

/* loaded from: classes.dex */
final class g extends BufferedOutputStream {

    /* renamed from: b, reason: collision with root package name */
    private boolean f6033b;

    public g(OutputStream outputStream) {
        super(outputStream);
    }

    public g(OutputStream outputStream, int i4) {
        super(outputStream, i4);
    }

    public void a(OutputStream outputStream) {
        y0.a.g(this.f6033b);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f6033b = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6033b = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th != null) {
            n0.X0(th);
        }
    }
}
