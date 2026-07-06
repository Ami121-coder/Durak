package io.appmetrica.analytics.impl;

import android.util.Base64;
import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class N3 extends Q5 {

    /* renamed from: q, reason: collision with root package name */
    public HashMap f10387q;

    /* renamed from: r, reason: collision with root package name */
    public Wm f10388r;

    /* renamed from: s, reason: collision with root package name */
    public Tm f10389s;

    /* renamed from: t, reason: collision with root package name */
    public Tm f10390t;

    /* renamed from: u, reason: collision with root package name */
    public C0162a3 f10391u;

    /* renamed from: v, reason: collision with root package name */
    public Wm f10392v;

    public N3(PublicLogger publicLogger) {
        this.f10387q = new HashMap();
        a(publicLogger);
    }

    public N3(String str, int i4, PublicLogger publicLogger) {
        this("", str, i4, publicLogger);
    }

    public N3(String str, String str2, int i4, int i5, PublicLogger publicLogger) {
        this.f10387q = new HashMap();
        a(publicLogger);
        this.f10489b = e(str);
        this.a = d(str2);
        setType(i4);
        setCustomType(i5);
    }

    public N3(String str, String str2, int i4, PublicLogger publicLogger) {
        this(str, str2, i4, 0, publicLogger);
    }

    public N3(byte[] bArr, String str, int i4, PublicLogger publicLogger) {
        this.f10387q = new HashMap();
        a(publicLogger);
        a(bArr);
        this.a = d(str);
        setType(i4);
    }

    public static N3 a(PublicLogger publicLogger, E e4) {
        N3 n32 = new N3(publicLogger);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        n32.f10491d = 40977;
        Pair a = e4.a();
        n32.f10489b = n32.e(new String(Base64.encode((byte[]) a.c(), 0)));
        n32.f10494g = ((Integer) a.d()).intValue();
        return n32;
    }

    public static N3 a(PublicLogger publicLogger, Ni ni) {
        int i4;
        N3 n32 = new N3(publicLogger);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        n32.f10491d = 40976;
        Li li = new Li();
        li.f10324b = ni.a.currency.getCurrencyCode().getBytes();
        li.f10328f = ni.a.priceMicros;
        li.f10325c = StringUtils.stringToBytesForProtobuf(new Wm(HttpStatus.SC_OK, Application.s("\uf8a1"), ni.f10410e).a(ni.a.productID));
        li.a = ((Integer) WrapUtils.getOrDefault(ni.a.quantity, 1)).intValue();
        Tm tm = ni.f10407b;
        String str = ni.a.payload;
        tm.getClass();
        li.f10326d = StringUtils.stringToBytesForProtobuf(tm.a(str));
        if (ko.a(ni.a.receipt)) {
            Gi gi = new Gi();
            String str2 = (String) ni.f10408c.a(ni.a.receipt.data);
            i4 = !StringUtils.equalsNullSafety(ni.a.receipt.data, str2) ? ni.a.receipt.data.length() : 0;
            String str3 = (String) ni.f10409d.a(ni.a.receipt.signature);
            gi.a = StringUtils.stringToBytesForProtobuf(str2);
            gi.f10162b = StringUtils.stringToBytesForProtobuf(str3);
            li.f10327e = gi;
        } else {
            i4 = 0;
        }
        android.util.Pair pair = new android.util.Pair(MessageNano.toByteArray(li), Integer.valueOf(i4));
        n32.f10489b = n32.e(new String(Base64.encode((byte[]) pair.first, 0)));
        n32.f10494g = ((Integer) pair.second).intValue();
        return n32;
    }

    public static Q5 a(C0364ho c0364ho) {
        Q5 o2 = o();
        o2.setValue(new String(Base64.encode(MessageNano.toByteArray(c0364ho), 0)));
        return o2;
    }

    public static Q5 b(String str, String str2) {
        Q5 q5 = new Q5("", 0);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        q5.f10491d = 5376;
        q5.a(str, str2);
        return q5;
    }

    public static Q5 n() {
        Q5 q5 = new Q5("", 0);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        q5.f10491d = 5632;
        return q5;
    }

    public static Q5 o() {
        Q5 q5 = new Q5("", 0);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        q5.f10491d = 40961;
        return q5;
    }

    public final N3 a(HashMap<M3, Integer> hashMap) {
        this.f10387q = hashMap;
        return this;
    }

    public final void a(PublicLogger publicLogger) {
        this.f10388r = new Wm(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, Application.s("\uf8a2"), publicLogger);
        this.f10389s = new Tm(245760, Application.s("\uf8a3"), publicLogger);
        this.f10390t = new Tm(1024000, Application.s("\uf8a4"), publicLogger);
        this.f10391u = new C0162a3(245760, Application.s("\uf8a5"), publicLogger);
        this.f10392v = new Wm(HttpStatus.SC_OK, Application.s("\uf8a6"), publicLogger);
    }

    public final void a(String str, String str2, M3 m32) {
        if (StringUtils.equalsNullSafety(str, str2)) {
            this.f10387q.remove(m32);
        } else {
            this.f10387q.put(m32, Integer.valueOf(StringUtils.getUTF8Bytes(str).length - StringUtils.getUTF8Bytes(str2).length));
        }
        Iterator it = this.f10387q.values().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 += ((Integer) it.next()).intValue();
        }
        this.f10494g = i4;
    }

    public final void a(byte[] bArr) {
        C0162a3 c0162a3 = this.f10391u;
        c0162a3.getClass();
        byte[] a = c0162a3.a(bArr);
        M3 m32 = M3.f10341b;
        if (bArr.length != a.length) {
            this.f10387q.put(m32, Integer.valueOf(bArr.length - a.length));
        } else {
            this.f10387q.remove(m32);
        }
        Iterator it = this.f10387q.values().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 += ((Integer) it.next()).intValue();
        }
        this.f10494g = i4;
        super.setValueBytes(a);
    }

    @Override // io.appmetrica.analytics.impl.Q5
    public final void c(String str) {
        Wm wm = this.f10392v;
        wm.getClass();
        this.f10495h = wm.a(str);
    }

    public final String d(String str) {
        Wm wm = this.f10388r;
        wm.getClass();
        String a = wm.a(str);
        a(str, a, M3.a);
        return a;
    }

    public final String e(String str) {
        Tm tm = this.f10389s;
        tm.getClass();
        String a = tm.a(str);
        a(str, a, M3.f10341b);
        return a;
    }

    public final N3 f(String str) {
        Tm tm = this.f10390t;
        tm.getClass();
        String a = tm.a(str);
        a(str, a, M3.f10341b);
        this.f10489b = a;
        return this;
    }

    public final HashMap<M3, Integer> p() {
        return this.f10387q;
    }

    @Override // io.appmetrica.analytics.impl.Q5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setName(String str) {
        this.a = d(str);
    }

    @Override // io.appmetrica.analytics.impl.Q5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValue(String str) {
        this.f10489b = e(str);
    }

    @Override // io.appmetrica.analytics.impl.Q5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValueBytes(byte[] bArr) {
        a(bArr);
    }
}
