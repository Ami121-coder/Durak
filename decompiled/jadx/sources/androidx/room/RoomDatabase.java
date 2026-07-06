package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import j3.c;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public abstract class RoomDatabase {
    protected volatile j3.b a;

    /* renamed from: b, reason: collision with root package name */
    private Executor f7968b;

    /* renamed from: c, reason: collision with root package name */
    private Executor f7969c;

    /* renamed from: d, reason: collision with root package name */
    private j3.c f7970d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7972f;

    /* renamed from: g, reason: collision with root package name */
    boolean f7973g;

    /* renamed from: h, reason: collision with root package name */
    protected List f7974h;

    /* renamed from: i, reason: collision with root package name */
    private final ReentrantReadWriteLock f7975i = new ReentrantReadWriteLock();

    /* renamed from: j, reason: collision with root package name */
    private final ThreadLocal f7976j = new ThreadLocal();

    /* renamed from: k, reason: collision with root package name */
    private final Map f7977k = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private final e f7971e = e();

    /* loaded from: classes.dex */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static boolean a(ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }

        JournalMode b(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (activityManager == null || a(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* loaded from: classes.dex */
    public static class a {
        private final Class a;

        /* renamed from: b, reason: collision with root package name */
        private final String f7982b;

        /* renamed from: c, reason: collision with root package name */
        private final Context f7983c;

        /* renamed from: d, reason: collision with root package name */
        private ArrayList f7984d;

        /* renamed from: e, reason: collision with root package name */
        private Executor f7985e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f7986f;

        /* renamed from: g, reason: collision with root package name */
        private c.InterfaceC0106c f7987g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f7988h;

        /* renamed from: j, reason: collision with root package name */
        private boolean f7990j;

        /* renamed from: l, reason: collision with root package name */
        private boolean f7992l;

        /* renamed from: n, reason: collision with root package name */
        private Set f7994n;

        /* renamed from: o, reason: collision with root package name */
        private Set f7995o;

        /* renamed from: p, reason: collision with root package name */
        private String f7996p;

        /* renamed from: q, reason: collision with root package name */
        private File f7997q;

        /* renamed from: i, reason: collision with root package name */
        private JournalMode f7989i = JournalMode.AUTOMATIC;

        /* renamed from: k, reason: collision with root package name */
        private boolean f7991k = true;

        /* renamed from: m, reason: collision with root package name */
        private final c f7993m = new c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Context context, Class cls, String str) {
            this.f7983c = context;
            this.a = cls;
            this.f7982b = str;
        }

        public a a(b bVar) {
            if (this.f7984d == null) {
                this.f7984d = new ArrayList();
            }
            this.f7984d.add(bVar);
            return this;
        }

        public a b(g3.a... aVarArr) {
            if (this.f7995o == null) {
                this.f7995o = new HashSet();
            }
            for (g3.a aVar : aVarArr) {
                this.f7995o.add(Integer.valueOf(aVar.a));
                this.f7995o.add(Integer.valueOf(aVar.f9303b));
            }
            this.f7993m.b(aVarArr);
            return this;
        }

        public a c() {
            this.f7988h = true;
            return this;
        }

        public RoomDatabase d() {
            Executor executor;
            if (this.f7983c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            Executor executor2 = this.f7985e;
            if (executor2 == null && this.f7986f == null) {
                Executor f4 = m.c.f();
                this.f7986f = f4;
                this.f7985e = f4;
            } else if (executor2 != null && this.f7986f == null) {
                this.f7986f = executor2;
            } else if (executor2 == null && (executor = this.f7986f) != null) {
                this.f7985e = executor;
            }
            Set<Integer> set = this.f7995o;
            if (set != null && this.f7994n != null) {
                for (Integer num : set) {
                    if (this.f7994n.contains(num)) {
                        throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                    }
                }
            }
            if (this.f7987g == null) {
                this.f7987g = new k3.c();
            }
            String str = this.f7996p;
            if (str != null || this.f7997q != null) {
                if (this.f7982b == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                }
                if (str != null && this.f7997q != null) {
                    throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                }
                this.f7987g = new j(str, this.f7997q, this.f7987g);
            }
            Context context = this.f7983c;
            androidx.room.a aVar = new androidx.room.a(context, this.f7982b, this.f7987g, this.f7993m, this.f7984d, this.f7988h, this.f7989i.b(context), this.f7985e, this.f7986f, this.f7990j, this.f7991k, this.f7992l, this.f7994n, this.f7996p, this.f7997q);
            RoomDatabase roomDatabase = (RoomDatabase) g.b(this.a, "_Impl");
            roomDatabase.l(aVar);
            return roomDatabase;
        }

        public a e() {
            this.f7991k = false;
            this.f7992l = true;
            return this;
        }

        public a f(c.InterfaceC0106c interfaceC0106c) {
            this.f7987g = interfaceC0106c;
            return this;
        }

        public a g(Executor executor) {
            this.f7985e = executor;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public void a(j3.b bVar) {
        }

        public void b(j3.b bVar) {
        }

        public void c(j3.b bVar) {
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        private HashMap a = new HashMap();

        private void a(g3.a aVar) {
            int i4 = aVar.a;
            int i5 = aVar.f9303b;
            TreeMap treeMap = (TreeMap) this.a.get(Integer.valueOf(i4));
            if (treeMap == null) {
                treeMap = new TreeMap();
                this.a.put(Integer.valueOf(i4), treeMap);
            }
            g3.a aVar2 = (g3.a) treeMap.get(Integer.valueOf(i5));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i5), aVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0052, code lost:
        
            return r6;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:5:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.util.List d(java.util.List r6, boolean r7, int r8, int r9) {
            /*
                r5 = this;
            L0:
                if (r7 == 0) goto L5
                if (r8 >= r9) goto L52
                goto L7
            L5:
                if (r8 <= r9) goto L52
            L7:
                java.util.HashMap r0 = r5.a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                java.lang.Object r0 = r0.get(r1)
                java.util.TreeMap r0 = (java.util.TreeMap) r0
                r1 = 0
                if (r0 != 0) goto L17
                return r1
            L17:
                if (r7 == 0) goto L1e
                java.util.NavigableSet r2 = r0.descendingKeySet()
                goto L22
            L1e:
                java.util.Set r2 = r0.keySet()
            L22:
                java.util.Iterator r2 = r2.iterator()
            L26:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L4a
                java.lang.Object r3 = r2.next()
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r4 = r3.intValue()
                if (r7 == 0) goto L3d
                if (r4 > r9) goto L26
                if (r4 <= r8) goto L26
                goto L41
            L3d:
                if (r4 < r9) goto L26
                if (r4 >= r8) goto L26
            L41:
                java.lang.Object r8 = r0.get(r3)
                r6.add(r8)
                r8 = 1
                goto L4d
            L4a:
                r0 = 0
                r4 = r8
                r8 = r0
            L4d:
                if (r8 != 0) goto L50
                return r1
            L50:
                r8 = r4
                goto L0
            L52:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.c.d(java.util.List, boolean, int, int):java.util.List");
        }

        public void b(g3.a... aVarArr) {
            for (g3.a aVar : aVarArr) {
                a(aVar);
            }
        }

        public List c(int i4, int i5) {
            if (i4 == i5) {
                return Collections.emptyList();
            }
            return d(new ArrayList(), i5 > i4, i4, i5);
        }
    }

    private static boolean n() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void a() {
        if (!this.f7972f && n()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!k() && this.f7976j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void c() {
        a();
        j3.b writableDatabase = this.f7970d.getWritableDatabase();
        this.f7971e.m(writableDatabase);
        writableDatabase.beginTransaction();
    }

    public j3.f d(String str) {
        a();
        b();
        return this.f7970d.getWritableDatabase().compileStatement(str);
    }

    protected abstract e e();

    protected abstract j3.c f(androidx.room.a aVar);

    public void g() {
        this.f7970d.getWritableDatabase().endTransaction();
        if (k()) {
            return;
        }
        this.f7971e.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Lock h() {
        return this.f7975i.readLock();
    }

    public j3.c i() {
        return this.f7970d;
    }

    public Executor j() {
        return this.f7968b;
    }

    public boolean k() {
        return this.f7970d.getWritableDatabase().V();
    }

    public void l(androidx.room.a aVar) {
        j3.c f4 = f(aVar);
        this.f7970d = f4;
        if (f4 instanceof i) {
            ((i) f4).b(aVar);
        }
        boolean z4 = aVar.f8003g == JournalMode.WRITE_AHEAD_LOGGING;
        this.f7970d.setWriteAheadLoggingEnabled(z4);
        this.f7974h = aVar.f8001e;
        this.f7968b = aVar.f8004h;
        this.f7969c = new k(aVar.f8005i);
        this.f7972f = aVar.f8002f;
        this.f7973g = z4;
        if (aVar.f8006j) {
            this.f7971e.i(aVar.f7998b, aVar.f7999c);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(j3.b bVar) {
        this.f7971e.d(bVar);
    }

    public boolean o() {
        j3.b bVar = this.a;
        return bVar != null && bVar.isOpen();
    }

    public Cursor p(j3.e eVar) {
        return q(eVar, null);
    }

    public Cursor q(j3.e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? this.f7970d.getWritableDatabase().o(eVar, cancellationSignal) : this.f7970d.getWritableDatabase().L(eVar);
    }

    public void r() {
        this.f7970d.getWritableDatabase().setTransactionSuccessful();
    }
}
