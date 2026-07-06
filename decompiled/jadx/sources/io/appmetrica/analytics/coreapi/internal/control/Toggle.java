package io.appmetrica.analytics.coreapi.internal.control;

/* loaded from: classes4.dex */
public interface Toggle {
    boolean getActualState();

    void registerObserver(ToggleObserver toggleObserver, boolean z4);

    void removeObserver(ToggleObserver toggleObserver);
}
