package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g0;
import androidx.savedstate.a;
import u0.a;

/* loaded from: classes.dex */
public abstract class SavedStateHandleSupport {
    public static final a.b a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final a.b f5572b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final a.b f5573c = new a();

    /* loaded from: classes.dex */
    public static final class a implements a.b {
        a() {
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements a.b {
        b() {
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements a.b {
        c() {
        }
    }

    private static final a0 a(i3.d dVar, k0 k0Var, String str, Bundle bundle) {
        SavedStateHandlesProvider d3 = d(dVar);
        b0 e4 = e(k0Var);
        a0 a0Var = (a0) e4.f().get(str);
        if (a0Var != null) {
            return a0Var;
        }
        a0 a3 = a0.f5584f.a(d3.b(str), bundle);
        e4.f().put(str, a3);
        return a3;
    }

    public static final a0 b(u0.a aVar) {
        kotlin.jvm.internal.p.i(aVar, "<this>");
        i3.d dVar = (i3.d) aVar.a(a);
        if (dVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        k0 k0Var = (k0) aVar.a(f5572b);
        if (k0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f5573c);
        String str = (String) aVar.a(g0.c.f5614c);
        if (str != null) {
            return a(dVar, k0Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    public static final void c(i3.d dVar) {
        kotlin.jvm.internal.p.i(dVar, "<this>");
        Lifecycle.State currentState = dVar.getLifecycle().getCurrentState();
        if (currentState != Lifecycle.State.INITIALIZED && currentState != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(dVar.getSavedStateRegistry(), (k0) dVar);
            dVar.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            dVar.getLifecycle().addObserver(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    public static final SavedStateHandlesProvider d(i3.d dVar) {
        kotlin.jvm.internal.p.i(dVar, "<this>");
        a.c c2 = dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        SavedStateHandlesProvider savedStateHandlesProvider = c2 instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) c2 : null;
        if (savedStateHandlesProvider != null) {
            return savedStateHandlesProvider;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final b0 e(k0 k0Var) {
        kotlin.jvm.internal.p.i(k0Var, "<this>");
        u0.c cVar = new u0.c();
        cVar.a(kotlin.jvm.internal.s.b(b0.class), new l7.l() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b0 invoke(u0.a aVar) {
                kotlin.jvm.internal.p.i(aVar, "$this$initializer");
                return new b0();
            }
        });
        return (b0) new g0(k0Var, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", b0.class);
    }
}
