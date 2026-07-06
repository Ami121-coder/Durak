package k3;

import android.database.sqlite.SQLiteStatement;
import j3.f;

/* loaded from: classes.dex */
class e extends d implements f {

    /* renamed from: c, reason: collision with root package name */
    private final SQLiteStatement f12624c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f12624c = sQLiteStatement;
    }

    @Override // j3.f
    public long D() {
        return this.f12624c.executeInsert();
    }

    @Override // j3.f
    public int i() {
        return this.f12624c.executeUpdateDelete();
    }
}
