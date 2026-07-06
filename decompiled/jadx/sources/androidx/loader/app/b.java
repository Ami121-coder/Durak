package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.i;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.h0;
import androidx.lifecycle.j0;
import androidx.lifecycle.n;
import androidx.lifecycle.s;
import androidx.lifecycle.t;
import androidx.loader.app.a;
import androidx.loader.content.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b extends androidx.loader.app.a {

    /* renamed from: c, reason: collision with root package name */
    static boolean f5641c;
    private final n a;

    /* renamed from: b, reason: collision with root package name */
    private final c f5642b;

    /* loaded from: classes.dex */
    public static class a extends s implements b.InterfaceC0045b {

        /* renamed from: l, reason: collision with root package name */
        private final int f5643l;

        /* renamed from: m, reason: collision with root package name */
        private final Bundle f5644m;

        /* renamed from: n, reason: collision with root package name */
        private final androidx.loader.content.b f5645n;

        /* renamed from: o, reason: collision with root package name */
        private n f5646o;

        /* renamed from: p, reason: collision with root package name */
        private C0043b f5647p;

        /* renamed from: q, reason: collision with root package name */
        private androidx.loader.content.b f5648q;

        a(int i4, Bundle bundle, androidx.loader.content.b bVar, androidx.loader.content.b bVar2) {
            this.f5643l = i4;
            this.f5644m = bundle;
            this.f5645n = bVar;
            this.f5648q = bVar2;
            bVar.registerListener(i4, this);
        }

        @Override // androidx.loader.content.b.InterfaceC0045b
        public void a(androidx.loader.content.b bVar, Object obj) {
            if (b.f5641c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                n(obj);
                return;
            }
            if (b.f5641c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            l(obj);
        }

        @Override // androidx.lifecycle.LiveData
        protected void j() {
            if (b.f5641c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f5645n.startLoading();
        }

        @Override // androidx.lifecycle.LiveData
        protected void k() {
            if (b.f5641c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f5645n.stopLoading();
        }

        @Override // androidx.lifecycle.LiveData
        public void m(t tVar) {
            super.m(tVar);
            this.f5646o = null;
            this.f5647p = null;
        }

        @Override // androidx.lifecycle.s, androidx.lifecycle.LiveData
        public void n(Object obj) {
            super.n(obj);
            androidx.loader.content.b bVar = this.f5648q;
            if (bVar != null) {
                bVar.reset();
                this.f5648q = null;
            }
        }

        androidx.loader.content.b o(boolean z4) {
            if (b.f5641c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f5645n.cancelLoad();
            this.f5645n.abandon();
            C0043b c0043b = this.f5647p;
            if (c0043b != null) {
                m(c0043b);
                if (z4) {
                    c0043b.d();
                }
            }
            this.f5645n.unregisterListener(this);
            if ((c0043b == null || c0043b.c()) && !z4) {
                return this.f5645n;
            }
            this.f5645n.reset();
            return this.f5648q;
        }

        public void p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f5643l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f5644m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f5645n);
            this.f5645n.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f5647p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f5647p);
                this.f5647p.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(q().dataToString(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(g());
        }

        androidx.loader.content.b q() {
            return this.f5645n;
        }

        void r() {
            n nVar = this.f5646o;
            C0043b c0043b = this.f5647p;
            if (nVar == null || c0043b == null) {
                return;
            }
            super.m(c0043b);
            h(nVar, c0043b);
        }

        androidx.loader.content.b s(n nVar, a.InterfaceC0042a interfaceC0042a) {
            C0043b c0043b = new C0043b(this.f5645n, interfaceC0042a);
            h(nVar, c0043b);
            t tVar = this.f5647p;
            if (tVar != null) {
                m(tVar);
            }
            this.f5646o = nVar;
            this.f5647p = c0043b;
            return this.f5645n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f5643l);
            sb.append(" : ");
            Class<?> cls = this.f5645n.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0043b implements t {
        private final androidx.loader.content.b a;

        /* renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0042a f5649b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f5650c = false;

        C0043b(androidx.loader.content.b bVar, a.InterfaceC0042a interfaceC0042a) {
            this.a = bVar;
            this.f5649b = interfaceC0042a;
        }

        @Override // androidx.lifecycle.t
        public void a(Object obj) {
            if (b.f5641c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.a + ": " + this.a.dataToString(obj));
            }
            this.f5650c = true;
            this.f5649b.onLoadFinished(this.a, obj);
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f5650c);
        }

        boolean c() {
            return this.f5650c;
        }

        void d() {
            if (this.f5650c) {
                if (b.f5641c) {
                    Log.v("LoaderManager", "  Resetting: " + this.a);
                }
                this.f5649b.onLoaderReset(this.a);
            }
        }

        public String toString() {
            return this.f5649b.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends f0 {

        /* renamed from: f, reason: collision with root package name */
        private static final g0.b f5651f = new a();

        /* renamed from: d, reason: collision with root package name */
        private i f5652d = new i();

        /* renamed from: e, reason: collision with root package name */
        private boolean f5653e = false;

        /* loaded from: classes.dex */
        static class a implements g0.b {
            a() {
            }

            @Override // androidx.lifecycle.g0.b
            public /* synthetic */ f0 a(Class cls, u0.a aVar) {
                return h0.b(this, cls, aVar);
            }

            @Override // androidx.lifecycle.g0.b
            public f0 b(Class cls) {
                return new c();
            }
        }

        c() {
        }

        static c h(j0 j0Var) {
            return (c) new g0(j0Var, f5651f).a(c.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.f0
        public void d() {
            super.d();
            int k4 = this.f5652d.k();
            for (int i4 = 0; i4 < k4; i4++) {
                ((a) this.f5652d.l(i4)).o(true);
            }
            this.f5652d.c();
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f5652d.k() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i4 = 0; i4 < this.f5652d.k(); i4++) {
                    a aVar = (a) this.f5652d.l(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f5652d.i(i4));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void g() {
            this.f5653e = false;
        }

        a i(int i4) {
            return (a) this.f5652d.f(i4);
        }

        boolean j() {
            return this.f5653e;
        }

        void k() {
            int k4 = this.f5652d.k();
            for (int i4 = 0; i4 < k4; i4++) {
                ((a) this.f5652d.l(i4)).r();
            }
        }

        void l(int i4, a aVar) {
            this.f5652d.j(i4, aVar);
        }

        void m() {
            this.f5653e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(n nVar, j0 j0Var) {
        this.a = nVar;
        this.f5642b = c.h(j0Var);
    }

    private androidx.loader.content.b e(int i4, Bundle bundle, a.InterfaceC0042a interfaceC0042a, androidx.loader.content.b bVar) {
        try {
            this.f5642b.m();
            androidx.loader.content.b onCreateLoader = interfaceC0042a.onCreateLoader(i4, bundle);
            if (onCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (onCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
            }
            a aVar = new a(i4, bundle, onCreateLoader, bVar);
            if (f5641c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f5642b.l(i4, aVar);
            this.f5642b.g();
            return aVar.s(this.a, interfaceC0042a);
        } catch (Throwable th) {
            this.f5642b.g();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f5642b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public androidx.loader.content.b c(int i4, Bundle bundle, a.InterfaceC0042a interfaceC0042a) {
        if (this.f5642b.j()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a i5 = this.f5642b.i(i4);
        if (f5641c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (i5 == null) {
            return e(i4, bundle, interfaceC0042a, null);
        }
        if (f5641c) {
            Log.v("LoaderManager", "  Re-using existing loader " + i5);
        }
        return i5.s(this.a, interfaceC0042a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f5642b.k();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
