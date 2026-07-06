package k3;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import j3.f;
import java.util.List;

/* loaded from: classes.dex */
class a implements j3.b {

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f12607c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f12608d = new String[0];

    /* renamed from: b, reason: collision with root package name */
    private final SQLiteDatabase f12609b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0111a implements SQLiteDatabase.CursorFactory {
        final /* synthetic */ j3.e a;

        C0111a(j3.e eVar) {
            this.a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* loaded from: classes.dex */
    class b implements SQLiteDatabase.CursorFactory {
        final /* synthetic */ j3.e a;

        b(j3.e eVar) {
            this.a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(SQLiteDatabase sQLiteDatabase) {
        this.f12609b = sQLiteDatabase;
    }

    @Override // j3.b
    public Cursor L(j3.e eVar) {
        return this.f12609b.rawQueryWithFactory(new C0111a(eVar), eVar.b(), f12608d, null);
    }

    @Override // j3.b
    public Cursor O(String str) {
        return L(new j3.a(str));
    }

    @Override // j3.b
    public boolean V() {
        return this.f12609b.inTransaction();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.f12609b == sQLiteDatabase;
    }

    @Override // j3.b
    public void beginTransaction() {
        this.f12609b.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12609b.close();
    }

    @Override // j3.b
    public f compileStatement(String str) {
        return new e(this.f12609b.compileStatement(str));
    }

    @Override // j3.b
    public void endTransaction() {
        this.f12609b.endTransaction();
    }

    @Override // j3.b
    public void execSQL(String str) {
        this.f12609b.execSQL(str);
    }

    @Override // j3.b
    public List h() {
        return this.f12609b.getAttachedDbs();
    }

    @Override // j3.b
    public boolean isOpen() {
        return this.f12609b.isOpen();
    }

    @Override // j3.b
    public Cursor o(j3.e eVar, CancellationSignal cancellationSignal) {
        return this.f12609b.rawQueryWithFactory(new b(eVar), eVar.b(), f12608d, null, cancellationSignal);
    }

    @Override // j3.b
    public void p(String str, Object[] objArr) {
        this.f12609b.execSQL(str, objArr);
    }

    @Override // j3.b
    public void setTransactionSuccessful() {
        this.f12609b.setTransactionSuccessful();
    }

    @Override // j3.b
    public String y() {
        return this.f12609b.getPath();
    }
}
