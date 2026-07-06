package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.q7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0573q7 implements ProtobufConverter {
    public final C0455le a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0573q7() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0573q7.<init>():void");
    }

    public C0573q7(C0455le c0455le) {
        this.a = c0455le;
    }

    public /* synthetic */ C0573q7(C0455le c0455le, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new C0455le() : c0455le);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0548p7 fromModel(C0622s7 c0622s7) {
        C0548p7 c0548p7 = new C0548p7();
        Long l4 = c0622s7.a;
        if (l4 != null) {
            c0548p7.a = l4.longValue();
        }
        Long l5 = c0622s7.f11945b;
        if (l5 != null) {
            c0548p7.f11827b = l5.longValue();
        }
        Boolean bool = c0622s7.f11946c;
        if (bool != null) {
            c0548p7.f11828c = this.a.fromModel(bool).intValue();
        }
        return c0548p7;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0622s7 toModel(C0548p7 c0548p7) {
        C0548p7 c0548p72 = new C0548p7();
        long j2 = c0548p7.a;
        Long valueOf = Long.valueOf(j2);
        if (j2 == c0548p72.a) {
            valueOf = null;
        }
        long j4 = c0548p7.f11827b;
        return new C0622s7(valueOf, j4 != c0548p72.f11827b ? Long.valueOf(j4) : null, this.a.a(c0548p7.f11828c));
    }
}
