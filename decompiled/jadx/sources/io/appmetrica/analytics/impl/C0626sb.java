package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.sb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0626sb extends InterruptionSafeThread {
    public final /* synthetic */ C0651tb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0626sb(C0651tb c0651tb, String str) {
        super(str);
        this.a = c0651tb;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        HashMap hashMap;
        synchronized (this.a.a) {
            C0651tb.a(this.a);
            this.a.f11972e = true;
            this.a.a.notifyAll();
        }
        while (isRunning()) {
            synchronized (this) {
                if (this.a.f11969b.size() == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                hashMap = new HashMap(this.a.f11969b);
                this.a.f11969b.clear();
            }
            if (hashMap.size() > 0) {
                C0651tb.a(this.a, hashMap);
                hashMap.clear();
            }
        }
    }
}
