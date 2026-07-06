package androidx.room;

import android.database.Cursor;
import j3.c;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class h extends c.a {

    /* renamed from: b, reason: collision with root package name */
    private androidx.room.a f8054b;

    /* renamed from: c, reason: collision with root package name */
    private final a f8055c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8056d;

    /* renamed from: e, reason: collision with root package name */
    private final String f8057e;

    /* loaded from: classes.dex */
    public static abstract class a {
        public final int a;

        public a(int i4) {
            this.a = i4;
        }

        protected abstract void a(j3.b bVar);

        protected abstract void b(j3.b bVar);

        protected abstract void c(j3.b bVar);

        protected abstract void d(j3.b bVar);

        protected abstract void e(j3.b bVar);

        protected abstract void f(j3.b bVar);

        protected abstract b g(j3.b bVar);
    }

    /* loaded from: classes.dex */
    public static class b {
        public final boolean a;

        /* renamed from: b, reason: collision with root package name */
        public final String f8058b;

        public b(boolean z4, String str) {
            this.a = z4;
            this.f8058b = str;
        }
    }

    public h(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.a);
        this.f8054b = aVar;
        this.f8055c = aVar2;
        this.f8056d = str;
        this.f8057e = str2;
    }

    private void h(j3.b bVar) {
        if (!k(bVar)) {
            b g4 = this.f8055c.g(bVar);
            if (g4.a) {
                this.f8055c.e(bVar);
                l(bVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g4.f8058b);
            }
        }
        Cursor L = bVar.L(new j3.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = L.moveToFirst() ? L.getString(0) : null;
            L.close();
            if (!this.f8056d.equals(string) && !this.f8057e.equals(string)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
            }
        } catch (Throwable th) {
            L.close();
            throw th;
        }
    }

    private void i(j3.b bVar) {
        bVar.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(j3.b bVar) {
        Cursor O = bVar.O("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z4 = false;
            if (O.moveToFirst()) {
                if (O.getInt(0) == 0) {
                    z4 = true;
                }
            }
            return z4;
        } finally {
            O.close();
        }
    }

    private static boolean k(j3.b bVar) {
        Cursor O = bVar.O("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z4 = false;
            if (O.moveToFirst()) {
                if (O.getInt(0) != 0) {
                    z4 = true;
                }
            }
            return z4;
        } finally {
            O.close();
        }
    }

    private void l(j3.b bVar) {
        i(bVar);
        bVar.execSQL(f3.b.a(this.f8056d));
    }

    @Override // j3.c.a
    public void b(j3.b bVar) {
        super.b(bVar);
    }

    @Override // j3.c.a
    public void d(j3.b bVar) {
        boolean j2 = j(bVar);
        this.f8055c.a(bVar);
        if (!j2) {
            b g4 = this.f8055c.g(bVar);
            if (!g4.a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g4.f8058b);
            }
        }
        l(bVar);
        this.f8055c.c(bVar);
    }

    @Override // j3.c.a
    public void e(j3.b bVar, int i4, int i5) {
        g(bVar, i4, i5);
    }

    @Override // j3.c.a
    public void f(j3.b bVar) {
        super.f(bVar);
        h(bVar);
        this.f8055c.d(bVar);
        this.f8054b = null;
    }

    @Override // j3.c.a
    public void g(j3.b bVar, int i4, int i5) {
        List c2;
        androidx.room.a aVar = this.f8054b;
        if (aVar == null || (c2 = aVar.f8000d.c(i4, i5)) == null) {
            androidx.room.a aVar2 = this.f8054b;
            if (aVar2 != null && !aVar2.a(i4, i5)) {
                this.f8055c.b(bVar);
                this.f8055c.a(bVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i4 + " to " + i5 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f8055c.f(bVar);
        Iterator it = c2.iterator();
        while (it.hasNext()) {
            ((g3.a) it.next()).a(bVar);
        }
        b g4 = this.f8055c.g(bVar);
        if (g4.a) {
            this.f8055c.e(bVar);
            l(bVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + g4.f8058b);
        }
    }
}
