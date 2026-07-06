package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;

/* renamed from: io.appmetrica.analytics.impl.m7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0473m7 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11648b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11649c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11650d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11651e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11652f;

    /* renamed from: g, reason: collision with root package name */
    public final String f11653g;

    /* renamed from: h, reason: collision with root package name */
    public final String f11654h;

    /* renamed from: i, reason: collision with root package name */
    public final String f11655i;

    /* renamed from: j, reason: collision with root package name */
    public final String f11656j;

    /* renamed from: k, reason: collision with root package name */
    public final String f11657k;

    /* renamed from: l, reason: collision with root package name */
    public final String f11658l;

    /* renamed from: m, reason: collision with root package name */
    public final String f11659m;

    /* renamed from: n, reason: collision with root package name */
    public final String f11660n;

    public C0473m7() {
        this.a = null;
        this.f11648b = null;
        this.f11649c = null;
        this.f11650d = null;
        this.f11651e = null;
        this.f11652f = null;
        this.f11653g = null;
        this.f11654h = null;
        this.f11655i = null;
        this.f11656j = null;
        this.f11657k = null;
        this.f11658l = null;
        this.f11659m = null;
        this.f11660n = null;
    }

    public C0473m7(C0325gb c0325gb) {
        this.a = c0325gb.b(Application.s("ﱥ"));
        this.f11648b = c0325gb.b(Application.s("ﱦ"));
        this.f11649c = c0325gb.b(Application.s("ﱧ"));
        this.f11650d = c0325gb.b(Application.s("ﱨ"));
        this.f11651e = c0325gb.b(Application.s("ﱩ"));
        this.f11652f = c0325gb.b(Application.s("ﱪ"));
        this.f11653g = c0325gb.optString(Application.s("ﱫ"), Application.s("ﱬ"));
        this.f11654h = c0325gb.b(Application.s("ﱭ"));
        this.f11655i = c0325gb.b(Application.s("ﱮ"));
        this.f11657k = c0325gb.b(Application.s("ﱯ"));
        this.f11658l = c0325gb.b(Application.s("ﱰ"));
        this.f11659m = c0325gb.optString(Application.s("ﱱ"), FrameworkDetector.framework());
        int optInt = c0325gb.optInt(Application.s("ﱲ"), -1);
        this.f11656j = optInt == -1 ? null : String.valueOf(optInt);
        int optInt2 = c0325gb.optInt(Application.s("ﱳ"), 0);
        this.f11660n = optInt2 > 0 ? String.valueOf(optInt2) : null;
    }

    public final String toString() {
        return Application.s("ﱴ") + this.a + Application.s("ﱵ") + this.f11648b + Application.s("ﱶ") + this.f11649c + Application.s("ﱷ") + this.f11650d + Application.s("ﱸ") + this.f11651e + Application.s("ﱹ") + this.f11652f + Application.s("ﱺ") + this.f11653g + Application.s("ﱻ") + this.f11654h + Application.s("ﱼ") + this.f11655i + Application.s("ﱽ") + this.f11656j + Application.s("ﱾ") + this.f11657k + Application.s("ﱿ") + this.f11658l + Application.s("ﲀ") + this.f11659m + Application.s("ﲁ") + this.f11660n + Application.s("ﲂ");
    }
}
