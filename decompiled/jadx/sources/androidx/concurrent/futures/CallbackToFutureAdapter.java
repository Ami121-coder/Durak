package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class CallbackToFutureAdapter {

    /* loaded from: classes.dex */
    static final class FutureGarbageCollectedException extends Throwable {
        FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        Object a;

        /* renamed from: b, reason: collision with root package name */
        c f3182b;

        /* renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.b f3183c = androidx.concurrent.futures.b.j();

        /* renamed from: d, reason: collision with root package name */
        private boolean f3184d;

        a() {
        }

        private void e() {
            this.a = null;
            this.f3182b = null;
            this.f3183c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.concurrent.futures.b bVar = this.f3183c;
            if (bVar != null) {
                bVar.addListener(runnable, executor);
            }
        }

        void b() {
            this.a = null;
            this.f3182b = null;
            this.f3183c.set(null);
        }

        public boolean c(Object obj) {
            this.f3184d = true;
            c cVar = this.f3182b;
            boolean z4 = cVar != null && cVar.b(obj);
            if (z4) {
                e();
            }
            return z4;
        }

        public boolean d() {
            this.f3184d = true;
            c cVar = this.f3182b;
            boolean z4 = cVar != null && cVar.a(true);
            if (z4) {
                e();
            }
            return z4;
        }

        public boolean f(Throwable th) {
            this.f3184d = true;
            c cVar = this.f3182b;
            boolean z4 = cVar != null && cVar.c(th);
            if (z4) {
                e();
            }
            return z4;
        }

        protected void finalize() {
            androidx.concurrent.futures.b bVar;
            c cVar = this.f3182b;
            if (cVar != null && !cVar.isDone()) {
                cVar.c(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
            }
            if (this.f3184d || (bVar = this.f3183c) == null) {
                return;
            }
            bVar.set(null);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        Object attachCompleter(a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c implements ListenableFuture {

        /* renamed from: b, reason: collision with root package name */
        final WeakReference f3185b;

        /* renamed from: c, reason: collision with root package name */
        private final AbstractResolvableFuture f3186c = new a();

        /* loaded from: classes.dex */
        class a extends AbstractResolvableFuture {
            a() {
            }

            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            protected String pendingToString() {
                a aVar = (a) c.this.f3185b.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.a + "]";
            }
        }

        c(a aVar) {
            this.f3185b = new WeakReference(aVar);
        }

        boolean a(boolean z4) {
            return this.f3186c.cancel(z4);
        }

        public void addListener(Runnable runnable, Executor executor) {
            this.f3186c.addListener(runnable, executor);
        }

        boolean b(Object obj) {
            return this.f3186c.set(obj);
        }

        boolean c(Throwable th) {
            return this.f3186c.setException(th);
        }

        public boolean cancel(boolean z4) {
            a aVar = (a) this.f3185b.get();
            boolean cancel = this.f3186c.cancel(z4);
            if (cancel && aVar != null) {
                aVar.b();
            }
            return cancel;
        }

        public Object get() {
            return this.f3186c.get();
        }

        public Object get(long j2, TimeUnit timeUnit) {
            return this.f3186c.get(j2, timeUnit);
        }

        public boolean isCancelled() {
            return this.f3186c.isCancelled();
        }

        public boolean isDone() {
            return this.f3186c.isDone();
        }

        public String toString() {
            return this.f3186c.toString();
        }
    }

    public static ListenableFuture a(b bVar) {
        a aVar = new a();
        c cVar = new c(aVar);
        aVar.f3182b = cVar;
        aVar.a = bVar.getClass();
        try {
            Object attachCompleter = bVar.attachCompleter(aVar);
            if (attachCompleter != null) {
                aVar.a = attachCompleter;
            }
        } catch (Exception e4) {
            cVar.c(e4);
        }
        return cVar;
    }
}
