package androidx.datastore.preferences.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import l7.p;
import z6.q;

@kotlin.coroutines.jvm.internal.d(c = "h", f = "i", l = {358}, m = "%")
/* loaded from: classes.dex */
final class PreferencesKt$edit$2 extends SuspendLambda implements p {
    final /* synthetic */ p $transform;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferencesKt$edit$2(p pVar, e7.c cVar) {
        super(2, cVar);
        this.$transform = pVar;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        PreferencesKt$edit$2 preferencesKt$edit$2 = new PreferencesKt$edit$2(this.$transform, cVar);
        preferencesKt$edit$2.L$0 = obj;
        return preferencesKt$edit$2;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(c cVar, e7.c cVar2) {
        return create(cVar, cVar2).invokeSuspend(q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            g.b(obj);
            return mutablePreferences;
        }
        g.b(obj);
        MutablePreferences d3 = ((c) this.L$0).d();
        p pVar = this.$transform;
        this.L$0 = d3;
        this.label = 1;
        return pVar.invoke(d3, this) == f4 ? f4 : d3;
    }
}
