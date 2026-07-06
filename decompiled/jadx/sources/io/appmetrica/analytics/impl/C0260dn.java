package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.HashMap;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.dn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0260dn extends Lambda implements l7.a {
    public final /* synthetic */ C0285en a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0260dn(C0285en c0285en) {
        super(0);
        this.a = c0285en;
    }

    public final Object invoke() {
        HashMap hashMap = new HashMap();
        C0285en c0285en = this.a;
        String a = c0285en.a.a();
        if (a != null) {
        }
        String a3 = c0285en.f11236b.a();
        if (a3 != null) {
            hashMap.put(Application.s("ﭣ"), a3);
        }
        return hashMap;
    }
}
