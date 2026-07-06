package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.savedstate.Recreator;
import i3.d;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import n.b;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    private static final b f8075g = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f8076b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f8077c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8078d;

    /* renamed from: e, reason: collision with root package name */
    private Recreator.b f8079e;
    private final n.b a = new n.b();

    /* renamed from: f, reason: collision with root package name */
    private boolean f8080f = true;

    /* renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0073a {
        void a(d dVar);
    }

    /* loaded from: classes.dex */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a aVar, n nVar, Lifecycle.Event event) {
        p.i(aVar, "this$0");
        p.i(nVar, "<anonymous parameter 0>");
        p.i(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            aVar.f8080f = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            aVar.f8080f = false;
        }
    }

    public final Bundle b(String str) {
        p.i(str, "key");
        if (!this.f8078d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f8077c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f8077c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f8077c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f8077c = null;
        }
        return bundle2;
    }

    public final c c(String str) {
        p.i(str, "key");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            p.h(entry, "components");
            String str2 = (String) entry.getKey();
            c cVar = (c) entry.getValue();
            if (p.e(str2, str)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(Lifecycle lifecycle) {
        p.i(lifecycle, "lifecycle");
        if (this.f8076b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.addObserver(new i3.b(this));
        this.f8076b = true;
    }

    public final void f(Bundle bundle) {
        if (!this.f8076b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f8078d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f8077c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f8078d = true;
    }

    public final void g(Bundle bundle) {
        p.i(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f8077c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        b.d d3 = this.a.d();
        p.h(d3, "this.components.iteratorWithAdditions()");
        while (d3.hasNext()) {
            Map.Entry entry = (Map.Entry) d3.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void h(String str, c cVar) {
        p.i(str, "key");
        p.i(cVar, "provider");
        if (((c) this.a.g(str, cVar)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void i(Class cls) {
        p.i(cls, "clazz");
        if (!this.f8080f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        Recreator.b bVar = this.f8079e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.f8079e = bVar;
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.b bVar2 = this.f8079e;
            if (bVar2 != null) {
                String name = cls.getName();
                p.h(name, "clazz.name");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e4) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e4);
        }
    }
}
