package androidx.datastore.core;

import com.badlogic.gdx.net.HttpStatus;
import kotlin.coroutines.jvm.internal.SuspendLambda;

@kotlin.coroutines.jvm.internal.d(c = ";", f = "-", l = {HttpStatus.SC_REQUESTED_RANGE_NOT_SATISFIABLE}, m = "%")
/* loaded from: classes.dex */
final class DataStoreImpl$doWithWriteFileLock$3 extends SuspendLambda implements l7.l {
    final /* synthetic */ l7.l $block;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$doWithWriteFileLock$3(l7.l lVar, e7.c cVar) {
        super(1, cVar);
        this.$block = lVar;
    }

    public final e7.c create(e7.c cVar) {
        return new DataStoreImpl$doWithWriteFileLock$3(this.$block, cVar);
    }

    public final Object invoke(e7.c cVar) {
        return create(cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 == 0) {
            kotlin.g.b(obj);
            l7.l lVar = this.$block;
            this.label = 1;
            obj = lVar.invoke(this);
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
