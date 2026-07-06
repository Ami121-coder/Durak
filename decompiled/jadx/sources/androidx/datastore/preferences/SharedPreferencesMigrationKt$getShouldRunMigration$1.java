package androidx.datastore.preferences;

import a7.r;
import androidx.datastore.preferences.core.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import l7.p;
import z6.q;

@kotlin.coroutines.jvm.internal.d(c = "e", f = "a", l = {}, m = "%")
/* loaded from: classes.dex */
final class SharedPreferencesMigrationKt$getShouldRunMigration$1 extends SuspendLambda implements p {
    final /* synthetic */ Set<String> $keysToMigrate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigrationKt$getShouldRunMigration$1(Set set, e7.c cVar) {
        super(2, cVar);
        this.$keysToMigrate = set;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        SharedPreferencesMigrationKt$getShouldRunMigration$1 sharedPreferencesMigrationKt$getShouldRunMigration$1 = new SharedPreferencesMigrationKt$getShouldRunMigration$1(this.$keysToMigrate, cVar);
        sharedPreferencesMigrationKt$getShouldRunMigration$1.L$0 = obj;
        return sharedPreferencesMigrationKt$getShouldRunMigration$1;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(androidx.datastore.preferences.core.c cVar, e7.c cVar2) {
        return create(cVar, cVar2).invokeSuspend(q.a);
    }

    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        Set keySet = ((androidx.datastore.preferences.core.c) this.L$0).a().keySet();
        ArrayList arrayList = new ArrayList(r.u(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((c.a) it.next()).a());
        }
        boolean z4 = true;
        if (this.$keysToMigrate != SharedPreferencesMigrationKt.c()) {
            Set<String> set = this.$keysToMigrate;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it2 = set.iterator();
                while (it2.hasNext()) {
                    if (!arrayList.contains((String) it2.next())) {
                        break;
                    }
                }
            }
            z4 = false;
        }
        return kotlin.coroutines.jvm.internal.a.a(z4);
    }
}
