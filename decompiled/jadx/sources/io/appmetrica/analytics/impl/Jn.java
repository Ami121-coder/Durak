package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreutils.internal.toggle.ConjunctiveCompositeThreadSafeToggle;

/* loaded from: classes4.dex */
public final class Jn {
    public final F3 a;

    /* renamed from: b, reason: collision with root package name */
    public final Co f10264b;

    /* renamed from: c, reason: collision with root package name */
    public final ConjunctiveCompositeThreadSafeToggle f10265c;

    public Jn(Toggle toggle) {
        F3 f32 = new F3(C0526oa.k().y());
        this.a = f32;
        Co co = new Co();
        this.f10264b = co;
        this.f10265c = new ConjunctiveCompositeThreadSafeToggle(a7.r.m(new Toggle[]{f32, co, toggle == null ? new uo() : toggle}), Application.s("\uf824"));
    }
}
