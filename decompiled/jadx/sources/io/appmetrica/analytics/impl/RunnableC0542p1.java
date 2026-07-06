package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.p1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0542p1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11808b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11809c;

    public RunnableC0542p1(C0666u1 c0666u1, String str, String str2) {
        this.f11809c = c0666u1;
        this.a = str;
        this.f11808b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11809c).reportEvent(this.a, this.f11808b);
    }
}
