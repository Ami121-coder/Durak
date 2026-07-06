package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements j {

    /* renamed from: b, reason: collision with root package name */
    private final String f5569b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f5570c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5571d;

    public SavedStateHandleController(String str, a0 a0Var) {
        kotlin.jvm.internal.p.i(str, "key");
        kotlin.jvm.internal.p.i(a0Var, "handle");
        this.f5569b = str;
        this.f5570c = a0Var;
    }

    public final void b(androidx.savedstate.a aVar, Lifecycle lifecycle) {
        kotlin.jvm.internal.p.i(aVar, "registry");
        kotlin.jvm.internal.p.i(lifecycle, "lifecycle");
        if (this.f5571d) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f5571d = true;
        lifecycle.addObserver(this);
        aVar.h(this.f5569b, this.f5570c.c());
    }

    public final a0 h() {
        return this.f5570c;
    }

    public final boolean i() {
        return this.f5571d;
    }

    @Override // androidx.lifecycle.j
    public void onStateChanged(n nVar, Lifecycle.Event event) {
        kotlin.jvm.internal.p.i(nVar, "source");
        kotlin.jvm.internal.p.i(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f5571d = false;
            nVar.getLifecycle().removeObserver(this);
        }
    }
}
