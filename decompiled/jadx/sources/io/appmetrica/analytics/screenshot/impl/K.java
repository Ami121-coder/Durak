package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* loaded from: classes4.dex */
public final class K implements Converter {
    public final M a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public K() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.screenshot.impl.K.<init>():void");
    }

    public K(M m4) {
        this.a = m4;
    }

    public /* synthetic */ K(M m4, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new M(null, 1, null) : m4);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final J toModel(byte[] bArr) {
        S s4;
        try {
            s4 = (S) MessageNano.mergeFrom(new S(), bArr);
        } catch (Throwable unused) {
            s4 = new S();
        }
        return this.a.toModel(s4);
    }

    public final byte[] a(J j2) {
        return MessageNano.toByteArray(this.a.fromModel(j2));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.a.fromModel((J) obj));
    }
}
