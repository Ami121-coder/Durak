package k3;

import android.database.sqlite.SQLiteProgram;

/* loaded from: classes.dex */
class d implements j3.d {

    /* renamed from: b, reason: collision with root package name */
    private final SQLiteProgram f12623b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(SQLiteProgram sQLiteProgram) {
        this.f12623b = sQLiteProgram;
    }

    @Override // j3.d
    public void F(int i4, String str) {
        this.f12623b.bindString(i4, str);
    }

    @Override // j3.d
    public void M(int i4, long j2) {
        this.f12623b.bindLong(i4, j2);
    }

    @Override // j3.d
    public void N(int i4, byte[] bArr) {
        this.f12623b.bindBlob(i4, bArr);
    }

    @Override // j3.d
    public void T(int i4) {
        this.f12623b.bindNull(i4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12623b.close();
    }

    @Override // j3.d
    public void l(int i4, double d3) {
        this.f12623b.bindDouble(i4, d3);
    }
}
