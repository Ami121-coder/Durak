package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.r1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0591r1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f11903b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11904c;

    public RunnableC0591r1(C0666u1 c0666u1, String str, Throwable th) {
        this.f11904c = c0666u1;
        this.a = str;
        this.f11903b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11904c).reportError(this.a, this.f11903b);
    }
}
