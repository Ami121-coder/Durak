package t3;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.WorkInfo$State;
import androidx.work.k;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import s3.e;
import s3.j;
import v3.c;
import v3.d;
import z3.p;

/* loaded from: classes.dex */
public class b implements e, c, s3.b {

    /* renamed from: j, reason: collision with root package name */
    private static final String f13725j = k.f("GreedyScheduler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f13726b;

    /* renamed from: c, reason: collision with root package name */
    private final j f13727c;

    /* renamed from: d, reason: collision with root package name */
    private final d f13728d;

    /* renamed from: f, reason: collision with root package name */
    private a f13730f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f13731g;

    /* renamed from: i, reason: collision with root package name */
    Boolean f13733i;

    /* renamed from: e, reason: collision with root package name */
    private final Set f13729e = new HashSet();

    /* renamed from: h, reason: collision with root package name */
    private final Object f13732h = new Object();

    public b(Context context, androidx.work.a aVar, b4.a aVar2, j jVar) {
        this.f13726b = context;
        this.f13727c = jVar;
        this.f13728d = new d(context, aVar2, this);
        this.f13730f = new a(this, aVar.k());
    }

    private void g() {
        this.f13733i = Boolean.valueOf(a4.j.b(this.f13726b, this.f13727c.i()));
    }

    private void h() {
        if (this.f13731g) {
            return;
        }
        this.f13727c.m().c(this);
        this.f13731g = true;
    }

    private void i(String str) {
        synchronized (this.f13732h) {
            try {
                Iterator it = this.f13729e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    p pVar = (p) it.next();
                    if (pVar.a.equals(str)) {
                        k.c().a(f13725j, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f13729e.remove(pVar);
                        this.f13728d.d(this.f13729e);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // s3.e
    public void a(p... pVarArr) {
        if (this.f13733i == null) {
            g();
        }
        if (!this.f13733i.booleanValue()) {
            k.c().d(f13725j, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long a = pVar.a();
            long currentTimeMillis = System.currentTimeMillis();
            if (pVar.f15026b == WorkInfo$State.ENQUEUED) {
                if (currentTimeMillis < a) {
                    a aVar = this.f13730f;
                    if (aVar != null) {
                        aVar.a(pVar);
                    }
                } else if (pVar.b()) {
                    int i4 = Build.VERSION.SDK_INT;
                    if (pVar.f15034j.h()) {
                        k.c().a(f13725j, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                    } else if (i4 < 24 || !pVar.f15034j.e()) {
                        hashSet.add(pVar);
                        hashSet2.add(pVar.a);
                    } else {
                        k.c().a(f13725j, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                    }
                } else {
                    k.c().a(f13725j, String.format("Starting work for %s", pVar.a), new Throwable[0]);
                    this.f13727c.u(pVar.a);
                }
            }
        }
        synchronized (this.f13732h) {
            try {
                if (!hashSet.isEmpty()) {
                    k.c().a(f13725j, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f13729e.addAll(hashSet);
                    this.f13728d.d(this.f13729e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v3.c
    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            k.c().a(f13725j, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f13727c.x(str);
        }
    }

    @Override // s3.e
    public void c(String str) {
        if (this.f13733i == null) {
            g();
        }
        if (!this.f13733i.booleanValue()) {
            k.c().d(f13725j, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        k.c().a(f13725j, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f13730f;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f13727c.x(str);
    }

    @Override // s3.e
    public boolean d() {
        return false;
    }

    @Override // s3.b
    public void e(String str, boolean z4) {
        i(str);
    }

    @Override // v3.c
    public void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            k.c().a(f13725j, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f13727c.u(str);
        }
    }
}
