package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/* renamed from: io.appmetrica.analytics.impl.vi, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0708vi {
    public final G4 a;

    /* renamed from: b, reason: collision with root package name */
    public final Rn f12084b;

    /* renamed from: c, reason: collision with root package name */
    public final C0758xi f12085c;

    /* renamed from: d, reason: collision with root package name */
    public final C0541p0 f12086d;

    /* renamed from: e, reason: collision with root package name */
    public Ol f12087e;

    /* renamed from: f, reason: collision with root package name */
    public final Xj f12088f;

    public C0708vi(C0541p0 c0541p0, Rn rn, G4 g4, Xj xj) {
        this(c0541p0, rn, g4, xj, new C0758xi(c0541p0, xj));
    }

    public C0708vi(C0541p0 c0541p0, Rn rn, G4 g4, Xj xj, C0758xi c0758xi) {
        this.f12086d = c0541p0;
        this.a = g4;
        this.f12084b = rn;
        this.f12088f = xj;
        this.f12085c = c0758xi;
    }

    public static Q5 a(Q5 q5, Eh eh) {
        if (AbstractC0749x9.a.contains(Integer.valueOf(q5.f10491d))) {
            q5.f10490c = eh.d();
        }
        return q5;
    }

    public final C0682uh a(Pn pn, Eh eh) {
        String str;
        this.f12086d.b();
        Rn rn = this.f12084b;
        rn.getClass();
        Fn fn = pn.a;
        String str2 = fn == null ? "" : (String) WrapUtils.getOrDefault(fn.a, "");
        byte[] fromModel = rn.a.fromModel(pn);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(eh.f10186b.getApiKey());
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(fromModel, str2, 5891, orCreatePublicLogger);
        n32.f10490c = eh.d();
        HashMap hashMap = n32.f10387q;
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str = eh.f10099f;
        }
        return new C0682uh(n32, true, 1, hashMap, new Eh(af, counterConfiguration, e8, str));
    }

    public final void a(Nl nl) {
        this.f12087e = nl;
        this.a.f10186b.setUuid(nl.g());
    }

    public final void a(Q5 q5, Eh eh, int i4, Map map) {
        String str;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        this.f12086d.b();
        if (!ko.a(map)) {
            q5.setValue(AbstractC0351hb.b(map));
            a(q5, eh);
        }
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str = eh.f10099f;
        }
        a(new C0682uh(q5, false, i4, null, new Eh(af, counterConfiguration, e8, str)));
    }

    public final void a(C0682uh c0682uh) {
        Eh eh = c0682uh.f12037e;
        Ol ol = this.f12087e;
        if (ol != null) {
            eh.f10186b.setUuid(((Nl) ol).g());
        } else {
            eh.getClass();
        }
        this.f12085c.a(c0682uh);
    }

    public final void a(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        if (ko.a(bool)) {
            this.a.f10186b.setLocationTracking(bool.booleanValue());
        }
        if (ko.a(bool2)) {
            this.a.f10186b.setDataSendingEnabled(bool2.booleanValue());
        }
        if (ko.a(bool3)) {
            this.a.f10186b.setAdvIdentifiersTracking(bool3.booleanValue(), bool4.booleanValue());
        }
        Q5 a = Q5.a();
        G4 g4 = this.a;
        a(a(a, g4), g4, 1, (Map) null);
    }

    public final void a(String str) {
        Af af = this.a.a;
        synchronized (af) {
            af.a.put(Application.s("ﶃ"), str);
        }
    }

    public final void a(HashMap hashMap) {
        Af af = this.a.a;
        synchronized (af) {
            af.a.put(Application.s("ﶄ"), AbstractC0351hb.b(hashMap));
        }
    }

    public final void a(List list) {
        Af af = this.a.a;
        synchronized (af) {
            af.a.put(Application.s("ﶅ"), ko.a((Collection) list) ? null : new JSONArray((Collection) list).toString());
        }
    }

    public final void b(String str) {
        Af af = this.a.a;
        synchronized (af) {
            af.a.put(Application.s("ﶆ"), str);
        }
    }
}
