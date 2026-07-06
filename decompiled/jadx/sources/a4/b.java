package a4;

import android.text.TextUtils;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.m;
import java.util.List;
import s3.c;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    private static final String f1906d = androidx.work.k.f("EnqueueRunnable");

    /* renamed from: b, reason: collision with root package name */
    private final s3.g f1907b;

    /* renamed from: c, reason: collision with root package name */
    private final c f1908c = new c();

    public b(s3.g gVar) {
        this.f1907b = gVar;
    }

    private static boolean b(s3.g gVar) {
        boolean c2 = c(gVar.g(), gVar.f(), (String[]) s3.g.l(gVar).toArray(new String[0]), gVar.d(), gVar.b());
        gVar.k();
        return c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean c(s3.j r16, java.util.List r17, java.lang.String[] r18, java.lang.String r19, androidx.work.ExistingWorkPolicy r20) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.b.c(s3.j, java.util.List, java.lang.String[], java.lang.String, androidx.work.ExistingWorkPolicy):boolean");
    }

    private static boolean e(s3.g gVar) {
        List<s3.g> e4 = gVar.e();
        boolean z4 = false;
        if (e4 != null) {
            boolean z5 = false;
            for (s3.g gVar2 : e4) {
                if (gVar2.j()) {
                    androidx.work.k.c().h(f1906d, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.c())), new Throwable[0]);
                } else {
                    z5 |= e(gVar2);
                }
            }
            z4 = z5;
        }
        return b(gVar) | z4;
    }

    private static void g(z3.p pVar) {
        androidx.work.b bVar = pVar.f15034j;
        String str = pVar.f15027c;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (bVar.f() || bVar.i()) {
            d.a aVar = new d.a();
            aVar.c(pVar.f15029e).e("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
            pVar.f15027c = ConstraintTrackingWorker.class.getName();
            pVar.f15029e = aVar.a();
        }
    }

    public boolean a() {
        WorkDatabase o2 = this.f1907b.g().o();
        o2.c();
        try {
            boolean e4 = e(this.f1907b);
            o2.r();
            return e4;
        } finally {
            o2.g();
        }
    }

    public androidx.work.m d() {
        return this.f1908c;
    }

    public void f() {
        s3.j g4 = this.f1907b.g();
        s3.f.b(g4.i(), g4.o(), g4.n());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f1907b.h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f1907b));
            }
            if (a()) {
                g.a(this.f1907b.g().h(), RescheduleReceiver.class, true);
                f();
            }
            this.f1908c.a(androidx.work.m.a);
        } catch (Throwable th) {
            this.f1908c.a(new m.b.a(th));
        }
    }
}
