package androidx.datastore.core;

import androidx.datastore.core.p;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.w1;

@kotlin.coroutines.jvm.internal.d(c = "I", f = "-", l = {169}, m = "%")
/* loaded from: classes.dex */
final class DataStoreImpl$updateData$2 extends SuspendLambda implements l7.p {
    final /* synthetic */ l7.p $transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$updateData$2(DataStoreImpl dataStoreImpl, l7.p pVar, e7.c cVar) {
        super(2, cVar);
        this.this$0 = dataStoreImpl;
        this.$transform = pVar;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        DataStoreImpl$updateData$2 dataStoreImpl$updateData$2 = new DataStoreImpl$updateData$2(this.this$0, this.$transform, cVar);
        dataStoreImpl$updateData$2.L$0 = obj;
        return dataStoreImpl$updateData$2;
    }

    public final Object invoke(n0 n0Var, e7.c cVar) {
        return create(n0Var, cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        SimpleActor simpleActor;
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 == 0) {
            kotlin.g.b(obj);
            n0 n0Var = (n0) this.L$0;
            kotlinx.coroutines.x c2 = kotlinx.coroutines.z.c((w1) null, 1, (Object) null);
            p.a aVar = new p.a(this.$transform, c2, this.this$0.f4810h.a(), n0Var.getCoroutineContext());
            simpleActor = this.this$0.f4814l;
            simpleActor.e(aVar);
            this.label = 1;
            obj = c2.Q(this);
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
