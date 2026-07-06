package androidx.datastore.preferences;

import a7.r;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.p;
import l7.q;

@kotlin.coroutines.jvm.internal.d(c = "d", f = "a", l = {}, m = "%")
/* loaded from: classes.dex */
final class SharedPreferencesMigrationKt$getMigrationFunction$1 extends SuspendLambda implements q {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SharedPreferencesMigrationKt$getMigrationFunction$1(e7.c cVar) {
        super(3, cVar);
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(androidx.datastore.migrations.b bVar, androidx.datastore.preferences.core.c cVar, e7.c cVar2) {
        SharedPreferencesMigrationKt$getMigrationFunction$1 sharedPreferencesMigrationKt$getMigrationFunction$1 = new SharedPreferencesMigrationKt$getMigrationFunction$1(cVar2);
        sharedPreferencesMigrationKt$getMigrationFunction$1.L$0 = bVar;
        sharedPreferencesMigrationKt$getMigrationFunction$1.L$1 = cVar;
        return sharedPreferencesMigrationKt$getMigrationFunction$1.invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        androidx.datastore.migrations.b bVar = (androidx.datastore.migrations.b) this.L$0;
        androidx.datastore.preferences.core.c cVar = (androidx.datastore.preferences.core.c) this.L$1;
        Set keySet = cVar.a().keySet();
        ArrayList arrayList = new ArrayList(r.u(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((c.a) it.next()).a());
        }
        Map a = bVar.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : a.entrySet()) {
            if (!arrayList.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        MutablePreferences d3 = cVar.d();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Boolean) {
                d3.j(f.a(str), value);
            } else if (value instanceof Float) {
                d3.j(f.d(str), value);
            } else if (value instanceof Integer) {
                d3.j(f.e(str), value);
            } else if (value instanceof Long) {
                d3.j(f.f(str), value);
            } else if (value instanceof String) {
                d3.j(f.g(str), value);
            } else if (value instanceof Set) {
                c.a h4 = f.h(str);
                p.g(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                d3.j(h4, (Set) value);
            }
        }
        return d3.e();
    }
}
