package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;

/* renamed from: io.appmetrica.analytics.impl.nn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0514nn {
    public final InterfaceC0564pn a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0564pn f11735b;

    public C0514nn(Context context) {
        if (new SafePackageManager().hasSystemFeature(context, Application.s("ﲧ"))) {
            this.a = new M2(new C0487ml(context));
            this.f11735b = new M2(new Mc(context));
        } else {
            this.a = new Z7();
            this.f11735b = new Z7();
        }
    }
}
