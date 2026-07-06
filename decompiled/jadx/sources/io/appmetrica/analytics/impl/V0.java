package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* loaded from: classes4.dex */
public final class V0 implements Runnable {
    public final /* synthetic */ UserProfile a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10680b;

    public V0(C0666u1 c0666u1, UserProfile userProfile) {
        this.f10680b = c0666u1;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f10680b).reportUserProfile(this.a);
    }
}
