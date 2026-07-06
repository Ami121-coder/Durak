package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.qd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0579qd extends Lambda implements l7.l {
    public final /* synthetic */ C0325gb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0579qd(C0325gb c0325gb) {
        super(1);
        this.a = c0325gb;
    }

    public final Object invoke(Object obj) {
        Yc yc = (Yc) ((Map.Entry) obj).getValue();
        return yc.f10852b.parse(this.a);
    }
}
