package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* loaded from: classes4.dex */
public final class Dc {
    public final Wm a;

    /* renamed from: b, reason: collision with root package name */
    public final Wm f10066b;

    /* renamed from: c, reason: collision with root package name */
    public final C0495n4 f10067c;

    /* renamed from: d, reason: collision with root package name */
    public final PublicLogger f10068d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10069e;

    public Dc(C0495n4 c0495n4, Wm wm, Wm wm2, String str, PublicLogger publicLogger) {
        this.f10067c = c0495n4;
        this.a = wm;
        this.f10066b = wm2;
        this.f10069e = str;
        this.f10068d = publicLogger;
    }

    public Dc(String str, PublicLogger publicLogger) {
        this(new C0495n4(30), new Wm(50, str.concat(Application.s("\uf732")), publicLogger), new Wm(4000, str.concat(Application.s("\uf733")), publicLogger), str, publicLogger);
    }
}
