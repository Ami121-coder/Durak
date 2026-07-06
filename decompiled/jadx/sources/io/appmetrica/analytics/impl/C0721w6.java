package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.w6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0721w6 implements ProtobufConverter {
    public final Dg a;

    public C0721w6() {
        this(new Dg());
    }

    public C0721w6(Dg dg) {
        this.a = dg;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Y5 fromModel(C0696v6 c0696v6) {
        Y5 fromModel = this.a.fromModel(c0696v6.a);
        fromModel.f10842g = 1;
        X5 x5 = new X5();
        fromModel.f10843h = x5;
        x5.a = StringUtils.correctIllFormedString(c0696v6.f12054b);
        return fromModel;
    }

    public final C0696v6 a(Y5 y5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
