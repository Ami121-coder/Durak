package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL31;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import io.appmetrica.analytics.profile.UserProfileUpdate;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class J2 implements Ea {

    /* renamed from: n, reason: collision with root package name */
    public static final HashSet f10211n = new HashSet(Arrays.asList(1, 13));

    /* renamed from: o, reason: collision with root package name */
    public static final H2 f10212o = new H2();
    protected final Context a;

    /* renamed from: b, reason: collision with root package name */
    protected final Eh f10213b;

    /* renamed from: c, reason: collision with root package name */
    protected final PublicLogger f10214c;

    /* renamed from: d, reason: collision with root package name */
    protected final Qn f10215d;

    /* renamed from: e, reason: collision with root package name */
    protected final Dg f10216e;

    /* renamed from: f, reason: collision with root package name */
    protected final C0721w6 f10217f;

    /* renamed from: g, reason: collision with root package name */
    public final C0237d0 f10218g;

    /* renamed from: h, reason: collision with root package name */
    protected final C0708vi f10219h;

    /* renamed from: i, reason: collision with root package name */
    public C0552pb f10220i;

    /* renamed from: j, reason: collision with root package name */
    public final Bf f10221j;

    /* renamed from: k, reason: collision with root package name */
    public final N9 f10222k;

    /* renamed from: l, reason: collision with root package name */
    public final Je f10223l;

    /* renamed from: m, reason: collision with root package name */
    public final C0285en f10224m;

    public J2(Context context, C0708vi c0708vi, Eh eh, N9 n9, C0621s6 c0621s6, Qn qn, Dg dg, C0721w6 c0721w6, C0237d0 c0237d0, Je je) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f10219h = c0708vi;
        this.f10213b = eh;
        this.f10222k = n9;
        this.f10215d = qn;
        this.f10216e = dg;
        this.f10217f = c0721w6;
        this.f10218g = c0237d0;
        this.f10223l = je;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(eh.b().getApiKey());
        this.f10214c = orCreatePublicLogger;
        if (Z2.a(eh.b().isLogEnabled())) {
            orCreatePublicLogger.setEnabled(true);
        }
        this.f10221j = c0621s6;
        this.f10224m = new C0285en(applicationContext);
    }

    public final Pn a(Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTraceElementArr;
        if (th == null) {
            stackTraceElementArr = null;
            th2 = null;
        } else if (th instanceof O1) {
            stackTraceElementArr = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTraceElementArr = null;
        }
        return Sn.a(th2, new V(null, null, this.f10221j.a()), stackTraceElementArr != null ? Arrays.asList(stackTraceElementArr) : null, (String) this.f10222k.f10398b.a(), (Boolean) this.f10222k.f10399c.a());
    }

    @Override // io.appmetrica.analytics.impl.Sa, io.appmetrica.analytics.impl.Va
    public final void a(Pn pn) {
        C0708vi c0708vi = this.f10219h;
        C0682uh a = c0708vi.a(pn, this.f10213b);
        Eh eh = a.f12037e;
        Ol ol = c0708vi.f12087e;
        if (ol != null) {
            eh.f10186b.setUuid(((Nl) ol).g());
        } else {
            eh.getClass();
        }
        c0708vi.f12085c.b(a);
        this.f10214c.info(Application.s("\uf7ce") + pn, new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.Sa, io.appmetrica.analytics.impl.InterfaceC0314g0
    public final void a(V v4) {
        C0211c0 c0211c0 = new C0211c0(v4, (String) this.f10222k.f10398b.a(), (Boolean) this.f10222k.f10399c.a());
        C0708vi c0708vi = this.f10219h;
        byte[] byteArray = MessageNano.toByteArray(this.f10218g.fromModel(c0211c0));
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(byteArray, "", 5968, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        String str = null;
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        PublicLogger publicLogger2 = this.f10214c;
        StringBuilder sb = new StringBuilder(Application.s("\uf7cf"));
        C0713vn c0713vn = v4.a;
        if (c0713vn != null) {
            str = Application.s("\uf7d0") + c0713vn.a + Application.s("\uf7d1") + c0713vn.f12115c + Application.s("\uf7d2") + c0713vn.f12114b + Application.s("\uf7d3") + c0713vn.f12116d + Application.s("\uf7d4") + a7.r.j0(c0713vn.f12118f, Application.s("\uf7d5"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l7.l) null, 62, (Object) null);
        }
        sb.append(str);
        publicLogger2.info(sb.toString(), new Object[0]);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.f10214c.warning(Application.s("\uf7d6"), str, str2);
            return;
        }
        this.f10214c.info(Application.s("\uf7d7"), str, str2);
        Eh eh = this.f10213b;
        synchronized (eh) {
            E8 e8 = eh.f10096c;
            e8.f10092b.b(e8.a, str, str2);
        }
    }

    public final void a(Map<String, String> map) {
        if (ko.a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            putAppEnvironmentValue(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final void b(String str) {
        C0708vi c0708vi = this.f10219h;
        Q5 a = Q5.a(str);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(a, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final void b(String str, String str2) {
        this.f10214c.info(Application.s("\uf7d8") + WrapUtils.wrapToTag(str) + Application.s("\uf7d9") + WrapUtils.wrapToTag(str2), new Object[0]);
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(str2, str, 1, 0, publicLogger);
        n32.f10499l = EnumC0500n9.f11714c;
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    public final void b(Map<String, String> map) {
        if (ko.a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final boolean b() {
        return this.f10213b.f();
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        String str;
        this.f10214c.info(Application.s("\uf7da"), new Object[0]);
        C0708vi c0708vi = this.f10219h;
        Eh eh = this.f10213b;
        c0708vi.getClass();
        Q5 n4 = N3.n();
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str = eh.f10099f;
        }
        c0708vi.a(new C0682uh(n4, false, 1, null, new Eh(af, counterConfiguration, e8, str)));
    }

    public final void d(String str) {
        if (this.f10213b.f()) {
            return;
        }
        this.f10219h.f12086d.c();
        C0552pb c0552pb = this.f10220i;
        c0552pb.a.removeCallbacks(c0552pb.f11831c, c0552pb.f11830b.f10213b.f10186b.getApiKey());
        this.f10213b.f10098e = true;
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3("", str, 3, 0, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    public final void e(String str) {
        this.f10219h.f12086d.b();
        C0552pb c0552pb = this.f10220i;
        C0552pb.a(c0552pb.a, c0552pb.f11830b, c0552pb.f11831c);
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3("", str, 6400, 0, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        this.f10213b.f10098e = false;
    }

    @Override // io.appmetrica.analytics.IReporter
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    public String j() {
        return Application.s("\uf7db");
    }

    public void k() {
        String str;
        C0556pf c0556pf;
        C0708vi c0708vi = this.f10219h;
        Eh eh = this.f10213b;
        c0708vi.getClass();
        C0655tf c0655tf = eh.f10097d;
        synchronized (eh) {
            str = eh.f10099f;
        }
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(eh.f10186b.getApiKey());
        Set set = AbstractC0749x9.a;
        JSONObject jSONObject = new JSONObject();
        if (c0655tf != null && (c0556pf = c0655tf.a) != null) {
            try {
                jSONObject.put(Application.s("\uf7dc"), c0556pf.c());
            } catch (Throwable unused) {
            }
        }
        String jSONObject2 = jSONObject.toString();
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(jSONObject2, "", GL30.GL_COLOR, 0, orCreatePublicLogger);
        n32.c(str);
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        this.f10214c.info(Application.s("\uf7dd"), new Object[0]);
        d(null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            this.f10214c.warning(Application.s("\uf7de"), str, str2);
            return;
        }
        this.f10214c.info(Application.s("\uf7df"), str, str2);
        C0708vi c0708vi = this.f10219h;
        Eh eh = this.f10213b;
        c0708vi.getClass();
        Q5 b2 = N3.b(str, str2);
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str3 = eh.f10099f;
        }
        c0708vi.a(new C0682uh(b2, false, 1, null, new Eh(af, counterConfiguration, e8, str3)));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, false);
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(AdRevenue adRevenue, boolean z4) {
        String str;
        C0708vi c0708vi = this.f10219h;
        E e4 = new E(adRevenue, z4, this.f10224m, this.f10214c);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        N3 a = N3.a(LoggerStorage.getOrCreatePublicLogger(eh.f10186b.getApiKey()), e4);
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str = eh.f10099f;
        }
        c0708vi.a(new C0682uh(a, false, 1, null, new Eh(af, counterConfiguration, e8, str)));
        this.f10214c.info(Application.s("\uf7e0") + adRevenue.adRevenue + Application.s("\uf7e1") + WrapUtils.wrapToTag(adRevenue.currency.getCurrencyCode()) + Application.s("\uf7e2") + WrapUtils.wrapToTag(adRevenue.adType) + Application.s("\uf7e3") + WrapUtils.wrapToTag(adRevenue.adNetwork) + Application.s("\uf7e4") + WrapUtils.wrapToTag(adRevenue.adUnitId) + Application.s("\uf7e5") + WrapUtils.wrapToTag(adRevenue.adUnitName) + Application.s("\uf7e6") + WrapUtils.wrapToTag(adRevenue.adPlacementId) + Application.s("\uf7e7") + WrapUtils.wrapToTag(adRevenue.adPlacementName) + Application.s("\uf7e8") + WrapUtils.wrapToTag(adRevenue.precision) + Application.s("\uf7e9") + AbstractC0351hb.b(adRevenue.payload) + Application.s("\uf7ea") + z4 + Application.s("\uf7eb"), new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        StackTraceElement[] stackTraceElementArr;
        C0262e0 c0262e0 = new C0262e0(new C0288f0(this, map));
        C0476ma c0476ma = new C0476ma();
        C0621s6 c0621s6 = C0215c4.l().a;
        Thread a = c0262e0.a();
        Map map2 = null;
        try {
            stackTraceElementArr = c0262e0.b();
            if (stackTraceElementArr == null) {
                try {
                    stackTraceElementArr = a.getStackTrace();
                } catch (SecurityException unused) {
                }
            }
        } catch (SecurityException unused2) {
            stackTraceElementArr = null;
        }
        C0713vn c0713vn = (C0713vn) c0476ma.apply(a, stackTraceElementArr);
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new An());
        try {
            map2 = c0262e0.c();
        } catch (SecurityException unused3) {
        }
        if (map2 != null) {
            treeMap.putAll(map2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            if (thread != a && thread != null) {
                arrayList.add((C0713vn) c0476ma.apply(thread, (StackTraceElement[]) entry.getValue()));
            }
        }
        a(new V(c0713vn, arrayList, c0621s6.a()));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        String str;
        this.f10214c.info(Application.s("\uf7ec") + eCommerceEvent.getPublicDescription(), new Object[0]);
        C0708vi c0708vi = this.f10219h;
        Eh eh = this.f10213b;
        c0708vi.getClass();
        for (Ci ci : eCommerceEvent.toProto()) {
            N3 n32 = new N3(LoggerStorage.getOrCreatePublicLogger(eh.f10186b.getApiKey()));
            EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
            n32.f10491d = 41000;
            n32.f10489b = n32.e(Base64Utils.compressBase64(MessageNano.toByteArray((MessageNano) ci.a)));
            n32.f10494g = ci.f10046b.getBytesTruncated();
            Af af = new Af(eh.a);
            CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
            E8 e8 = eh.f10096c;
            synchronized (eh) {
                str = eh.f10099f;
            }
            c0708vi.a(new C0682uh(n32, false, 1, null, new Eh(af, counterConfiguration, e8, str)));
        }
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        Pn pn;
        Je je = this.f10223l;
        if (pluginErrorDetails != null) {
            pn = je.a(pluginErrorDetails);
        } else {
            je.getClass();
            pn = null;
        }
        Cg cg = new Cg(str, pn);
        C0708vi c0708vi = this.f10219h;
        byte[] byteArray = MessageNano.toByteArray(this.f10216e.fromModel(cg));
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(byteArray, str, 5896, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        this.f10214c.info(Application.s("\uf7ed"), WrapUtils.wrapToTag(str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2) {
        reportError(str, str2, (Throwable) null);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        Pn pn;
        Je je = this.f10223l;
        if (pluginErrorDetails != null) {
            pn = je.a(pluginErrorDetails);
        } else {
            je.getClass();
            pn = null;
        }
        C0696v6 c0696v6 = new C0696v6(new Cg(str2, pn), str);
        C0708vi c0708vi = this.f10219h;
        byte[] byteArray = MessageNano.toByteArray(this.f10217f.fromModel(c0696v6));
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(byteArray, str2, 5896, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        this.f10214c.info(Application.s("\uf7ee"), str, WrapUtils.wrapToTag(str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2, Throwable th) {
        C0696v6 c0696v6 = new C0696v6(new Cg(str2, a(th)), str);
        C0708vi c0708vi = this.f10219h;
        byte[] byteArray = MessageNano.toByteArray(this.f10217f.fromModel(c0696v6));
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(byteArray, str2, 5896, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        this.f10214c.info(Application.s("\uf7ef"), WrapUtils.wrapToTag(str), WrapUtils.wrapToTag(str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, Throwable th) {
        Cg cg = new Cg(str, a(th));
        C0708vi c0708vi = this.f10219h;
        byte[] byteArray = MessageNano.toByteArray(this.f10216e.fromModel(cg));
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(byteArray, str, 5892, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        this.f10214c.info(Application.s("\uf7f0"), WrapUtils.wrapToTag(str));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(ModuleEvent moduleEvent) {
        EnumC0500n9 enumC0500n9;
        if (f10211n.contains(Integer.valueOf(moduleEvent.getType()))) {
            return;
        }
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        String value = moduleEvent.getValue();
        String name = moduleEvent.getName();
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(value, name, GL31.GL_SHADER_STORAGE_BARRIER_BIT, moduleEvent.getType(), publicLogger);
        int i4 = F8.a[moduleEvent.getCategory().ordinal()];
        if (i4 == 1) {
            enumC0500n9 = EnumC0500n9.f11713b;
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            enumC0500n9 = EnumC0500n9.f11715d;
        }
        n32.f10499l = enumC0500n9;
        n32.f10490c = AbstractC0351hb.b(moduleEvent.getEnvironment());
        if (moduleEvent.getExtras() != null) {
            n32.f10503p = moduleEvent.getExtras();
        }
        this.f10219h.a(n32, this.f10213b, moduleEvent.getServiceDataReporterType(), moduleEvent.getAttributes());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str) {
        this.f10214c.info(Application.s("\uf7d8") + WrapUtils.wrapToTag(str), new Object[0]);
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3("", str, 1, 0, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, String str2) {
        this.f10214c.info(Application.s("\uf7d8") + WrapUtils.wrapToTag(str) + Application.s("\uf7d9") + WrapUtils.wrapToTag(str2), new Object[0]);
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(str2, str, 1, 0, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, Map<String, Object> map) {
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        c0708vi.a(new N3("", str, 1, 0, publicLogger), this.f10213b, 1, map);
        PublicLogger publicLogger2 = this.f10214c;
        StringBuilder sb = new StringBuilder(Application.s("\uf7d8"));
        sb.append(WrapUtils.wrapToTag(str));
        sb.append(Application.s("\uf7d9"));
        sb.append(WrapUtils.wrapToTag(map == null ? null : map.toString()));
        publicLogger2.info(sb.toString(), new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(Revenue revenue) {
        String str;
        Mi mi = I2.a;
        mi.getClass();
        po a = mi.a(revenue);
        if (!a.a) {
            this.f10214c.warning(Application.s("\uf7f5") + a.f11844b, new Object[0]);
            return;
        }
        C0708vi c0708vi = this.f10219h;
        Ni ni = new Ni(revenue, this.f10214c);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        N3 a3 = N3.a(LoggerStorage.getOrCreatePublicLogger(eh.f10186b.getApiKey()), ni);
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str = eh.f10099f;
        }
        c0708vi.a(new C0682uh(a3, false, 1, null, new Eh(af, counterConfiguration, e8, str)));
        this.f10214c.info(Application.s("\uf7f1") + WrapUtils.wrapToTag(revenue.productID) + Application.s("\uf7f2") + WrapUtils.wrapToTag(revenue.quantity) + Application.s("\uf7f3") + revenue.priceMicros + Application.s("\uf7f4") + revenue.currency, new Object[0]);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        Pn a = this.f10223l.a(pluginErrorDetails);
        C0708vi c0708vi = this.f10219h;
        Fn fn = a.a;
        String str = fn != null ? (String) WrapUtils.getOrDefault(fn.a, "") : "";
        byte[] byteArray = MessageNano.toByteArray(this.f10215d.fromModel(a));
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(byteArray, str, 5891, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        this.f10214c.info(Application.s("\uf7f6"), WrapUtils.wrapToTag(pluginErrorDetails.getMessage()));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(Throwable th) {
        Pn a = Sn.a(th, new V(null, null, this.f10221j.a()), null, (String) this.f10222k.f10398b.a(), (Boolean) this.f10222k.f10399c.a());
        C0708vi c0708vi = this.f10219h;
        c0708vi.a(c0708vi.a(a, this.f10213b));
        this.f10214c.info(Application.s("\uf7ce") + a, new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(UserProfile userProfile) {
        String str;
        C0235co c0235co = new C0235co(C0235co.f11097c);
        Iterator<UserProfileUpdate<? extends Cdo>> it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            Cdo userProfileUpdatePatcher = it.next().getUserProfileUpdatePatcher();
            userProfileUpdatePatcher.a(this.f10214c);
            userProfileUpdatePatcher.a(c0235co);
        }
        C0364ho c0364ho = new C0364ho();
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < c0235co.a.size(); i4++) {
            SparseArray sparseArray = c0235co.a;
            Iterator it2 = ((HashMap) sparseArray.get(sparseArray.keyAt(i4))).values().iterator();
            while (it2.hasNext()) {
                arrayList.add((C0286eo) it2.next());
            }
        }
        c0364ho.a = (C0286eo[]) arrayList.toArray(new C0286eo[arrayList.size()]);
        po a = f10212o.a(c0364ho);
        if (!a.a) {
            this.f10214c.warning(Application.s("\uf7f8") + a.f11844b, new Object[0]);
            return;
        }
        C0708vi c0708vi = this.f10219h;
        Eh eh = this.f10213b;
        c0708vi.getClass();
        Q5 a3 = N3.a(c0364ho);
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str = eh.f10099f;
        }
        c0708vi.a(new C0682uh(a3, false, 1, null, new Eh(af, counterConfiguration, e8, str)));
        this.f10214c.info(Application.s("\uf7f7"), new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        e(null);
        this.f10214c.info(Application.s("\uf7f9"), new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter, io.appmetrica.analytics.IModuleReporter
    public final void sendEventsBuffer() {
        this.f10214c.info(Application.s("\uf7fa"), new Object[0]);
        C0708vi c0708vi = this.f10219h;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        N3 n32 = new N3("", "", 256, 0, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z4) {
        this.f10213b.f10186b.setDataSendingEnabled(z4);
        this.f10214c.info(Application.s("\uf7fb"), Boolean.valueOf(z4));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(String str, byte[] bArr) {
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3("", null, 8193, 0, publicLogger);
        if (bArr == null) {
            bArr = new byte[0];
        }
        n32.f10503p = Collections.singletonMap(str, bArr);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(String str) {
        String str2;
        C0708vi c0708vi = this.f10219h;
        Eh eh = this.f10213b;
        c0708vi.getClass();
        N3 n32 = new N3(LoggerStorage.getOrCreatePublicLogger(eh.f10186b.getApiKey()));
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        n32.f10491d = 40962;
        n32.c(str);
        n32.f10489b = n32.e(str);
        Af af = new Af(eh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(eh.f10186b);
        E8 e8 = eh.f10096c;
        synchronized (eh) {
            str2 = eh.f10099f;
        }
        c0708vi.a(new C0682uh(n32, false, 1, null, new Eh(af, counterConfiguration, e8, str2)));
        this.f10214c.info(Application.s("\uf7fc") + WrapUtils.wrapToTag(str), new Object[0]);
    }
}
