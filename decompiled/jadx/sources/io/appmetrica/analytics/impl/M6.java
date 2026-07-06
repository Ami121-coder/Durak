package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.db.DBUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class M6 {
    public final ReentrantReadWriteLock.ReadLock a;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantReadWriteLock.WriteLock f10344b;

    /* renamed from: c, reason: collision with root package name */
    public final Z6 f10345c;

    /* renamed from: d, reason: collision with root package name */
    public final L6 f10346d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f10347e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f10348f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f10349g;

    /* renamed from: h, reason: collision with root package name */
    public final Y4 f10350h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicLong f10351i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f10352j;

    /* renamed from: k, reason: collision with root package name */
    public final I6 f10353k;

    /* renamed from: l, reason: collision with root package name */
    public final C0321g7 f10354l;

    static {
        HashSet hashSet = new HashSet();
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        hashSet.add(0);
        hashSet.add(6400);
    }

    public M6(Y4 y4, Z6 z6, I6 i6, C0321g7 c0321g7) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock.readLock();
        this.f10344b = reentrantReadWriteLock.writeLock();
        this.f10347e = new Object();
        this.f10348f = new ArrayList(3);
        AtomicLong atomicLong = new AtomicLong();
        this.f10351i = atomicLong;
        this.f10352j = new ArrayList();
        this.f10345c = z6;
        this.f10349g = y4.getContext();
        this.f10350h = y4;
        this.f10353k = i6;
        this.f10354l = c0321g7;
        atomicLong.set(b());
        L6 l6 = new L6(this, y4);
        this.f10346d = l6;
        l6.setName(a(y4));
    }

    public static String a(Fa fa) {
        return Application.s("\uf854") + fa.b().e() + Application.s("\uf855");
    }

    public static String a(LinkedHashMap linkedHashMap) {
        StringBuilder sb = new StringBuilder(Application.s("\uf856"));
        for (String str : linkedHashMap.keySet()) {
            sb.append(sb.length() > 0 ? Application.s("\uf857") : "");
            sb.append(str + Application.s("\uf858"));
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return null;
        }
        return sb.toString();
    }

    public static boolean a(M6 m6) {
        boolean isEmpty;
        synchronized (m6.f10347e) {
            isEmpty = m6.f10348f.isEmpty();
        }
        return isEmpty;
    }

    public static String[] a(String[] strArr, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArr));
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getValue());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public final int a(SQLiteDatabase sQLiteDatabase) {
        String s4 = Application.s("\uf859");
        try {
            return this.f10353k.a(sQLiteDatabase, String.format(Application.s("\uf85a"), TextUtils.join(s4, AbstractC0749x9.f12165i), TextUtils.join(s4, AbstractC0749x9.f12166j), 10), 2, this.f10350h.f10811b.f10529b, true).f10148b;
        } catch (Throwable th) {
            Pj pj = AbstractC0510nj.a;
            pj.getClass();
            pj.a(new C0535oj(Application.s("\uf85b"), th));
            return 0;
        }
    }

    public final long a() {
        this.a.lock();
        try {
            return this.f10351i.get();
        } finally {
            this.a.unlock();
        }
    }

    public final long a(Set set) {
        this.a.lock();
        Cursor cursor = null;
        long j2 = 0;
        try {
            SQLiteDatabase readableDatabase = this.f10345c.getReadableDatabase();
            if (readableDatabase != null) {
                StringBuilder sb = new StringBuilder(Application.s("\uf85c"));
                if (!set.isEmpty()) {
                    sb.append(Application.s("\uf85d"));
                }
                Iterator it = set.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    if (i4 > 0) {
                        sb.append(Application.s("\uf85e"));
                    }
                    sb.append(Application.s("\uf85f") + num);
                    i4++;
                }
                cursor = readableDatabase.rawQuery(sb.toString(), null);
                if (cursor.moveToFirst()) {
                    j2 = cursor.getLong(0);
                }
            }
        } catch (Throwable unused) {
        }
        ko.a(cursor);
        this.a.unlock();
        return j2;
    }

    public final ContentValues a(long j2, Uk uk) {
        ContentValues contentValues = new ContentValues();
        this.a.lock();
        Cursor cursor = null;
        try {
            SQLiteDatabase readableDatabase = this.f10345c.getReadableDatabase();
            if (readableDatabase != null) {
                cursor = readableDatabase.rawQuery(String.format(Locale.US, Application.s("\uf860"), Long.valueOf(j2), Integer.valueOf(uk.a)), null);
                if (cursor.moveToNext()) {
                    ContentValues contentValues2 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursor, contentValues2);
                    contentValues = contentValues2;
                }
            }
        } catch (Throwable unused) {
        }
        ko.a(cursor);
        this.a.unlock();
        return contentValues;
    }

    public final void a(long j2, int i4, int i5, boolean z4) {
        if (i5 <= 0) {
            return;
        }
        this.f10344b.lock();
        try {
            String format = String.format(Locale.US, Application.s("\uf861"), Application.s("\uf862"), Long.toString(j2), Application.s("\uf863"), Integer.toString(i4), Application.s("\uf864"), Application.s("\uf865"), Integer.toString(i5 - 1));
            SQLiteDatabase writableDatabase = this.f10345c.getWritableDatabase();
            if (writableDatabase != null) {
                G6 a = this.f10353k.a(writableDatabase, format, 1, this.f10350h.f10811b.f10529b, z4);
                if (a.a != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = a.a.iterator();
                    while (it.hasNext()) {
                        Integer asInteger = ((ContentValues) it.next()).getAsInteger(Application.s("\uf866"));
                        asInteger.intValue();
                        arrayList.add(asInteger);
                    }
                    Iterator it2 = this.f10352j.iterator();
                    while (it2.hasNext()) {
                        ((T8) it2.next()).b(arrayList);
                    }
                }
                List list = a.a;
                if (list != null) {
                    String s4 = Application.s("\uf867");
                    for (int i6 = 0; i6 < list.size(); i6++) {
                        a((ContentValues) list.get(i6), s4);
                    }
                }
                this.f10351i.addAndGet(-a.f10148b);
            }
        } catch (Throwable unused) {
        }
        this.f10344b.unlock();
    }

    public final void a(long j2, Uk uk, long j4) {
        JSONObject jSONObject;
        boolean b2;
        C0597r7 c0597r7 = null;
        C0672u7 c0672u7 = new C0672u7(c0597r7, 1, c0597r7);
        C0408jh c0408jh = (C0408jh) this.f10350h.f10820k.a();
        Long valueOf = Long.valueOf(j2);
        Long valueOf2 = Long.valueOf(j4);
        try {
            jSONObject = new JSONObject().put(Application.s("\uf868"), c0408jh.getDeviceId()).put(Application.s("\uf869"), c0408jh.getUuid()).put(Application.s("\uf86a"), c0408jh.getAppVersion()).put(Application.s("\uf86b"), c0408jh.getAppBuildNumber()).put(Application.s("\uf86c"), c0408jh.getAnalyticsSdkBuildType()).put(Application.s("\uf86d"), c0408jh.getOsVersion()).put(Application.s("\uf86e"), c0408jh.getOsApiLevel()).put(Application.s("\uf86f"), c0408jh.getLocale()).put(Application.s("\uf870"), c0408jh.getDeviceRootStatus()).put(Application.s("\uf871"), ((O5) c0408jh).a).put(Application.s("\uf872"), c0408jh.getAppFramework()).put(Application.s("\uf873"), c0408jh.f11516r).put(Application.s("\uf874"), c0408jh.getAnalyticsSdkVersionName()).put(Application.s("\uf875"), c0408jh.getAnalyticsSdkBuildNumber());
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        String jSONObject2 = jSONObject.toString();
        Long valueOf3 = Long.valueOf(Hn.a());
        Wj wj = Vj.a;
        synchronized (wj) {
            b2 = wj.f10773b.b(true);
        }
        ContentValues fromModel = c0672u7.fromModel(new C0647t7(valueOf, uk, jSONObject2, new C0622s7(valueOf2, valueOf3, Boolean.valueOf(b2))));
        if (fromModel == null) {
            return;
        }
        this.f10344b.lock();
        try {
            SQLiteDatabase writableDatabase = this.f10345c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.insertOrThrow(Application.s("\uf876"), null, fromModel);
            }
        } catch (Throwable unused2) {
        }
        this.f10344b.unlock();
    }

    public final void a(ContentValues contentValues) {
        synchronized (this.f10347e) {
            this.f10348f.add(contentValues);
        }
        synchronized (this.f10346d) {
            this.f10346d.notifyAll();
        }
    }

    public final void a(ContentValues contentValues, String str) {
        Integer asInteger = contentValues.getAsInteger(Application.s("\uf866"));
        if (AbstractC0749x9.f12160d.contains(EnumC0222cb.a(asInteger != null ? asInteger.intValue() : -1))) {
            C0244d7 c0244d7 = null;
            C0295f7 model = new C0321g7(c0244d7, 1, c0244d7).toModel(contentValues);
            PublicLogger publicLogger = this.f10350h.f10822m;
            EnumC0222cb enumC0222cb = model.f11255d;
            C0269e7 c0269e7 = model.f11258g;
            publicLogger.info(Pf.a(str, enumC0222cb, c0269e7.f11167b, c0269e7.f11168c), new Object[0]);
        }
    }

    public final void a(T8 t8) {
        this.f10352j.add(t8);
    }

    public final long b() {
        long j2;
        SQLiteDatabase readableDatabase;
        this.a.lock();
        try {
            readableDatabase = this.f10345c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        if (readableDatabase != null) {
            j2 = DBUtils.queryRowsCount(readableDatabase, Application.s("\uf865"));
            this.a.unlock();
            return j2;
        }
        j2 = 0;
        this.a.unlock();
        return j2;
    }

    public final void c() {
        Cursor cursor;
        Cursor cursor2;
        String s4;
        this.a.lock();
        Cursor cursor3 = null;
        try {
            SQLiteDatabase readableDatabase = this.f10345c.getReadableDatabase();
            if (readableDatabase != null) {
                cursor2 = readableDatabase.rawQuery(Application.s("\uf877"), new String[0]);
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(Application.s("\uf878"));
                    while (true) {
                        boolean moveToNext = cursor2.moveToNext();
                        s4 = Application.s("\uf859");
                        if (!moveToNext) {
                            break;
                        }
                        stringBuffer.append(cursor2.getString(0));
                        stringBuffer.append(s4);
                    }
                    cursor3 = readableDatabase.rawQuery(Application.s("\uf879"), new String[0]);
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(Application.s("\uf87a"));
                    while (cursor3.moveToNext()) {
                        stringBuffer2.append(cursor3.getString(0));
                        stringBuffer2.append(s4);
                    }
                } catch (Throwable unused) {
                    cursor = cursor3;
                    cursor3 = cursor2;
                    cursor2 = cursor3;
                    cursor3 = cursor;
                    this.a.unlock();
                    ko.a(cursor2);
                    ko.a(cursor3);
                }
            } else {
                cursor2 = null;
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        this.a.unlock();
        ko.a(cursor2);
        ko.a(cursor3);
    }

    public final void d() {
        this.f10346d.start();
    }
}
