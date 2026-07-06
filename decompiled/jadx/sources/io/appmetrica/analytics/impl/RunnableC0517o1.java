package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.o1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0517o1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11738b;

    public RunnableC0517o1(C0666u1 c0666u1, String str) {
        this.f11738b = c0666u1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11738b).reportEvent(this.a);
    }
}
