package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: io.appmetrica.analytics.impl.le, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0455le implements Converter {
    public final Boolean a(int i4) {
        if (i4 != -1) {
            if (i4 == 0) {
                return Boolean.FALSE;
            }
            if (i4 == 1) {
                return Boolean.TRUE;
            }
        }
        return null;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Integer fromModel(Boolean bool) {
        int i4;
        if (bool == null) {
            i4 = -1;
        } else if (kotlin.jvm.internal.p.e(bool, Boolean.TRUE)) {
            i4 = 1;
        } else {
            if (!kotlin.jvm.internal.p.e(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            i4 = 0;
        }
        return Integer.valueOf(i4);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object toModel(Object obj) {
        return a(((Number) obj).intValue());
    }
}
