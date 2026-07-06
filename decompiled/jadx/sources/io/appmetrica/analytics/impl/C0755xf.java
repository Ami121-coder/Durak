package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.xf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0755xf extends C0600ra {
    public C0755xf(int i4) {
        super(i4);
    }

    @Override // io.appmetrica.analytics.impl.C0600ra
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int b(Z z4) {
        if (z4 == null) {
            return 0;
        }
        return StringUtils.getUtf8BytesLength(z4.f10880b) + 12;
    }
}
