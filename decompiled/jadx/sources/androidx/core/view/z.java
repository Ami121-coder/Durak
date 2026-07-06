package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class z {
    private final Runnable a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f4729b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Map f4730c = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        final Lifecycle a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.j f4731b;

        a(Lifecycle lifecycle, androidx.lifecycle.j jVar) {
            this.a = lifecycle;
            this.f4731b = jVar;
            lifecycle.addObserver(jVar);
        }

        void a() {
            this.a.removeObserver(this.f4731b);
            this.f4731b = null;
        }
    }

    public z(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(b0 b0Var, androidx.lifecycle.n nVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            l(b0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Lifecycle.State state, b0 b0Var, androidx.lifecycle.n nVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.e(state)) {
            c(b0Var);
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            l(b0Var);
        } else if (event == Lifecycle.Event.b(state)) {
            this.f4729b.remove(b0Var);
            this.a.run();
        }
    }

    public void c(b0 b0Var) {
        this.f4729b.add(b0Var);
        this.a.run();
    }

    public void d(final b0 b0Var, androidx.lifecycle.n nVar) {
        c(b0Var);
        Lifecycle lifecycle = nVar.getLifecycle();
        a aVar = (a) this.f4730c.remove(b0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f4730c.put(b0Var, new a(lifecycle, new androidx.lifecycle.j() { // from class: androidx.core.view.y
            @Override // androidx.lifecycle.j
            public final void onStateChanged(androidx.lifecycle.n nVar2, Lifecycle.Event event) {
                z.this.f(b0Var, nVar2, event);
            }
        }));
    }

    public void e(final b0 b0Var, androidx.lifecycle.n nVar, final Lifecycle.State state) {
        Lifecycle lifecycle = nVar.getLifecycle();
        a aVar = (a) this.f4730c.remove(b0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f4730c.put(b0Var, new a(lifecycle, new androidx.lifecycle.j() { // from class: androidx.core.view.x
            @Override // androidx.lifecycle.j
            public final void onStateChanged(androidx.lifecycle.n nVar2, Lifecycle.Event event) {
                z.this.g(state, b0Var, nVar2, event);
            }
        }));
    }

    public void h(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f4729b.iterator();
        while (it.hasNext()) {
            ((b0) it.next()).d(menu, menuInflater);
        }
    }

    public void i(Menu menu) {
        Iterator it = this.f4729b.iterator();
        while (it.hasNext()) {
            ((b0) it.next()).a(menu);
        }
    }

    public boolean j(MenuItem menuItem) {
        Iterator it = this.f4729b.iterator();
        while (it.hasNext()) {
            if (((b0) it.next()).c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void k(Menu menu) {
        Iterator it = this.f4729b.iterator();
        while (it.hasNext()) {
            ((b0) it.next()).b(menu);
        }
    }

    public void l(b0 b0Var) {
        this.f4729b.remove(b0Var);
        a aVar = (a) this.f4730c.remove(b0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.a.run();
    }
}
