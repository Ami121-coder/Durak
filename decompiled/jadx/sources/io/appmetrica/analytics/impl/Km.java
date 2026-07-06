package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* loaded from: classes4.dex */
public final class Km extends Qm {
    @Override // io.appmetrica.analytics.impl.Qm
    public final IBinaryDataHelper a(Context context) {
        return C0526oa.I.B().b(context);
    }

    @Override // io.appmetrica.analytics.impl.Qm
    public final ProtobufStateStorage a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArr;
        byte[] bArr2;
        C0355hf c0355hf = new C0355hf();
        try {
            bArr = AbstractC0307fj.a(context.getPackageName());
        } catch (Throwable unused) {
            bArr = new byte[16];
        }
        try {
            bArr2 = AbstractC0307fj.a(new StringBuilder(context.getPackageName()).reverse().toString());
        } catch (Throwable unused2) {
            bArr2 = new byte[16];
        }
        return new Lf(Application.s("\uf841"), iBinaryDataHelper, new B8(c0355hf, new AESEncrypter(Application.s("\uf840"), bArr, bArr2)), new C0277ef());
    }

    @Override // io.appmetrica.analytics.impl.Qm
    public final IBinaryDataHelper b(Context context) {
        IBinaryDataHelper a;
        C0760xk B = C0526oa.I.B();
        synchronized (B) {
            a = B.a(context);
        }
        return a;
    }
}
