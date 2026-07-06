package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleServiceEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: io.appmetrica.analytics.impl.gd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0327gd extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f11335b;

    public C0327gd(Y4 y4) {
        super(y4);
        String b2 = y4.b().b();
        b2 = b2 == null ? Application.s("ﮚ") : b2;
        kotlin.jvm.internal.w wVar = kotlin.jvm.internal.w.a;
        String.format(Application.s("ﮛ"), Arrays.copyOf(new Object[]{b2}, 1));
        LinkedHashMap a = C0526oa.k().o().a(b2);
        ArrayList arrayList = new ArrayList(a.size());
        for (Map.Entry entry : a.entrySet()) {
            arrayList.add(z6.g.a(entry.getValue(), new Tc(y4, (String) entry.getKey())));
        }
        this.f11335b = arrayList;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        if (!this.a.f10829t.c()) {
            return false;
        }
        ArrayList arrayList = this.f11335b;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ModuleServiceEventHandler moduleServiceEventHandler = (ModuleServiceEventHandler) pair.a();
            Tc tc = (Tc) pair.b();
            if (moduleServiceEventHandler.handle(new Wc(tc.f10600b, tc.a, new Vc(tc.f10602d, tc.f10601c, q5)), q5)) {
                return true;
            }
        }
        return false;
    }
}
