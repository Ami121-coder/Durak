package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.x1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0741x1 implements Runnable {
    public final /* synthetic */ Context a;

    public RunnableC0741x1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pj pj = AbstractC0510nj.a;
        Context context = this.a;
        synchronized (pj) {
            try {
                if (pj.f10474b == null) {
                    pj.f10474b = AbstractC0484mi.a.a(context, Application.s("ﷇ"));
                    Iterator it = pj.a.iterator();
                    while (it.hasNext()) {
                        ((Ra) it.next()).a(pj.f10474b);
                    }
                    pj.a.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
