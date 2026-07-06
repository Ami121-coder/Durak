package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.y1;

/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends h implements j {

    /* renamed from: b, reason: collision with root package name */
    private final Lifecycle f5538b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.coroutines.d f5539c;

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle, kotlin.coroutines.d dVar) {
        kotlin.jvm.internal.p.i(lifecycle, "lifecycle");
        kotlin.jvm.internal.p.i(dVar, "coroutineContext");
        this.f5538b = lifecycle;
        this.f5539c = dVar;
        if (h().getCurrentState() == Lifecycle.State.DESTROYED) {
            y1.d(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }

    public kotlin.coroutines.d getCoroutineContext() {
        return this.f5539c;
    }

    public Lifecycle h() {
        return this.f5538b;
    }

    public final void i() {
        kotlinx.coroutines.i.d(this, a1.c().i0(), (CoroutineStart) null, new LifecycleCoroutineScopeImpl$register$1(this, null), 2, (Object) null);
    }

    @Override // androidx.lifecycle.j
    public void onStateChanged(n nVar, Lifecycle.Event event) {
        kotlin.jvm.internal.p.i(nVar, "source");
        kotlin.jvm.internal.p.i(event, "event");
        if (h().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            h().removeObserver(this);
            y1.d(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }
}
