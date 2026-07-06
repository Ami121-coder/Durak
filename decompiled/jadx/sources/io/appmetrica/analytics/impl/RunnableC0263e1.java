package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.e1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0263e1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11159b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11160c;

    public RunnableC0263e1(C0666u1 c0666u1, String str, String str2) {
        this.f11160c = c0666u1;
        this.a = str;
        this.f11159b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11160c).b(this.a, this.f11159b);
    }
}
