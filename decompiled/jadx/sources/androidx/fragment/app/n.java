package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n {
    private final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final FragmentManager f5469b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(FragmentManager fragmentManager) {
        this.f5469b = fragmentManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment, Bundle bundle, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().a(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Fragment fragment, boolean z4) {
        this.f5469b.v0().f();
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().b(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Fragment fragment, Bundle bundle, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().c(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Fragment fragment, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().d(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Fragment fragment, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().e(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Fragment fragment, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().f(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Fragment fragment, boolean z4) {
        this.f5469b.v0().f();
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().g(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Fragment fragment, Bundle bundle, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().h(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Fragment fragment, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().i(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Fragment fragment, Bundle bundle, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().j(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Fragment fragment, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().k(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Fragment fragment, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().l(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Fragment fragment, View view, Bundle bundle, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().m(fragment, view, bundle, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(Fragment fragment, boolean z4) {
        Fragment y02 = this.f5469b.y0();
        if (y02 != null) {
            y02.getParentFragmentManager().x0().n(fragment, true);
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.b0.a(it.next());
            if (!z4) {
                throw null;
            }
            throw null;
        }
    }
}
