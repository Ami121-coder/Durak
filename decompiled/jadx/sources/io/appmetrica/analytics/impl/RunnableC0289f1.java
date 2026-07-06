package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.f1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0289f1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11250b;

    public RunnableC0289f1(C0666u1 c0666u1, String str) {
        this.f11250b = c0666u1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11250b).b(this.a);
    }
}
