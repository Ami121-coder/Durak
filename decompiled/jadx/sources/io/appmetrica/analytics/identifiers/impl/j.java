package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* loaded from: classes4.dex */
public final class j implements b {
    public final f a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j() {
        /*
            r4 = this;
            io.appmetrica.analytics.identifiers.impl.f r0 = new io.appmetrica.analytics.identifiers.impl.f
            android.content.Intent r1 = io.appmetrica.analytics.identifiers.impl.k.a()
            io.appmetrica.analytics.identifiers.impl.i r2 = io.appmetrica.analytics.identifiers.impl.i.a
            java.lang.String r3 = "\uf650"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
            r0.<init>(r1, r2, r3)
            r4.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.identifiers.impl.j.<init>():void");
    }

    public j(f fVar) {
        this.a = fVar;
    }

    @Override // io.appmetrica.analytics.identifiers.impl.b
    public final c a(Context context) {
        c cVar;
        f fVar;
        String s4 = Application.s("\uf651");
        try {
            try {
                try {
                    try {
                        m mVar = (m) ((o) this.a.a(context));
                        cVar = new c(IdentifierStatus.OK, new a(Application.s("\uf650"), mVar.a(), Boolean.valueOf(mVar.b())), null, 4);
                        fVar = this.a;
                    } catch (g e4) {
                        String message = e4.getMessage();
                        if (message == null) {
                            message = Application.s("\uf652");
                        }
                        cVar = new c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message);
                        fVar = this.a;
                    }
                } catch (Throwable th) {
                    cVar = new c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, s4 + th.getMessage());
                    fVar = this.a;
                }
                fVar.b(context);
            } catch (Throwable th2) {
                try {
                    this.a.b(context);
                } catch (Throwable unused) {
                }
                throw th2;
            }
        } catch (Throwable unused2) {
        }
        return cVar;
    }
}
