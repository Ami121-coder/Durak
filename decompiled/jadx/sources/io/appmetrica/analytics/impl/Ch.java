package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;

/* loaded from: classes4.dex */
public final class Ch extends Y4 {

    /* renamed from: w, reason: collision with root package name */
    public final String f10044w;

    /* renamed from: x, reason: collision with root package name */
    public final F6 f10045x;

    public Ch(Context context, R4 r4, C0416k0 c0416k0, TimePassedChecker timePassedChecker, C0242d5 c0242d5, F6 f6, C0545p4 c0545p4) {
        super(context, r4, c0416k0, timePassedChecker, c0242d5, c0545p4);
        this.f10044w = r4.b();
        this.f10045x = f6;
    }

    public Ch(Context context, R4 r4, C0545p4 c0545p4, F6 f6, C0284em c0284em, W4 w4, InterfaceC0649t9 interfaceC0649t9) {
        this(context, r4, new C0416k0(), new TimePassedChecker(), new C0242d5(context, r4, c0545p4, w4, c0284em, new C0757xh(f6), C0526oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0526oa.k().l(), interfaceC0649t9), f6, c0545p4);
    }

    @Override // io.appmetrica.analytics.impl.Y4, io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Fa
    public final synchronized void a(C0545p4 c0545p4) {
        super.a(c0545p4);
        this.f10045x.a(this.f10044w, c0545p4.f11817i);
    }
}
