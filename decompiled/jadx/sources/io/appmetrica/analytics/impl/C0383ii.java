package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ii, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0383ii implements Ta {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Af f11443b;

    /* renamed from: c, reason: collision with root package name */
    public final C0708vi f11444c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f11445d;

    /* renamed from: e, reason: collision with root package name */
    public final Nl f11446e;

    /* renamed from: f, reason: collision with root package name */
    public final C0652tc f11447f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f11448g;

    /* renamed from: h, reason: collision with root package name */
    public final Dn f11449h;

    /* renamed from: i, reason: collision with root package name */
    public final List f11450i;

    /* renamed from: j, reason: collision with root package name */
    public C0378ic f11451j;

    /* renamed from: k, reason: collision with root package name */
    public C0472m6 f11452k;

    public C0383ii(Context context, Af af, C0708vi c0708vi, Handler handler, Nl nl) {
        this.a = context;
        this.f11443b = af;
        this.f11444c = c0708vi;
        this.f11445d = handler;
        this.f11446e = nl;
        this.f11447f = new C0652tc(context, af, c0708vi, nl);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f11448g = linkedHashMap;
        this.f11449h = new Dn(new C0434ki(linkedHashMap));
        this.f11450i = a7.r.m(new String[]{Application.s("ﯮ"), Application.s("ﯯ")});
    }

    @Override // io.appmetrica.analytics.impl.Ta, io.appmetrica.analytics.impl.Ua
    public final Ta a() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final synchronized Va a(AppMetricaConfig appMetricaConfig) {
        C0472m6 c0472m6;
        try {
            c0472m6 = this.f11452k;
            if (c0472m6 != null) {
                c0472m6.a(appMetricaConfig);
            } else {
                C0472m6 c0472m62 = new C0472m6(new C0497n6(this.f11443b, this.f11447f.f11977e, this.f11444c, appMetricaConfig));
                this.f11452k = c0472m62;
                c0472m6 = c0472m62;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0472m6;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final synchronized void a(ReporterConfig reporterConfig) {
        try {
            if (this.f11448g.containsKey(reporterConfig.apiKey)) {
                LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey).warning(Application.s("ﯰ"), ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey));
            } else {
                b(reporterConfig);
                ImportantLogger.INSTANCE.info(Application.s("ﯲ"), Application.s("ﯱ") + ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey), new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final synchronized Sa b(ReporterConfig reporterConfig) {
        Sa sa;
        try {
            sa = (Sa) this.f11448g.get(reporterConfig.apiKey);
            if (sa == null) {
                if (!this.f11450i.contains(reporterConfig.apiKey)) {
                    this.f11446e.i();
                }
                Context context = this.a;
                C0802zc c0802zc = new C0802zc(context, this.f11443b, reporterConfig, this.f11444c, new N9(context));
                c0802zc.f10220i = new C0552pb(this.f11445d, c0802zc);
                Nl nl = this.f11446e;
                Eh eh = c0802zc.f10213b;
                if (nl != null) {
                    eh.f10186b.setUuid(nl.g());
                } else {
                    eh.getClass();
                }
                c0802zc.k();
                this.f11448g.put(reporterConfig.apiKey, c0802zc);
                sa = c0802zc;
            }
        } catch (Throwable th) {
            throw th;
        }
        return sa;
    }

    public final C0383ii b() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final synchronized C0378ic b(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0441l0 c0441l0) {
        C0378ic c0378ic;
        try {
            c0378ic = this.f11451j;
            if (c0378ic != null) {
                C0652tc c0652tc = this.f11447f;
                c0652tc.getClass();
                publicLogger.info(Application.s("ﯳ") + appMetricaConfig.toJson(), new Object[0]);
                c0652tc.f11978f.f10186b.applyFromAnonymousConfig(appMetricaConfig);
            } else {
                this.f11449h.a(appMetricaConfig.apiKey);
                C0652tc c0652tc2 = this.f11447f;
                c0652tc2.getClass();
                publicLogger.info(Application.s("ﯳ") + appMetricaConfig.toJson(), new Object[0]);
                c0652tc2.f11978f.f10186b.applyFromAnonymousConfig(appMetricaConfig);
                c0378ic = new C0378ic(this.f11447f);
                c0378ic.f10220i = new C0552pb(this.f11445d, c0378ic);
                Nl nl = this.f11446e;
                Eh eh = c0378ic.f10213b;
                if (nl != null) {
                    eh.f10186b.setUuid(nl.g());
                } else {
                    eh.getClass();
                }
                c0378ic.a(appMetricaConfig, c0441l0);
                c0378ic.k();
                this.f11444c.f12088f.f10794c = new C0358hi(c0378ic);
                this.f11448g.put(appMetricaConfig.apiKey, c0378ic);
                this.f11451j = c0378ic;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0378ic;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final synchronized C0378ic a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0441l0 c0441l0) {
        C0378ic c0378ic;
        try {
            c0378ic = this.f11451j;
            if (c0378ic != null) {
                this.f11447f.a(appMetricaConfig, publicLogger);
                c0378ic.a(appMetricaConfig, c0441l0);
                C0215c4.l().getClass();
                this.f11448g.put(appMetricaConfig.apiKey, c0378ic);
            } else {
                this.f11449h.a(appMetricaConfig.apiKey);
                this.f11447f.a(appMetricaConfig, publicLogger);
                c0378ic = new C0378ic(this.f11447f);
                c0378ic.f10220i = new C0552pb(this.f11445d, c0378ic);
                Nl nl = this.f11446e;
                Eh eh = c0378ic.f10213b;
                if (nl != null) {
                    eh.f10186b.setUuid(nl.g());
                } else {
                    eh.getClass();
                }
                c0378ic.a(appMetricaConfig, c0441l0);
                c0378ic.k();
                this.f11444c.f12088f.f10794c = new C0358hi(c0378ic);
                this.f11448g.put(appMetricaConfig.apiKey, c0378ic);
                C0215c4.l().getClass();
                this.f11451j = c0378ic;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0378ic;
    }
}
