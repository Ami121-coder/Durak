package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class s {
    private final Executor a;

    /* renamed from: b, reason: collision with root package name */
    private final l7.a f2044b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f2045c;

    /* renamed from: d, reason: collision with root package name */
    private int f2046d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2047e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2048f;

    /* renamed from: g, reason: collision with root package name */
    private final List f2049g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f2050h;

    public s(Executor executor, l7.a aVar) {
        kotlin.jvm.internal.p.i(executor, "executor");
        kotlin.jvm.internal.p.i(aVar, "reportFullyDrawn");
        this.a = executor;
        this.f2044b = aVar;
        this.f2045c = new Object();
        this.f2049g = new ArrayList();
        this.f2050h = new Runnable() { // from class: androidx.activity.r
            @Override // java.lang.Runnable
            public final void run() {
                s.d(s.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(s sVar) {
        kotlin.jvm.internal.p.i(sVar, "this$0");
        synchronized (sVar.f2045c) {
            try {
                sVar.f2047e = false;
                if (sVar.f2046d == 0 && !sVar.f2048f) {
                    sVar.f2044b.invoke();
                    sVar.b();
                }
                z6.q qVar = z6.q.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f2045c) {
            try {
                this.f2048f = true;
                Iterator it = this.f2049g.iterator();
                while (it.hasNext()) {
                    ((l7.a) it.next()).invoke();
                }
                this.f2049g.clear();
                z6.q qVar = z6.q.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z4;
        synchronized (this.f2045c) {
            z4 = this.f2048f;
        }
        return z4;
    }
}
