package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import android.os.Parcel;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* loaded from: classes4.dex */
public final class q implements b {
    public final f a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q() {
        /*
            r4 = this;
            io.appmetrica.analytics.identifiers.impl.f r0 = new io.appmetrica.analytics.identifiers.impl.f
            android.content.Intent r1 = io.appmetrica.analytics.identifiers.impl.r.a()
            io.appmetrica.analytics.identifiers.impl.p r2 = io.appmetrica.analytics.identifiers.impl.p.a
            java.lang.String r3 = "\uf658"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            r0.<init>(r1, r2, r3)
            r4.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.identifiers.impl.q.<init>():void");
    }

    public q(f fVar) {
        this.a = fVar;
    }

    @Override // io.appmetrica.analytics.identifiers.impl.b
    public final c a(Context context) {
        c cVar;
        String s4 = Application.s("\uf659");
        try {
            try {
                try {
                    try {
                        try {
                            c b2 = b(context);
                            try {
                                this.a.b(context);
                                return b2;
                            } catch (Throwable unused) {
                                return b2;
                            }
                        } catch (Throwable th) {
                            c cVar2 = new c(IdentifierStatus.UNKNOWN, null, s4 + th.getMessage(), 2);
                            try {
                                this.a.b(context);
                            } catch (Throwable unused2) {
                            }
                            return cVar2;
                        }
                    } catch (g e4) {
                        String message = e4.getMessage();
                        if (message == null) {
                            message = Application.s("\uf65a");
                        }
                        cVar = new c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message, 2);
                        this.a.b(context);
                        return cVar;
                    }
                } catch (l e5) {
                    String message2 = e5.getMessage();
                    if (message2 == null) {
                        message2 = Application.s("\uf65b");
                    }
                    cVar = new c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message2, 2);
                    this.a.b(context);
                    return cVar;
                }
            } catch (Throwable th2) {
                try {
                    this.a.b(context);
                } catch (Throwable unused3) {
                }
                throw th2;
            }
        } catch (Throwable unused4) {
        }
    }

    public final c b(Context context) {
        String s4 = Application.s("\uf65c");
        s sVar = (s) ((u) this.a.a(context));
        sVar.getClass();
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(s4);
            sVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            obtain2.recycle();
            obtain.recycle();
            obtain = Parcel.obtain();
            obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(s4);
                sVar.a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                boolean z4 = obtain2.readInt() != 0;
                obtain2.recycle();
                obtain.recycle();
                return new c(IdentifierStatus.OK, new a(Application.s("\uf658"), readString, Boolean.valueOf(z4)), null, 4);
            } finally {
            }
        } finally {
        }
    }
}
