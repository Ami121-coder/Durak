package s3;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.badlogic.gdx.net.HttpStatus;
import java.util.Iterator;
import java.util.List;
import u3.l;
import z3.p;
import z3.q;

/* loaded from: classes.dex */
public abstract class f {
    private static final String a = androidx.work.k.f("Schedulers");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e a(Context context, j jVar) {
        l lVar = new l(context, jVar);
        a4.g.a(context, SystemJobService.class, true);
        androidx.work.k.c().a(a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return lVar;
    }

    public static void b(androidx.work.a aVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        q B = workDatabase.B();
        workDatabase.c();
        try {
            List n4 = B.n(aVar.h());
            List j2 = B.j(HttpStatus.SC_OK);
            if (n4 != null && n4.size() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it = n4.iterator();
                while (it.hasNext()) {
                    B.l(((p) it.next()).a, currentTimeMillis);
                }
            }
            workDatabase.r();
            workDatabase.g();
            if (n4 != null && n4.size() > 0) {
                p[] pVarArr = (p[]) n4.toArray(new p[n4.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    e eVar = (e) it2.next();
                    if (eVar.d()) {
                        eVar.a(pVarArr);
                    }
                }
            }
            if (j2 == null || j2.size() <= 0) {
                return;
            }
            p[] pVarArr2 = (p[]) j2.toArray(new p[j2.size()]);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                e eVar2 = (e) it3.next();
                if (!eVar2.d()) {
                    eVar2.a(pVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
