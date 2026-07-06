package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.cc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0223cc extends Lambda implements l7.a {
    public final /* synthetic */ C0249dc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0223cc(C0249dc c0249dc) {
        super(0);
        this.a = c0249dc;
    }

    public final Object invoke() {
        InterfaceC0702vc ke;
        C0249dc c0249dc = this.a;
        C0727wc c0727wc = c0249dc.f11134f;
        InterfaceC0624s9 interfaceC0624s9 = c0249dc.f11130b;
        Pg pg = c0249dc.a;
        C0545p4 c0545p4 = c0249dc.f11131c;
        Ve ve = c0249dc.f11132d;
        c0727wc.getClass();
        if (FrameworkDetector.isNative()) {
            N9 i4 = C0526oa.I.i();
            Bundle applicationMetaData = i4.f10400d.getApplicationMetaData(i4.a);
            if (TextUtils.isEmpty(applicationMetaData != null ? applicationMetaData.getString(Application.s("כֿ")) : null)) {
                ke = new Qd();
                return ke.a();
            }
        }
        ke = new Ke(interfaceC0624s9, pg, c0545p4, ve);
        return ke.a();
    }
}
