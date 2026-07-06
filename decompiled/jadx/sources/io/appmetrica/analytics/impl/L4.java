package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;

/* loaded from: classes4.dex */
public final class L4 extends DatabaseScript {
    public final K4 a = new K4();

    /* renamed from: b, reason: collision with root package name */
    public final J4 f10308b = new J4();

    @Override // io.appmetrica.analytics.coreapi.internal.db.DatabaseScript
    public final void runScript(SQLiteDatabase sQLiteDatabase) {
        this.a.runScript(sQLiteDatabase);
        this.f10308b.runScript(sQLiteDatabase);
    }
}
