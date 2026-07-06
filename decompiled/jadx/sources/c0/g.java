package c0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import c0.h;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class g {
    static final androidx.collection.g a = new androidx.collection.g(16);

    /* renamed from: b, reason: collision with root package name */
    private static final ExecutorService f8728b = i.a("fonts-androidx", 10, AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND);

    /* renamed from: c, reason: collision with root package name */
    static final Object f8729c = new Object();

    /* renamed from: d, reason: collision with root package name */
    static final androidx.collection.h f8730d = new androidx.collection.h();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Callable {
        final /* synthetic */ String a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f8731b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f8732c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8733d;

        a(String str, Context context, f fVar, int i4) {
            this.a = str;
            this.f8731b = context;
            this.f8732c = fVar;
            this.f8733d = i4;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return g.c(this.a, this.f8731b, this.f8732c, this.f8733d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements d0.a {
        final /* synthetic */ c0.a a;

        b(c0.a aVar) {
            this.a = aVar;
        }

        @Override // d0.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.a.b(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Callable {
        final /* synthetic */ String a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f8734b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f8735c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8736d;

        c(String str, Context context, f fVar, int i4) {
            this.a = str;
            this.f8734b = context;
            this.f8735c = fVar;
            this.f8736d = i4;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return g.c(this.a, this.f8734b, this.f8735c, this.f8736d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements d0.a {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // d0.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (g.f8729c) {
                try {
                    androidx.collection.h hVar = g.f8730d;
                    ArrayList arrayList = (ArrayList) hVar.get(this.a);
                    if (arrayList == null) {
                        return;
                    }
                    hVar.remove(this.a);
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((d0.a) arrayList.get(i4)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class e {
        final Typeface a;

        /* renamed from: b, reason: collision with root package name */
        final int f8737b;

        e(int i4) {
            this.a = null;
            this.f8737b = i4;
        }

        e(Typeface typeface) {
            this.a = typeface;
            this.f8737b = 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a() {
            return this.f8737b == 0;
        }
    }

    private static String a(f fVar, int i4) {
        return fVar.d() + "-" + i4;
    }

    private static int b(h.a aVar) {
        int i4 = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        h.b[] b2 = aVar.b();
        if (b2 != null && b2.length != 0) {
            i4 = 0;
            for (h.b bVar : b2) {
                int b5 = bVar.b();
                if (b5 != 0) {
                    if (b5 < 0) {
                        return -3;
                    }
                    return b5;
                }
            }
        }
        return i4;
    }

    static e c(String str, Context context, f fVar, int i4) {
        androidx.collection.g gVar = a;
        Typeface typeface = (Typeface) gVar.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            h.a e4 = c0.e.e(context, fVar, (CancellationSignal) null);
            int b2 = b(e4);
            if (b2 != 0) {
                return new e(b2);
            }
            Typeface b5 = androidx.core.graphics.e.b(context, null, e4.b(), i4);
            if (b5 == null) {
                return new e(-3);
            }
            gVar.put(str, b5);
            return new e(b5);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface d(Context context, f fVar, int i4, Executor executor, c0.a aVar) {
        String a3 = a(fVar, i4);
        Typeface typeface = (Typeface) a.get(a3);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f8729c) {
            try {
                androidx.collection.h hVar = f8730d;
                ArrayList arrayList = (ArrayList) hVar.get(a3);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                hVar.put(a3, arrayList2);
                c cVar = new c(a3, context, fVar, i4);
                if (executor == null) {
                    executor = f8728b;
                }
                i.b(executor, cVar, new d(a3));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface e(Context context, f fVar, c0.a aVar, int i4, int i5) {
        String a3 = a(fVar, i4);
        Typeface typeface = (Typeface) a.get(a3);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i5 == -1) {
            e c2 = c(a3, context, fVar, i4);
            aVar.b(c2);
            return c2.a;
        }
        try {
            e eVar = (e) i.c(f8728b, new a(a3, context, fVar, i4), i5);
            aVar.b(eVar);
            return eVar.a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }
}
