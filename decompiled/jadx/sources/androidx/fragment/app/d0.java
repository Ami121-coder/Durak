package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
final class d0 extends Writer {

    /* renamed from: b, reason: collision with root package name */
    private final String f5453b;

    /* renamed from: c, reason: collision with root package name */
    private StringBuilder f5454c = new StringBuilder(128);

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(String str) {
        this.f5453b = str;
    }

    private void a() {
        if (this.f5454c.length() > 0) {
            Log.d(this.f5453b, this.f5454c.toString());
            StringBuilder sb = this.f5454c;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            char c2 = cArr[i4 + i6];
            if (c2 == '\n') {
                a();
            } else {
                this.f5454c.append(c2);
            }
        }
    }
}
