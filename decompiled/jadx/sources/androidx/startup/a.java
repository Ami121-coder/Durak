package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m3.b;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f8081d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f8082e = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Context f8084c;

    /* renamed from: b, reason: collision with root package name */
    final Set f8083b = new HashSet();
    final Map a = new HashMap();

    a(Context context) {
        this.f8084c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object obj;
        if (b.d()) {
            try {
                b.a(cls.getSimpleName());
            } catch (Throwable th) {
                b.b();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.a.containsKey(cls)) {
            obj = this.a.get(cls);
        } else {
            set.add(cls);
            try {
                l3.a aVar = (l3.a) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> dependencies = aVar.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!this.a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                obj = aVar.create(this.f8084c);
                set.remove(cls);
                this.a.put(cls, obj);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        b.b();
        return obj;
    }

    public static a e(Context context) {
        if (f8081d == null) {
            synchronized (f8082e) {
                try {
                    if (f8081d == null) {
                        f8081d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f8081d;
    }

    void a() {
        try {
            try {
                b.a("Startup");
                b(this.f8084c.getPackageManager().getProviderInfo(new ComponentName(this.f8084c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e4) {
                throw new StartupException(e4);
            }
        } finally {
            b.b();
        }
    }

    void b(Bundle bundle) {
        String string = this.f8084c.getString(l3.b.a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (l3.a.class.isAssignableFrom(cls)) {
                            this.f8083b.add(cls);
                        }
                    }
                }
                Iterator it = this.f8083b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e4) {
                throw new StartupException(e4);
            }
        }
    }

    Object c(Class cls) {
        Object obj;
        synchronized (f8082e) {
            try {
                obj = this.a.get(cls);
                if (obj == null) {
                    obj = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f8083b.contains(cls);
    }
}
