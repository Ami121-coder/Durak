package s3;

import a4.n;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import s3.k;

/* loaded from: classes.dex */
public class d implements b, y3.a {

    /* renamed from: m, reason: collision with root package name */
    private static final String f13566m = androidx.work.k.f("Processor");

    /* renamed from: c, reason: collision with root package name */
    private Context f13568c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.work.a f13569d;

    /* renamed from: e, reason: collision with root package name */
    private b4.a f13570e;

    /* renamed from: f, reason: collision with root package name */
    private WorkDatabase f13571f;

    /* renamed from: i, reason: collision with root package name */
    private List f13574i;

    /* renamed from: h, reason: collision with root package name */
    private Map f13573h = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private Map f13572g = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private Set f13575j = new HashSet();

    /* renamed from: k, reason: collision with root package name */
    private final List f13576k = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f13567b = null;

    /* renamed from: l, reason: collision with root package name */
    private final Object f13577l = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private b f13578b;

        /* renamed from: c, reason: collision with root package name */
        private String f13579c;

        /* renamed from: d, reason: collision with root package name */
        private ListenableFuture f13580d;

        a(b bVar, String str, ListenableFuture listenableFuture) {
            this.f13578b = bVar;
            this.f13579c = str;
            this.f13580d = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z4;
            try {
                z4 = ((Boolean) this.f13580d.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z4 = true;
            }
            this.f13578b.e(this.f13579c, z4);
        }
    }

    public d(Context context, androidx.work.a aVar, b4.a aVar2, WorkDatabase workDatabase, List list) {
        this.f13568c = context;
        this.f13569d = aVar;
        this.f13570e = aVar2;
        this.f13571f = workDatabase;
        this.f13574i = list;
    }

    private static boolean d(String str, k kVar) {
        if (kVar == null) {
            androidx.work.k.c().a(f13566m, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        kVar.d();
        androidx.work.k.c().a(f13566m, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    private void m() {
        synchronized (this.f13577l) {
            try {
                if (this.f13572g.isEmpty()) {
                    try {
                        this.f13568c.startService(androidx.work.impl.foreground.a.d(this.f13568c));
                    } catch (Throwable th) {
                        androidx.work.k.c().b(f13566m, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f13567b;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f13567b = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // y3.a
    public void a(String str) {
        synchronized (this.f13577l) {
            this.f13572g.remove(str);
            m();
        }
    }

    @Override // y3.a
    public void b(String str, androidx.work.e eVar) {
        synchronized (this.f13577l) {
            try {
                androidx.work.k.c().d(f13566m, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                k kVar = (k) this.f13573h.remove(str);
                if (kVar != null) {
                    if (this.f13567b == null) {
                        PowerManager.WakeLock b2 = n.b(this.f13568c, "ProcessorForegroundLck");
                        this.f13567b = b2;
                        b2.acquire();
                    }
                    this.f13572g.put(str, kVar);
                    androidx.core.content.a.startForegroundService(this.f13568c, androidx.work.impl.foreground.a.c(this.f13568c, str, eVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(b bVar) {
        synchronized (this.f13577l) {
            this.f13576k.add(bVar);
        }
    }

    @Override // s3.b
    public void e(String str, boolean z4) {
        synchronized (this.f13577l) {
            try {
                this.f13573h.remove(str);
                androidx.work.k.c().a(f13566m, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z4)), new Throwable[0]);
                Iterator it = this.f13576k.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).e(str, z4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(String str) {
        boolean contains;
        synchronized (this.f13577l) {
            contains = this.f13575j.contains(str);
        }
        return contains;
    }

    public boolean g(String str) {
        boolean z4;
        synchronized (this.f13577l) {
            try {
                z4 = this.f13573h.containsKey(str) || this.f13572g.containsKey(str);
            } finally {
            }
        }
        return z4;
    }

    public boolean h(String str) {
        boolean containsKey;
        synchronized (this.f13577l) {
            containsKey = this.f13572g.containsKey(str);
        }
        return containsKey;
    }

    public void i(b bVar) {
        synchronized (this.f13577l) {
            this.f13576k.remove(bVar);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.f13577l) {
            try {
                if (g(str)) {
                    androidx.work.k.c().a(f13566m, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                    return false;
                }
                k a3 = new k.c(this.f13568c, this.f13569d, this.f13570e, this, this.f13571f, str).c(this.f13574i).b(aVar).a();
                ListenableFuture b2 = a3.b();
                b2.addListener(new a(this, str, b2), this.f13570e.a());
                this.f13573h.put(str, a3);
                this.f13570e.c().execute(a3);
                androidx.work.k.c().a(f13566m, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(String str) {
        boolean d3;
        synchronized (this.f13577l) {
            try {
                androidx.work.k.c().a(f13566m, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f13575j.add(str);
                k kVar = (k) this.f13572g.remove(str);
                boolean z4 = kVar != null;
                if (kVar == null) {
                    kVar = (k) this.f13573h.remove(str);
                }
                d3 = d(str, kVar);
                if (z4) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d3;
    }

    public boolean n(String str) {
        boolean d3;
        synchronized (this.f13577l) {
            androidx.work.k.c().a(f13566m, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            d3 = d(str, (k) this.f13572g.remove(str));
        }
        return d3;
    }

    public boolean o(String str) {
        boolean d3;
        synchronized (this.f13577l) {
            androidx.work.k.c().a(f13566m, String.format("Processor stopping background work %s", str), new Throwable[0]);
            d3 = d(str, (k) this.f13573h.remove(str));
        }
        return d3;
    }
}
