package io.appmetrica.analytics.impl;

import android.os.Process;

/* loaded from: classes4.dex */
public final class Gd implements Zk {
    public final int a;

    public Gd(int i4) {
        this.a = i4;
    }

    @Override // io.appmetrica.analytics.impl.Zk
    public final boolean a(String str) {
        return this.a != Process.myPid();
    }
}
