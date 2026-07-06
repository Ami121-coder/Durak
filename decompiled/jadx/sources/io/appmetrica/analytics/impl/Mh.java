package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* loaded from: classes4.dex */
public final class Mh implements Runnable {
    public final /* synthetic */ UserProfile a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10375b;

    public Mh(C0306fi c0306fi, UserProfile userProfile) {
        this.f10375b = c0306fi;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10375b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportUserProfile(this.a);
    }
}
