package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Jj implements Ra {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10262b;

    public Jj(String str, String str2) {
        this.a = str;
        this.f10262b = str2;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.putAppEnvironmentValue(this.a, this.f10262b);
    }
}
