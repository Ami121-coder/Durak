package v3;

import android.content.Context;
import androidx.work.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w3.c;
import w3.e;
import w3.f;
import w3.g;
import w3.h;

/* loaded from: classes.dex */
public class d implements c.a {

    /* renamed from: d, reason: collision with root package name */
    private static final String f14344d = k.f("WorkConstraintsTracker");
    private final c a;

    /* renamed from: b, reason: collision with root package name */
    private final w3.c[] f14345b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f14346c;

    public d(Context context, b4.a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = cVar;
        this.f14345b = new w3.c[]{new w3.a(applicationContext, aVar), new w3.b(applicationContext, aVar), new h(applicationContext, aVar), new w3.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f14346c = new Object();
    }

    @Override // w3.c.a
    public void a(List list) {
        synchronized (this.f14346c) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (c(str)) {
                        k.c().a(f14344d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                c cVar = this.a;
                if (cVar != null) {
                    cVar.f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // w3.c.a
    public void b(List list) {
        synchronized (this.f14346c) {
            try {
                c cVar = this.a;
                if (cVar != null) {
                    cVar.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        synchronized (this.f14346c) {
            try {
                for (w3.c cVar : this.f14345b) {
                    if (cVar.d(str)) {
                        k.c().a(f14344d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Iterable iterable) {
        synchronized (this.f14346c) {
            try {
                for (w3.c cVar : this.f14345b) {
                    cVar.g(null);
                }
                for (w3.c cVar2 : this.f14345b) {
                    cVar2.e(iterable);
                }
                for (w3.c cVar3 : this.f14345b) {
                    cVar3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f14346c) {
            try {
                for (w3.c cVar : this.f14345b) {
                    cVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
