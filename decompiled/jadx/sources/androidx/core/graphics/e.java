package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.res.e;
import androidx.core.content.res.h;
import c0.h;

/* loaded from: classes.dex */
public abstract class e {
    private static final k a;

    /* renamed from: b, reason: collision with root package name */
    private static final androidx.collection.g f4590b;

    /* loaded from: classes.dex */
    public static class a extends h.c {
        private h.e a;

        public a(h.e eVar) {
            this.a = eVar;
        }

        @Override // c0.h.c
        public void a(int i4) {
            h.e eVar = this.a;
            if (eVar != null) {
                eVar.f(i4);
            }
        }

        @Override // c0.h.c
        public void b(Typeface typeface) {
            h.e eVar = this.a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            a = new j();
        } else if (i4 >= 28) {
            a = new i();
        } else if (i4 >= 26) {
            a = new h();
        } else if (i4 < 24 || !g.j()) {
            a = new f();
        } else {
            a = new g();
        }
        f4590b = new androidx.collection.g(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i4) {
        if (context != null) {
            return Typeface.create(typeface, i4);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, h.b[] bVarArr, int i4) {
        return a.b(context, cancellationSignal, bVarArr, i4);
    }

    public static Typeface c(Context context, e.b bVar, Resources resources, int i4, String str, int i5, int i6, h.e eVar, Handler handler, boolean z4) {
        Typeface a3;
        if (bVar instanceof e.C0021e) {
            e.C0021e c0021e = (e.C0021e) bVar;
            Typeface g4 = g(c0021e.c());
            if (g4 != null) {
                if (eVar != null) {
                    eVar.d(g4, handler);
                }
                return g4;
            }
            a3 = c0.h.c(context, c0021e.b(), i6, !z4 ? eVar != null : c0021e.a() != 0, z4 ? c0021e.d() : -1, h.e.e(handler), new a(eVar));
        } else {
            a3 = a.a(context, (e.c) bVar, resources, i6);
            if (eVar != null) {
                if (a3 != null) {
                    eVar.d(a3, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (a3 != null) {
            f4590b.put(e(resources, i4, str, i5, i6), a3);
        }
        return a3;
    }

    public static Typeface d(Context context, Resources resources, int i4, String str, int i5, int i6) {
        Typeface d3 = a.d(context, resources, i4, str, i6);
        if (d3 != null) {
            f4590b.put(e(resources, i4, str, i5, i6), d3);
        }
        return d3;
    }

    private static String e(Resources resources, int i4, String str, int i5, int i6) {
        return resources.getResourcePackageName(i4) + '-' + str + '-' + i5 + '-' + i4 + '-' + i6;
    }

    public static Typeface f(Resources resources, int i4, String str, int i5, int i6) {
        return (Typeface) f4590b.get(e(resources, i4, str, i5, i6));
    }

    private static Typeface g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
