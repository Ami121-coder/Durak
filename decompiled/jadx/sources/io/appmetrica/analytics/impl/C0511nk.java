package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.io.CloseableUtilsKt;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.nk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0511nk implements Jc {
    public final vo a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11732b = Application.s("ﲞ");

    /* renamed from: c, reason: collision with root package name */
    public final AESEncrypter f11733c;

    public C0511nk(vo voVar) {
        this.a = voVar;
        C0158a c0158a = new C0158a(C0526oa.k().g());
        this.f11733c = new AESEncrypter(Application.s("ﲟ"), c0158a.b(), c0158a.a());
    }

    public static void a(vo voVar, C0362hm c0362hm, Bb bb) {
        String optStringOrNull;
        synchronized (voVar) {
            optStringOrNull = JsonUtils.optStringOrNull(voVar.a.a(), Application.s("ﲠ"));
        }
        if (TextUtils.isEmpty(optStringOrNull)) {
            if (!TextUtils.isEmpty(bb.f9994d)) {
                voVar.a(bb.f9994d);
            }
            if (!TextUtils.isEmpty(bb.f9995e)) {
                voVar.b(bb.f9995e);
            }
            if (TextUtils.isEmpty(bb.a)) {
                return;
            }
            c0362hm.a = bb.a;
        }
    }

    public final Bb a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor;
        String s4 = Application.s("ﲡ");
        try {
            cursor = sQLiteDatabase.query(Application.s("ﲢ"), new String[]{s4}, Application.s("ﲣ"), new String[]{this.f11732b}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.getCount() == 1 && cursor.moveToFirst()) {
                        Bb bb = (Bb) MessageNano.mergeFrom(new Bb(), this.f11733c.decrypt(cursor.getBlob(cursor.getColumnIndexOrThrow(s4))));
                        CloseableUtilsKt.closeSafely(cursor);
                        return bb;
                    }
                } catch (Throwable unused) {
                }
            }
            if (cursor != null) {
                cursor.getCount();
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        CloseableUtilsKt.closeSafely(cursor);
        return null;
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final void a(Context context) {
        SQLiteDatabase readableDatabase = C0526oa.I.B().f(context).getReadableDatabase();
        if (readableDatabase != null) {
            try {
                Bb a = a(readableDatabase);
                C0362hm c0362hm = new C0362hm(new C0470m4(new C0420k4()));
                if (a != null) {
                    a(this.a, c0362hm, a);
                    c0362hm.f11390p = a.f9993c;
                    c0362hm.f11392r = a.f9992b;
                }
                C0387im c0387im = new C0387im(c0362hm);
                Qm qm = (Qm) Om.a(C0387im.class);
                qm.a(context, qm.b(context)).save(c0387im);
            } catch (Throwable unused) {
            }
        }
    }
}
