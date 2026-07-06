package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: io.appmetrica.analytics.impl.pl, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0562pl implements InterfaceC0796z6 {
    public final Z6 a;

    public C0562pl(Z6 z6) {
        this.a = z6;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0796z6
    public final SQLiteDatabase a() {
        try {
            return this.a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0796z6
    public final void a(SQLiteDatabase sQLiteDatabase) {
    }
}
