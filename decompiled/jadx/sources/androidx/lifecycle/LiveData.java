package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.util.Map;
import n.b;

/* loaded from: classes.dex */
public abstract class LiveData {

    /* renamed from: k, reason: collision with root package name */
    static final Object f5541k = new Object();
    final Object a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private n.b f5542b = new n.b();

    /* renamed from: c, reason: collision with root package name */
    int f5543c = 0;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5544d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f5545e;

    /* renamed from: f, reason: collision with root package name */
    volatile Object f5546f;

    /* renamed from: g, reason: collision with root package name */
    private int f5547g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5548h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5549i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f5550j;

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements j {

        /* renamed from: f, reason: collision with root package name */
        final n f5551f;

        LifecycleBoundObserver(n nVar, t tVar) {
            super(tVar);
            this.f5551f = nVar;
        }

        void h() {
            this.f5551f.getLifecycle().removeObserver(this);
        }

        boolean i(n nVar) {
            return this.f5551f == nVar;
        }

        boolean j() {
            return this.f5551f.getLifecycle().getCurrentState().b(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.j
        public void onStateChanged(n nVar, Lifecycle.Event event) {
            Lifecycle.State currentState = this.f5551f.getLifecycle().getCurrentState();
            if (currentState == Lifecycle.State.DESTROYED) {
                LiveData.this.m(this.f5555b);
                return;
            }
            Lifecycle.State state = null;
            while (state != currentState) {
                b(j());
                state = currentState;
                currentState = this.f5551f.getLifecycle().getCurrentState();
            }
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.a) {
                obj = LiveData.this.f5546f;
                LiveData.this.f5546f = LiveData.f5541k;
            }
            LiveData.this.n(obj);
        }
    }

    /* loaded from: classes.dex */
    private class b extends c {
        b(t tVar) {
            super(tVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean j() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class c {

        /* renamed from: b, reason: collision with root package name */
        final t f5555b;

        /* renamed from: c, reason: collision with root package name */
        boolean f5556c;

        /* renamed from: d, reason: collision with root package name */
        int f5557d = -1;

        c(t tVar) {
            this.f5555b = tVar;
        }

        void b(boolean z4) {
            if (z4 == this.f5556c) {
                return;
            }
            this.f5556c = z4;
            LiveData.this.c(z4 ? 1 : -1);
            if (this.f5556c) {
                LiveData.this.e(this);
            }
        }

        void h() {
        }

        boolean i(n nVar) {
            return false;
        }

        abstract boolean j();
    }

    public LiveData() {
        Object obj = f5541k;
        this.f5546f = obj;
        this.f5550j = new a();
        this.f5545e = obj;
        this.f5547g = -1;
    }

    static void b(String str) {
        if (m.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(c cVar) {
        if (cVar.f5556c) {
            if (!cVar.j()) {
                cVar.b(false);
                return;
            }
            int i4 = cVar.f5557d;
            int i5 = this.f5547g;
            if (i4 >= i5) {
                return;
            }
            cVar.f5557d = i5;
            cVar.f5555b.a(this.f5545e);
        }
    }

    void c(int i4) {
        int i5 = this.f5543c;
        this.f5543c = i4 + i5;
        if (this.f5544d) {
            return;
        }
        this.f5544d = true;
        while (true) {
            try {
                int i6 = this.f5543c;
                if (i5 == i6) {
                    this.f5544d = false;
                    return;
                }
                boolean z4 = i5 == 0 && i6 > 0;
                boolean z5 = i5 > 0 && i6 == 0;
                if (z4) {
                    j();
                } else if (z5) {
                    k();
                }
                i5 = i6;
            } catch (Throwable th) {
                this.f5544d = false;
                throw th;
            }
        }
    }

    void e(c cVar) {
        if (this.f5548h) {
            this.f5549i = true;
            return;
        }
        this.f5548h = true;
        do {
            this.f5549i = false;
            if (cVar != null) {
                d(cVar);
                cVar = null;
            } else {
                b.d d3 = this.f5542b.d();
                while (d3.hasNext()) {
                    d((c) ((Map.Entry) d3.next()).getValue());
                    if (this.f5549i) {
                        break;
                    }
                }
            }
        } while (this.f5549i);
        this.f5548h = false;
    }

    public Object f() {
        Object obj = this.f5545e;
        if (obj != f5541k) {
            return obj;
        }
        return null;
    }

    public boolean g() {
        return this.f5543c > 0;
    }

    public void h(n nVar, t tVar) {
        b("observe");
        if (nVar.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(nVar, tVar);
        c cVar = (c) this.f5542b.g(tVar, lifecycleBoundObserver);
        if (cVar != null && !cVar.i(nVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        nVar.getLifecycle().addObserver(lifecycleBoundObserver);
    }

    public void i(t tVar) {
        b("observeForever");
        b bVar = new b(tVar);
        c cVar = (c) this.f5542b.g(tVar, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        bVar.b(true);
    }

    protected void j() {
    }

    protected void k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(Object obj) {
        boolean z4;
        synchronized (this.a) {
            z4 = this.f5546f == f5541k;
            this.f5546f = obj;
        }
        if (z4) {
            m.c.g().c(this.f5550j);
        }
    }

    public void m(t tVar) {
        b("removeObserver");
        c cVar = (c) this.f5542b.h(tVar);
        if (cVar == null) {
            return;
        }
        cVar.h();
        cVar.b(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(Object obj) {
        b("setValue");
        this.f5547g++;
        this.f5545e = obj;
        e(null);
    }
}
