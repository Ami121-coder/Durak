package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.play.core.common.Application;
import java.io.Closeable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.tb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0651tb implements Ia, Closeable {
    public final HashMap a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f11969b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final String f11970c = Application.s("ﴙ");

    /* renamed from: d, reason: collision with root package name */
    public final C0626sb f11971d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f11972e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0796z6 f11973f;

    public C0651tb(InterfaceC0796z6 interfaceC0796z6) {
        this.f11973f = interfaceC0796z6;
        C0626sb c0626sb = new C0626sb(this, String.format(Locale.US, Application.s("ﴚ"), Integer.valueOf(ThreadFactoryC0803zd.a())));
        this.f11971d = c0626sb;
        c0626sb.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x002e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(io.appmetrica.analytics.impl.C0651tb r13) {
        /*
            java.lang.String r0 = "ﴛ"
            java.lang.String r0 = com.google.android.play.core.common.Application.s(r0)
            java.lang.String r1 = "ﴜ"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
            java.lang.String r2 = "ﴝ"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            r13.getClass()
            r3 = 0
            io.appmetrica.analytics.impl.z6 r4 = r13.f11973f     // Catch: java.lang.Throwable -> L99
            android.database.sqlite.SQLiteDatabase r4 = r4.a()     // Catch: java.lang.Throwable -> L99
            if (r4 == 0) goto L9a
            java.lang.String r6 = r13.f11970c     // Catch: java.lang.Throwable -> L9a
            java.lang.String[] r7 = new java.lang.String[]{r2, r1, r0}     // Catch: java.lang.Throwable -> L9a
            r11 = 0
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r5 = r4
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L9a
        L2e:
            boolean r6 = r5.moveToNext()     // Catch: java.lang.Throwable -> L97
            if (r6 == 0) goto L97
            int r6 = r5.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L97
            java.lang.String r6 = r5.getString(r6)     // Catch: java.lang.Throwable -> L97
            int r7 = r5.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L97
            java.lang.String r7 = r5.getString(r7)     // Catch: java.lang.Throwable -> L97
            int r8 = r5.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L97
            int r8 = r5.getInt(r8)     // Catch: java.lang.Throwable -> L97
            boolean r9 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L97
            if (r9 != 0) goto L2e
            r9 = 1
            if (r8 == r9) goto L72
            r9 = 2
            if (r8 == r9) goto L6d
            r9 = 3
            if (r8 == r9) goto L68
            r9 = 4
            if (r8 == r9) goto L8f
            r9 = 5
            if (r8 == r9) goto L63
        L61:
            r7 = r3
            goto L8f
        L63:
            java.lang.Float r7 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseFloat(r7)     // Catch: java.lang.Throwable -> L97
            goto L8f
        L68:
            java.lang.Long r7 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseLong(r7)     // Catch: java.lang.Throwable -> L97
            goto L8f
        L6d:
            java.lang.Integer r7 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseInt(r7)     // Catch: java.lang.Throwable -> L97
            goto L8f
        L72:
            java.lang.String r8 = "ﴞ"
            java.lang.String r8 = com.google.android.play.core.common.Application.s(r8)     // Catch: java.lang.Throwable -> L97
            boolean r8 = r8.equals(r7)     // Catch: java.lang.Throwable -> L97
            if (r8 == 0) goto L81
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L97
            goto L8f
        L81:
            java.lang.String r8 = "ﴟ"
            java.lang.String r8 = com.google.android.play.core.common.Application.s(r8)     // Catch: java.lang.Throwable -> L97
            boolean r7 = r8.equals(r7)     // Catch: java.lang.Throwable -> L97
            if (r7 == 0) goto L61
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L97
        L8f:
            if (r7 == 0) goto L2e
            java.util.HashMap r8 = r13.a     // Catch: java.lang.Throwable -> L97
            r8.put(r6, r7)     // Catch: java.lang.Throwable -> L97
            goto L2e
        L97:
            r3 = r5
            goto L9a
        L99:
            r4 = r3
        L9a:
            io.appmetrica.analytics.impl.ko.a(r3)
            io.appmetrica.analytics.impl.z6 r13 = r13.f11973f
            r13.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0651tb.a(io.appmetrica.analytics.impl.tb):void");
    }

    public static void a(C0651tb c0651tb, HashMap hashMap) {
        String s4;
        String s5;
        SQLiteDatabase sQLiteDatabase;
        c0651tb.getClass();
        int size = hashMap.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        Iterator it = hashMap.entrySet().iterator();
        int i4 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            s4 = Application.s("ﴝ");
            s5 = Application.s("ﴜ");
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            ContentValues contentValues = new ContentValues();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            contentValues.put(s4, str);
            if (value == c0651tb) {
                contentValues.putNull(s5);
            } else {
                boolean z4 = value instanceof String;
                String s6 = Application.s("ﴛ");
                if (z4) {
                    contentValues.put(s5, (String) value);
                    contentValues.put(s6, (Integer) 4);
                } else if (value instanceof Long) {
                    contentValues.put(s5, (Long) value);
                    contentValues.put(s6, (Integer) 3);
                } else if (value instanceof Integer) {
                    contentValues.put(s5, (Integer) value);
                    contentValues.put(s6, (Integer) 2);
                } else if (value instanceof Boolean) {
                    contentValues.put(s5, String.valueOf(((Boolean) value).booleanValue()));
                    contentValues.put(s6, (Integer) 1);
                } else if (value instanceof Float) {
                    contentValues.put(s5, (Float) value);
                    contentValues.put(s6, (Integer) 5);
                }
            }
            contentValuesArr[i4] = contentValues;
            i4++;
        }
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            sQLiteDatabase = c0651tb.f11973f.a();
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.beginTransaction();
                    for (int i5 = 0; i5 < size; i5++) {
                        ContentValues contentValues2 = contentValuesArr[i5];
                        if (contentValues2.getAsString(s5) == null) {
                            sQLiteDatabase.delete(c0651tb.f11970c, Application.s("ﴠ"), new String[]{contentValues2.getAsString(s4)});
                        } else {
                            sQLiteDatabase.insertWithOnConflict(c0651tb.f11970c, null, contentValues2, 5);
                        }
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Throwable unused) {
                    sQLiteDatabase2 = sQLiteDatabase;
                    if (sQLiteDatabase2 != null) {
                        try {
                            sQLiteDatabase2.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    sQLiteDatabase = sQLiteDatabase2;
                    c0651tb.f11973f.a(sQLiteDatabase);
                }
            }
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
        c0651tb.f11973f.a(sQLiteDatabase);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final synchronized Ia a(int i4, String str) {
        a(str, Integer.valueOf(i4));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(String str, float f4) {
        a(str, Float.valueOf(f4));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(String str, long j2) {
        a(str, Long.valueOf(j2));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final synchronized Ia a(String str, String str2) {
        a(str, (Object) str2);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(String str, boolean z4) {
        a(str, Boolean.valueOf(z4));
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Set a() {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.a.keySet());
        }
        return hashSet;
    }

    public final void a(String str, Object obj) {
        synchronized (this.a) {
            c();
            this.a.put(str, obj);
        }
        synchronized (this.f11971d) {
            this.f11969b.put(str, obj);
            this.f11971d.notifyAll();
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final boolean a(String str) {
        boolean containsKey;
        synchronized (this.a) {
            c();
            containsKey = this.a.containsKey(str);
        }
        return containsKey;
    }

    public final Object b(String str) {
        Object obj;
        synchronized (this.a) {
            c();
            obj = this.a.get(str);
        }
        return obj;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void b() {
        synchronized (this.f11971d) {
            this.f11971d.notifyAll();
        }
    }

    public final void c() {
        if (this.f11972e) {
            return;
        }
        try {
            this.a.wait();
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f11971d.isRunning()) {
            this.f11971d.stopRunning();
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final boolean getBoolean(String str, boolean z4) {
        Object b2 = b(str);
        return b2 instanceof Boolean ? ((Boolean) b2).booleanValue() : z4;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final int getInt(String str, int i4) {
        Object b2 = b(str);
        return b2 instanceof Integer ? ((Integer) b2).intValue() : i4;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final long getLong(String str, long j2) {
        Object b2 = b(str);
        return b2 instanceof Long ? ((Long) b2).longValue() : j2;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final String getString(String str, String str2) {
        Object b2 = b(str);
        return b2 instanceof String ? (String) b2 : str2;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia remove(String str) {
        synchronized (this.a) {
            c();
            this.a.remove(str);
        }
        synchronized (this.f11971d) {
            this.f11969b.put(str, this);
            this.f11971d.notifyAll();
        }
        return this;
    }
}
