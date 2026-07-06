package androidx.datastore.preferences.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import l7.p;
import z6.q;

@kotlin.coroutines.jvm.internal.d(c = "f", f = "g", l = {94}, m = "%")
/* loaded from: classes.dex */
final class PreferenceDataStore$updateData$2 extends SuspendLambda implements p {
    final /* synthetic */ p $transform;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceDataStore$updateData$2(p pVar, e7.c cVar) {
        super(2, cVar);
        this.$transform = pVar;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        PreferenceDataStore$updateData$2 preferenceDataStore$updateData$2 = new PreferenceDataStore$updateData$2(this.$transform, cVar);
        preferenceDataStore$updateData$2.L$0 = obj;
        return preferenceDataStore$updateData$2;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(c cVar, e7.c cVar2) {
        return create(cVar, cVar2).invokeSuspend(q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 == 0) {
            g.b(obj);
            c cVar = (c) this.L$0;
            p pVar = this.$transform;
            this.label = 1;
            obj = pVar.invoke(cVar, this);
            if (obj == f4) {
                return f4;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        c cVar2 = (c) obj;
        kotlin.jvm.internal.p.g(cVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((MutablePreferences) cVar2).g();
        return cVar2;
    }
}
