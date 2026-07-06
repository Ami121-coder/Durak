package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateObserver;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: io.appmetrica.analytics.impl.h2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0342h2 implements InterfaceC0436kk, ApplicationStateProvider {
    public final HashSet a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f11345b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public volatile ApplicationState f11346c = ApplicationState.UNKNOWN;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f11347d = new CopyOnWriteArraySet();

    public final void a() {
        ApplicationState applicationState = ApplicationState.UNKNOWN;
        if (!this.a.isEmpty()) {
            applicationState = ApplicationState.VISIBLE;
        } else if (!this.f11345b.isEmpty()) {
            applicationState = ApplicationState.BACKGROUND;
        }
        if (this.f11346c != applicationState) {
            this.f11346c = applicationState;
            Iterator it = this.f11347d.iterator();
            while (it.hasNext()) {
                ((ApplicationStateObserver) it.next()).onApplicationStateChanged(this.f11346c);
            }
        }
    }

    public final void a(int i4) {
        this.a.remove(Integer.valueOf(i4));
        a();
    }

    public final void b(int i4) {
        this.f11345b.add(Integer.valueOf(i4));
        this.a.remove(Integer.valueOf(i4));
        a();
    }

    public final void c(int i4) {
        this.a.add(Integer.valueOf(i4));
        this.f11345b.remove(Integer.valueOf(i4));
        a();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider
    public final ApplicationState getCurrentState() {
        return this.f11346c;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final void onCreate() {
        a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final void onDestroy() {
        if (this.f11346c == ApplicationState.VISIBLE) {
            this.f11346c = ApplicationState.BACKGROUND;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider
    public final ApplicationState registerStickyObserver(ApplicationStateObserver applicationStateObserver) {
        if (applicationStateObserver != null) {
            this.f11347d.add(applicationStateObserver);
        }
        return this.f11346c;
    }
}
