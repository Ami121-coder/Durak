package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import n.b;

/* loaded from: classes.dex */
public class p extends Lifecycle {

    /* renamed from: j, reason: collision with root package name */
    public static final a f5616j = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5617b;

    /* renamed from: c, reason: collision with root package name */
    private n.a f5618c;

    /* renamed from: d, reason: collision with root package name */
    private Lifecycle.State f5619d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference f5620e;

    /* renamed from: f, reason: collision with root package name */
    private int f5621f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5622g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5623h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f5624i;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
            this();
        }

        public final Lifecycle.State a(Lifecycle.State state, Lifecycle.State state2) {
            kotlin.jvm.internal.p.i(state, "state1");
            return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private Lifecycle.State a;

        /* renamed from: b, reason: collision with root package name */
        private j f5625b;

        public b(m mVar, Lifecycle.State state) {
            kotlin.jvm.internal.p.i(state, "initialState");
            kotlin.jvm.internal.p.f(mVar);
            this.f5625b = q.f(mVar);
            this.a = state;
        }

        public final void a(n nVar, Lifecycle.Event event) {
            kotlin.jvm.internal.p.i(event, "event");
            Lifecycle.State c2 = event.c();
            this.a = p.f5616j.a(this.a, c2);
            j jVar = this.f5625b;
            kotlin.jvm.internal.p.f(nVar);
            jVar.onStateChanged(nVar, event);
            this.a = c2;
        }

        public final Lifecycle.State b() {
            return this.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(n nVar) {
        this(nVar, true);
        kotlin.jvm.internal.p.i(nVar, "provider");
    }

    private p(n nVar, boolean z4) {
        this.f5617b = z4;
        this.f5618c = new n.a();
        this.f5619d = Lifecycle.State.INITIALIZED;
        this.f5624i = new ArrayList();
        this.f5620e = new WeakReference(nVar);
    }

    private final void a(n nVar) {
        Iterator descendingIterator = this.f5618c.descendingIterator();
        kotlin.jvm.internal.p.h(descendingIterator, "observerMap.descendingIterator()");
        while (descendingIterator.hasNext() && !this.f5623h) {
            Map.Entry entry = (Map.Entry) descendingIterator.next();
            kotlin.jvm.internal.p.h(entry, "next()");
            m mVar = (m) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f5619d) > 0 && !this.f5623h && this.f5618c.contains(mVar)) {
                Lifecycle.Event a3 = Lifecycle.Event.Companion.a(bVar.b());
                if (a3 == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                i(a3.c());
                bVar.a(nVar, a3);
                h();
            }
        }
    }

    private final Lifecycle.State b(m mVar) {
        b bVar;
        Map.Entry i4 = this.f5618c.i(mVar);
        Lifecycle.State state = null;
        Lifecycle.State b2 = (i4 == null || (bVar = (b) i4.getValue()) == null) ? null : bVar.b();
        if (!this.f5624i.isEmpty()) {
            state = (Lifecycle.State) this.f5624i.get(r0.size() - 1);
        }
        a aVar = f5616j;
        return aVar.a(aVar.a(this.f5619d, b2), state);
    }

    private final void c(String str) {
        if (!this.f5617b || m.c.g().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void d(n nVar) {
        b.d d3 = this.f5618c.d();
        kotlin.jvm.internal.p.h(d3, "observerMap.iteratorWithAdditions()");
        while (d3.hasNext() && !this.f5623h) {
            Map.Entry entry = (Map.Entry) d3.next();
            m mVar = (m) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f5619d) < 0 && !this.f5623h && this.f5618c.contains(mVar)) {
                i(bVar.b());
                Lifecycle.Event b2 = Lifecycle.Event.Companion.b(bVar.b());
                if (b2 == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(nVar, b2);
                h();
            }
        }
    }

    private final boolean f() {
        if (this.f5618c.size() == 0) {
            return true;
        }
        Map.Entry a3 = this.f5618c.a();
        kotlin.jvm.internal.p.f(a3);
        Lifecycle.State b2 = ((b) a3.getValue()).b();
        Map.Entry e4 = this.f5618c.e();
        kotlin.jvm.internal.p.f(e4);
        Lifecycle.State b5 = ((b) e4.getValue()).b();
        return b2 == b5 && this.f5619d == b5;
    }

    private final void g(Lifecycle.State state) {
        Lifecycle.State state2 = this.f5619d;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f5619d + " in component " + this.f5620e.get()).toString());
        }
        this.f5619d = state;
        if (this.f5622g || this.f5621f != 0) {
            this.f5623h = true;
            return;
        }
        this.f5622g = true;
        k();
        this.f5622g = false;
        if (this.f5619d == Lifecycle.State.DESTROYED) {
            this.f5618c = new n.a();
        }
    }

    private final void h() {
        this.f5624i.remove(r0.size() - 1);
    }

    private final void i(Lifecycle.State state) {
        this.f5624i.add(state);
    }

    private final void k() {
        n nVar = (n) this.f5620e.get();
        if (nVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!f()) {
            this.f5623h = false;
            Lifecycle.State state = this.f5619d;
            Map.Entry a3 = this.f5618c.a();
            kotlin.jvm.internal.p.f(a3);
            if (state.compareTo(((b) a3.getValue()).b()) < 0) {
                a(nVar);
            }
            Map.Entry e4 = this.f5618c.e();
            if (!this.f5623h && e4 != null && this.f5619d.compareTo(((b) e4.getValue()).b()) > 0) {
                d(nVar);
            }
        }
        this.f5623h = false;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void addObserver(m mVar) {
        n nVar;
        kotlin.jvm.internal.p.i(mVar, "observer");
        c("addObserver");
        Lifecycle.State state = this.f5619d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(mVar, state2);
        if (((b) this.f5618c.g(mVar, bVar)) == null && (nVar = (n) this.f5620e.get()) != null) {
            boolean z4 = this.f5621f != 0 || this.f5622g;
            Lifecycle.State b2 = b(mVar);
            this.f5621f++;
            while (bVar.b().compareTo(b2) < 0 && this.f5618c.contains(mVar)) {
                i(bVar.b());
                Lifecycle.Event b5 = Lifecycle.Event.Companion.b(bVar.b());
                if (b5 == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(nVar, b5);
                h();
                b2 = b(mVar);
            }
            if (!z4) {
                k();
            }
            this.f5621f--;
        }
    }

    public void e(Lifecycle.Event event) {
        kotlin.jvm.internal.p.i(event, "event");
        c("handleLifecycleEvent");
        g(event.c());
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State getCurrentState() {
        return this.f5619d;
    }

    public void j(Lifecycle.State state) {
        kotlin.jvm.internal.p.i(state, "state");
        c("setCurrentState");
        g(state);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void removeObserver(m mVar) {
        kotlin.jvm.internal.p.i(mVar, "observer");
        c("removeObserver");
        this.f5618c.h(mVar);
    }
}
