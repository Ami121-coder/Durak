package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.w2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0717w2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final W1 fromModel(C0767y2 c0767y2) {
        W1 w1 = new W1();
        EnumC0742x2 enumC0742x2 = c0767y2.a;
        if (enumC0742x2 != null) {
            int ordinal = enumC0742x2.ordinal();
            if (ordinal == 0) {
                w1.a = 6;
            } else if (ordinal == 1) {
                w1.a = 1;
            } else if (ordinal == 2) {
                w1.a = 2;
            } else if (ordinal == 3) {
                w1.a = 3;
            } else if (ordinal == 4) {
                w1.a = 4;
            } else if (ordinal != 5) {
                w1.a = 0;
            } else {
                w1.a = 5;
            }
        }
        Boolean bool = c0767y2.f12201b;
        if (bool != null) {
            if (bool.booleanValue()) {
                w1.f10748b = 1;
            } else {
                w1.f10748b = 0;
            }
        }
        return w1;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0767y2 toModel(W1 w1) {
        EnumC0742x2 enumC0742x2;
        Boolean bool = null;
        switch (w1.a) {
            case 1:
                enumC0742x2 = EnumC0742x2.f12148b;
                break;
            case 2:
                enumC0742x2 = EnumC0742x2.f12149c;
                break;
            case 3:
                enumC0742x2 = EnumC0742x2.f12150d;
                break;
            case 4:
                enumC0742x2 = EnumC0742x2.f12151e;
                break;
            case 5:
                enumC0742x2 = EnumC0742x2.f12152f;
                break;
            case 6:
                enumC0742x2 = EnumC0742x2.a;
                break;
            default:
                enumC0742x2 = null;
                break;
        }
        int i4 = w1.f10748b;
        if (i4 == 0) {
            bool = Boolean.FALSE;
        } else if (i4 == 1) {
            bool = Boolean.TRUE;
        }
        return new C0767y2(enumC0742x2, bool);
    }
}
