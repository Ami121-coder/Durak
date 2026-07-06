package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.jn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0414jn implements InterfaceC0388in {
    public final HashMap a;

    public C0414jn(String str, HashMap<String, List<String>> hashMap) {
        this.a = hashMap;
    }

    public final HashMap<String, List<String>> a() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0388in
    public final boolean a(SQLiteDatabase sQLiteDatabase) {
        try {
            boolean z4 = true;
            for (Map.Entry entry : this.a.entrySet()) {
                try {
                    Cursor query = sQLiteDatabase.query((String) entry.getKey(), null, null, null, null, null, null);
                    if (query == null) {
                        ko.a(query);
                        return false;
                    }
                    List list = (List) entry.getValue();
                    List asList = Arrays.asList(query.getColumnNames());
                    Collections.sort(asList);
                    z4 &= list.equals(asList);
                    ko.a(query);
                } catch (Throwable th) {
                    ko.a((Cursor) null);
                    throw th;
                }
            }
            return z4;
        } catch (Throwable unused) {
            return false;
        }
    }
}
