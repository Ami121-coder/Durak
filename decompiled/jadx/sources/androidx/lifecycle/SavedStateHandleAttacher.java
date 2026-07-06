package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements j {

    /* renamed from: b, reason: collision with root package name */
    private final SavedStateHandlesProvider f5568b;

    public SavedStateHandleAttacher(SavedStateHandlesProvider savedStateHandlesProvider) {
        kotlin.jvm.internal.p.i(savedStateHandlesProvider, "provider");
        this.f5568b = savedStateHandlesProvider;
    }

    @Override // androidx.lifecycle.j
    public void onStateChanged(n nVar, Lifecycle.Event event) {
        kotlin.jvm.internal.p.i(nVar, "source");
        kotlin.jvm.internal.p.i(event, "event");
        if (event == Lifecycle.Event.ON_CREATE) {
            nVar.getLifecycle().removeObserver(this);
            this.f5568b.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
