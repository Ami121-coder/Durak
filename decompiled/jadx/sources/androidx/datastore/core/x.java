package androidx.datastore.core;

import java.io.FileOutputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class x extends OutputStream {

    /* renamed from: b, reason: collision with root package name */
    private final FileOutputStream f4852b;

    public x(FileOutputStream fileOutputStream) {
        kotlin.jvm.internal.p.i(fileOutputStream, "fileOutputStream");
        this.f4852b = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.f4852b.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i4) {
        this.f4852b.write(i4);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        kotlin.jvm.internal.p.i(bArr, "b");
        this.f4852b.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i4, int i5) {
        kotlin.jvm.internal.p.i(bArr, "bytes");
        this.f4852b.write(bArr, i4, i5);
    }
}
