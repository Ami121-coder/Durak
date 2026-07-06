package io.appmetrica.analytics.impl;

import android.location.Location;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.p4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0545p4 implements ArgumentsMerger {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f11810b;

    /* renamed from: c, reason: collision with root package name */
    public final Location f11811c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f11812d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f11813e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f11814f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f11815g;

    /* renamed from: h, reason: collision with root package name */
    public final Boolean f11816h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f11817i;

    /* renamed from: j, reason: collision with root package name */
    public final Map<String, String> f11818j;

    /* renamed from: k, reason: collision with root package name */
    public final Integer f11819k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f11820l;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f11821m;

    /* renamed from: n, reason: collision with root package name */
    public final Boolean f11822n;

    /* renamed from: o, reason: collision with root package name */
    public final Set<String> f11823o;

    public C0545p4() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, new HashSet());
    }

    public C0545p4(CounterConfiguration counterConfiguration, Map<String, String> map) {
        this(counterConfiguration.getApiKey(), counterConfiguration.isLocationTrackingEnabled(), counterConfiguration.getManualLocation(), counterConfiguration.isFirstActivationAsUpdate(), counterConfiguration.getSessionTimeout(), counterConfiguration.getMaxReportsCount(), counterConfiguration.getDispatchPeriod(), counterConfiguration.isLogEnabled(), counterConfiguration.getDataSendingEnabled(), map, counterConfiguration.getMaxReportsInDbCount(), counterConfiguration.getReportNativeCrashesEnabled(), counterConfiguration.isRevenueAutoTrackingEnabled(), counterConfiguration.isAdvIdentifiersTrackingEnabled(), new HashSet(counterConfiguration.getAutoCollectedDataSubscribers()));
    }

    public C0545p4(String str, Boolean bool, Location location, Boolean bool2, Integer num, Integer num2, Integer num3, Boolean bool3, Boolean bool4, Map map, Integer num4, Boolean bool5, Boolean bool6, Boolean bool7, Set set) {
        this.a = str;
        this.f11810b = bool;
        this.f11811c = location;
        this.f11812d = bool2;
        this.f11813e = num;
        this.f11814f = num2;
        this.f11815g = num3;
        this.f11816h = bool3;
        this.f11817i = bool4;
        this.f11818j = map;
        this.f11819k = num4;
        this.f11820l = bool5;
        this.f11821m = bool6;
        this.f11822n = bool7;
        this.f11823o = set;
    }

    public final boolean a(C0545p4 c0545p4) {
        return equals(c0545p4);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0545p4 mergeFrom(C0545p4 c0545p4) {
        return new C0545p4((String) WrapUtils.getOrDefaultNullable(this.a, c0545p4.a), (Boolean) WrapUtils.getOrDefaultNullable(this.f11810b, c0545p4.f11810b), (Location) WrapUtils.getOrDefaultNullable(this.f11811c, c0545p4.f11811c), (Boolean) WrapUtils.getOrDefaultNullable(this.f11812d, c0545p4.f11812d), (Integer) WrapUtils.getOrDefaultNullable(this.f11813e, c0545p4.f11813e), (Integer) WrapUtils.getOrDefaultNullable(this.f11814f, c0545p4.f11814f), (Integer) WrapUtils.getOrDefaultNullable(this.f11815g, c0545p4.f11815g), (Boolean) WrapUtils.getOrDefaultNullable(this.f11816h, c0545p4.f11816h), (Boolean) WrapUtils.getOrDefaultNullable(this.f11817i, c0545p4.f11817i), (Map) WrapUtils.getOrDefaultNullable(this.f11818j, c0545p4.f11818j), (Integer) WrapUtils.getOrDefaultNullable(this.f11819k, c0545p4.f11819k), (Boolean) WrapUtils.getOrDefaultNullable(this.f11820l, c0545p4.f11820l), (Boolean) WrapUtils.getOrDefaultNullable(this.f11821m, c0545p4.f11821m), (Boolean) WrapUtils.getOrDefaultNullable(this.f11822n, c0545p4.f11822n), CollectionUtils.merge(this.f11823o, c0545p4.f11823o));
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    public final boolean compareWithOtherArguments(Object obj) {
        return equals((C0545p4) obj);
    }

    public final boolean equals(Object obj) {
        if (obj == null || C0545p4.class != obj.getClass()) {
            return false;
        }
        C0545p4 c0545p4 = (C0545p4) obj;
        return Objects.equals(this.a, c0545p4.a) && Objects.equals(this.f11810b, c0545p4.f11810b) && Objects.equals(this.f11811c, c0545p4.f11811c) && Objects.equals(this.f11812d, c0545p4.f11812d) && Objects.equals(this.f11813e, c0545p4.f11813e) && Objects.equals(this.f11814f, c0545p4.f11814f) && Objects.equals(this.f11815g, c0545p4.f11815g) && Objects.equals(this.f11816h, c0545p4.f11816h) && Objects.equals(this.f11817i, c0545p4.f11817i) && Objects.equals(this.f11818j, c0545p4.f11818j) && Objects.equals(this.f11819k, c0545p4.f11819k) && Objects.equals(this.f11820l, c0545p4.f11820l) && Objects.equals(this.f11821m, c0545p4.f11821m) && Objects.equals(this.f11822n, c0545p4.f11822n) && Objects.equals(this.f11823o, c0545p4.f11823o);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.f11810b, this.f11811c, this.f11812d, this.f11813e, this.f11814f, this.f11815g, this.f11816h, this.f11817i, this.f11818j, this.f11819k, this.f11820l, this.f11821m, this.f11822n, this.f11823o);
    }

    public final String toString() {
        return Application.s("ﲼ") + this.a + Application.s("ﲽ") + this.f11810b + Application.s("ﲾ") + this.f11811c + Application.s("ﲿ") + this.f11812d + Application.s("ﳀ") + this.f11813e + Application.s("ﳁ") + this.f11814f + Application.s("ﳂ") + this.f11815g + Application.s("ﳃ") + this.f11816h + Application.s("ﳄ") + this.f11817i + Application.s("ﳅ") + this.f11818j + Application.s("ﳆ") + this.f11819k + Application.s("ﳇ") + this.f11820l + Application.s("ﳈ") + this.f11821m + Application.s("ﳉ") + this.f11822n + Application.s("ﳊ") + this.f11823o + '}';
    }
}
