package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.sd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0628sd {
    public static ArrayList a() {
        C0198bd c0198bd;
        List<String> a = C0215c4.l().f11012m.a();
        ArrayList arrayList = new ArrayList(a7.r.u(a, 10));
        for (String str : a) {
            Object loadAndInstantiateClassWithDefaultConstructor = ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor(str, ModuleClientEntryPoint.class);
            if (loadAndInstantiateClassWithDefaultConstructor == null) {
                c0198bd = new C0198bd(str, false);
            } else {
                C0215c4.l().m().f10882b.add((ModuleClientEntryPoint) loadAndInstantiateClassWithDefaultConstructor);
                c0198bd = new C0198bd(str, true);
            }
            arrayList.add(c0198bd);
        }
        return arrayList;
    }
}
