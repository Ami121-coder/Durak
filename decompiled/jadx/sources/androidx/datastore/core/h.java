package androidx.datastore.core;

import java.util.List;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.w1;

/* loaded from: classes.dex */
public final class h {
    public static final h a = new h();

    private h() {
    }

    public static /* synthetic */ g c(h hVar, s sVar, m0.b bVar, List list, n0 n0Var, l7.a aVar, int i4, Object obj) {
        m0.b bVar2 = (i4 & 2) != 0 ? null : bVar;
        if ((i4 & 4) != 0) {
            list = a7.r.j();
        }
        List list2 = list;
        if ((i4 & 8) != 0) {
            n0Var = o0.a(a1.b().plus(p2.b((w1) null, 1, (Object) null)));
        }
        return hVar.a(sVar, bVar2, list2, n0Var, aVar);
    }

    public final g a(s sVar, m0.b bVar, List list, n0 n0Var, l7.a aVar) {
        kotlin.jvm.internal.p.i(sVar, "serializer");
        kotlin.jvm.internal.p.i(list, "migrations");
        kotlin.jvm.internal.p.i(n0Var, "scope");
        kotlin.jvm.internal.p.i(aVar, "produceFile");
        return b(new FileStorage(sVar, null, aVar, 2, null), bVar, list, n0Var);
    }

    public final g b(u uVar, m0.b bVar, List list, n0 n0Var) {
        kotlin.jvm.internal.p.i(uVar, "storage");
        kotlin.jvm.internal.p.i(list, "migrations");
        kotlin.jvm.internal.p.i(n0Var, "scope");
        d dVar = bVar;
        if (bVar == null) {
            dVar = new m0.a();
        }
        return new DataStoreImpl(uVar, a7.r.e(DataMigrationInitializer.a.b(list)), dVar, n0Var);
    }
}
