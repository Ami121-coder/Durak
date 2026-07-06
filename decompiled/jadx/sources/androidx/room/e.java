package androidx.room;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public class e {

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f8015m = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: b, reason: collision with root package name */
    final String[] f8016b;

    /* renamed from: c, reason: collision with root package name */
    private Map f8017c;

    /* renamed from: d, reason: collision with root package name */
    final RoomDatabase f8018d;

    /* renamed from: g, reason: collision with root package name */
    volatile j3.f f8021g;

    /* renamed from: h, reason: collision with root package name */
    private b f8022h;

    /* renamed from: i, reason: collision with root package name */
    private final androidx.room.d f8023i;

    /* renamed from: k, reason: collision with root package name */
    private f f8025k;

    /* renamed from: e, reason: collision with root package name */
    AtomicBoolean f8019e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f8020f = false;

    /* renamed from: j, reason: collision with root package name */
    final n.b f8024j = new n.b();

    /* renamed from: l, reason: collision with root package name */
    Runnable f8026l = new a();
    final HashMap a = new HashMap();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        private Set a() {
            HashSet hashSet = new HashSet();
            Cursor p4 = e.this.f8018d.p(new j3.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (p4.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(p4.getInt(0)));
                } catch (Throwable th) {
                    p4.close();
                    throw th;
                }
            }
            p4.close();
            if (!hashSet.isEmpty()) {
                e.this.f8021g.i();
            }
            return hashSet;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00a0 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r5 = this;
                androidx.room.e r0 = androidx.room.e.this
                androidx.room.RoomDatabase r0 = r0.f8018d
                java.util.concurrent.locks.Lock r0 = r0.h()
                r1 = 0
                r0.lock()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                androidx.room.e r2 = androidx.room.e.this     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                boolean r2 = r2.c()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                if (r2 != 0) goto L18
                r0.unlock()
                return
            L18:
                androidx.room.e r2 = androidx.room.e.this     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                java.util.concurrent.atomic.AtomicBoolean r2 = r2.f8019e     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                r3 = 1
                r4 = 0
                boolean r2 = r2.compareAndSet(r3, r4)     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                if (r2 != 0) goto L28
                r0.unlock()
                return
            L28:
                androidx.room.e r2 = androidx.room.e.this     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                androidx.room.RoomDatabase r2 = r2.f8018d     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                boolean r2 = r2.k()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                if (r2 == 0) goto L36
                r0.unlock()
                return
            L36:
                androidx.room.e r2 = androidx.room.e.this     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                androidx.room.RoomDatabase r2 = r2.f8018d     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                boolean r3 = r2.f7973g     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                if (r3 == 0) goto L5f
                j3.c r2 = r2.i()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                j3.b r2 = r2.getWritableDatabase()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                r2.beginTransaction()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                java.util.Set r1 = r5.a()     // Catch: java.lang.Throwable -> L5a
                r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L5a
                r2.endTransaction()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                goto L63
            L54:
                r1 = move-exception
                goto La1
            L56:
                r2 = move-exception
                goto L67
            L58:
                r2 = move-exception
                goto L67
            L5a:
                r3 = move-exception
                r2.endTransaction()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
                throw r3     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
            L5f:
                java.util.Set r1 = r5.a()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L56 java.lang.IllegalStateException -> L58
            L63:
                r0.unlock()
                goto L6f
            L67:
                java.lang.String r3 = "ROOM"
                java.lang.String r4 = "Cannot run invalidation tracker. Is the db closed?"
                android.util.Log.e(r3, r4, r2)     // Catch: java.lang.Throwable -> L54
                goto L63
            L6f:
                if (r1 == 0) goto La0
                boolean r0 = r1.isEmpty()
                if (r0 != 0) goto La0
                androidx.room.e r0 = androidx.room.e.this
                n.b r0 = r0.f8024j
                monitor-enter(r0)
                androidx.room.e r2 = androidx.room.e.this     // Catch: java.lang.Throwable -> L9a
                n.b r2 = r2.f8024j     // Catch: java.lang.Throwable -> L9a
                java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L9a
            L84:
                boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L9a
                if (r3 == 0) goto L9c
                java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L9a
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L9a
                java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L9a
                androidx.room.e$d r3 = (androidx.room.e.d) r3     // Catch: java.lang.Throwable -> L9a
                r3.a(r1)     // Catch: java.lang.Throwable -> L9a
                goto L84
            L9a:
                r1 = move-exception
                goto L9e
            L9c:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L9a
                goto La0
            L9e:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L9a
                throw r1
            La0:
                return
            La1:
                r0.unlock()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.e.a.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        final long[] a;

        /* renamed from: b, reason: collision with root package name */
        final boolean[] f8028b;

        /* renamed from: c, reason: collision with root package name */
        final int[] f8029c;

        /* renamed from: d, reason: collision with root package name */
        boolean f8030d;

        /* renamed from: e, reason: collision with root package name */
        boolean f8031e;

        b(int i4) {
            long[] jArr = new long[i4];
            this.a = jArr;
            boolean[] zArr = new boolean[i4];
            this.f8028b = zArr;
            this.f8029c = new int[i4];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        int[] a() {
            synchronized (this) {
                try {
                    if (this.f8030d && !this.f8031e) {
                        int length = this.a.length;
                        int i4 = 0;
                        while (true) {
                            int i5 = 1;
                            if (i4 >= length) {
                                this.f8031e = true;
                                this.f8030d = false;
                                return this.f8029c;
                            }
                            boolean z4 = this.a[i4] > 0;
                            boolean[] zArr = this.f8028b;
                            if (z4 != zArr[i4]) {
                                int[] iArr = this.f8029c;
                                if (!z4) {
                                    i5 = 2;
                                }
                                iArr[i4] = i5;
                            } else {
                                this.f8029c[i4] = 0;
                            }
                            zArr[i4] = z4;
                            i4++;
                        }
                    }
                    return null;
                } finally {
                }
            }
        }

        boolean b(int... iArr) {
            boolean z4;
            synchronized (this) {
                try {
                    z4 = false;
                    for (int i4 : iArr) {
                        long[] jArr = this.a;
                        long j2 = jArr[i4];
                        jArr[i4] = 1 + j2;
                        if (j2 == 0) {
                            z4 = true;
                            this.f8030d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z4;
        }

        boolean c(int... iArr) {
            boolean z4;
            synchronized (this) {
                try {
                    z4 = false;
                    for (int i4 : iArr) {
                        long[] jArr = this.a;
                        long j2 = jArr[i4];
                        jArr[i4] = j2 - 1;
                        if (j2 == 1) {
                            z4 = true;
                            this.f8030d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z4;
        }

        void d() {
            synchronized (this) {
                this.f8031e = false;
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        final String[] a;

        public c(String[] strArr) {
            this.a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        abstract boolean a();

        public abstract void b(Set set);
    }

    /* loaded from: classes.dex */
    static class d {
        final int[] a;

        /* renamed from: b, reason: collision with root package name */
        private final String[] f8032b;

        /* renamed from: c, reason: collision with root package name */
        final c f8033c;

        /* renamed from: d, reason: collision with root package name */
        private final Set f8034d;

        d(c cVar, int[] iArr, String[] strArr) {
            this.f8033c = cVar;
            this.a = iArr;
            this.f8032b = strArr;
            if (iArr.length != 1) {
                this.f8034d = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.f8034d = Collections.unmodifiableSet(hashSet);
        }

        void a(Set set) {
            int length = this.a.length;
            Set set2 = null;
            for (int i4 = 0; i4 < length; i4++) {
                if (set.contains(Integer.valueOf(this.a[i4]))) {
                    if (length == 1) {
                        set2 = this.f8034d;
                    } else {
                        if (set2 == null) {
                            set2 = new HashSet(length);
                        }
                        set2.add(this.f8032b[i4]);
                    }
                }
            }
            if (set2 != null) {
                this.f8033c.b(set2);
            }
        }

        void b(String[] strArr) {
            Set set = null;
            if (this.f8032b.length == 1) {
                int length = strArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    if (strArr[i4].equalsIgnoreCase(this.f8032b[0])) {
                        set = this.f8034d;
                        break;
                    }
                    i4++;
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.f8032b;
                    int length2 = strArr2.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 < length2) {
                            String str2 = strArr2[i5];
                            if (str2.equalsIgnoreCase(str)) {
                                hashSet.add(str2);
                                break;
                            }
                            i5++;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f8033c.b(set);
            }
        }
    }

    public e(RoomDatabase roomDatabase, Map map, Map map2, String... strArr) {
        this.f8018d = roomDatabase;
        this.f8022h = new b(strArr.length);
        this.f8017c = map2;
        this.f8023i = new androidx.room.d(roomDatabase);
        int length = strArr.length;
        this.f8016b = new String[length];
        for (int i4 = 0; i4 < length; i4++) {
            String str = strArr[i4];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.a.put(lowerCase, Integer.valueOf(i4));
            String str2 = (String) map.get(strArr[i4]);
            if (str2 != null) {
                this.f8016b[i4] = str2.toLowerCase(locale);
            } else {
                this.f8016b[i4] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap hashMap = this.a;
                hashMap.put(lowerCase3, hashMap.get(lowerCase2));
            }
        }
    }

    private static void b(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    private String[] h(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f8017c.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.f8017c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private void j(j3.b bVar, int i4) {
        bVar.execSQL("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i4 + ", 0)");
        String str = this.f8016b[i4];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f8015m) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            b(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i4);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            bVar.execSQL(sb.toString());
        }
    }

    private void k(j3.b bVar, int i4) {
        String str = this.f8016b[i4];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f8015m) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            b(sb, str, str2);
            bVar.execSQL(sb.toString());
        }
    }

    public void a(c cVar) {
        d dVar;
        String[] h4 = h(cVar.a);
        int[] iArr = new int[h4.length];
        int length = h4.length;
        for (int i4 = 0; i4 < length; i4++) {
            Integer num = (Integer) this.a.get(h4[i4].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + h4[i4]);
            }
            iArr[i4] = num.intValue();
        }
        d dVar2 = new d(cVar, iArr, h4);
        synchronized (this.f8024j) {
            dVar = (d) this.f8024j.g(cVar, dVar2);
        }
        if (dVar == null && this.f8022h.b(iArr)) {
            l();
        }
    }

    boolean c() {
        if (!this.f8018d.o()) {
            return false;
        }
        if (!this.f8020f) {
            this.f8018d.i().getWritableDatabase();
        }
        if (this.f8020f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(j3.b bVar) {
        synchronized (this) {
            try {
                if (this.f8020f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                bVar.execSQL("PRAGMA temp_store = MEMORY;");
                bVar.execSQL("PRAGMA recursive_triggers='ON';");
                bVar.execSQL("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                m(bVar);
                this.f8021g = bVar.compileStatement("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f8020f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(String... strArr) {
        synchronized (this.f8024j) {
            try {
                Iterator it = this.f8024j.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!((c) entry.getKey()).a()) {
                        ((d) entry.getValue()).b(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        if (this.f8019e.compareAndSet(false, true)) {
            this.f8018d.j().execute(this.f8026l);
        }
    }

    public void g(c cVar) {
        d dVar;
        synchronized (this.f8024j) {
            dVar = (d) this.f8024j.h(cVar);
        }
        if (dVar == null || !this.f8022h.c(dVar.a)) {
            return;
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Context context, String str) {
        this.f8025k = new f(context, str, this, this.f8018d.j());
    }

    void l() {
        if (this.f8018d.o()) {
            m(this.f8018d.i().getWritableDatabase());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(j3.b bVar) {
        if (bVar.V()) {
            return;
        }
        while (true) {
            try {
                Lock h4 = this.f8018d.h();
                h4.lock();
                try {
                    int[] a3 = this.f8022h.a();
                    if (a3 == null) {
                        return;
                    }
                    int length = a3.length;
                    bVar.beginTransaction();
                    for (int i4 = 0; i4 < length; i4++) {
                        try {
                            int i5 = a3[i4];
                            if (i5 == 1) {
                                j(bVar, i4);
                            } else if (i5 == 2) {
                                k(bVar, i4);
                            }
                        } finally {
                        }
                    }
                    bVar.setTransactionSuccessful();
                    bVar.endTransaction();
                    this.f8022h.d();
                } finally {
                    h4.unlock();
                }
            } catch (SQLiteException | IllegalStateException e4) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
                return;
            }
        }
    }
}
