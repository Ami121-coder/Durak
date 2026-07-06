package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* renamed from: io.appmetrica.analytics.impl.rk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0610rk implements Jc {
    public static final boolean a(SQLiteDatabase sQLiteDatabase) {
        return true;
    }

    public static void b(Context context) {
        Z6 z6;
        C0586qk c0586qk = new C0586qk();
        C0561pk c0561pk = new C0561pk();
        C0363hn c0363hn = new C0363hn(c0561pk, c0561pk, new C0576qa(false), new InterfaceC0388in() { // from class: io.appmetrica.analytics.impl.rq
            @Override // io.appmetrica.analytics.impl.InterfaceC0388in
            public final boolean a(SQLiteDatabase sQLiteDatabase) {
                return C0610rk.a(sQLiteDatabase);
            }
        });
        C0760xk B = C0526oa.I.B();
        synchronized (B) {
            C0192b7 c0192b7 = B.a;
            z6 = new Z6(context, new C0166a7(c0192b7.a, c0192b7.f10974b, false).a(context, c0586qk), c0363hn, PublicLogger.getAnonymousInstance());
        }
        byte[] bArr = new T2(new C0562pl(z6), Application.s("ﳼ")).get(Application.s("ﳽ"));
        if (bArr != null) {
            C0526oa.I.B().c(context).insert(Application.s("ﳽ"), bArr);
        }
    }

    @Override // io.appmetrica.analytics.impl.Jc
    public final void a(Context context) {
        Qm qm = (Qm) Om.a(C0387im.class);
        ProtobufStateStorage<Object> a = qm.a(context, qm.b(context));
        C0387im c0387im = (C0387im) a.read();
        C0362hm a3 = c0387im.a(c0387im.f11464m);
        a3.f11389o = 0L;
        a.save(new C0387im(a3));
        b(context);
    }
}
