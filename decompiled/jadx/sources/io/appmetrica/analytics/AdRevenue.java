package io.appmetrica.analytics;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.ko;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;

/* loaded from: classes4.dex */
public class AdRevenue {
    public final String adNetwork;
    public final String adPlacementId;
    public final String adPlacementName;
    public final BigDecimal adRevenue;
    public final AdType adType;
    public final String adUnitId;
    public final String adUnitName;
    public final Currency currency;
    public final Map<String, String> payload;
    public final String precision;

    /* loaded from: classes4.dex */
    public static class Builder {
        private final BigDecimal a;

        /* renamed from: b, reason: collision with root package name */
        private final Currency f9484b;

        /* renamed from: c, reason: collision with root package name */
        private AdType f9485c;

        /* renamed from: d, reason: collision with root package name */
        private String f9486d;

        /* renamed from: e, reason: collision with root package name */
        private String f9487e;

        /* renamed from: f, reason: collision with root package name */
        private String f9488f;

        /* renamed from: g, reason: collision with root package name */
        private String f9489g;

        /* renamed from: h, reason: collision with root package name */
        private String f9490h;

        /* renamed from: i, reason: collision with root package name */
        private String f9491i;

        /* renamed from: j, reason: collision with root package name */
        private Map f9492j;

        private Builder(BigDecimal bigDecimal, Currency currency) {
            this.a = bigDecimal;
            this.f9484b = currency;
        }

        /* synthetic */ Builder(BigDecimal bigDecimal, Currency currency, int i4) {
            this(bigDecimal, currency);
        }

        public AdRevenue build() {
            return new AdRevenue(this.a, this.f9484b, this.f9485c, this.f9486d, this.f9487e, this.f9488f, this.f9489g, this.f9490h, this.f9491i, this.f9492j, 0);
        }

        public Builder withAdNetwork(String str) {
            this.f9486d = str;
            return this;
        }

        public Builder withAdPlacementId(String str) {
            this.f9489g = str;
            return this;
        }

        public Builder withAdPlacementName(String str) {
            this.f9490h = str;
            return this;
        }

        public Builder withAdType(AdType adType) {
            this.f9485c = adType;
            return this;
        }

        public Builder withAdUnitId(String str) {
            this.f9487e = str;
            return this;
        }

        public Builder withAdUnitName(String str) {
            this.f9488f = str;
            return this;
        }

        public Builder withPayload(Map<String, String> map) {
            this.f9492j = map == null ? null : CollectionUtils.copyOf(map);
            return this;
        }

        public Builder withPrecision(String str) {
            this.f9491i = str;
            return this;
        }
    }

    private AdRevenue(BigDecimal bigDecimal, Currency currency, AdType adType, String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.adRevenue = bigDecimal;
        this.currency = currency;
        this.adType = adType;
        this.adNetwork = str;
        this.adUnitId = str2;
        this.adUnitName = str3;
        this.adPlacementId = str4;
        this.adPlacementName = str5;
        this.precision = str6;
        this.payload = map == null ? null : CollectionUtils.unmodifiableMapCopy(map);
    }

    /* synthetic */ AdRevenue(BigDecimal bigDecimal, Currency currency, AdType adType, String str, String str2, String str3, String str4, String str5, String str6, Map map, int i4) {
        this(bigDecimal, currency, adType, str, str2, str3, str4, str5, str6, map);
    }

    public static Builder newBuilder(double d3, Currency currency) {
        return new Builder(new BigDecimal(ko.a(d3)), currency, 0);
    }

    public static Builder newBuilder(long j2, Currency currency) {
        return new Builder(ko.a(j2), currency, 0);
    }

    public static Builder newBuilder(BigDecimal bigDecimal, Currency currency) {
        return new Builder(bigDecimal, currency, 0);
    }
}
