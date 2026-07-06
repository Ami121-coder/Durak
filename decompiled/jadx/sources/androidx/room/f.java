package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.b;
import androidx.room.c;
import androidx.room.e;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f {
    final Context a;

    /* renamed from: b, reason: collision with root package name */
    final String f8035b;

    /* renamed from: c, reason: collision with root package name */
    int f8036c;

    /* renamed from: d, reason: collision with root package name */
    final androidx.room.e f8037d;

    /* renamed from: e, reason: collision with root package name */
    final e.c f8038e;

    /* renamed from: f, reason: collision with root package name */
    androidx.room.c f8039f;

    /* renamed from: g, reason: collision with root package name */
    final Executor f8040g;

    /* renamed from: h, reason: collision with root package name */
    final androidx.room.b f8041h = new a();

    /* renamed from: i, reason: collision with root package name */
    final AtomicBoolean f8042i = new AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    final ServiceConnection f8043j;

    /* renamed from: k, reason: collision with root package name */
    final Runnable f8044k;

    /* renamed from: l, reason: collision with root package name */
    final Runnable f8045l;

    /* renamed from: m, reason: collision with root package name */
    private final Runnable f8046m;

    /* loaded from: classes.dex */
    class a extends b.a {

        /* renamed from: androidx.room.f$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0071a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String[] f8048b;

            RunnableC0071a(String[] strArr) {
                this.f8048b = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f8037d.e(this.f8048b);
            }
        }

        a() {
        }

        @Override // androidx.room.b
        public void d(String[] strArr) {
            f.this.f8040g.execute(new RunnableC0071a(strArr));
        }
    }

    /* loaded from: classes.dex */
    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f.this.f8039f = c.a.N(iBinder);
            f fVar = f.this;
            fVar.f8040g.execute(fVar.f8044k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            f fVar = f.this;
            fVar.f8040g.execute(fVar.f8045l);
            f.this.f8039f = null;
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = f.this;
                androidx.room.c cVar = fVar.f8039f;
                if (cVar != null) {
                    fVar.f8036c = cVar.u(fVar.f8041h, fVar.f8035b);
                    f fVar2 = f.this;
                    fVar2.f8037d.a(fVar2.f8038e);
                }
            } catch (RemoteException e4) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e4);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f8037d.g(fVar.f8038e);
        }
    }

    /* loaded from: classes.dex */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f8037d.g(fVar.f8038e);
            try {
                f fVar2 = f.this;
                androidx.room.c cVar = fVar2.f8039f;
                if (cVar != null) {
                    cVar.M(fVar2.f8041h, fVar2.f8036c);
                }
            } catch (RemoteException e4) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e4);
            }
            f fVar3 = f.this;
            fVar3.a.unbindService(fVar3.f8043j);
        }
    }

    /* renamed from: androidx.room.f$f, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0072f extends e.c {
        C0072f(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.e.c
        boolean a() {
            return true;
        }

        @Override // androidx.room.e.c
        public void b(Set set) {
            if (f.this.f8042i.get()) {
                return;
            }
            try {
                f fVar = f.this;
                androidx.room.c cVar = fVar.f8039f;
                if (cVar != null) {
                    cVar.r(fVar.f8036c, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e4) {
                Log.w("ROOM", "Cannot broadcast invalidation", e4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context, String str, androidx.room.e eVar, Executor executor) {
        b bVar = new b();
        this.f8043j = bVar;
        this.f8044k = new c();
        this.f8045l = new d();
        this.f8046m = new e();
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f8035b = str;
        this.f8037d = eVar;
        this.f8040g = executor;
        this.f8038e = new C0072f((String[]) eVar.a.keySet().toArray(new String[0]));
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), bVar, 1);
    }
}
