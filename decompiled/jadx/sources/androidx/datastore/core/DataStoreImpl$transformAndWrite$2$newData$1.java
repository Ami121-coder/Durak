package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;

@kotlin.coroutines.jvm.internal.d(c = "G", f = "-", l = {331}, m = "%")
/* loaded from: classes.dex */
final class DataStoreImpl$transformAndWrite$2$newData$1 extends SuspendLambda implements l7.p {
    final /* synthetic */ e $curData;
    final /* synthetic */ l7.p $transform;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$transformAndWrite$2$newData$1(l7.p pVar, e eVar, e7.c cVar) {
        super(2, cVar);
        this.$transform = pVar;
        this.$curData = eVar;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        return new DataStoreImpl$transformAndWrite$2$newData$1(this.$transform, this.$curData, cVar);
    }

    public final Object invoke(n0 n0Var, e7.c cVar) {
        return create(n0Var, cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 == 0) {
            kotlin.g.b(obj);
            l7.p pVar = this.$transform;
            Object c2 = this.$curData.c();
            this.label = 1;
            obj = pVar.invoke(c2, this);
            if (obj == f4) {
                return f4;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        return obj;
    }
}
