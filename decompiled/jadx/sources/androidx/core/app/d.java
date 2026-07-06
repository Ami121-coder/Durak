package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class d {
    protected static final Class a;

    /* renamed from: b, reason: collision with root package name */
    protected static final Field f4427b;

    /* renamed from: c, reason: collision with root package name */
    protected static final Field f4428c;

    /* renamed from: d, reason: collision with root package name */
    protected static final Method f4429d;

    /* renamed from: e, reason: collision with root package name */
    protected static final Method f4430e;

    /* renamed from: f, reason: collision with root package name */
    protected static final Method f4431f;

    /* renamed from: g, reason: collision with root package name */
    private static final Handler f4432g = new Handler(Looper.getMainLooper());

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0017d f4433b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f4434c;

        a(C0017d c0017d, Object obj) {
            this.f4433b = c0017d;
            this.f4434c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4433b.f4439b = this.f4434c;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Application f4435b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ C0017d f4436c;

        b(Application application, C0017d c0017d) {
            this.f4435b = application;
            this.f4436c = c0017d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4435b.unregisterActivityLifecycleCallbacks(this.f4436c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f4437b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f4438c;

        c(Object obj, Object obj2) {
            this.f4437b = obj;
            this.f4438c = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f4429d;
                if (method != null) {
                    method.invoke(this.f4437b, this.f4438c, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f4430e.invoke(this.f4437b, this.f4438c, Boolean.FALSE);
                }
            } catch (RuntimeException e4) {
                if (e4.getClass() == RuntimeException.class && e4.getMessage() != null && e4.getMessage().startsWith("Unable to stop")) {
                    throw e4;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0017d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: b, reason: collision with root package name */
        Object f4439b;

        /* renamed from: c, reason: collision with root package name */
        private Activity f4440c;

        /* renamed from: d, reason: collision with root package name */
        private final int f4441d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f4442e = false;

        /* renamed from: f, reason: collision with root package name */
        private boolean f4443f = false;

        /* renamed from: g, reason: collision with root package name */
        private boolean f4444g = false;

        C0017d(Activity activity) {
            this.f4440c = activity;
            this.f4441d = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f4440c == activity) {
                this.f4440c = null;
                this.f4443f = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f4443f || this.f4444g || this.f4442e || !d.h(this.f4439b, this.f4441d, activity)) {
                return;
            }
            this.f4444g = true;
            this.f4439b = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f4440c == activity) {
                this.f4442e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class a3 = a();
        a = a3;
        f4427b = b();
        f4428c = f();
        f4429d = d(a3);
        f4430e = c(a3);
        f4431f = e(a3);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i4 = Build.VERSION.SDK_INT;
        return i4 == 26 || i4 == 27;
    }

    protected static boolean h(Object obj, int i4, Activity activity) {
        try {
            Object obj2 = f4428c.get(activity);
            if (obj2 == obj && activity.hashCode() == i4) {
                f4432g.postAtFrontOfQueue(new c(f4427b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f4431f == null) {
            return false;
        }
        if (f4430e == null && f4429d == null) {
            return false;
        }
        try {
            Object obj2 = f4428c.get(activity);
            if (obj2 == null || (obj = f4427b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0017d c0017d = new C0017d(activity);
            application.registerActivityLifecycleCallbacks(c0017d);
            Handler handler = f4432g;
            handler.post(new a(c0017d, obj2));
            try {
                if (g()) {
                    Method method = f4431f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, c0017d));
                return true;
            } catch (Throwable th) {
                f4432g.post(new b(application, c0017d));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
