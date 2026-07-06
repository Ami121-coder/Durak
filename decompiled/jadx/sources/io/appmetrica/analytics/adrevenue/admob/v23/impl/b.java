package io.appmetrica.analytics.adrevenue.admob.v23.impl;

import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenue;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdType;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class b {
    public static ModuleAdRevenue a(AdValue adValue, ModuleAdType moduleAdType, String str, ResponseInfo responseInfo, String str2) {
        AdapterResponseInfo loadedAdapterResponseInfo;
        double finiteDoubleOrDefault = WrapUtils.getFiniteDoubleOrDefault(adValue.getValueMicros() / 1000000.0d, 0.0d);
        String s4 = Application.s("\uf4ac");
        String s5 = Application.s("\uf4ad");
        String s6 = Application.s("\uf4ae");
        String s7 = Application.s("\uf4af");
        String s8 = Application.s("\uf4b0");
        String s9 = Application.s("\uf4b1");
        String s10 = Application.s("\uf4b2");
        String s11 = Application.s("\uf4b3");
        String s12 = Application.s("\uf4b4");
        if (responseInfo != null && (loadedAdapterResponseInfo = responseInfo.getLoadedAdapterResponseInfo()) != null) {
            BigDecimal valueOf = BigDecimal.valueOf(finiteDoubleOrDefault);
            Currency currency = Currency.getInstance(adValue.getCurrencyCode());
            String adapterClassName = loadedAdapterResponseInfo.getAdapterClassName();
            String adSourceInstanceId = loadedAdapterResponseInfo.getAdSourceInstanceId();
            String adSourceInstanceName = loadedAdapterResponseInfo.getAdSourceInstanceName();
            int precisionType = adValue.getPrecisionType();
            String str3 = precisionType == 0 ? s12 : precisionType == 1 ? s11 : precisionType == 2 ? s10 : precisionType == 3 ? s9 : "";
            HashMap hashMap = new HashMap();
            hashMap.put(s8, str);
            hashMap.put(s7, s6);
            hashMap.put(s5, s4);
            return new ModuleAdRevenue(valueOf, currency, moduleAdType, adapterClassName, str2, null, adSourceInstanceId, adSourceInstanceName, str3, hashMap, false);
        }
        BigDecimal valueOf2 = BigDecimal.valueOf(finiteDoubleOrDefault);
        Currency currency2 = Currency.getInstance(adValue.getCurrencyCode());
        int precisionType2 = adValue.getPrecisionType();
        if (precisionType2 == 0) {
            s10 = s12;
        } else if (precisionType2 == 1) {
            s10 = s11;
        } else if (precisionType2 != 2) {
            s10 = precisionType2 == 3 ? s9 : "";
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(s8, str);
        hashMap2.put(s7, s6);
        hashMap2.put(s5, s4);
        return new ModuleAdRevenue(valueOf2, currency2, moduleAdType, null, str2, null, null, null, s10, hashMap2, false);
    }
}
