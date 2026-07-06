package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0465m implements ActivityLifecycleListener {
    public final HashSet a = new HashSet();

    public C0465m(C0515o c0515o) {
        c0515o.registerListener(this, new ActivityEvent[0]);
    }

    public final void a(Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C0178aj) ((InterfaceC0440l) it.next())).a(activity);
        }
    }

    public final synchronized void a(InterfaceC0440l interfaceC0440l) {
        this.a.add(interfaceC0440l);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        C0215c4.l().f11002c.a().execute(new RunnableC0415k(this, activity));
    }
}
