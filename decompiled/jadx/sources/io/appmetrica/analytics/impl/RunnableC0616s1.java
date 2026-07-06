package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.s1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0616s1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11940b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f11941c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11942d;

    public RunnableC0616s1(C0666u1 c0666u1, String str, String str2, Throwable th) {
        this.f11942d = c0666u1;
        this.a = str;
        this.f11940b = str2;
        this.f11941c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11942d).reportError(this.a, this.f11940b, this.f11941c);
    }
}
