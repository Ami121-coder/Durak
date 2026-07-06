package g1;

import b1.h;
import h1.i;
import h1.j;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class f {
    public static h a(j jVar, String str, i iVar, int i4, Map map) {
        return new h.b().i(iVar.b(str)).h(iVar.a).g(iVar.f9352b).f(b(jVar, iVar)).b(i4).e(map).a();
    }

    public static String b(j jVar, i iVar) {
        String k4 = jVar.k();
        return k4 != null ? k4 : iVar.b(((h1.b) jVar.f9356c.get(0)).a).toString();
    }
}
