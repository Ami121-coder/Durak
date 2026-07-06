package u0;

import androidx.lifecycle.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.p;
import l7.l;

/* loaded from: classes.dex */
public final class c {
    private final List a = new ArrayList();

    public final void a(s7.c cVar, l lVar) {
        p.i(cVar, "clazz");
        p.i(lVar, "initializer");
        this.a.add(new f(k7.a.a(cVar), lVar));
    }

    public final g0.b b() {
        f[] fVarArr = (f[]) this.a.toArray(new f[0]);
        return new b((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
