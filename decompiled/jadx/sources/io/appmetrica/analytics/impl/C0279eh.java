package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.eh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0279eh extends BaseRequestConfig.BaseRequestArguments {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11198b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11199c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11200d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11201e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11202f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f11203g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f11204h;

    /* renamed from: i, reason: collision with root package name */
    public final Map<String, String> f11205i;

    /* renamed from: j, reason: collision with root package name */
    public final int f11206j;

    public C0279eh(C0545p4 c0545p4) {
        this(c0545p4.a, c0545p4.f11810b, c0545p4.f11812d, c0545p4.f11813e, c0545p4.f11814f, c0545p4.f11815g, c0545p4.f11816h, c0545p4.f11817i, c0545p4.f11818j, c0545p4.f11819k);
    }

    public C0279eh(String str, Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, Boolean bool3, Boolean bool4, Map map, Integer num4) {
        this.a = str;
        Boolean bool5 = Boolean.FALSE;
        this.f11198b = ((Boolean) WrapUtils.getOrDefault(bool, bool5)).booleanValue();
        this.f11199c = ((Boolean) WrapUtils.getOrDefault(bool2, bool5)).booleanValue();
        this.f11200d = Math.max(10, ((Integer) WrapUtils.getOrDefault(num, 10)).intValue());
        this.f11201e = ((Integer) WrapUtils.getOrDefault(num2, 7)).intValue();
        this.f11202f = ((Integer) WrapUtils.getOrDefault(num3, 90)).intValue();
        this.f11203g = ((Boolean) WrapUtils.getOrDefault(bool3, bool5)).booleanValue();
        this.f11204h = ((Boolean) WrapUtils.getOrDefault(bool4, Boolean.TRUE)).booleanValue();
        this.f11205i = map;
        this.f11206j = ((Integer) WrapUtils.getOrDefault(num4, Integer.valueOf(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT))).intValue();
    }

    public static C0279eh a() {
        return new C0279eh(null, null, null, null, null, null, null, null, null, null);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean compareWithOtherArguments(C0545p4 c0545p4) {
        Map<String, String> map;
        String str;
        Boolean bool = c0545p4.f11810b;
        if (bool != null && this.f11198b != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = c0545p4.f11812d;
        if (bool2 != null && this.f11199c != bool2.booleanValue()) {
            return false;
        }
        Integer num = c0545p4.f11813e;
        if (num != null && this.f11200d != num.intValue()) {
            return false;
        }
        Integer num2 = c0545p4.f11814f;
        if (num2 != null && this.f11201e != num2.intValue()) {
            return false;
        }
        Integer num3 = c0545p4.f11815g;
        if (num3 != null && this.f11202f != num3.intValue()) {
            return false;
        }
        Boolean bool3 = c0545p4.f11816h;
        if (bool3 != null && this.f11203g != bool3.booleanValue()) {
            return false;
        }
        Boolean bool4 = c0545p4.f11817i;
        if (bool4 != null && this.f11204h != bool4.booleanValue()) {
            return false;
        }
        String str2 = c0545p4.a;
        if (str2 != null && ((str = this.a) == null || !str.equals(str2))) {
            return false;
        }
        Map<String, String> map2 = c0545p4.f11818j;
        if (map2 != null && ((map = this.f11205i) == null || !map.equals(map2))) {
            return false;
        }
        Integer num4 = c0545p4.f11819k;
        return num4 == null || this.f11206j == num4.intValue();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0279eh mergeFrom(C0545p4 c0545p4) {
        return new C0279eh((String) WrapUtils.getOrDefaultNullable(c0545p4.a, this.a), (Boolean) WrapUtils.getOrDefaultNullable(c0545p4.f11810b, Boolean.valueOf(this.f11198b)), (Boolean) WrapUtils.getOrDefaultNullable(c0545p4.f11812d, Boolean.valueOf(this.f11199c)), (Integer) WrapUtils.getOrDefaultNullable(c0545p4.f11813e, Integer.valueOf(this.f11200d)), (Integer) WrapUtils.getOrDefaultNullable(c0545p4.f11814f, Integer.valueOf(this.f11201e)), (Integer) WrapUtils.getOrDefaultNullable(c0545p4.f11815g, Integer.valueOf(this.f11202f)), (Boolean) WrapUtils.getOrDefaultNullable(c0545p4.f11816h, Boolean.valueOf(this.f11203g)), (Boolean) WrapUtils.getOrDefaultNullable(c0545p4.f11817i, Boolean.valueOf(this.f11204h)), (Map) WrapUtils.getOrDefaultNullable(c0545p4.f11818j, this.f11205i), (Integer) WrapUtils.getOrDefaultNullable(c0545p4.f11819k, Integer.valueOf(this.f11206j)));
    }
}
