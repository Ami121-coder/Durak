package io.appmetrica.analytics.impl;

import java.util.Map;

/* loaded from: classes4.dex */
public final class Oj implements Ra {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f10458b;

    public Oj(String str, Map map) {
        this.a = str;
        this.f10458b = map;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportEvent(this.a, this.f10458b);
    }
}
