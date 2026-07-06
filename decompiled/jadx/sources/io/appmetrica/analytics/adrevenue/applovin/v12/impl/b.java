package io.appmetrica.analytics.adrevenue.applovin.v12.impl;

import a7.j;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenue;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdType;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Currency;
import kotlin.Pair;
import kotlin.collections.c;
import kotlin.jvm.internal.p;
import z6.g;

/* loaded from: classes4.dex */
public final class b implements ModuleAdRevenueProcessor {
    public final a a;

    /* renamed from: b, reason: collision with root package name */
    public final ClientContext f9557b;

    public b(a aVar, ClientContext clientContext) {
        this.a = aVar;
        this.f9557b = clientContext;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    public final String getDescription() {
        return Application.s("\uf4c1");
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    public final boolean process(Object... objArr) {
        String s4;
        if (!ReflectionUtils.isArgumentsOfClasses(objArr, MaxAd.class, AppLovinSdk.class)) {
            return false;
        }
        Object N = j.N(objArr, 0);
        if (N == null) {
            throw new NullPointerException(Application.s("\uf4cd"));
        }
        MaxAd maxAd = (MaxAd) N;
        Object N2 = j.N(objArr, 1);
        if (N2 == null) {
            throw new NullPointerException(Application.s("\uf4cc"));
        }
        AppLovinSdk appLovinSdk = (AppLovinSdk) N2;
        this.a.getClass();
        MaxAdFormat format = maxAd.getFormat();
        ModuleAdType moduleAdType = format == null ? null : p.e(format, MaxAdFormat.NATIVE) ? ModuleAdType.NATIVE : p.e(format, MaxAdFormat.BANNER) ? ModuleAdType.BANNER : p.e(format, MaxAdFormat.REWARDED) ? ModuleAdType.REWARDED : p.e(format, MaxAdFormat.INTERSTITIAL) ? ModuleAdType.INTERSTITIAL : p.e(format, MaxAdFormat.MREC) ? ModuleAdType.MREC : ModuleAdType.OTHER;
        Pair a = g.a(Application.s("\uf4c2"), appLovinSdk.getConfiguration().getCountryCode());
        Pair a3 = g.a(Application.s("\uf4c3"), Application.s("\uf4c4"));
        MaxAdFormat format2 = maxAd.getFormat();
        if (format2 == null || (s4 = format2.getLabel()) == null) {
            s4 = Application.s("\uf4c5");
        }
        this.f9557b.getInternalClientModuleFacade().reportAdRevenue(new ModuleAdRevenue(BigDecimal.valueOf(WrapUtils.getFiniteDoubleOrDefault(maxAd.getRevenue(), 0.0d)), Currency.getInstance(Application.s("\uf4c9")), moduleAdType, maxAd.getNetworkName(), maxAd.getAdUnitId(), null, maxAd.getNetworkPlacement(), maxAd.getPlacement(), maxAd.getRevenuePrecision(), c.m(new Pair[]{a, a3, g.a(Application.s("\uf4c6"), s4), g.a(Application.s("\uf4c7"), Application.s("\uf4c8"))}), false, 32, null));
        LoggerStorage.getMainPublicOrAnonymousLogger().info(Application.s("\uf4ca") + Arrays.toString(objArr) + Application.s("\uf4cb"), new Object[0]);
        return true;
    }
}
