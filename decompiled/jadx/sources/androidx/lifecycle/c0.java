package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.g0;
import java.lang.reflect.Constructor;
import java.util.List;

/* loaded from: classes.dex */
public final class c0 extends g0.d implements g0.b {
    private Application a;

    /* renamed from: b, reason: collision with root package name */
    private final g0.b f5595b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f5596c;

    /* renamed from: d, reason: collision with root package name */
    private Lifecycle f5597d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.savedstate.a f5598e;

    public c0(Application application, i3.d dVar, Bundle bundle) {
        kotlin.jvm.internal.p.i(dVar, "owner");
        this.f5598e = dVar.getSavedStateRegistry();
        this.f5597d = dVar.getLifecycle();
        this.f5596c = bundle;
        this.a = application;
        this.f5595b = application != null ? g0.a.f5609e.a(application) : new g0.a();
    }

    @Override // androidx.lifecycle.g0.b
    public f0 a(Class cls, u0.a aVar) {
        List list;
        Constructor c2;
        List list2;
        kotlin.jvm.internal.p.i(cls, "modelClass");
        kotlin.jvm.internal.p.i(aVar, "extras");
        String str = (String) aVar.a(g0.c.f5614c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (aVar.a(SavedStateHandleSupport.a) == null || aVar.a(SavedStateHandleSupport.f5572b) == null) {
            if (this.f5597d != null) {
                return d(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) aVar.a(g0.a.f5611g);
        boolean isAssignableFrom = a.class.isAssignableFrom(cls);
        if (!isAssignableFrom || application == null) {
            list = d0.f5599b;
            c2 = d0.c(cls, list);
        } else {
            list2 = d0.a;
            c2 = d0.c(cls, list2);
        }
        return c2 == null ? this.f5595b.a(cls, aVar) : (!isAssignableFrom || application == null) ? d0.d(cls, c2, SavedStateHandleSupport.b(aVar)) : d0.d(cls, c2, application, SavedStateHandleSupport.b(aVar));
    }

    @Override // androidx.lifecycle.g0.b
    public f0 b(Class cls) {
        kotlin.jvm.internal.p.i(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.g0.d
    public void c(f0 f0Var) {
        kotlin.jvm.internal.p.i(f0Var, "viewModel");
        if (this.f5597d != null) {
            androidx.savedstate.a aVar = this.f5598e;
            kotlin.jvm.internal.p.f(aVar);
            Lifecycle lifecycle = this.f5597d;
            kotlin.jvm.internal.p.f(lifecycle);
            LegacySavedStateHandleController.a(f0Var, aVar, lifecycle);
        }
    }

    public final f0 d(String str, Class cls) {
        List list;
        Constructor c2;
        f0 d3;
        Application application;
        List list2;
        kotlin.jvm.internal.p.i(str, "key");
        kotlin.jvm.internal.p.i(cls, "modelClass");
        Lifecycle lifecycle = this.f5597d;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = a.class.isAssignableFrom(cls);
        if (!isAssignableFrom || this.a == null) {
            list = d0.f5599b;
            c2 = d0.c(cls, list);
        } else {
            list2 = d0.a;
            c2 = d0.c(cls, list2);
        }
        if (c2 == null) {
            return this.a != null ? this.f5595b.b(cls) : g0.c.a.a().b(cls);
        }
        androidx.savedstate.a aVar = this.f5598e;
        kotlin.jvm.internal.p.f(aVar);
        SavedStateHandleController b2 = LegacySavedStateHandleController.b(aVar, lifecycle, str, this.f5596c);
        if (!isAssignableFrom || (application = this.a) == null) {
            d3 = d0.d(cls, c2, b2.h());
        } else {
            kotlin.jvm.internal.p.f(application);
            d3 = d0.d(cls, c2, application, b2.h());
        }
        d3.e("androidx.lifecycle.savedstate.vm.tag", b2);
        return d3;
    }
}
