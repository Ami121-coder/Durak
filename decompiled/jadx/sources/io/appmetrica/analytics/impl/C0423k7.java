package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* renamed from: io.appmetrica.analytics.impl.k7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0423k7 implements Converter {
    public final C0455le a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0423k7() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0423k7.<init>():void");
    }

    public C0423k7(C0455le c0455le) {
        this.a = c0455le;
    }

    public /* synthetic */ C0423k7(C0455le c0455le, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new C0455le() : c0455le);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0398j7 toModel(C0523o7 c0523o7) {
        if (c0523o7 == null) {
            return new C0398j7(null, null, null, null, null, null, null, null, null, null);
        }
        C0523o7 c0523o72 = new C0523o7();
        Boolean a = this.a.a(c0523o7.a);
        double d3 = c0523o7.f11745c;
        Double valueOf = !((d3 > c0523o72.f11745c ? 1 : (d3 == c0523o72.f11745c ? 0 : -1)) == 0) ? Double.valueOf(d3) : null;
        double d4 = c0523o7.f11744b;
        Double valueOf2 = !(d4 == c0523o72.f11744b) ? Double.valueOf(d4) : null;
        long j2 = c0523o7.f11750h;
        Long valueOf3 = j2 != c0523o72.f11750h ? Long.valueOf(j2) : null;
        int i4 = c0523o7.f11748f;
        Integer valueOf4 = i4 != c0523o72.f11748f ? Integer.valueOf(i4) : null;
        int i5 = c0523o7.f11747e;
        Integer valueOf5 = i5 != c0523o72.f11747e ? Integer.valueOf(i5) : null;
        int i6 = c0523o7.f11749g;
        Integer valueOf6 = i6 != c0523o72.f11749g ? Integer.valueOf(i6) : null;
        int i7 = c0523o7.f11746d;
        Integer valueOf7 = i7 != c0523o72.f11746d ? Integer.valueOf(i7) : null;
        String str = c0523o7.f11751i;
        String str2 = !kotlin.jvm.internal.p.e(str, c0523o72.f11751i) ? str : null;
        String str3 = c0523o7.f11752j;
        return new C0398j7(a, valueOf2, valueOf, valueOf7, valueOf5, valueOf4, valueOf6, valueOf3, str2, !kotlin.jvm.internal.p.e(str3, c0523o72.f11752j) ? str3 : null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0523o7 fromModel(C0398j7 c0398j7) {
        C0523o7 c0523o7 = new C0523o7();
        Boolean bool = c0398j7.a;
        if (bool != null) {
            c0523o7.a = this.a.fromModel(bool).intValue();
        }
        Double d3 = c0398j7.f11485c;
        if (d3 != null) {
            c0523o7.f11745c = d3.doubleValue();
        }
        Double d4 = c0398j7.f11484b;
        if (d4 != null) {
            c0523o7.f11744b = d4.doubleValue();
        }
        Long l4 = c0398j7.f11490h;
        if (l4 != null) {
            c0523o7.f11750h = l4.longValue();
        }
        Integer num = c0398j7.f11488f;
        if (num != null) {
            c0523o7.f11748f = num.intValue();
        }
        Integer num2 = c0398j7.f11487e;
        if (num2 != null) {
            c0523o7.f11747e = num2.intValue();
        }
        Integer num3 = c0398j7.f11489g;
        if (num3 != null) {
            c0523o7.f11749g = num3.intValue();
        }
        Integer num4 = c0398j7.f11486d;
        if (num4 != null) {
            c0523o7.f11746d = num4.intValue();
        }
        String str = c0398j7.f11491i;
        if (str != null) {
            c0523o7.f11751i = str;
        }
        String str2 = c0398j7.f11492j;
        if (str2 != null) {
            c0523o7.f11752j = str2;
        }
        return c0523o7;
    }
}
