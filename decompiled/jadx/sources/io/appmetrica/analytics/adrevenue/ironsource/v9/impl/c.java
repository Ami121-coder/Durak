package io.appmetrica.analytics.adrevenue.ironsource.v9.impl;

import com.google.android.play.core.common.Application;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenue;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdType;
import io.appmetrica.analytics.modulesapi.internal.common.InternalClientModuleFacade;
import java.math.BigDecimal;
import java.util.Currency;

/* loaded from: classes4.dex */
public final class c implements LevelPlayImpressionDataListener {
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final b f9561b = new b();

    public c(ClientContext clientContext) {
        this.a = clientContext;
    }

    public final void onImpressionSuccess(LevelPlayImpressionData levelPlayImpressionData) {
        ModuleAdType moduleAdType;
        if (levelPlayImpressionData != null) {
            InternalClientModuleFacade internalClientModuleFacade = this.a.getInternalClientModuleFacade();
            this.f9561b.getClass();
            String adFormat = levelPlayImpressionData.getAdFormat();
            BigDecimal valueOf = BigDecimal.valueOf(WrapUtils.getFiniteDoubleOrDefaultNullable(levelPlayImpressionData.getRevenue(), 0.0d));
            Currency currency = Currency.getInstance(Application.s("\uf4f5"));
            if (adFormat != null) {
                char c2 = 65535;
                switch (adFormat.hashCode()) {
                    case -1396342996:
                        if (adFormat.equals(Application.s("\uf4f8"))) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case -1364000502:
                        if (adFormat.equals(Application.s("\uf4f7"))) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 604727084:
                        if (adFormat.equals(Application.s("\uf4f6"))) {
                            c2 = 2;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        moduleAdType = ModuleAdType.BANNER;
                        break;
                    case 1:
                        moduleAdType = ModuleAdType.REWARDED;
                        break;
                    case 2:
                        moduleAdType = ModuleAdType.INTERSTITIAL;
                        break;
                    default:
                        moduleAdType = ModuleAdType.OTHER;
                        break;
                }
            } else {
                moduleAdType = null;
            }
            internalClientModuleFacade.reportAdRevenue(new ModuleAdRevenue(valueOf, currency, moduleAdType, levelPlayImpressionData.getAdNetwork(), levelPlayImpressionData.getMediationAdUnitId(), levelPlayImpressionData.getMediationAdUnitName(), null, levelPlayImpressionData.getPlacement(), levelPlayImpressionData.getPrecision(), new a(adFormat), true));
        }
    }
}
