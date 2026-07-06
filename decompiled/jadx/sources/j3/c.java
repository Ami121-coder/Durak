package j3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public interface c extends Closeable {

    /* loaded from: classes.dex */
    public static abstract class a {
        public final int a;

        public a(int i4) {
            this.a = i4;
        }

        private void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e4) {
                Log.w("SupportSQLite", "delete failed: ", e4);
            }
        }

        public void b(j3.b bVar) {
        }

        public void c(j3.b bVar) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVar.y());
            if (!bVar.isOpen()) {
                a(bVar.y());
                return;
            }
            List list = null;
            try {
                try {
                    list = bVar.h();
                } catch (SQLiteException unused) {
                }
                try {
                    bVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        a((String) ((Pair) it.next()).second);
                    }
                } else {
                    a(bVar.y());
                }
            }
        }

        public abstract void d(j3.b bVar);

        public abstract void e(j3.b bVar, int i4, int i5);

        public void f(j3.b bVar) {
        }

        public abstract void g(j3.b bVar, int i4, int i5);
    }

    /* loaded from: classes.dex */
    public static class b {
        public final Context a;

        /* renamed from: b, reason: collision with root package name */
        public final String f12537b;

        /* renamed from: c, reason: collision with root package name */
        public final a f12538c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f12539d;

        /* loaded from: classes.dex */
        public static class a {
            Context a;

            /* renamed from: b, reason: collision with root package name */
            String f12540b;

            /* renamed from: c, reason: collision with root package name */
            a f12541c;

            /* renamed from: d, reason: collision with root package name */
            boolean f12542d;

            a(Context context) {
                this.a = context;
            }

            public b a() {
                if (this.f12541c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.f12542d && TextUtils.isEmpty(this.f12540b)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.a, this.f12540b, this.f12541c, this.f12542d);
            }

            public a b(a aVar) {
                this.f12541c = aVar;
                return this;
            }

            public a c(String str) {
                this.f12540b = str;
                return this;
            }

            public a d(boolean z4) {
                this.f12542d = z4;
                return this;
            }
        }

        b(Context context, String str, a aVar, boolean z4) {
            this.a = context;
            this.f12537b = str;
            this.f12538c = aVar;
            this.f12539d = z4;
        }

        public static a a(Context context) {
            return new a(context);
        }
    }

    /* renamed from: j3.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0106c {
        c a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    j3.b getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z4);
}
