package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;

/* loaded from: classes.dex */
public final class w implements n {

    /* renamed from: j, reason: collision with root package name */
    public static final b f5629j = new b(null);

    /* renamed from: k, reason: collision with root package name */
    private static final w f5630k = new w();

    /* renamed from: b, reason: collision with root package name */
    private int f5631b;

    /* renamed from: c, reason: collision with root package name */
    private int f5632c;

    /* renamed from: f, reason: collision with root package name */
    private Handler f5635f;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5633d = true;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5634e = true;

    /* renamed from: g, reason: collision with root package name */
    private final p f5636g = new p(this);

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f5637h = new Runnable() { // from class: androidx.lifecycle.v
        @Override // java.lang.Runnable
        public final void run() {
            w.i(w.this);
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private final x.a f5638i = new d();

    /* loaded from: classes.dex */
    public static final class a {
        public static final a a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            kotlin.jvm.internal.p.i(activity, "activity");
            kotlin.jvm.internal.p.i(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.i iVar) {
            this();
        }

        public final n a() {
            return w.f5630k;
        }

        public final void b(Context context) {
            kotlin.jvm.internal.p.i(context, "context");
            w.f5630k.h(context);
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends e {

        /* loaded from: classes.dex */
        public static final class a extends e {
            final /* synthetic */ w this$0;

            a(w wVar) {
                this.this$0 = wVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                kotlin.jvm.internal.p.i(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                kotlin.jvm.internal.p.i(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.p.i(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                x.f5639c.b(activity).e(w.this.f5638i);
            }
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.p.i(activity, "activity");
            w.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.p.i(activity, "activity");
            a.a(activity, new a(w.this));
        }

        @Override // androidx.lifecycle.e, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.p.i(activity, "activity");
            w.this.g();
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements x.a {
        d() {
        }

        @Override // androidx.lifecycle.x.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.x.a
        public void onResume() {
            w.this.e();
        }

        @Override // androidx.lifecycle.x.a
        public void onStart() {
            w.this.f();
        }
    }

    private w() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(w wVar) {
        kotlin.jvm.internal.p.i(wVar, "this$0");
        wVar.j();
        wVar.k();
    }

    public static final n l() {
        return f5629j.a();
    }

    public final void d() {
        int i4 = this.f5632c - 1;
        this.f5632c = i4;
        if (i4 == 0) {
            Handler handler = this.f5635f;
            kotlin.jvm.internal.p.f(handler);
            handler.postDelayed(this.f5637h, 700L);
        }
    }

    public final void e() {
        int i4 = this.f5632c + 1;
        this.f5632c = i4;
        if (i4 == 1) {
            if (this.f5633d) {
                this.f5636g.e(Lifecycle.Event.ON_RESUME);
                this.f5633d = false;
            } else {
                Handler handler = this.f5635f;
                kotlin.jvm.internal.p.f(handler);
                handler.removeCallbacks(this.f5637h);
            }
        }
    }

    public final void f() {
        int i4 = this.f5631b + 1;
        this.f5631b = i4;
        if (i4 == 1 && this.f5634e) {
            this.f5636g.e(Lifecycle.Event.ON_START);
            this.f5634e = false;
        }
    }

    public final void g() {
        this.f5631b--;
        k();
    }

    @Override // androidx.lifecycle.n
    public Lifecycle getLifecycle() {
        return this.f5636g;
    }

    public final void h(Context context) {
        kotlin.jvm.internal.p.i(context, "context");
        this.f5635f = new Handler();
        this.f5636g.e(Lifecycle.Event.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.p.g(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f5632c == 0) {
            this.f5633d = true;
            this.f5636g.e(Lifecycle.Event.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f5631b == 0 && this.f5633d) {
            this.f5636g.e(Lifecycle.Event.ON_STOP);
            this.f5634e = true;
        }
    }
}
