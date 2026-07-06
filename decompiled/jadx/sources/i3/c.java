package i3;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f9481d = new a(null);
    private final d a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.savedstate.a f9482b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9483c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final c a(d dVar) {
            p.i(dVar, "owner");
            return new c(dVar, null);
        }
    }

    private c(d dVar) {
        this.a = dVar;
        this.f9482b = new androidx.savedstate.a();
    }

    public /* synthetic */ c(d dVar, i iVar) {
        this(dVar);
    }

    public static final c a(d dVar) {
        return f9481d.a(dVar);
    }

    public final androidx.savedstate.a b() {
        return this.f9482b;
    }

    public final void c() {
        Lifecycle lifecycle = this.a.getLifecycle();
        if (lifecycle.getCurrentState() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.addObserver(new Recreator(this.a));
        this.f9482b.e(lifecycle);
        this.f9483c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.f9483c) {
            c();
        }
        Lifecycle lifecycle = this.a.getLifecycle();
        if (!lifecycle.getCurrentState().b(Lifecycle.State.STARTED)) {
            this.f9482b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.getCurrentState()).toString());
    }

    public final void e(Bundle bundle) {
        p.i(bundle, "outBundle");
        this.f9482b.g(bundle);
    }
}
