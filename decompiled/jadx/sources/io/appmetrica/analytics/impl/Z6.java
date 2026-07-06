package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;

/* loaded from: classes4.dex */
public final class Z6 extends SQLiteOpenHelper implements Closeable {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final PublicLogger f10887b;

    /* renamed from: c, reason: collision with root package name */
    public final C0363hn f10888c;

    public Z6(Context context, String str, C0363hn c0363hn, PublicLogger publicLogger) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, AbstractC0745x5.f12155b);
        this.f10888c = c0363hn;
        this.a = str;
        this.f10887b = publicLogger;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th) {
            this.f10887b.error(th, Application.s("輸"), this.a);
            Pj pj = AbstractC0510nj.a;
            pj.getClass();
            pj.a(new C0535oj(Application.s("遲"), th));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th) {
            this.f10887b.error(th, Application.s("醙"), this.a);
            Pj pj = AbstractC0510nj.a;
            pj.getClass();
            pj.a(new C0535oj(Application.s("鉶"), th));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f10888c.a.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i4, int i5) {
        C0363hn c0363hn = this.f10888c;
        if (i4 <= i5) {
            c0363hn.getClass();
            return;
        }
        try {
            c0363hn.f11401b.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
        try {
            c0363hn.a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        C0363hn c0363hn = this.f10888c;
        c0363hn.getClass();
        try {
            InterfaceC0388in interfaceC0388in = c0363hn.f11403d;
            if (interfaceC0388in == null || interfaceC0388in.a(sQLiteDatabase)) {
                return;
            }
            try {
                c0363hn.f11401b.runScript(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            c0363hn.a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r5, int r6, int r7) {
        /*
            r4 = this;
            io.appmetrica.analytics.impl.hn r0 = r4.f10888c
            r0.getClass()
            r1 = 1
            if (r7 <= r6) goto L32
            int r6 = r6 + r1
        L9:
            if (r6 > r7) goto L34
            io.appmetrica.analytics.impl.qa r2 = r0.f11402c     // Catch: java.lang.Throwable -> L32
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L32
            java.util.HashMap r2 = r2.a     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L32
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L2f
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L32
        L1f:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L32
            io.appmetrica.analytics.coreapi.internal.db.DatabaseScript r3 = (io.appmetrica.analytics.coreapi.internal.db.DatabaseScript) r3     // Catch: java.lang.Throwable -> L32
            r3.runScript(r5)     // Catch: java.lang.Throwable -> L32
            goto L1f
        L2f:
            int r6 = r6 + 1
            goto L9
        L32:
            r6 = r1
            goto L35
        L34:
            r6 = 0
        L35:
            io.appmetrica.analytics.impl.in r7 = r0.f11403d
            boolean r7 = r7.a(r5)
            r7 = r7 ^ r1
            r6 = r6 | r7
            if (r6 == 0) goto L49
            io.appmetrica.analytics.coreapi.internal.db.DatabaseScript r6 = r0.f11401b
            r6.runScript(r5)     // Catch: java.lang.Throwable -> L44
        L44:
            io.appmetrica.analytics.coreapi.internal.db.DatabaseScript r6 = r0.a
            r6.runScript(r5)     // Catch: java.lang.Throwable -> L49
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Z6.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
    }
}
