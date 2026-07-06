package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import u0.a;

/* loaded from: classes.dex */
public class g0 {
    private final j0 a;

    /* renamed from: b, reason: collision with root package name */
    private final b f5607b;

    /* renamed from: c, reason: collision with root package name */
    private final u0.a f5608c;

    /* loaded from: classes.dex */
    public static class a extends c {

        /* renamed from: f, reason: collision with root package name */
        private static a f5610f;

        /* renamed from: d, reason: collision with root package name */
        private final Application f5612d;

        /* renamed from: e, reason: collision with root package name */
        public static final C0039a f5609e = new C0039a(null);

        /* renamed from: g, reason: collision with root package name */
        public static final a.b f5611g = C0039a.C0040a.a;

        /* renamed from: androidx.lifecycle.g0$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0039a {

            /* renamed from: androidx.lifecycle.g0$a$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0040a implements a.b {
                public static final C0040a a = new C0040a();

                private C0040a() {
                }
            }

            private C0039a() {
            }

            public /* synthetic */ C0039a(kotlin.jvm.internal.i iVar) {
                this();
            }

            public final a a(Application application) {
                kotlin.jvm.internal.p.i(application, "application");
                if (a.f5610f == null) {
                    a.f5610f = new a(application);
                }
                a aVar = a.f5610f;
                kotlin.jvm.internal.p.f(aVar);
                return aVar;
            }
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            kotlin.jvm.internal.p.i(application, "application");
        }

        private a(Application application, int i4) {
            this.f5612d = application;
        }

        private final f0 g(Class cls, Application application) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return super.b(cls);
            }
            try {
                f0 f0Var = (f0) cls.getConstructor(Application.class).newInstance(application);
                kotlin.jvm.internal.p.h(f0Var, "{\n                try {\n…          }\n            }");
                return f0Var;
            } catch (IllegalAccessException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            } catch (InstantiationException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            } catch (NoSuchMethodException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            }
        }

        @Override // androidx.lifecycle.g0.c, androidx.lifecycle.g0.b
        public f0 a(Class cls, u0.a aVar) {
            kotlin.jvm.internal.p.i(cls, "modelClass");
            kotlin.jvm.internal.p.i(aVar, "extras");
            if (this.f5612d != null) {
                return b(cls);
            }
            Application application = (Application) aVar.a(f5611g);
            if (application != null) {
                return g(cls, application);
            }
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.b(cls);
        }

        @Override // androidx.lifecycle.g0.c, androidx.lifecycle.g0.b
        public f0 b(Class cls) {
            kotlin.jvm.internal.p.i(cls, "modelClass");
            Application application = this.f5612d;
            if (application != null) {
                return g(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        f0 a(Class cls, u0.a aVar);

        f0 b(Class cls);
    }

    /* loaded from: classes.dex */
    public static class c implements b {

        /* renamed from: b, reason: collision with root package name */
        private static c f5613b;
        public static final a a = new a(null);

        /* renamed from: c, reason: collision with root package name */
        public static final a.b f5614c = a.C0041a.a;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: androidx.lifecycle.g0$c$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0041a implements a.b {
                public static final C0041a a = new C0041a();

                private C0041a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
                this();
            }

            public final c a() {
                if (c.f5613b == null) {
                    c.f5613b = new c();
                }
                c cVar = c.f5613b;
                kotlin.jvm.internal.p.f(cVar);
                return cVar;
            }
        }

        @Override // androidx.lifecycle.g0.b
        public /* synthetic */ f0 a(Class cls, u0.a aVar) {
            return h0.b(this, cls, aVar);
        }

        @Override // androidx.lifecycle.g0.b
        public f0 b(Class cls) {
            kotlin.jvm.internal.p.i(cls, "modelClass");
            try {
                Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                kotlin.jvm.internal.p.h(newInstance, "{\n                modelC…wInstance()\n            }");
                return (f0) newInstance;
            } catch (IllegalAccessException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            } catch (InstantiationException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            } catch (NoSuchMethodException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public abstract void c(f0 f0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(j0 j0Var, b bVar) {
        this(j0Var, bVar, null, 4, null);
        kotlin.jvm.internal.p.i(j0Var, "store");
        kotlin.jvm.internal.p.i(bVar, "factory");
    }

    public g0(j0 j0Var, b bVar, u0.a aVar) {
        kotlin.jvm.internal.p.i(j0Var, "store");
        kotlin.jvm.internal.p.i(bVar, "factory");
        kotlin.jvm.internal.p.i(aVar, "defaultCreationExtras");
        this.a = j0Var;
        this.f5607b = bVar;
        this.f5608c = aVar;
    }

    public /* synthetic */ g0(j0 j0Var, b bVar, u0.a aVar, int i4, kotlin.jvm.internal.i iVar) {
        this(j0Var, bVar, (i4 & 4) != 0 ? a.C0133a.f13734b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(k0 k0Var, b bVar) {
        this(k0Var.getViewModelStore(), bVar, i0.a(k0Var));
        kotlin.jvm.internal.p.i(k0Var, "owner");
        kotlin.jvm.internal.p.i(bVar, "factory");
    }

    public f0 a(Class cls) {
        kotlin.jvm.internal.p.i(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    public f0 b(String str, Class cls) {
        f0 b2;
        kotlin.jvm.internal.p.i(str, "key");
        kotlin.jvm.internal.p.i(cls, "modelClass");
        f0 b5 = this.a.b(str);
        if (!cls.isInstance(b5)) {
            u0.d dVar = new u0.d(this.f5608c);
            dVar.c(c.f5614c, str);
            try {
                b2 = this.f5607b.a(cls, dVar);
            } catch (AbstractMethodError unused) {
                b2 = this.f5607b.b(cls);
            }
            this.a.d(str, b2);
            return b2;
        }
        Object obj = this.f5607b;
        d dVar2 = obj instanceof d ? (d) obj : null;
        if (dVar2 != null) {
            kotlin.jvm.internal.p.f(b5);
            dVar2.c(b5);
        }
        kotlin.jvm.internal.p.g(b5, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return b5;
    }
}
