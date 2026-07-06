package androidx.work;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class t {
    private static final String a = k.f("WorkerFactory");

    /* loaded from: classes.dex */
    class a extends t {
        a() {
        }

        @Override // androidx.work.t
        public ListenableWorker a(Context context, String str, WorkerParameters workerParameters) {
            return null;
        }
    }

    public static t c() {
        return new a();
    }

    public abstract ListenableWorker a(Context context, String str, WorkerParameters workerParameters);

    public final ListenableWorker b(Context context, String str, WorkerParameters workerParameters) {
        Class cls;
        ListenableWorker a3 = a(context, str, workerParameters);
        if (a3 == null) {
            try {
                cls = Class.forName(str).asSubclass(ListenableWorker.class);
            } catch (Throwable th) {
                k.c().b(a, "Invalid class: " + str, th);
                cls = null;
            }
            if (cls != null) {
                try {
                    a3 = (ListenableWorker) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th2) {
                    k.c().b(a, "Could not instantiate " + str, th2);
                }
            }
        }
        if (a3 == null || !a3.isUsed()) {
            return a3;
        }
        throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", getClass().getName(), str));
    }
}
