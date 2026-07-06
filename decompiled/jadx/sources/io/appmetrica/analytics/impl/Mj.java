package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Mj implements Ra {
    public final /* synthetic */ String a;

    public Mj(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportEvent(this.a);
    }
}
