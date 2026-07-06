package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class P2 implements InterfaceC0436kk {
    public final ArrayList a;

    /* renamed from: b, reason: collision with root package name */
    public Intent f10465b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f10466c;

    /* renamed from: d, reason: collision with root package name */
    public final H5 f10467d;

    /* renamed from: e, reason: collision with root package name */
    public final IHandlerExecutor f10468e;

    public P2(Context context, IHandlerExecutor iHandlerExecutor) {
        this(context, iHandlerExecutor, 0);
    }

    public P2(Context context, IHandlerExecutor iHandlerExecutor, int i4) {
        this.a = new ArrayList();
        this.f10465b = null;
        this.f10466c = context;
        this.f10468e = iHandlerExecutor;
        this.f10467d = G5.a(new C0667u2(new O2(this), iHandlerExecutor));
    }

    public final Intent a() {
        Intent intent;
        IntentFilter intentFilter = new IntentFilter(Application.s("\uf8f5"));
        H5 h5 = this.f10467d;
        Context context = this.f10466c;
        IHandlerExecutor iHandlerExecutor = this.f10468e;
        synchronized (h5) {
            intent = null;
            try {
                intent = context.registerReceiver(h5.a, intentFilter, null, iHandlerExecutor.getHandler());
                h5.f10173b = true;
            } catch (Throwable unused) {
            }
        }
        return intent;
    }

    public final synchronized Intent a(Consumer<Intent> consumer) {
        this.a.add(consumer);
        return this.f10465b;
    }

    public final void b() {
        this.f10465b = null;
        H5 h5 = this.f10467d;
        Context context = this.f10466c;
        synchronized (h5) {
            if (h5.f10173b) {
                try {
                    context.unregisterReceiver(h5.a);
                    h5.f10173b = false;
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final synchronized void onCreate() {
        Intent a = a();
        this.f10465b = a;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(a);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final synchronized void onDestroy() {
        this.f10465b = null;
        b();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(null);
        }
    }
}
