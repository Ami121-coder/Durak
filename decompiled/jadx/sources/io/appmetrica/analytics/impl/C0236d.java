package io.appmetrica.analytics.impl;

import android.os.Debug;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.appmetrica.analytics.impl.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0236d extends Thread {
    public final AtomicBoolean a = new AtomicBoolean(true);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0261e f11104b;

    public C0236d(C0261e c0261e) {
        this.f11104b = c0261e;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (!isInterrupted() && this.a.get()) {
            this.f11104b.f11157e.set(false);
            C0261e c0261e = this.f11104b;
            c0261e.f11155c.postAtFrontOfQueue(c0261e.f11158f);
            int i4 = this.f11104b.f11154b.get();
            while (i4 > 0) {
                try {
                    Thread.sleep(C0261e.f11152g);
                    if (this.f11104b.f11157e.get()) {
                        break;
                    } else {
                        i4--;
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
            if (i4 == 0 && !Debug.isDebuggerConnected()) {
                Iterator it = this.f11104b.a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0210c) it.next()).onAppNotResponding();
                }
            }
            while (!this.f11104b.f11157e.get()) {
                try {
                    Thread.sleep(C0261e.f11152g);
                } catch (InterruptedException unused2) {
                    return;
                }
            }
        }
    }
}
