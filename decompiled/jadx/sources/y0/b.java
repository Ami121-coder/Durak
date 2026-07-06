package y0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class b {
    private final File a;

    /* renamed from: b, reason: collision with root package name */
    private final File f14567b;

    /* loaded from: classes.dex */
    private static final class a extends OutputStream {

        /* renamed from: b, reason: collision with root package name */
        private final FileOutputStream f14568b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f14569c = false;

        public a(File file) {
            this.f14568b = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f14569c) {
                return;
            }
            this.f14569c = true;
            flush();
            try {
                this.f14568b.getFD().sync();
            } catch (IOException e4) {
                n.i("AtomicFile", "Failed to sync file descriptor:", e4);
            }
            this.f14568b.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.f14568b.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i4) {
            this.f14568b.write(i4);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.f14568b.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i4, int i5) {
            this.f14568b.write(bArr, i4, i5);
        }
    }

    public b(File file) {
        this.a = file;
        this.f14567b = new File(file.getPath() + ".bak");
    }

    private void e() {
        if (this.f14567b.exists()) {
            this.a.delete();
            this.f14567b.renameTo(this.a);
        }
    }

    public void a() {
        this.a.delete();
        this.f14567b.delete();
    }

    public void b(OutputStream outputStream) {
        outputStream.close();
        this.f14567b.delete();
    }

    public boolean c() {
        return this.a.exists() || this.f14567b.exists();
    }

    public InputStream d() {
        e();
        return new FileInputStream(this.a);
    }

    public OutputStream f() {
        if (this.a.exists()) {
            if (this.f14567b.exists()) {
                this.a.delete();
            } else if (!this.a.renameTo(this.f14567b)) {
                n.h("AtomicFile", "Couldn't rename file " + this.a + " to backup file " + this.f14567b);
            }
        }
        try {
            return new a(this.a);
        } catch (FileNotFoundException e4) {
            File parentFile = this.a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.a, e4);
            }
            try {
                return new a(this.a);
            } catch (FileNotFoundException e5) {
                throw new IOException("Couldn't create " + this.a, e5);
            }
        }
    }
}
