package s3;

import a4.o;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import z3.p;
import z3.q;
import z3.t;

/* loaded from: classes.dex */
public class k implements Runnable {

    /* renamed from: u, reason: collision with root package name */
    static final String f13603u = androidx.work.k.f("WorkerWrapper");

    /* renamed from: b, reason: collision with root package name */
    Context f13604b;

    /* renamed from: c, reason: collision with root package name */
    private String f13605c;

    /* renamed from: d, reason: collision with root package name */
    private List f13606d;

    /* renamed from: e, reason: collision with root package name */
    private WorkerParameters.a f13607e;

    /* renamed from: f, reason: collision with root package name */
    p f13608f;

    /* renamed from: g, reason: collision with root package name */
    ListenableWorker f13609g;

    /* renamed from: h, reason: collision with root package name */
    b4.a f13610h;

    /* renamed from: j, reason: collision with root package name */
    private androidx.work.a f13612j;

    /* renamed from: k, reason: collision with root package name */
    private y3.a f13613k;

    /* renamed from: l, reason: collision with root package name */
    private WorkDatabase f13614l;

    /* renamed from: m, reason: collision with root package name */
    private q f13615m;

    /* renamed from: n, reason: collision with root package name */
    private z3.b f13616n;

    /* renamed from: o, reason: collision with root package name */
    private t f13617o;

    /* renamed from: p, reason: collision with root package name */
    private List f13618p;

    /* renamed from: q, reason: collision with root package name */
    private String f13619q;

    /* renamed from: t, reason: collision with root package name */
    private volatile boolean f13622t;

    /* renamed from: i, reason: collision with root package name */
    ListenableWorker.a f13611i = ListenableWorker.a.a();

    /* renamed from: r, reason: collision with root package name */
    androidx.work.impl.utils.futures.a f13620r = androidx.work.impl.utils.futures.a.s();

    /* renamed from: s, reason: collision with root package name */
    ListenableFuture f13621s = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f13623b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.a f13624c;

        a(ListenableFuture listenableFuture, androidx.work.impl.utils.futures.a aVar) {
            this.f13623b = listenableFuture;
            this.f13624c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f13623b.get();
                androidx.work.k.c().a(k.f13603u, String.format("Starting work for %s", k.this.f13608f.f15027c), new Throwable[0]);
                k kVar = k.this;
                kVar.f13621s = kVar.f13609g.startWork();
                this.f13624c.q(k.this.f13621s);
            } catch (Throwable th) {
                this.f13624c.p(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.a f13626b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f13627c;

        b(androidx.work.impl.utils.futures.a aVar, String str) {
            this.f13626b = aVar;
            this.f13627c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.f13626b.get();
                    if (aVar == null) {
                        androidx.work.k.c().b(k.f13603u, String.format("%s returned a null result. Treating it as a failure.", k.this.f13608f.f15027c), new Throwable[0]);
                    } else {
                        androidx.work.k.c().a(k.f13603u, String.format("%s returned a %s result.", k.this.f13608f.f15027c, aVar), new Throwable[0]);
                        k.this.f13611i = aVar;
                    }
                } catch (InterruptedException e4) {
                    e = e4;
                    androidx.work.k.c().b(k.f13603u, String.format("%s failed because it threw an exception/error", this.f13627c), e);
                } catch (CancellationException e5) {
                    androidx.work.k.c().d(k.f13603u, String.format("%s was cancelled", this.f13627c), e5);
                } catch (ExecutionException e6) {
                    e = e6;
                    androidx.work.k.c().b(k.f13603u, String.format("%s failed because it threw an exception/error", this.f13627c), e);
                }
                k.this.f();
            } catch (Throwable th) {
                k.this.f();
                throw th;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        Context a;

        /* renamed from: b, reason: collision with root package name */
        ListenableWorker f13629b;

        /* renamed from: c, reason: collision with root package name */
        y3.a f13630c;

        /* renamed from: d, reason: collision with root package name */
        b4.a f13631d;

        /* renamed from: e, reason: collision with root package name */
        androidx.work.a f13632e;

        /* renamed from: f, reason: collision with root package name */
        WorkDatabase f13633f;

        /* renamed from: g, reason: collision with root package name */
        String f13634g;

        /* renamed from: h, reason: collision with root package name */
        List f13635h;

        /* renamed from: i, reason: collision with root package name */
        WorkerParameters.a f13636i = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, b4.a aVar2, y3.a aVar3, WorkDatabase workDatabase, String str) {
            this.a = context.getApplicationContext();
            this.f13631d = aVar2;
            this.f13630c = aVar3;
            this.f13632e = aVar;
            this.f13633f = workDatabase;
            this.f13634g = str;
        }

        public k a() {
            return new k(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f13636i = aVar;
            }
            return this;
        }

        public c c(List list) {
            this.f13635h = list;
            return this;
        }
    }

    k(c cVar) {
        this.f13604b = cVar.a;
        this.f13610h = cVar.f13631d;
        this.f13613k = cVar.f13630c;
        this.f13605c = cVar.f13634g;
        this.f13606d = cVar.f13635h;
        this.f13607e = cVar.f13636i;
        this.f13609g = cVar.f13629b;
        this.f13612j = cVar.f13632e;
        WorkDatabase workDatabase = cVar.f13633f;
        this.f13614l = workDatabase;
        this.f13615m = workDatabase.B();
        this.f13616n = this.f13614l.t();
        this.f13617o = this.f13614l.C();
    }

    private String a(List list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f13605c);
        sb.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z4 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z4) {
                z4 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    private void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            androidx.work.k.c().d(f13603u, String.format("Worker result SUCCESS for %s", this.f13619q), new Throwable[0]);
            if (this.f13608f.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            androidx.work.k.c().d(f13603u, String.format("Worker result RETRY for %s", this.f13619q), new Throwable[0]);
            g();
            return;
        }
        androidx.work.k.c().d(f13603u, String.format("Worker result FAILURE for %s", this.f13619q), new Throwable[0]);
        if (this.f13608f.d()) {
            h();
        } else {
            l();
        }
    }

    private void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f13615m.f(str2) != WorkInfo$State.CANCELLED) {
                this.f13615m.b(WorkInfo$State.FAILED, str2);
            }
            linkedList.addAll(this.f13616n.a(str2));
        }
    }

    private void g() {
        this.f13614l.c();
        try {
            this.f13615m.b(WorkInfo$State.ENQUEUED, this.f13605c);
            this.f13615m.u(this.f13605c, System.currentTimeMillis());
            this.f13615m.l(this.f13605c, -1L);
            this.f13614l.r();
        } finally {
            this.f13614l.g();
            i(true);
        }
    }

    private void h() {
        this.f13614l.c();
        try {
            this.f13615m.u(this.f13605c, System.currentTimeMillis());
            this.f13615m.b(WorkInfo$State.ENQUEUED, this.f13605c);
            this.f13615m.s(this.f13605c);
            this.f13615m.l(this.f13605c, -1L);
            this.f13614l.r();
        } finally {
            this.f13614l.g();
            i(false);
        }
    }

    private void i(boolean z4) {
        ListenableWorker listenableWorker;
        this.f13614l.c();
        try {
            if (!this.f13614l.B().r()) {
                a4.g.a(this.f13604b, RescheduleReceiver.class, false);
            }
            if (z4) {
                this.f13615m.b(WorkInfo$State.ENQUEUED, this.f13605c);
                this.f13615m.l(this.f13605c, -1L);
            }
            if (this.f13608f != null && (listenableWorker = this.f13609g) != null && listenableWorker.isRunInForeground()) {
                this.f13613k.a(this.f13605c);
            }
            this.f13614l.r();
            this.f13614l.g();
            this.f13620r.o(Boolean.valueOf(z4));
        } catch (Throwable th) {
            this.f13614l.g();
            throw th;
        }
    }

    private void j() {
        WorkInfo$State f4 = this.f13615m.f(this.f13605c);
        if (f4 == WorkInfo$State.RUNNING) {
            androidx.work.k.c().a(f13603u, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f13605c), new Throwable[0]);
            i(true);
        } else {
            androidx.work.k.c().a(f13603u, String.format("Status for %s is %s; not doing any work", this.f13605c, f4), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.d b2;
        if (n()) {
            return;
        }
        this.f13614l.c();
        try {
            p g4 = this.f13615m.g(this.f13605c);
            this.f13608f = g4;
            if (g4 == null) {
                androidx.work.k.c().b(f13603u, String.format("Didn't find WorkSpec for id %s", this.f13605c), new Throwable[0]);
                i(false);
                this.f13614l.r();
                return;
            }
            if (g4.f15026b != WorkInfo$State.ENQUEUED) {
                j();
                this.f13614l.r();
                androidx.work.k.c().a(f13603u, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f13608f.f15027c), new Throwable[0]);
                return;
            }
            if (g4.d() || this.f13608f.c()) {
                long currentTimeMillis = System.currentTimeMillis();
                p pVar = this.f13608f;
                if (pVar.f15038n != 0 && currentTimeMillis < pVar.a()) {
                    androidx.work.k.c().a(f13603u, String.format("Delaying execution for %s because it is being executed before schedule.", this.f13608f.f15027c), new Throwable[0]);
                    i(true);
                    this.f13614l.r();
                    return;
                }
            }
            this.f13614l.r();
            this.f13614l.g();
            if (this.f13608f.d()) {
                b2 = this.f13608f.f15029e;
            } else {
                androidx.work.h b5 = this.f13612j.f().b(this.f13608f.f15028d);
                if (b5 == null) {
                    androidx.work.k.c().b(f13603u, String.format("Could not create Input Merger %s", this.f13608f.f15028d), new Throwable[0]);
                    l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f13608f.f15029e);
                    arrayList.addAll(this.f13615m.i(this.f13605c));
                    b2 = b5.b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f13605c), b2, this.f13618p, this.f13607e, this.f13608f.f15035k, this.f13612j.e(), this.f13610h, this.f13612j.m(), new a4.q(this.f13614l, this.f13610h), new a4.p(this.f13614l, this.f13613k, this.f13610h));
            if (this.f13609g == null) {
                this.f13609g = this.f13612j.m().b(this.f13604b, this.f13608f.f15027c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f13609g;
            if (listenableWorker == null) {
                androidx.work.k.c().b(f13603u, String.format("Could not create Worker %s", this.f13608f.f15027c), new Throwable[0]);
                l();
                return;
            }
            if (listenableWorker.isUsed()) {
                androidx.work.k.c().b(f13603u, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f13608f.f15027c), new Throwable[0]);
                l();
                return;
            }
            this.f13609g.setUsed();
            if (!o()) {
                j();
                return;
            }
            if (n()) {
                return;
            }
            androidx.work.impl.utils.futures.a s4 = androidx.work.impl.utils.futures.a.s();
            o oVar = new o(this.f13604b, this.f13608f, this.f13609g, workerParameters.b(), this.f13610h);
            this.f13610h.a().execute(oVar);
            ListenableFuture a3 = oVar.a();
            a3.addListener(new a(a3, s4), this.f13610h.a());
            s4.addListener(new b(s4, this.f13619q), this.f13610h.c());
        } finally {
            this.f13614l.g();
        }
    }

    private void m() {
        this.f13614l.c();
        try {
            this.f13615m.b(WorkInfo$State.SUCCEEDED, this.f13605c);
            this.f13615m.o(this.f13605c, ((ListenableWorker.a.c) this.f13611i).e());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.f13616n.a(this.f13605c)) {
                if (this.f13615m.f(str) == WorkInfo$State.BLOCKED && this.f13616n.b(str)) {
                    androidx.work.k.c().d(f13603u, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f13615m.b(WorkInfo$State.ENQUEUED, str);
                    this.f13615m.u(str, currentTimeMillis);
                }
            }
            this.f13614l.r();
            this.f13614l.g();
            i(false);
        } catch (Throwable th) {
            this.f13614l.g();
            i(false);
            throw th;
        }
    }

    private boolean n() {
        if (!this.f13622t) {
            return false;
        }
        androidx.work.k.c().a(f13603u, String.format("Work interrupted for %s", this.f13619q), new Throwable[0]);
        if (this.f13615m.f(this.f13605c) == null) {
            i(false);
        } else {
            i(!r1.a());
        }
        return true;
    }

    private boolean o() {
        boolean z4;
        this.f13614l.c();
        try {
            if (this.f13615m.f(this.f13605c) == WorkInfo$State.ENQUEUED) {
                this.f13615m.b(WorkInfo$State.RUNNING, this.f13605c);
                this.f13615m.t(this.f13605c);
                z4 = true;
            } else {
                z4 = false;
            }
            this.f13614l.r();
            this.f13614l.g();
            return z4;
        } catch (Throwable th) {
            this.f13614l.g();
            throw th;
        }
    }

    public ListenableFuture b() {
        return this.f13620r;
    }

    public void d() {
        boolean z4;
        this.f13622t = true;
        n();
        ListenableFuture listenableFuture = this.f13621s;
        if (listenableFuture != null) {
            z4 = listenableFuture.isDone();
            this.f13621s.cancel(true);
        } else {
            z4 = false;
        }
        ListenableWorker listenableWorker = this.f13609g;
        if (listenableWorker == null || z4) {
            androidx.work.k.c().a(f13603u, String.format("WorkSpec %s is already done. Not interrupting.", this.f13608f), new Throwable[0]);
        } else {
            listenableWorker.stop();
        }
    }

    void f() {
        if (!n()) {
            this.f13614l.c();
            try {
                WorkInfo$State f4 = this.f13615m.f(this.f13605c);
                this.f13614l.A().a(this.f13605c);
                if (f4 == null) {
                    i(false);
                } else if (f4 == WorkInfo$State.RUNNING) {
                    c(this.f13611i);
                } else if (!f4.a()) {
                    g();
                }
                this.f13614l.r();
                this.f13614l.g();
            } catch (Throwable th) {
                this.f13614l.g();
                throw th;
            }
        }
        List list = this.f13606d;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((e) it.next()).c(this.f13605c);
            }
            f.b(this.f13612j, this.f13614l, this.f13606d);
        }
    }

    void l() {
        this.f13614l.c();
        try {
            e(this.f13605c);
            this.f13615m.o(this.f13605c, ((ListenableWorker.a.C0079a) this.f13611i).e());
            this.f13614l.r();
        } finally {
            this.f13614l.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List b2 = this.f13617o.b(this.f13605c);
        this.f13618p = b2;
        this.f13619q = a(b2);
        k();
    }
}
