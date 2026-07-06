package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class E {
    public final AdRevenue a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10077b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0639t f10078c;

    /* renamed from: d, reason: collision with root package name */
    public final Wm f10079d;

    /* renamed from: e, reason: collision with root package name */
    public final Tm f10080e;

    public E(AdRevenue adRevenue, boolean z4, C0285en c0285en, PublicLogger publicLogger) {
        this.a = adRevenue;
        this.f10077b = z4;
        this.f10078c = c0285en;
        this.f10079d = new Wm(100, Application.s("\uf737"), publicLogger);
        this.f10080e = new Tm(30720, Application.s("\uf738"), publicLogger);
    }

    public final Pair a() {
        Map linkedHashMap;
        C0614s c0614s = new C0614s();
        int i4 = 0;
        for (Pair pair : a7.r.m(new Pair[]{z6.g.a(this.a.adNetwork, new C0739x(c0614s)), z6.g.a(this.a.adPlacementId, new C0764y(c0614s)), z6.g.a(this.a.adPlacementName, new C0789z(c0614s)), z6.g.a(this.a.adUnitId, new A(c0614s)), z6.g.a(this.a.adUnitName, new B(c0614s)), z6.g.a(this.a.precision, new C(c0614s)), z6.g.a(this.a.currency.getCurrencyCode(), new D(c0614s))})) {
            String str = (String) pair.c();
            l7.l lVar = (l7.l) pair.d();
            Wm wm = this.f10079d;
            wm.getClass();
            String a = wm.a(str);
            byte[] stringToBytesForProtobuf = StringUtils.stringToBytesForProtobuf(str);
            byte[] stringToBytesForProtobuf2 = StringUtils.stringToBytesForProtobuf(a);
            lVar.invoke(stringToBytesForProtobuf2);
            i4 += stringToBytesForProtobuf.length - stringToBytesForProtobuf2.length;
        }
        Integer num = (Integer) F.a.get(this.a.adType);
        c0614s.f11932d = num != null ? num.intValue() : 0;
        r rVar = new r();
        BigDecimal bigDecimal = this.a.adRevenue;
        BigInteger bigInteger = AbstractC0772y7.a;
        int i5 = -bigDecimal.scale();
        BigInteger unscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (unscaledValue.compareTo(AbstractC0772y7.a) <= 0 && unscaledValue.compareTo(AbstractC0772y7.f12224b) >= 0) {
                break;
            }
            unscaledValue = unscaledValue.divide(BigInteger.TEN);
            i5++;
        }
        Pair a3 = z6.g.a(Long.valueOf(unscaledValue.longValue()), Integer.valueOf(i5));
        long longValue = ((Number) a3.c()).longValue();
        int intValue = ((Number) a3.d()).intValue();
        rVar.a = longValue;
        rVar.f11899b = intValue;
        c0614s.f11930b = rVar;
        Map<String, String> map = this.a.payload;
        InterfaceC0639t interfaceC0639t = this.f10078c;
        if (map == null || (linkedHashMap = kotlin.collections.c.B(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        String b2 = AbstractC0351hb.b(interfaceC0639t.a(linkedHashMap));
        Tm tm = this.f10080e;
        tm.getClass();
        byte[] stringToBytesForProtobuf3 = StringUtils.stringToBytesForProtobuf(tm.a(b2));
        c0614s.f11939k = stringToBytesForProtobuf3;
        int length = (StringUtils.stringToBytesForProtobuf(b2).length - stringToBytesForProtobuf3.length) + i4;
        if (this.f10077b) {
            c0614s.a = Application.s("\uf739").getBytes(t7.a.b);
        }
        return z6.g.a(MessageNano.toByteArray(c0614s), Integer.valueOf(length));
    }
}
