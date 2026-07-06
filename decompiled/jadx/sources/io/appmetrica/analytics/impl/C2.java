package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* loaded from: classes4.dex */
public class C2 implements ExternalAttribution {
    public final B9 a;

    public C2(B9 b9) {
        this.a = b9;
    }

    @Override // io.appmetrica.analytics.ExternalAttribution
    public final byte[] toBytes() {
        return MessageNano.toByteArray(this.a);
    }

    public final String toString() {
        return Application.s("\uf6ef") + L9.a(this.a.a) + Application.s("\uf6f0") + new String(this.a.f9990b, t7.a.b) + Application.s("\uf6f1");
    }
}
