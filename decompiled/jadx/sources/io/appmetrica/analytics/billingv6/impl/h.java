package io.appmetrica.analytics.billingv6.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import z6.q;

/* loaded from: classes4.dex */
public final class h extends Lambda implements l7.a {
    public final /* synthetic */ Map a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f9654b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f9655c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LinkedHashMap linkedHashMap, Map map, i iVar) {
        super(0);
        this.a = linkedHashMap;
        this.f9654b = map;
        this.f9655c = iVar;
    }

    public final Object invoke() {
        Map map = this.a;
        Map map2 = this.f9654b;
        i iVar = this.f9655c;
        m.a(map, map2, iVar.f9658d, iVar.f9657c.getBillingInfoManager());
        return q.a;
    }
}
