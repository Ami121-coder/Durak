package a4;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import s3.d;

/* loaded from: classes.dex */
public class m implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    private static final String f1918e = androidx.work.k.f("StopWorkRunnable");

    /* renamed from: b, reason: collision with root package name */
    private final s3.j f1919b;

    /* renamed from: c, reason: collision with root package name */
    private final String f1920c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1921d;

    public m(s3.j jVar, String str, boolean z4) {
        this.f1919b = jVar;
        this.f1920c = str;
        this.f1921d = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean o2;
        WorkDatabase o4 = this.f1919b.o();
        d m4 = this.f1919b.m();
        z3.q B = o4.B();
        o4.c();
        try {
            boolean h4 = m4.h(this.f1920c);
            if (this.f1921d) {
                o2 = this.f1919b.m().n(this.f1920c);
            } else {
                if (!h4 && B.f(this.f1920c) == WorkInfo$State.RUNNING) {
                    B.b(WorkInfo$State.ENQUEUED, this.f1920c);
                }
                o2 = this.f1919b.m().o(this.f1920c);
            }
            androidx.work.k.c().a(f1918e, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f1920c, Boolean.valueOf(o2)), new Throwable[0]);
            o4.r();
            o4.g();
        } catch (Throwable th) {
            o4.g();
            throw th;
        }
    }
}
