package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.k;
import com.badlogic.gdx.net.HttpStatus;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import s3.j;
import z3.g;
import z3.h;
import z3.p;
import z3.q;
import z3.t;

/* loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* renamed from: b, reason: collision with root package name */
    private static final String f8660b = k.f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static String a(p pVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.a, pVar.f15027c, num, pVar.f15026b.name(), str, str2);
    }

    private static String c(z3.k kVar, t tVar, h hVar, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            g b2 = hVar.b(pVar.a);
            sb.append(a(pVar, TextUtils.join(",", kVar.b(pVar.a)), b2 != null ? Integer.valueOf(b2.f15009b) : null, TextUtils.join(",", tVar.b(pVar.a))));
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        WorkDatabase o2 = j.k(getApplicationContext()).o();
        q B = o2.B();
        z3.k z4 = o2.z();
        t C = o2.C();
        h y4 = o2.y();
        List c2 = B.c(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List p4 = B.p();
        List j2 = B.j(HttpStatus.SC_OK);
        if (c2 != null && !c2.isEmpty()) {
            k c4 = k.c();
            String str = f8660b;
            c4.d(str, "Recently completed work:\n\n", new Throwable[0]);
            k.c().d(str, c(z4, C, y4, c2), new Throwable[0]);
        }
        if (p4 != null && !p4.isEmpty()) {
            k c5 = k.c();
            String str2 = f8660b;
            c5.d(str2, "Running work:\n\n", new Throwable[0]);
            k.c().d(str2, c(z4, C, y4, p4), new Throwable[0]);
        }
        if (j2 != null && !j2.isEmpty()) {
            k c6 = k.c();
            String str3 = f8660b;
            c6.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            k.c().d(str3, c(z4, C, y4, j2), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
