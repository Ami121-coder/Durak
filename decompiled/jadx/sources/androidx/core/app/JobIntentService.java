package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: i, reason: collision with root package name */
    static final Object f4398i = new Object();

    /* renamed from: j, reason: collision with root package name */
    static final HashMap f4399j = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    b f4400b;

    /* renamed from: c, reason: collision with root package name */
    h f4401c;

    /* renamed from: d, reason: collision with root package name */
    a f4402d;

    /* renamed from: e, reason: collision with root package name */
    boolean f4403e = false;

    /* renamed from: f, reason: collision with root package name */
    boolean f4404f = false;

    /* renamed from: g, reason: collision with root package name */
    boolean f4405g = false;

    /* renamed from: h, reason: collision with root package name */
    final ArrayList f4406h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class a extends AsyncTask {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e a = JobIntentService.this.a();
                if (a == null) {
                    return null;
                }
                JobIntentService.this.e(a.getIntent());
                a.f();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r12) {
            JobIntentService.this.g();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            JobIntentService.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        IBinder a();

        e b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c extends h {

        /* renamed from: d, reason: collision with root package name */
        private final Context f4407d;

        /* renamed from: e, reason: collision with root package name */
        private final PowerManager.WakeLock f4408e;

        /* renamed from: f, reason: collision with root package name */
        private final PowerManager.WakeLock f4409f;

        /* renamed from: g, reason: collision with root package name */
        boolean f4410g;

        /* renamed from: h, reason: collision with root package name */
        boolean f4411h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f4407d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f4408e = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f4409f = newWakeLock2;
            newWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.h
        public void b() {
            synchronized (this) {
                try {
                    if (this.f4411h) {
                        if (this.f4410g) {
                            this.f4408e.acquire(60000L);
                        }
                        this.f4411h = false;
                        this.f4409f.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void c() {
            synchronized (this) {
                try {
                    if (!this.f4411h) {
                        this.f4411h = true;
                        this.f4409f.acquire(600000L);
                        this.f4408e.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void d() {
            synchronized (this) {
                this.f4410g = false;
            }
        }
    }

    /* loaded from: classes.dex */
    final class d implements e {
        final Intent a;

        /* renamed from: b, reason: collision with root package name */
        final int f4412b;

        d(Intent intent, int i4) {
            this.a = intent;
            this.f4412b = i4;
        }

        @Override // androidx.core.app.JobIntentService.e
        public void f() {
            JobIntentService.this.stopSelf(this.f4412b);
        }

        @Override // androidx.core.app.JobIntentService.e
        public Intent getIntent() {
            return this.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface e {
        void f();

        Intent getIntent();
    }

    /* loaded from: classes.dex */
    static final class f extends JobServiceEngine implements b {
        final JobIntentService a;

        /* renamed from: b, reason: collision with root package name */
        final Object f4414b;

        /* renamed from: c, reason: collision with root package name */
        JobParameters f4415c;

        /* loaded from: classes.dex */
        final class a implements e {
            final JobWorkItem a;

            a(JobWorkItem jobWorkItem) {
                this.a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.e
            public void f() {
                synchronized (f.this.f4414b) {
                    try {
                        JobParameters jobParameters = f.this.f4415c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.e
            public Intent getIntent() {
                Intent intent;
                intent = this.a.getIntent();
                return intent;
            }
        }

        f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f4414b = new Object();
            this.a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.b
        public IBinder a() {
            IBinder binder;
            binder = getBinder();
            return binder;
        }

        @Override // androidx.core.app.JobIntentService.b
        public e b() {
            JobWorkItem dequeueWork;
            Intent intent;
            synchronized (this.f4414b) {
                try {
                    JobParameters jobParameters = this.f4415c;
                    if (jobParameters == null) {
                        return null;
                    }
                    dequeueWork = jobParameters.dequeueWork();
                    if (dequeueWork == null) {
                        return null;
                    }
                    intent = dequeueWork.getIntent();
                    intent.setExtrasClassLoader(this.a.getClassLoader());
                    return new a(dequeueWork);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean onStartJob(JobParameters jobParameters) {
            this.f4415c = jobParameters;
            this.a.c(false);
            return true;
        }

        public boolean onStopJob(JobParameters jobParameters) {
            boolean b2 = this.a.b();
            synchronized (this.f4414b) {
                this.f4415c = null;
            }
            return b2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class g extends h {

        /* renamed from: d, reason: collision with root package name */
        private final JobInfo f4417d;

        /* renamed from: e, reason: collision with root package name */
        private final JobScheduler f4418e;

        g(Context context, ComponentName componentName, int i4) {
            super(componentName);
            a(i4);
            this.f4417d = new JobInfo.Builder(i4, this.a).setOverrideDeadline(0L).build();
            this.f4418e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class h {
        final ComponentName a;

        /* renamed from: b, reason: collision with root package name */
        boolean f4419b;

        /* renamed from: c, reason: collision with root package name */
        int f4420c;

        h(ComponentName componentName) {
            this.a = componentName;
        }

        void a(int i4) {
            if (!this.f4419b) {
                this.f4419b = true;
                this.f4420c = i4;
            } else {
                if (this.f4420c == i4) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i4 + " is different than previous " + this.f4420c);
            }
        }

        public void b() {
        }

        public void c() {
        }

        public void d() {
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4406h = null;
        } else {
            this.f4406h = new ArrayList();
        }
    }

    static h d(Context context, ComponentName componentName, boolean z4, int i4) {
        h cVar;
        HashMap hashMap = f4399j;
        h hVar = (h) hashMap.get(componentName);
        if (hVar == null) {
            if (Build.VERSION.SDK_INT < 26) {
                cVar = new c(context, componentName);
            } else {
                if (!z4) {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
                cVar = new g(context, componentName, i4);
            }
            hVar = cVar;
            hashMap.put(componentName, hVar);
        }
        return hVar;
    }

    e a() {
        b bVar = this.f4400b;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.f4406h) {
            try {
                if (this.f4406h.size() <= 0) {
                    return null;
                }
                return (e) this.f4406h.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean b() {
        a aVar = this.f4402d;
        if (aVar != null) {
            aVar.cancel(this.f4403e);
        }
        this.f4404f = true;
        return f();
    }

    void c(boolean z4) {
        if (this.f4402d == null) {
            this.f4402d = new a();
            h hVar = this.f4401c;
            if (hVar != null && z4) {
                hVar.c();
            }
            this.f4402d.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    protected abstract void e(Intent intent);

    public boolean f() {
        return true;
    }

    void g() {
        ArrayList arrayList = this.f4406h;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f4402d = null;
                    ArrayList arrayList2 = this.f4406h;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        c(false);
                    } else if (!this.f4405g) {
                        this.f4401c.b();
                    }
                } finally {
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        b bVar = this.f4400b;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4400b = new f(this);
            this.f4401c = null;
        } else {
            this.f4400b = null;
            this.f4401c = d(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f4406h;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f4405g = true;
                this.f4401c.b();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i4, int i5) {
        if (this.f4406h == null) {
            return 2;
        }
        this.f4401c.d();
        synchronized (this.f4406h) {
            ArrayList arrayList = this.f4406h;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i5));
            c(true);
        }
        return 3;
    }
}
