package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class AbstractFuture implements ListenableFuture {

    /* renamed from: e, reason: collision with root package name */
    static final boolean f8627e = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: f, reason: collision with root package name */
    private static final Logger f8628f = Logger.getLogger(AbstractFuture.class.getName());

    /* renamed from: g, reason: collision with root package name */
    static final b f8629g;

    /* renamed from: h, reason: collision with root package name */
    private static final Object f8630h;

    /* renamed from: b, reason: collision with root package name */
    volatile Object f8631b;

    /* renamed from: c, reason: collision with root package name */
    volatile d f8632c;

    /* renamed from: d, reason: collision with root package name */
    volatile h f8633d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Failure {

        /* renamed from: b, reason: collision with root package name */
        static final Failure f8634b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.futures.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });
        final Throwable a;

        Failure(Throwable th) {
            this.a = (Throwable) AbstractFuture.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class b {
        private b() {
        }

        abstract boolean a(AbstractFuture abstractFuture, d dVar, d dVar2);

        abstract boolean b(AbstractFuture abstractFuture, Object obj, Object obj2);

        abstract boolean c(AbstractFuture abstractFuture, h hVar, h hVar2);

        abstract void d(h hVar, h hVar2);

        abstract void e(h hVar, Thread thread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c, reason: collision with root package name */
        static final c f8635c;

        /* renamed from: d, reason: collision with root package name */
        static final c f8636d;
        final boolean a;

        /* renamed from: b, reason: collision with root package name */
        final Throwable f8637b;

        static {
            if (AbstractFuture.f8627e) {
                f8636d = null;
                f8635c = null;
            } else {
                f8636d = new c(false, null);
                f8635c = new c(true, null);
            }
        }

        c(boolean z4, Throwable th) {
            this.a = z4;
            this.f8637b = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: d, reason: collision with root package name */
        static final d f8638d = new d(null, null);
        final Runnable a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f8639b;

        /* renamed from: c, reason: collision with root package name */
        d f8640c;

        d(Runnable runnable, Executor executor) {
            this.a = runnable;
            this.f8639b = executor;
        }
    }

    /* loaded from: classes.dex */
    private static final class e extends b {
        final AtomicReferenceFieldUpdater a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f8641b;

        /* renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f8642c;

        /* renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f8643d;

        /* renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f8644e;

        e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.a = atomicReferenceFieldUpdater;
            this.f8641b = atomicReferenceFieldUpdater2;
            this.f8642c = atomicReferenceFieldUpdater3;
            this.f8643d = atomicReferenceFieldUpdater4;
            this.f8644e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            return androidx.concurrent.futures.a.a(this.f8643d, abstractFuture, dVar, dVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return androidx.concurrent.futures.a.a(this.f8644e, abstractFuture, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean c(AbstractFuture abstractFuture, h hVar, h hVar2) {
            return androidx.concurrent.futures.a.a(this.f8642c, abstractFuture, hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void d(h hVar, h hVar2) {
            this.f8641b.lazySet(hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void e(h hVar, Thread thread) {
            this.a.lazySet(hVar, thread);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class f implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final AbstractFuture f8645b;

        /* renamed from: c, reason: collision with root package name */
        final ListenableFuture f8646c;

        f(AbstractFuture abstractFuture, ListenableFuture listenableFuture) {
            this.f8645b = abstractFuture;
            this.f8646c = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8645b.f8631b != this) {
                return;
            }
            if (AbstractFuture.f8629g.b(this.f8645b, this, AbstractFuture.i(this.f8646c))) {
                AbstractFuture.f(this.f8645b);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f8632c != dVar) {
                        return false;
                    }
                    abstractFuture.f8632c = dVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f8631b != obj) {
                        return false;
                    }
                    abstractFuture.f8631b = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        boolean c(AbstractFuture abstractFuture, h hVar, h hVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f8633d != hVar) {
                        return false;
                    }
                    abstractFuture.f8633d = hVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void d(h hVar, h hVar2) {
            hVar.f8648b = hVar2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        void e(h hVar, Thread thread) {
            hVar.a = thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: c, reason: collision with root package name */
        static final h f8647c = new h(false);
        volatile Thread a;

        /* renamed from: b, reason: collision with root package name */
        volatile h f8648b;

        h() {
            AbstractFuture.f8629g.e(this, Thread.currentThread());
        }

        h(boolean z4) {
        }

        void a(h hVar) {
            AbstractFuture.f8629g.d(this, hVar);
        }

        void b() {
            Thread thread = this.a;
            if (thread != null) {
                this.a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    static {
        b gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, h.class, "d"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, d.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "b"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f8629g = gVar;
        if (th != null) {
            f8628f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f8630h = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(StringBuilder sb) {
        try {
            Object j2 = j(this);
            sb.append("SUCCESS, result=[");
            sb.append(r(j2));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e4) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e4.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e5) {
            sb.append("FAILURE, cause=[");
            sb.append(e5.getCause());
            sb.append("]");
        }
    }

    private static CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object d(Object obj) {
        obj.getClass();
        return obj;
    }

    private d e(d dVar) {
        d dVar2;
        do {
            dVar2 = this.f8632c;
        } while (!f8629g.a(this, dVar2, d.f8638d));
        d dVar3 = dVar;
        d dVar4 = dVar2;
        while (dVar4 != null) {
            d dVar5 = dVar4.f8640c;
            dVar4.f8640c = dVar3;
            dVar3 = dVar4;
            dVar4 = dVar5;
        }
        return dVar3;
    }

    static void f(AbstractFuture abstractFuture) {
        d dVar = null;
        while (true) {
            abstractFuture.m();
            abstractFuture.b();
            d e4 = abstractFuture.e(dVar);
            while (e4 != null) {
                dVar = e4.f8640c;
                Runnable runnable = e4.a;
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    abstractFuture = fVar.f8645b;
                    if (abstractFuture.f8631b == fVar) {
                        if (f8629g.b(abstractFuture, fVar, i(fVar.f8646c))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    g(runnable, e4.f8639b);
                }
                e4 = dVar;
            }
            return;
        }
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e4) {
            f8628f.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e4);
        }
    }

    private Object h(Object obj) {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f8637b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).a);
        }
        if (obj == f8630h) {
            return null;
        }
        return obj;
    }

    static Object i(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) listenableFuture).f8631b;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.a ? cVar.f8637b != null ? new c(false, cVar.f8637b) : c.f8636d : obj;
        }
        boolean isCancelled = listenableFuture.isCancelled();
        if ((!f8627e) && isCancelled) {
            return c.f8636d;
        }
        try {
            Object j2 = j(listenableFuture);
            return j2 == null ? f8630h : j2;
        } catch (CancellationException e4) {
            if (isCancelled) {
                return new c(false, e4);
            }
            return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e4));
        } catch (ExecutionException e5) {
            return new Failure(e5.getCause());
        } catch (Throwable th) {
            return new Failure(th);
        }
    }

    private static Object j(Future future) {
        Object obj;
        boolean z4 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void m() {
        h hVar;
        do {
            hVar = this.f8633d;
        } while (!f8629g.c(this, hVar, h.f8647c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f8648b;
        }
    }

    private void n(h hVar) {
        hVar.a = null;
        while (true) {
            h hVar2 = this.f8633d;
            if (hVar2 == h.f8647c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f8648b;
                if (hVar2.a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f8648b = hVar4;
                    if (hVar3.a == null) {
                        break;
                    }
                } else if (!f8629g.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private String r(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    public final void addListener(Runnable runnable, Executor executor) {
        d(runnable);
        d(executor);
        d dVar = this.f8632c;
        if (dVar != d.f8638d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f8640c = dVar;
                if (f8629g.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f8632c;
                }
            } while (dVar != d.f8638d);
        }
        g(runnable, executor);
    }

    protected void b() {
    }

    public final boolean cancel(boolean z4) {
        Object obj = this.f8631b;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        c cVar = f8627e ? new c(z4, new CancellationException("Future.cancel() was called.")) : z4 ? c.f8635c : c.f8636d;
        AbstractFuture abstractFuture = this;
        boolean z5 = false;
        while (true) {
            if (f8629g.b(abstractFuture, obj, cVar)) {
                if (z4) {
                    abstractFuture.k();
                }
                f(abstractFuture);
                if (!(obj instanceof f)) {
                    return true;
                }
                ListenableFuture listenableFuture = ((f) obj).f8646c;
                if (!(listenableFuture instanceof AbstractFuture)) {
                    listenableFuture.cancel(z4);
                    return true;
                }
                abstractFuture = (AbstractFuture) listenableFuture;
                obj = abstractFuture.f8631b;
                if (!(obj == null) && !(obj instanceof f)) {
                    return true;
                }
                z5 = true;
            } else {
                obj = abstractFuture.f8631b;
                if (!(obj instanceof f)) {
                    return z5;
                }
            }
        }
    }

    public final Object get() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f8631b;
        if ((obj2 != null) && (!(obj2 instanceof f))) {
            return h(obj2);
        }
        h hVar = this.f8633d;
        if (hVar != h.f8647c) {
            h hVar2 = new h();
            do {
                hVar2.a(hVar);
                if (f8629g.c(this, hVar, hVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            n(hVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f8631b;
                    } while (!((obj != null) & (!(obj instanceof f))));
                    return h(obj);
                }
                hVar = this.f8633d;
            } while (hVar != h.f8647c);
        }
        return h(this.f8631b);
    }

    public final Object get(long j2, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f8631b;
        if ((obj != null) && (!(obj instanceof f))) {
            return h(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f8633d;
            if (hVar != h.f8647c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f8629g.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                n(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f8631b;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        n(hVar2);
                    } else {
                        hVar = this.f8633d;
                    }
                } while (hVar != h.f8647c);
            }
            return h(this.f8631b);
        }
        while (nanos > 0) {
            Object obj3 = this.f8631b;
            if ((obj3 != null) && (!(obj3 instanceof f))) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractFuture = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j4 = -nanos;
            long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(convert);
            boolean z4 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str3 = str2 + convert + " " + lowerCase;
                if (z4) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z4) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + abstractFuture);
    }

    public final boolean isCancelled() {
        return this.f8631b instanceof c;
    }

    public final boolean isDone() {
        return (!(r0 instanceof f)) & (this.f8631b != null);
    }

    protected void k() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String l() {
        Object obj = this.f8631b;
        if (obj instanceof f) {
            return "setFuture=[" + r(((f) obj).f8646c) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean o(Object obj) {
        if (obj == null) {
            obj = f8630h;
        }
        if (!f8629g.b(this, null, obj)) {
            return false;
        }
        f(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean p(Throwable th) {
        if (!f8629g.b(this, null, new Failure((Throwable) d(th)))) {
            return false;
        }
        f(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean q(ListenableFuture listenableFuture) {
        Failure failure;
        d(listenableFuture);
        Object obj = this.f8631b;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f8629g.b(this, null, i(listenableFuture))) {
                    return false;
                }
                f(this);
                return true;
            }
            f fVar = new f(this, listenableFuture);
            if (f8629g.b(this, null, fVar)) {
                try {
                    listenableFuture.addListener(fVar, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.f8634b;
                    }
                    f8629g.b(this, fVar, failure);
                }
                return true;
            }
            obj = this.f8631b;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).a);
        }
        return false;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                str = l();
            } catch (RuntimeException e4) {
                str = "Exception thrown from implementation: " + e4.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
