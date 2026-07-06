package s3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.k;
import androidx.work.m;
import androidx.work.o;
import androidx.work.r;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import u3.l;

/* loaded from: classes.dex */
public class j extends r {

    /* renamed from: j, reason: collision with root package name */
    private static final String f13591j = androidx.work.k.f("WorkManagerImpl");

    /* renamed from: k, reason: collision with root package name */
    private static j f13592k = null;

    /* renamed from: l, reason: collision with root package name */
    private static j f13593l = null;

    /* renamed from: m, reason: collision with root package name */
    private static final Object f13594m = new Object();
    private Context a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.work.a f13595b;

    /* renamed from: c, reason: collision with root package name */
    private WorkDatabase f13596c;

    /* renamed from: d, reason: collision with root package name */
    private b4.a f13597d;

    /* renamed from: e, reason: collision with root package name */
    private List f13598e;

    /* renamed from: f, reason: collision with root package name */
    private d f13599f;

    /* renamed from: g, reason: collision with root package name */
    private a4.h f13600g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13601h;

    /* renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f13602i;

    public j(Context context, androidx.work.a aVar, b4.a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(o.a));
    }

    public j(Context context, androidx.work.a aVar, b4.a aVar2, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        androidx.work.k.e(new k.a(aVar.j()));
        List g4 = g(applicationContext, aVar, aVar2);
        q(context, aVar, aVar2, workDatabase, g4, new d(context, aVar, aVar2, workDatabase, g4));
    }

    public j(Context context, androidx.work.a aVar, b4.a aVar2, boolean z4) {
        this(context, aVar, aVar2, WorkDatabase.s(context.getApplicationContext(), aVar2.c(), z4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r4 = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (s3.j.f13593l != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        s3.j.f13593l = new s3.j(r4, r5, new b4.b(r5.l()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        s3.j.f13592k = s3.j.f13593l;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(android.content.Context r4, androidx.work.a r5) {
        /*
            java.lang.Object r0 = s3.j.f13594m
            monitor-enter(r0)
            s3.j r1 = s3.j.f13592k     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            s3.j r2 = s3.j.f13593l     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto Lc
            goto L16
        Lc:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r5 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L14
            throw r4     // Catch: java.lang.Throwable -> L14
        L14:
            r4 = move-exception
            goto L36
        L16:
            if (r1 != 0) goto L34
            android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            s3.j r1 = s3.j.f13593l     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L30
            s3.j r1 = new s3.j     // Catch: java.lang.Throwable -> L14
            b4.b r2 = new b4.b     // Catch: java.lang.Throwable -> L14
            java.util.concurrent.Executor r3 = r5.l()     // Catch: java.lang.Throwable -> L14
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L14
            r1.<init>(r4, r5, r2)     // Catch: java.lang.Throwable -> L14
            s3.j.f13593l = r1     // Catch: java.lang.Throwable -> L14
        L30:
            s3.j r4 = s3.j.f13593l     // Catch: java.lang.Throwable -> L14
            s3.j.f13592k = r4     // Catch: java.lang.Throwable -> L14
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L36:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s3.j.e(android.content.Context, androidx.work.a):void");
    }

    public static j j() {
        synchronized (f13594m) {
            try {
                j jVar = f13592k;
                if (jVar != null) {
                    return jVar;
                }
                return f13593l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static j k(Context context) {
        j j2;
        synchronized (f13594m) {
            try {
                j2 = j();
                if (j2 == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    private void q(Context context, androidx.work.a aVar, b4.a aVar2, WorkDatabase workDatabase, List list, d dVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f13595b = aVar;
        this.f13597d = aVar2;
        this.f13596c = workDatabase;
        this.f13598e = list;
        this.f13599f = dVar;
        this.f13600g = new a4.h(workDatabase);
        this.f13601h = false;
        if (Build.VERSION.SDK_INT >= 24 && i.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f13597d.b(new ForceStopRunnable(applicationContext, this));
    }

    @Override // androidx.work.r
    public m a(String str) {
        a4.a d3 = a4.a.d(str, this);
        this.f13597d.b(d3);
        return d3.e();
    }

    @Override // androidx.work.r
    public m c(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g(this, list).a();
    }

    public m f(UUID uuid) {
        a4.a b2 = a4.a.b(uuid, this);
        this.f13597d.b(b2);
        return b2.e();
    }

    public List g(Context context, androidx.work.a aVar, b4.a aVar2) {
        return Arrays.asList(f.a(context, this), new t3.b(context, aVar, aVar2, this));
    }

    public Context h() {
        return this.a;
    }

    public androidx.work.a i() {
        return this.f13595b;
    }

    public a4.h l() {
        return this.f13600g;
    }

    public d m() {
        return this.f13599f;
    }

    public List n() {
        return this.f13598e;
    }

    public WorkDatabase o() {
        return this.f13596c;
    }

    public b4.a p() {
        return this.f13597d;
    }

    public void r() {
        synchronized (f13594m) {
            try {
                this.f13601h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f13602i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f13602i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s() {
        l.b(h());
        o().B().k();
        f.b(i(), o(), n());
    }

    public void t(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f13594m) {
            try {
                this.f13602i = pendingResult;
                if (this.f13601h) {
                    pendingResult.finish();
                    this.f13602i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u(String str) {
        v(str, null);
    }

    public void v(String str, WorkerParameters.a aVar) {
        this.f13597d.b(new a4.l(this, str, aVar));
    }

    public void w(String str) {
        this.f13597d.b(new a4.m(this, str, true));
    }

    public void x(String str) {
        this.f13597d.b(new a4.m(this, str, false));
    }
}
