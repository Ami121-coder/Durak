package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class T1 implements ActivityLifecycleListener {
    public final ArrayList a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public volatile C0797z7 f10573b = null;

    public final synchronized ArrayList a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.a);
        this.a.clear();
        return arrayList;
    }

    public final void a(C0797z7 c0797z7) {
        ArrayList a;
        synchronized (this) {
            this.f10573b = c0797z7;
            a = a();
        }
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0173ae) it.next()).consume(c0797z7);
        }
    }

    public final void b() {
        C0215c4.l().f11004e.registerListener(this, ActivityEvent.CREATED);
    }

    public final void c() {
        C0215c4.l().f11004e.unregisterListener(this, ActivityEvent.CREATED);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        Intent intent = (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, Application.s("諒"), Application.s("量"), new R1());
        String dataString = intent == null ? null : intent.getDataString();
        if (TextUtils.isEmpty(dataString)) {
            return;
        }
        S1 s12 = new S1(dataString);
        synchronized (this) {
            try {
                C0797z7 c0797z7 = this.f10573b;
                if (c0797z7 == null) {
                    this.a.add(s12);
                } else {
                    ((A9) C0215c4.l().f11002c.a()).f9925b.post(new Q1(s12, c0797z7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
