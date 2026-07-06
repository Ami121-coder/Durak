package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import z3.p;

/* loaded from: classes.dex */
class c {

    /* renamed from: e, reason: collision with root package name */
    private static final String f8569e = k.f("ConstraintsCmdHandler");
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8570b;

    /* renamed from: c, reason: collision with root package name */
    private final e f8571c;

    /* renamed from: d, reason: collision with root package name */
    private final v3.d f8572d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, int i4, e eVar) {
        this.a = context;
        this.f8570b = i4;
        this.f8571c = eVar;
        this.f8572d = new v3.d(context, eVar.f(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        List<p> d3 = this.f8571c.g().o().B().d();
        ConstraintProxy.a(this.a, d3);
        this.f8572d.d(d3);
        ArrayList arrayList = new ArrayList(d3.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (p pVar : d3) {
            String str = pVar.a;
            if (currentTimeMillis >= pVar.a() && (!pVar.b() || this.f8572d.c(str))) {
                arrayList.add(pVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((p) it.next()).a;
            Intent b2 = b.b(this.a, str2);
            k.c().a(f8569e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            e eVar = this.f8571c;
            eVar.k(new e.b(eVar, b2, this.f8570b));
        }
        this.f8572d.e();
    }
}
