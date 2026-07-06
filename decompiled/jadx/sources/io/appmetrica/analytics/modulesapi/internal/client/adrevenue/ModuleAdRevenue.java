package io.appmetrica.analytics.modulesapi.internal.client.adrevenue;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final class ModuleAdRevenue {
    private final BigDecimal a;

    /* renamed from: b, reason: collision with root package name */
    private final Currency f12300b;

    /* renamed from: c, reason: collision with root package name */
    private final ModuleAdType f12301c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12302d;

    /* renamed from: e, reason: collision with root package name */
    private final String f12303e;

    /* renamed from: f, reason: collision with root package name */
    private final String f12304f;

    /* renamed from: g, reason: collision with root package name */
    private final String f12305g;

    /* renamed from: h, reason: collision with root package name */
    private final String f12306h;

    /* renamed from: i, reason: collision with root package name */
    private final String f12307i;

    /* renamed from: j, reason: collision with root package name */
    private final Map f12308j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f12309k;

    public ModuleAdRevenue(BigDecimal bigDecimal, Currency currency, ModuleAdType moduleAdType, String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map, boolean z4) {
        this.a = bigDecimal;
        this.f12300b = currency;
        this.f12301c = moduleAdType;
        this.f12302d = str;
        this.f12303e = str2;
        this.f12304f = str3;
        this.f12305g = str4;
        this.f12306h = str5;
        this.f12307i = str6;
        this.f12308j = map;
        this.f12309k = z4;
    }

    public /* synthetic */ ModuleAdRevenue(BigDecimal bigDecimal, Currency currency, ModuleAdType moduleAdType, String str, String str2, String str3, String str4, String str5, String str6, Map map, boolean z4, int i4, i iVar) {
        this(bigDecimal, currency, (i4 & 4) != 0 ? null : moduleAdType, (i4 & 8) != 0 ? null : str, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : str4, (i4 & 128) != 0 ? null : str5, (i4 & 256) != 0 ? null : str6, (i4 & 512) != 0 ? null : map, (i4 & 1024) != 0 ? true : z4);
    }

    public final String getAdNetwork() {
        return this.f12302d;
    }

    public final String getAdPlacementId() {
        return this.f12305g;
    }

    public final String getAdPlacementName() {
        return this.f12306h;
    }

    public final BigDecimal getAdRevenue() {
        return this.a;
    }

    public final ModuleAdType getAdType() {
        return this.f12301c;
    }

    public final String getAdUnitId() {
        return this.f12303e;
    }

    public final String getAdUnitName() {
        return this.f12304f;
    }

    public final boolean getAutoCollected() {
        return this.f12309k;
    }

    public final Currency getCurrency() {
        return this.f12300b;
    }

    public final Map<String, String> getPayload() {
        return this.f12308j;
    }

    public final String getPrecision() {
        return this.f12307i;
    }
}
