package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientConfig;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.ic, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0378ic extends J2 implements Ja {

    /* renamed from: s, reason: collision with root package name */
    public static final Long f11429s = Long.valueOf(TimeUnit.SECONDS.toMillis(1));

    /* renamed from: p, reason: collision with root package name */
    public final Dn f11430p;

    /* renamed from: q, reason: collision with root package name */
    public final C0652tc f11431q;

    /* renamed from: r, reason: collision with root package name */
    public final C0403jc f11432r;

    public C0378ic(C0652tc c0652tc) {
        super(c0652tc.b(), c0652tc.i(), c0652tc.h(), c0652tc.d(), c0652tc.f(), c0652tc.j(), c0652tc.g(), c0652tc.c(), c0652tc.a(), c0652tc.e());
        this.f11430p = new Dn(new Zd(Application.s("\ufbcd")));
        this.f11431q = c0652tc;
        this.f11432r = new C0403jc(this);
        l();
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void a(Activity activity) {
        if (this.f11431q.f11981i.a(activity, EnumC0540p.a)) {
            this.f10214c.info(Application.s("\ufbce"), new Object[0]);
            e(activity != null ? activity.getClass().getSimpleName() : null);
            C0290f2 c0290f2 = this.f11431q.f11979g;
            synchronized (c0290f2) {
                for (C0264e2 c0264e2 : c0290f2.a) {
                    if (c0264e2.f11163d) {
                        c0264e2.f11163d = false;
                        c0264e2.f11161b.remove(c0264e2.f11164e);
                        C0378ic c0378ic = c0264e2.a.a;
                        c0378ic.f10219h.f12085c.b(c0378ic.f10213b.a);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ja, io.appmetrica.analytics.impl.Ic
    public final void a(Location location) {
        this.f10213b.f10186b.setManualLocation(location);
        this.f10214c.info(Application.s("\ufbcf"), location);
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void a(AnrListener anrListener) {
        this.f11432r.a(anrListener);
    }

    public final void a(AppMetricaConfig appMetricaConfig, C0441l0 c0441l0) {
        if (c0441l0.f11589b) {
            clearAppEnvironment();
        }
        List<String> list = c0441l0.a;
        if (!CollectionUtils.isNullOrEmpty(list)) {
            this.f10213b.f10186b.addAutoCollectedDataSubscribers(list);
        }
        a(appMetricaConfig.appEnvironment);
        b(appMetricaConfig.errorEnvironment);
        Boolean bool = (Boolean) WrapUtils.getOrDefault(appMetricaConfig.nativeCrashReporting, Boolean.TRUE);
        boolean booleanValue = bool.booleanValue();
        this.f10214c.info(Application.s("\ufbd0"), bool);
        if (booleanValue) {
            Bd bd = this.f11431q.f11975c;
            Context context = this.a;
            bd.f9999d = new H0(this.f10213b.f10186b.getApiKey(), bd.a.a.getAsString(Application.s("\ufbd1")), CounterConfigurationReporterType.MAIN, bd.a.a.getAsInteger(Application.s("\ufbd2")).intValue(), bd.a.a.getAsString(Application.s("ﯓ")), this.f10213b.d());
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context);
            H0 h02 = null;
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                NativeCrashClientModule nativeCrashClientModule = bd.f9997b;
                I0 i02 = bd.f9998c;
                H0 h03 = bd.f9999d;
                if (h03 == null) {
                    kotlin.jvm.internal.p.w(Application.s("ﯔ"));
                } else {
                    h02 = h03;
                }
                i02.getClass();
                nativeCrashClientModule.initHandling(context, new NativeCrashClientConfig(absolutePath, I0.a(h02)));
            }
        }
        C0403jc c0403jc = this.f11432r;
        synchronized (c0403jc) {
            try {
                Integer num = appMetricaConfig.anrMonitoringTimeout;
                c0403jc.a = num != null ? num.intValue() : 5;
                Boolean bool2 = appMetricaConfig.anrMonitoring;
                if (bool2 == null) {
                    bool2 = Boolean.FALSE;
                }
                if (bool2.booleanValue()) {
                    c0403jc.f11499b.a(c0403jc.a);
                } else {
                    c0403jc.f11499b.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void a(ExternalAttribution externalAttribution) {
        this.f10214c.info(Application.s("ﯕ"), externalAttribution);
        C0708vi c0708vi = this.f10219h;
        byte[] bytes = externalAttribution.toBytes();
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(bytes, "", 42, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void a(Go go) {
        PublicLogger publicLogger = this.f10214c;
        synchronized (go) {
            go.f10167b = publicLogger;
        }
        Iterator it = go.a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(publicLogger);
        }
        go.a.clear();
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void a(EnumC0490n enumC0490n) {
        if (enumC0490n == EnumC0490n.f11683b) {
            this.f10214c.info(Application.s("ﯖ"), new Object[0]);
        } else {
            this.f10214c.warning(Application.s("ﯗ") + enumC0490n.a, new Object[0]);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ja, io.appmetrica.analytics.impl.Ic
    public final void a(String str) {
        this.f10214c.info(Application.s("ﯘ"), str);
        this.f10213b.f10186b.addAutoCollectedDataSubscriber(str);
    }

    @Override // io.appmetrica.analytics.impl.J2, io.appmetrica.analytics.impl.Ja, io.appmetrica.analytics.impl.Ic
    public final void a(String str, String str2) {
        super.a(str, str2);
        Bd bd = this.f11431q.f11975c;
        String d3 = this.f10213b.d();
        H0 h02 = bd.f9999d;
        if (h02 != null) {
            H0 h03 = new H0(h02.a, h02.f10168b, h02.f10169c, h02.f10170d, h02.f10171e, d3);
            bd.f9999d = h03;
            NativeCrashClientModule nativeCrashClientModule = bd.f9997b;
            bd.f9998c.getClass();
            nativeCrashClientModule.updateAppMetricaMetadata(I0.a(h03));
        }
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void a(String str, boolean z4) {
        this.f10214c.info(Application.s("ﯙ") + WrapUtils.wrapToTag(str), new Object[0]);
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        HashMap hashMap = new HashMap();
        hashMap.put(Application.s("ﯚ"), Application.s("ﯛ"));
        hashMap.put(Application.s("ﯜ"), str);
        hashMap.put(Application.s("ﯝ"), Boolean.valueOf(z4));
        String b2 = AbstractC0351hb.b(hashMap);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(b2, "", 8208, 0, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.impl.Ja, io.appmetrica.analytics.impl.Ic
    public final void a(boolean z4) {
        this.f10213b.f10186b.setLocationTracking(z4);
    }

    @Override // io.appmetrica.analytics.impl.Ja, io.appmetrica.analytics.impl.Ic
    public final void a(boolean z4, boolean z5) {
        this.f10214c.info(Application.s("ﯞ"), Boolean.valueOf(z4));
        this.f10213b.f10186b.setAdvIdentifiersTracking(z4, z5);
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void b(Activity activity) {
        if (this.f11431q.f11981i.a(activity, EnumC0540p.f11796b)) {
            this.f10214c.info(Application.s("ﯟ"), new Object[0]);
            d(activity != null ? activity.getClass().getSimpleName() : null);
            C0290f2 c0290f2 = this.f11431q.f11979g;
            synchronized (c0290f2) {
                for (C0264e2 c0264e2 : c0290f2.a) {
                    if (!c0264e2.f11163d) {
                        c0264e2.f11163d = true;
                        c0264e2.f11161b.executeDelayed(c0264e2.f11164e, c0264e2.f11162c);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void c() {
        C0403jc c0403jc = this.f11432r;
        synchronized (c0403jc) {
            c0403jc.f11499b.a(c0403jc.a);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final void c(String str) {
        this.f11430p.a(str);
        C0708vi c0708vi = this.f10219h;
        PublicLogger publicLogger = this.f10214c;
        Set set = AbstractC0749x9.a;
        HashMap hashMap = new HashMap();
        hashMap.put(Application.s("ﯚ"), Application.s("ﯠ"));
        hashMap.put(Application.s("ﯜ"), str);
        hashMap.put(Application.s("ﯝ"), Boolean.FALSE);
        String b2 = AbstractC0351hb.b(hashMap);
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        N3 n32 = new N3(b2, "", 8208, 0, publicLogger);
        Eh eh = this.f10213b;
        c0708vi.getClass();
        c0708vi.a(C0708vi.a(n32, eh), eh, 1, (Map) null);
        this.f10214c.info(Application.s("ﯡ") + WrapUtils.wrapToTag(str), new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.Ja
    public final List<String> f() {
        return this.f10213b.a.b();
    }

    @Override // io.appmetrica.analytics.impl.J2
    public final String j() {
        return Application.s("ﯢ");
    }

    @Override // io.appmetrica.analytics.impl.J2
    public final void k() {
        super.k();
        C0215c4.l().m().c();
    }

    public final void l() {
        C0708vi c0708vi = this.f10219h;
        c0708vi.f12085c.a(this.f10213b.a);
        C0290f2 c0290f2 = this.f11431q.f11979g;
        C0352hc c0352hc = new C0352hc(this);
        long longValue = f11429s.longValue();
        synchronized (c0290f2) {
            c0290f2.a(c0352hc, longValue);
        }
    }
}
