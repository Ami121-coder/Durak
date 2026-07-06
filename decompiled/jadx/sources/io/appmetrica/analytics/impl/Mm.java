package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateSerializer;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* loaded from: classes4.dex */
public final class Mm extends Qm {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ProtobufStateSerializer f10380b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ProtobufConverter f10381c;

    public Mm(String str, ProtobufStateSerializer protobufStateSerializer, ProtobufConverter protobufConverter) {
        this.a = str;
        this.f10380b = protobufStateSerializer;
        this.f10381c = protobufConverter;
    }

    @Override // io.appmetrica.analytics.impl.Qm
    public final IBinaryDataHelper a(Context context) {
        return C0526oa.I.B().b(context);
    }

    @Override // io.appmetrica.analytics.impl.Qm
    public final ProtobufStateStorage a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArr;
        byte[] bArr2;
        String str = this.a;
        ProtobufStateSerializer protobufStateSerializer = this.f10380b;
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
        return new Lf(str, iBinaryDataHelper, new B8(protobufStateSerializer, new AESEncrypter(Application.s("\uf880"), bArr, bArr2)), this.f10381c);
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
