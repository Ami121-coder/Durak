package io.appmetrica.analytics.impl;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.t0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractServiceC0640t0 extends Service {
    public M1 a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        M1 m12 = this.a;
        if (m12 == null) {
            kotlin.jvm.internal.p.w(Application.s("ﴎ"));
            m12 = null;
        }
        return m12.a(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        M1 m12 = this.a;
        if (m12 == null) {
            kotlin.jvm.internal.p.w(Application.s("ﴎ"));
            m12 = null;
        }
        m12.a(configuration);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (this.a == null) {
            this.a = new M1(this, new C0665u0(this));
        }
        M1 m12 = this.a;
        if (m12 == null) {
            kotlin.jvm.internal.p.w(Application.s("ﴎ"));
            m12 = null;
        }
        m12.b();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        M1 m12 = this.a;
        if (m12 == null) {
            kotlin.jvm.internal.p.w(Application.s("ﴎ"));
            m12 = null;
        }
        m12.c();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        M1 m12 = this.a;
        if (m12 == null) {
            kotlin.jvm.internal.p.w(Application.s("ﴎ"));
            m12 = null;
        }
        m12.b(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i4, int i5) {
        M1 m12 = this.a;
        if (m12 == null) {
            kotlin.jvm.internal.p.w(Application.s("ﴎ"));
            m12 = null;
        }
        return m12.a(intent, i4, i5);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        M1 m12 = this.a;
        if (m12 == null) {
            kotlin.jvm.internal.p.w(Application.s("ﴎ"));
            m12 = null;
        }
        return m12.c(intent);
    }
}
