package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.c7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0218c7 implements ProtobufConverter {
    public final C0455le a;

    /* renamed from: b, reason: collision with root package name */
    public final C0423k7 f11029b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0218c7() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public C0218c7(C0455le c0455le, C0423k7 c0423k7) {
        this.a = c0455le;
        this.f11029b = c0423k7;
    }

    public /* synthetic */ C0218c7(C0455le c0455le, C0423k7 c0423k7, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new C0455le() : c0455le, (i4 & 2) != 0 ? new C0423k7(null, 1, null) : c0423k7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0269e7 toModel(C0498n7 c0498n7) {
        EnumC0500n9 enumC0500n9;
        C0498n7 c0498n72 = new C0498n7();
        int i4 = c0498n7.a;
        Integer valueOf = i4 != c0498n72.a ? Integer.valueOf(i4) : null;
        String str = c0498n7.f11694b;
        String str2 = !kotlin.jvm.internal.p.e(str, c0498n72.f11694b) ? str : null;
        String str3 = c0498n7.f11695c;
        String str4 = !kotlin.jvm.internal.p.e(str3, c0498n72.f11695c) ? str3 : null;
        long j2 = c0498n7.f11696d;
        Long valueOf2 = j2 != c0498n72.f11696d ? Long.valueOf(j2) : null;
        C0398j7 model = this.f11029b.toModel(c0498n7.f11697e);
        String str5 = c0498n7.f11698f;
        String str6 = !kotlin.jvm.internal.p.e(str5, c0498n72.f11698f) ? str5 : null;
        String str7 = c0498n7.f11699g;
        String str8 = !kotlin.jvm.internal.p.e(str7, c0498n72.f11699g) ? str7 : null;
        long j4 = c0498n7.f11700h;
        Long valueOf3 = Long.valueOf(j4);
        if (j4 == c0498n72.f11700h) {
            valueOf3 = null;
        }
        int i5 = c0498n7.f11701i;
        Integer valueOf4 = i5 != c0498n72.f11701i ? Integer.valueOf(i5) : null;
        int i6 = c0498n7.f11702j;
        Integer valueOf5 = i6 != c0498n72.f11702j ? Integer.valueOf(i6) : null;
        String str9 = c0498n7.f11703k;
        String str10 = !kotlin.jvm.internal.p.e(str9, c0498n72.f11703k) ? str9 : null;
        int i7 = c0498n7.f11704l;
        Integer valueOf6 = Integer.valueOf(i7);
        if (i7 == c0498n72.f11704l) {
            valueOf6 = null;
        }
        J8 a = valueOf6 != null ? J8.a(Integer.valueOf(valueOf6.intValue())) : null;
        String str11 = c0498n7.f11705m;
        String str12 = !kotlin.jvm.internal.p.e(str11, c0498n72.f11705m) ? str11 : null;
        int i8 = c0498n7.f11706n;
        Integer valueOf7 = Integer.valueOf(i8);
        if (i8 == c0498n72.f11706n) {
            valueOf7 = null;
        }
        EnumC0272ea a3 = valueOf7 != null ? EnumC0272ea.a(Integer.valueOf(valueOf7.intValue())) : null;
        int i9 = c0498n7.f11707o;
        Integer valueOf8 = Integer.valueOf(i9);
        if (i9 == c0498n72.f11707o) {
            valueOf8 = null;
        }
        if (valueOf8 != null) {
            int intValue = valueOf8.intValue();
            EnumC0500n9[] values = EnumC0500n9.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    enumC0500n9 = EnumC0500n9.f11713b;
                    break;
                }
                EnumC0500n9 enumC0500n92 = values[i10];
                EnumC0500n9[] enumC0500n9Arr = values;
                if (enumC0500n92.a == intValue) {
                    enumC0500n9 = enumC0500n92;
                    break;
                }
                i10++;
                values = enumC0500n9Arr;
            }
        } else {
            enumC0500n9 = null;
        }
        Boolean a5 = this.a.a(c0498n7.f11708p);
        int i11 = c0498n7.f11709q;
        Integer valueOf9 = i11 != c0498n72.f11709q ? Integer.valueOf(i11) : null;
        byte[] bArr = c0498n7.f11710r;
        return new C0269e7(valueOf, str2, str4, valueOf2, model, str6, str8, valueOf3, valueOf4, valueOf5, str10, a, str12, a3, enumC0500n9, a5, valueOf9, !Arrays.equals(bArr, c0498n72.f11710r) ? bArr : null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0498n7 fromModel(C0269e7 c0269e7) {
        C0498n7 c0498n7 = new C0498n7();
        Integer num = c0269e7.a;
        if (num != null) {
            c0498n7.a = num.intValue();
        }
        String str = c0269e7.f11167b;
        if (str != null) {
            c0498n7.f11694b = StringUtils.correctIllFormedString(str);
        }
        String str2 = c0269e7.f11168c;
        if (str2 != null) {
            c0498n7.f11695c = StringUtils.correctIllFormedString(str2);
        }
        Long l4 = c0269e7.f11169d;
        if (l4 != null) {
            c0498n7.f11696d = l4.longValue();
        }
        C0398j7 c0398j7 = c0269e7.f11170e;
        if (c0398j7 != null) {
            c0498n7.f11697e = this.f11029b.fromModel(c0398j7);
        }
        String str3 = c0269e7.f11171f;
        if (str3 != null) {
            c0498n7.f11698f = str3;
        }
        String str4 = c0269e7.f11172g;
        if (str4 != null) {
            c0498n7.f11699g = str4;
        }
        Long l5 = c0269e7.f11173h;
        if (l5 != null) {
            c0498n7.f11700h = l5.longValue();
        }
        Integer num2 = c0269e7.f11174i;
        if (num2 != null) {
            c0498n7.f11701i = num2.intValue();
        }
        Integer num3 = c0269e7.f11175j;
        if (num3 != null) {
            c0498n7.f11702j = num3.intValue();
        }
        String str5 = c0269e7.f11176k;
        if (str5 != null) {
            c0498n7.f11703k = str5;
        }
        J8 j8 = c0269e7.f11177l;
        if (j8 != null) {
            c0498n7.f11704l = j8.a;
        }
        String str6 = c0269e7.f11178m;
        if (str6 != null) {
            c0498n7.f11705m = str6;
        }
        EnumC0272ea enumC0272ea = c0269e7.f11179n;
        if (enumC0272ea != null) {
            c0498n7.f11706n = enumC0272ea.a;
        }
        EnumC0500n9 enumC0500n9 = c0269e7.f11180o;
        if (enumC0500n9 != null) {
            c0498n7.f11707o = enumC0500n9.a;
        }
        Boolean bool = c0269e7.f11181p;
        if (bool != null) {
            c0498n7.f11708p = this.a.fromModel(bool).intValue();
        }
        Integer num4 = c0269e7.f11182q;
        if (num4 != null) {
            c0498n7.f11709q = num4.intValue();
        }
        byte[] bArr = c0269e7.f11183r;
        if (bArr != null) {
            c0498n7.f11710r = bArr;
        }
        return c0498n7;
    }
}
