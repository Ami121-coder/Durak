package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;

/* loaded from: classes4.dex */
public final class P6 extends DatabaseScript {
    @Override // io.appmetrica.analytics.coreapi.internal.db.DatabaseScript
    public final void runScript(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(Application.s("龜"));
        sQLiteDatabase.execSQL(Application.s("契"));
        sQLiteDatabase.execSQL(Application.s("金"));
        sQLiteDatabase.execSQL(Application.s("喇"));
    }
}
