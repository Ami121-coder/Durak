package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.Pair;

/* renamed from: io.appmetrica.analytics.impl.w7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0722w7 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0348h8 fromModel(BigDecimal bigDecimal) {
        BigInteger bigInteger = AbstractC0772y7.a;
        int i4 = -bigDecimal.scale();
        BigInteger unscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (unscaledValue.compareTo(AbstractC0772y7.a) <= 0 && unscaledValue.compareTo(AbstractC0772y7.f12224b) >= 0) {
                Pair a = z6.g.a(Long.valueOf(unscaledValue.longValue()), Integer.valueOf(i4));
                C0747x7 c0747x7 = new C0747x7(((Number) a.c()).longValue(), ((Number) a.d()).intValue());
                C0348h8 c0348h8 = new C0348h8();
                c0348h8.a = c0747x7.a;
                c0348h8.f11350b = c0747x7.f12157b;
                return c0348h8;
            }
            unscaledValue = unscaledValue.divide(BigInteger.TEN);
            i4++;
        }
    }

    public final BigDecimal a(C0348h8 c0348h8) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
