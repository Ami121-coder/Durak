package io.appmetrica.analytics.impl;

import android.os.Process;

/* renamed from: io.appmetrica.analytics.impl.nb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0502nb implements Zk {
    @Override // io.appmetrica.analytics.impl.Zk
    public final boolean a(C0427kb c0427kb) {
        Integer num = c0427kb.f11561f;
        return num == null || num.intValue() != Process.myPid();
    }
}
