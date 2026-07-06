package y0;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import v0.o;

/* loaded from: classes.dex */
public final class m {
    private final d a;

    /* renamed from: b, reason: collision with root package name */
    private final j f14595b;

    /* renamed from: c, reason: collision with root package name */
    private final b f14596c;

    /* renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet f14597d;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque f14598e;

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque f14599f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f14600g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f14601h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14602i;

    /* loaded from: classes.dex */
    public interface a {
        void invoke(Object obj);
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(Object obj, v0.o oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        public final Object a;

        /* renamed from: b, reason: collision with root package name */
        private o.b f14603b = new o.b();

        /* renamed from: c, reason: collision with root package name */
        private boolean f14604c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f14605d;

        public c(Object obj) {
            this.a = obj;
        }

        public void a(int i4, a aVar) {
            if (this.f14605d) {
                return;
            }
            if (i4 != -1) {
                this.f14603b.a(i4);
            }
            this.f14604c = true;
            aVar.invoke(this.a);
        }

        public void b(b bVar) {
            if (this.f14605d || !this.f14604c) {
                return;
            }
            v0.o e4 = this.f14603b.e();
            this.f14603b = new o.b();
            this.f14604c = false;
            bVar.a(this.a, e4);
        }

        public void c(b bVar) {
            this.f14605d = true;
            if (this.f14604c) {
                this.f14604c = false;
                bVar.a(this.a, this.f14603b.e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.a.equals(((c) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public m(Looper looper, d dVar, b bVar) {
        this(new CopyOnWriteArraySet(), looper, dVar, bVar, true);
    }

    private m(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, d dVar, b bVar, boolean z4) {
        this.a = dVar;
        this.f14597d = copyOnWriteArraySet;
        this.f14596c = bVar;
        this.f14600g = new Object();
        this.f14598e = new ArrayDeque();
        this.f14599f = new ArrayDeque();
        this.f14595b = dVar.a(looper, new k(this));
        this.f14602i = z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator it = this.f14597d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(this.f14596c);
            if (this.f14595b.b(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(CopyOnWriteArraySet copyOnWriteArraySet, int i4, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i4, aVar);
        }
    }

    private void m() {
        if (this.f14602i) {
            y0.a.g(Thread.currentThread() == this.f14595b.getLooper().getThread());
        }
    }

    public void c(Object obj) {
        y0.a.e(obj);
        synchronized (this.f14600g) {
            try {
                if (this.f14601h) {
                    return;
                }
                this.f14597d.add(new c(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public m d(Looper looper, d dVar, b bVar) {
        return new m(this.f14597d, looper, dVar, bVar, this.f14602i);
    }

    public m e(Looper looper, b bVar) {
        return d(looper, this.a, bVar);
    }

    public void f() {
        m();
        if (this.f14599f.isEmpty()) {
            return;
        }
        if (!this.f14595b.b(1)) {
            j jVar = this.f14595b;
            jVar.g(jVar.a(1));
        }
        boolean isEmpty = this.f14598e.isEmpty();
        this.f14598e.addAll(this.f14599f);
        this.f14599f.clear();
        if (isEmpty) {
            while (!this.f14598e.isEmpty()) {
                ((Runnable) this.f14598e.peekFirst()).run();
                this.f14598e.removeFirst();
            }
        }
    }

    public void i(int i4, a aVar) {
        m();
        this.f14599f.add(new l(new CopyOnWriteArraySet(this.f14597d), i4, aVar));
    }

    public void j() {
        m();
        synchronized (this.f14600g) {
            this.f14601h = true;
        }
        Iterator it = this.f14597d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).c(this.f14596c);
        }
        this.f14597d.clear();
    }

    public void k(Object obj) {
        m();
        Iterator it = this.f14597d.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.a.equals(obj)) {
                cVar.c(this.f14596c);
                this.f14597d.remove(cVar);
            }
        }
    }

    public void l(int i4, a aVar) {
        i(i4, aVar);
        f();
    }
}
