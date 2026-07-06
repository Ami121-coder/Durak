package x3;

import android.content.Context;

/* loaded from: classes.dex */
public class h {

    /* renamed from: e, reason: collision with root package name */
    private static h f14559e;
    private a a;

    /* renamed from: b, reason: collision with root package name */
    private b f14560b;

    /* renamed from: c, reason: collision with root package name */
    private f f14561c;

    /* renamed from: d, reason: collision with root package name */
    private g f14562d;

    private h(Context context, b4.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = new a(applicationContext, aVar);
        this.f14560b = new b(applicationContext, aVar);
        this.f14561c = new f(applicationContext, aVar);
        this.f14562d = new g(applicationContext, aVar);
    }

    public static synchronized h c(Context context, b4.a aVar) {
        h hVar;
        synchronized (h.class) {
            try {
                if (f14559e == null) {
                    f14559e = new h(context, aVar);
                }
                hVar = f14559e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public a a() {
        return this.a;
    }

    public b b() {
        return this.f14560b;
    }

    public f d() {
        return this.f14561c;
    }

    public g e() {
        return this.f14562d;
    }
}
