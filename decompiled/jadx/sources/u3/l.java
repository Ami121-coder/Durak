package u3;

import a4.f;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import s3.e;
import s3.j;
import z3.g;
import z3.p;
import z3.q;

/* loaded from: classes.dex */
public class l implements e {

    /* renamed from: f, reason: collision with root package name */
    private static final String f13742f = androidx.work.k.f("SystemJobScheduler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f13743b;

    /* renamed from: c, reason: collision with root package name */
    private final JobScheduler f13744c;

    /* renamed from: d, reason: collision with root package name */
    private final j f13745d;

    /* renamed from: e, reason: collision with root package name */
    private final k f13746e;

    public l(Context context, j jVar) {
        this(context, jVar, (JobScheduler) context.getSystemService("jobscheduler"), new k(context));
    }

    public l(Context context, j jVar, JobScheduler jobScheduler, k kVar) {
        this.f13743b = context;
        this.f13745d = jVar;
        this.f13744c = jobScheduler;
        this.f13746e = kVar;
    }

    public static void b(Context context) {
        List g4;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (g4 = g(context, jobScheduler)) == null || g4.isEmpty()) {
            return;
        }
        Iterator it = g4.iterator();
        while (it.hasNext()) {
            e(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private static void e(JobScheduler jobScheduler, int i4) {
        try {
            jobScheduler.cancel(i4);
        } catch (Throwable th) {
            androidx.work.k.c().b(f13742f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i4)), th);
        }
    }

    private static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g4 = g(context, jobScheduler);
        if (g4 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g4) {
            if (str.equals(h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            androidx.work.k.c().b(f13742f, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static String h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, j jVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> g4 = g(context, jobScheduler);
        List c2 = jVar.o().y().c();
        boolean z4 = false;
        HashSet hashSet = new HashSet(g4 != null ? g4.size() : 0);
        if (g4 != null && !g4.isEmpty()) {
            for (JobInfo jobInfo : g4) {
                String h4 = h(jobInfo);
                if (TextUtils.isEmpty(h4)) {
                    e(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(h4);
                }
            }
        }
        Iterator it = c2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains((String) it.next())) {
                androidx.work.k.c().a(f13742f, "Reconciling jobs", new Throwable[0]);
                z4 = true;
                break;
            }
        }
        if (z4) {
            WorkDatabase o2 = jVar.o();
            o2.c();
            try {
                q B = o2.B();
                Iterator it2 = c2.iterator();
                while (it2.hasNext()) {
                    B.l((String) it2.next(), -1L);
                }
                o2.r();
                o2.g();
            } catch (Throwable th) {
                o2.g();
                throw th;
            }
        }
        return z4;
    }

    @Override // s3.e
    public void a(p... pVarArr) {
        List f4;
        WorkDatabase o2 = this.f13745d.o();
        f fVar = new f(o2);
        for (p pVar : pVarArr) {
            o2.c();
            try {
                p g4 = o2.B().g(pVar.a);
                if (g4 == null) {
                    androidx.work.k.c().h(f13742f, "Skipping scheduling " + pVar.a + " because it's no longer in the DB", new Throwable[0]);
                    o2.r();
                } else if (g4.f15026b != WorkInfo$State.ENQUEUED) {
                    androidx.work.k.c().h(f13742f, "Skipping scheduling " + pVar.a + " because it is no longer enqueued", new Throwable[0]);
                    o2.r();
                } else {
                    g b2 = o2.y().b(pVar.a);
                    int d3 = b2 != null ? b2.f15009b : fVar.d(this.f13745d.i().i(), this.f13745d.i().g());
                    if (b2 == null) {
                        this.f13745d.o().y().a(new g(pVar.a, d3));
                    }
                    j(pVar, d3);
                    if (Build.VERSION.SDK_INT == 23 && (f4 = f(this.f13743b, this.f13744c, pVar.a)) != null) {
                        int indexOf = f4.indexOf(Integer.valueOf(d3));
                        if (indexOf >= 0) {
                            f4.remove(indexOf);
                        }
                        j(pVar, !f4.isEmpty() ? ((Integer) f4.get(0)).intValue() : fVar.d(this.f13745d.i().i(), this.f13745d.i().g()));
                    }
                    o2.r();
                }
            } finally {
                o2.g();
            }
        }
    }

    @Override // s3.e
    public void c(String str) {
        List f4 = f(this.f13743b, this.f13744c, str);
        if (f4 == null || f4.isEmpty()) {
            return;
        }
        Iterator it = f4.iterator();
        while (it.hasNext()) {
            e(this.f13744c, ((Integer) it.next()).intValue());
        }
        this.f13745d.o().y().d(str);
    }

    @Override // s3.e
    public boolean d() {
        return true;
    }

    public void j(p pVar, int i4) {
        JobInfo a = this.f13746e.a(pVar, i4);
        androidx.work.k c2 = androidx.work.k.c();
        String str = f13742f;
        c2.a(str, String.format("Scheduling work ID %s Job ID %s", pVar.a, Integer.valueOf(i4)), new Throwable[0]);
        try {
            if (this.f13744c.schedule(a) == 0) {
                androidx.work.k.c().h(str, String.format("Unable to schedule work ID %s", pVar.a), new Throwable[0]);
                if (pVar.f15041q && pVar.f15042r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.f15041q = false;
                    androidx.work.k.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", pVar.a), new Throwable[0]);
                    j(pVar, i4);
                }
            }
        } catch (IllegalStateException e4) {
            List g4 = g(this.f13743b, this.f13744c);
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(g4 != null ? g4.size() : 0), Integer.valueOf(this.f13745d.o().B().d().size()), Integer.valueOf(this.f13745d.i().h()));
            androidx.work.k.c().b(f13742f, format, new Throwable[0]);
            throw new IllegalStateException(format, e4);
        } catch (Throwable th) {
            androidx.work.k.c().b(f13742f, String.format("Unable to schedule %s", pVar), th);
        }
    }
}
