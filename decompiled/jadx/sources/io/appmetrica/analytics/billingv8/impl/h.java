package io.appmetrica.analytics.billingv8.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import z6.q;

/* loaded from: classes4.dex */
public final class h extends Lambda implements l7.a {
    public final /* synthetic */ Map a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f9693b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f9694c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LinkedHashMap linkedHashMap, Map map, i iVar) {
        super(0);
        this.a = linkedHashMap;
        this.f9693b = map;
        this.f9694c = iVar;
    }

    public final Object invoke() {
        Map map = this.a;
        Map map2 = this.f9693b;
        i iVar = this.f9694c;
        m.a(map, map2, iVar.f9697d, iVar.f9696c.getBillingInfoManager());
        return q.a;
    }
}
