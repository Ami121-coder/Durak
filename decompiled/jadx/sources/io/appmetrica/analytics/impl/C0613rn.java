package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.rn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0613rn implements TempCacheStorage {
    public final InterfaceC0796z6 a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11915b;

    /* renamed from: c, reason: collision with root package name */
    public final SystemTimeProvider f11916c = new SystemTimeProvider();

    public C0613rn(InterfaceC0796z6 interfaceC0796z6, String str) {
        this.a = interfaceC0796z6;
        this.f11915b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<TempCacheStorage.Entry> get(String str, int i4) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        C0663tn c0663tn;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            sQLiteDatabase = this.a.a();
            sQLiteDatabase2 = sQLiteDatabase;
        } catch (Throwable unused) {
            cursor = null;
        }
        if (sQLiteDatabase != 0) {
            try {
                cursor = sQLiteDatabase.query(false, this.f11915b, null, Application.s("ﳾ"), new String[]{str}, null, null, Application.s("ﳿ"), String.valueOf(i4));
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        try {
                            try {
                                c0663tn = new C0663tn(cursor.getLong(cursor.getColumnIndexOrThrow(Application.s("ﳿ"))), cursor.getString(cursor.getColumnIndexOrThrow(Application.s("ﴀ"))), cursor.getLong(cursor.getColumnIndexOrThrow(Application.s("ﴁ"))), cursor.getBlob(cursor.getColumnIndexOrThrow(Application.s("ﴂ"))));
                            } catch (Throwable unused2) {
                                c0663tn = null;
                            }
                            if (c0663tn != null) {
                                arrayList.add(c0663tn);
                            }
                        } catch (Throwable unused3) {
                            cursor2 = sQLiteDatabase;
                            sQLiteDatabase = cursor2;
                            cursor2 = cursor;
                            sQLiteDatabase2 = sQLiteDatabase;
                            ko.a(cursor2);
                            this.a.a(sQLiteDatabase2);
                            return arrayList;
                        }
                    }
                }
            } catch (Throwable unused4) {
                cursor = null;
            }
            cursor2 = cursor;
            sQLiteDatabase2 = sQLiteDatabase;
        }
        ko.a(cursor2);
        this.a.a(sQLiteDatabase2);
        return arrayList;
    }

    public final void a(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabase;
        try {
            sQLiteDatabase = this.a.a();
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.delete(this.f11915b, str, strArr);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabase = null;
        }
        this.a.a(sQLiteDatabase);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final TempCacheStorage.Entry get(String str) {
        return (TempCacheStorage.Entry) a7.r.c0(get(str, 1));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final long put(String str, long j2, byte[] bArr) {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            sQLiteDatabase = this.a.a();
            if (sQLiteDatabase != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(Application.s("ﴀ"), str);
                    contentValues.put(Application.s("ﴁ"), Long.valueOf(j2));
                    contentValues.put(Application.s("ﴂ"), bArr);
                    long insertOrThrow = sQLiteDatabase.insertOrThrow(this.f11915b, null, contentValues);
                    this.a.a(sQLiteDatabase);
                    return insertOrThrow;
                } catch (Throwable unused) {
                    sQLiteDatabase2 = sQLiteDatabase;
                    sQLiteDatabase = sQLiteDatabase2;
                    this.a.a(sQLiteDatabase);
                    return -1L;
                }
            }
        } catch (Throwable unused2) {
        }
        this.a.a(sQLiteDatabase);
        return -1L;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final void remove(long j2) {
        a(Application.s("ﴃ"), new String[]{String.valueOf(j2)});
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final void removeOlderThan(String str, long j2) {
        a(Application.s("ﴄ"), new String[]{str, String.valueOf(this.f11916c.currentTimeMillis() - j2)});
    }
}
