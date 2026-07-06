package io.appmetrica.analytics.adrevenue.ironsource.v7.impl;

import com.google.android.play.core.common.Application;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenue;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdType;
import io.appmetrica.analytics.modulesapi.internal.common.InternalClientModuleFacade;
import java.math.BigDecimal;
import java.util.Currency;

/* loaded from: classes4.dex */
public final class c implements ImpressionDataListener {
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final b f9559b = new b();

    public c(ClientContext clientContext) {
        this.a = clientContext;
    }

    public final void onImpressionSuccess(ImpressionData impressionData) {
        ModuleAdType moduleAdType;
        if (impressionData != null) {
            InternalClientModuleFacade internalClientModuleFacade = this.a.getInternalClientModuleFacade();
            this.f9559b.getClass();
            String adUnit = impressionData.getAdUnit();
            BigDecimal valueOf = BigDecimal.valueOf(WrapUtils.getFiniteDoubleOrDefault(impressionData.getRevenue().doubleValue(), 0.0d));
            Currency currency = Currency.getInstance(Application.s("\uf4e6"));
            if (adUnit != null) {
                char c2 = 65535;
                switch (adUnit.hashCode()) {
                    case 95784425:
                        if (adUnit.equals(Application.s("\uf4e9"))) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 769047372:
                        if (adUnit.equals(Application.s("\uf4e8"))) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 1982491468:
                        if (adUnit.equals(Application.s("\uf4e7"))) {
                            c2 = 2;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        moduleAdType = ModuleAdType.REWARDED;
                        break;
                    case 1:
                        moduleAdType = ModuleAdType.INTERSTITIAL;
                        break;
                    case 2:
                        moduleAdType = ModuleAdType.BANNER;
                        break;
                    default:
                        moduleAdType = ModuleAdType.OTHER;
                        break;
                }
            } else {
                moduleAdType = null;
            }
            internalClientModuleFacade.reportAdRevenue(new ModuleAdRevenue(valueOf, currency, moduleAdType, impressionData.getAdNetwork(), null, null, null, impressionData.getPlacement(), impressionData.getPrecision(), new a(adUnit), true));
        }
    }
}
