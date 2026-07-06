package k3;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import j3.c;
import java.io.File;

/* loaded from: classes.dex */
class b implements j3.c {

    /* renamed from: b, reason: collision with root package name */
    private final Context f12612b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12613c;

    /* renamed from: d, reason: collision with root package name */
    private final c.a f12614d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f12615e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f12616f = new Object();

    /* renamed from: g, reason: collision with root package name */
    private a f12617g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f12618h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends SQLiteOpenHelper {

        /* renamed from: b, reason: collision with root package name */
        final k3.a[] f12619b;

        /* renamed from: c, reason: collision with root package name */
        final c.a f12620c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f12621d;

        /* renamed from: k3.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0112a implements DatabaseErrorHandler {
            final /* synthetic */ c.a a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ k3.a[] f12622b;

            C0112a(c.a aVar, k3.a[] aVarArr) {
                this.a = aVar;
                this.f12622b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.a.c(a.b(this.f12622b, sQLiteDatabase));
            }
        }

        a(Context context, String str, k3.a[] aVarArr, c.a aVar) {
            super(context, str, null, aVar.a, new C0112a(aVar, aVarArr));
            this.f12620c = aVar;
            this.f12619b = aVarArr;
        }

        static k3.a b(k3.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            k3.a aVar = aVarArr[0];
            if (aVar == null || !aVar.a(sQLiteDatabase)) {
                aVarArr[0] = new k3.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        k3.a a(SQLiteDatabase sQLiteDatabase) {
            return b(this.f12619b, sQLiteDatabase);
        }

        synchronized j3.b c() {
            this.f12621d = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (!this.f12621d) {
                return a(writableDatabase);
            }
            close();
            return c();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f12619b[0] = null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f12620c.b(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f12620c.d(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i4, int i5) {
            this.f12621d = true;
            this.f12620c.e(a(sQLiteDatabase), i4, i5);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f12621d) {
                return;
            }
            this.f12620c.f(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i4, int i5) {
            this.f12621d = true;
            this.f12620c.g(a(sQLiteDatabase), i4, i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, String str, c.a aVar, boolean z4) {
        this.f12612b = context;
        this.f12613c = str;
        this.f12614d = aVar;
        this.f12615e = z4;
    }

    private a a() {
        a aVar;
        synchronized (this.f12616f) {
            try {
                if (this.f12617g == null) {
                    k3.a[] aVarArr = new k3.a[1];
                    if (this.f12613c == null || !this.f12615e) {
                        this.f12617g = new a(this.f12612b, this.f12613c, aVarArr, this.f12614d);
                    } else {
                        this.f12617g = new a(this.f12612b, new File(this.f12612b.getNoBackupFilesDir(), this.f12613c).getAbsolutePath(), aVarArr, this.f12614d);
                    }
                    this.f12617g.setWriteAheadLoggingEnabled(this.f12618h);
                }
                aVar = this.f12617g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // j3.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // j3.c
    public String getDatabaseName() {
        return this.f12613c;
    }

    @Override // j3.c
    public j3.b getWritableDatabase() {
        return a().c();
    }

    @Override // j3.c
    public void setWriteAheadLoggingEnabled(boolean z4) {
        synchronized (this.f12616f) {
            try {
                a aVar = this.f12617g;
                if (aVar != null) {
                    aVar.setWriteAheadLoggingEnabled(z4);
                }
                this.f12618h = z4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
