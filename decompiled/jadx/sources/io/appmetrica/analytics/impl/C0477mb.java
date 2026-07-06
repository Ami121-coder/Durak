package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.mb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0477mb implements Converter {
    public final Nc a;

    public C0477mb() {
        this(new Nc(new Qn()));
    }

    public C0477mb(Nc nc) {
        this.a = nc;
    }

    public final Pn a(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] fromModel(Pn pn) {
        return MessageNano.toByteArray((MessageNano) this.a.a.fromModel(pn));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
