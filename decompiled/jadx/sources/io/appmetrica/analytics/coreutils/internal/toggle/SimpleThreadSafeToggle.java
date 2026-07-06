package io.appmetrica.analytics.coreutils.internal.toggle;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.control.ToggleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public abstract class SimpleThreadSafeToggle implements Toggle {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9800b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f9801c;

    public SimpleThreadSafeToggle(boolean z4, String str) {
        this.a = str;
        this.f9800b = z4;
        this.f9801c = new ArrayList();
    }

    public /* synthetic */ SimpleThreadSafeToggle(boolean z4, String str, int i4, i iVar) {
        this((i4 & 1) != 0 ? false : z4, str);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.Toggle
    public synchronized boolean getActualState() {
        return this.f9800b;
    }

    protected final String getTag() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.Toggle
    public synchronized void registerObserver(ToggleObserver toggleObserver, boolean z4) {
        this.f9801c.add(toggleObserver);
        if (z4) {
            toggleObserver.onStateChanged(getActualState());
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.Toggle
    public synchronized void removeObserver(ToggleObserver toggleObserver) {
        this.f9801c.remove(toggleObserver);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final synchronized void updateState(boolean z4) {
        if (z4 != getActualState()) {
            this.f9800b = z4;
            Iterator it = this.f9801c.iterator();
            while (it.hasNext()) {
                ((ToggleObserver) it.next()).onStateChanged(z4);
            }
        }
    }
}
