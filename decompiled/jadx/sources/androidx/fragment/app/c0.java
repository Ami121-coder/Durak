package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c0 implements androidx.lifecycle.g, i3.d, k0 {

    /* renamed from: b, reason: collision with root package name */
    private final Fragment f5449b;

    /* renamed from: c, reason: collision with root package name */
    private final j0 f5450c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.lifecycle.p f5451d = null;

    /* renamed from: e, reason: collision with root package name */
    private i3.c f5452e = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(Fragment fragment, j0 j0Var) {
        this.f5449b = fragment;
        this.f5450c = j0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Lifecycle.Event event) {
        this.f5451d.e(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f5451d == null) {
            this.f5451d = new androidx.lifecycle.p(this);
            i3.c a = i3.c.a(this);
            this.f5452e = a;
            a.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f5451d != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Bundle bundle) {
        this.f5452e.d(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Bundle bundle) {
        this.f5452e.e(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Lifecycle.State state) {
        this.f5451d.j(state);
    }

    @Override // androidx.lifecycle.g
    public u0.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f5449b.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        u0.d dVar = new u0.d();
        if (application != null) {
            dVar.c(g0.a.f5611g, application);
        }
        dVar.c(SavedStateHandleSupport.a, this.f5449b);
        dVar.c(SavedStateHandleSupport.f5572b, this);
        if (this.f5449b.getArguments() != null) {
            dVar.c(SavedStateHandleSupport.f5573c, this.f5449b.getArguments());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.n
    public Lifecycle getLifecycle() {
        b();
        return this.f5451d;
    }

    @Override // i3.d
    public androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f5452e.b();
    }

    @Override // androidx.lifecycle.k0
    public j0 getViewModelStore() {
        b();
        return this.f5450c;
    }
}
