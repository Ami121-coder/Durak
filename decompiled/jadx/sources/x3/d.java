package x3;

import android.content.Context;
import androidx.work.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: f, reason: collision with root package name */
    private static final String f14547f = k.f("ConstraintTracker");
    protected final b4.a a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f14548b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f14549c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Set f14550d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    Object f14551e;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f14552b;

        a(List list) {
            this.f14552b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f14552b.iterator();
            while (it.hasNext()) {
                ((v3.a) it.next()).a(d.this.f14551e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, b4.a aVar) {
        this.f14548b = context.getApplicationContext();
        this.a = aVar;
    }

    public void a(v3.a aVar) {
        synchronized (this.f14549c) {
            try {
                if (this.f14550d.add(aVar)) {
                    if (this.f14550d.size() == 1) {
                        this.f14551e = b();
                        k.c().a(f14547f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f14551e), new Throwable[0]);
                        e();
                    }
                    aVar.a(this.f14551e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Object b();

    public void c(v3.a aVar) {
        synchronized (this.f14549c) {
            try {
                if (this.f14550d.remove(aVar) && this.f14550d.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Object obj) {
        synchronized (this.f14549c) {
            try {
                Object obj2 = this.f14551e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.f14551e = obj;
                    this.a.a().execute(new a(new ArrayList(this.f14550d)));
                }
            } finally {
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
