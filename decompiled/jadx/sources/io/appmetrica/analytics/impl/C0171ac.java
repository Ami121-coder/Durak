package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;

/* renamed from: io.appmetrica.analytics.impl.ac, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0171ac implements InterfaceC0796z6 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10925b;

    /* renamed from: c, reason: collision with root package name */
    public final C0363hn f10926c;

    /* renamed from: d, reason: collision with root package name */
    public final Z9 f10927d;

    /* renamed from: e, reason: collision with root package name */
    public Z6 f10928e;

    public C0171ac(Context context, String str, Z9 z9, C0363hn c0363hn) {
        this.a = context;
        this.f10925b = str;
        this.f10927d = z9;
        this.f10926c = c0363hn;
    }

    public C0171ac(Context context, String str, C0363hn c0363hn) {
        this(context, str, new Z9(str), c0363hn);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0796z6
    public final synchronized SQLiteDatabase a() {
        Z6 z6;
        try {
            this.f10927d.a();
            z6 = new Z6(this.a, this.f10925b, this.f10926c, PublicLogger.getAnonymousInstance());
            this.f10928e = z6;
        } catch (Throwable unused) {
            return null;
        }
        return z6.getWritableDatabase();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0796z6
    public final synchronized void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
        }
        ko.a((Closeable) this.f10928e);
        this.f10927d.b();
        this.f10928e = null;
    }
}
