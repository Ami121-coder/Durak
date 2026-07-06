package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.g1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0315g1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11324b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11325c;

    public RunnableC0315g1(C0666u1 c0666u1, String str, String str2) {
        this.f11325c = c0666u1;
        this.a = str;
        this.f11324b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0790z0 c0790z0 = this.f11325c.a;
        String str = this.a;
        String str2 = this.f11324b;
        c0790z0.getClass();
        C0765y0.c().putAppEnvironmentValue(str, str2);
    }
}
