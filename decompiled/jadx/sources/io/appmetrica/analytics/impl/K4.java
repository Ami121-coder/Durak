package io.appmetrica.analytics.impl;

import android.database.Cursor;
import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;

/* loaded from: classes4.dex */
public final class K4 extends DatabaseScript {
    public final String a = Application.s("\uf828");

    /* renamed from: b, reason: collision with root package name */
    public final int f10268b = HttpStatus.SC_OK;

    /* renamed from: c, reason: collision with root package name */
    public final String f10269c = Application.s("\uf829");

    /* renamed from: d, reason: collision with root package name */
    public final String f10270d = Application.s("\uf82a");

    /* renamed from: e, reason: collision with root package name */
    public final String f10271e = Application.s("\uf82b");

    /* renamed from: f, reason: collision with root package name */
    public final String f10272f = Application.s("\uf82c");

    /* renamed from: g, reason: collision with root package name */
    public final String f10273g = Application.s("\uf82d");

    /* renamed from: h, reason: collision with root package name */
    public final String f10274h = Application.s("\uf82e");

    /* renamed from: i, reason: collision with root package name */
    public final C0672u7 f10275i;

    public K4() {
        C0597r7 c0597r7 = null;
        this.f10275i = new C0672u7(c0597r7, 1, c0597r7);
    }

    public final C0647t7 a(Cursor cursor) {
        try {
            Long valueOf = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f10269c)));
            int i4 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f10273g));
            Uk uk = Uk.f10675b;
            boolean z4 = true;
            if (i4 != 0) {
                uk = Uk.f10676c;
                if (i4 != 1) {
                    uk = null;
                }
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(this.f10271e));
            Long valueOf2 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f10270d)));
            Long valueOf3 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f10272f)));
            if (cursor.getInt(cursor.getColumnIndexOrThrow(this.f10274h)) != 1) {
                z4 = false;
            }
            return new C0647t7(valueOf, uk, string, new C0622s7(valueOf2, valueOf3, Boolean.valueOf(z4)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x005b, code lost:
    
        if (r2 == null) goto L28;
     */
    @Override // io.appmetrica.analytics.coreapi.internal.db.DatabaseScript
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runScript(android.database.sqlite.SQLiteDatabase r12) {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.lang.String r3 = r11.a     // Catch: java.lang.Throwable -> L5a
            int r2 = r11.f10268b     // Catch: java.lang.Throwable -> L5a
            java.lang.String r10 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L5a
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r12
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5a
        L19:
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L5d
            io.appmetrica.analytics.impl.t7 r3 = r11.a(r2)     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L19
            java.lang.Long r4 = r3.a     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L19
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L5b
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L19
            io.appmetrica.analytics.impl.Uk r4 = r3.f11964b     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L19
            java.lang.String r4 = r3.f11965c     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L19
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L5b
            if (r4 != 0) goto L42
            goto L19
        L42:
            io.appmetrica.analytics.impl.s7 r4 = r3.f11966d     // Catch: java.lang.Throwable -> L5b
            java.lang.Long r4 = r4.a     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L19
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L5b
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L19
            io.appmetrica.analytics.impl.u7 r4 = r11.f10275i     // Catch: java.lang.Throwable -> L5b
            android.content.ContentValues r3 = r4.fromModel(r3)     // Catch: java.lang.Throwable -> L5b
            r0.add(r3)     // Catch: java.lang.Throwable -> L5b
            goto L19
        L5a:
            r2 = r1
        L5b:
            if (r2 == 0) goto L60
        L5d:
            r2.close()
        L60:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "\uf82f"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            r2.<init>(r3)
            java.lang.String r3 = r11.a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r12.execSQL(r2)
            java.lang.String r2 = "\uf830"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            r12.execSQL(r2)
            java.util.Iterator r0 = r0.iterator()
        L84:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9a
            java.lang.Object r2 = r0.next()
            android.content.ContentValues r2 = (android.content.ContentValues) r2
            java.lang.String r3 = "\uf828"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)     // Catch: java.lang.Throwable -> L84
            r12.insertOrThrow(r3, r1, r2)     // Catch: java.lang.Throwable -> L84
            goto L84
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.K4.runScript(android.database.sqlite.SQLiteDatabase):void");
    }
}
