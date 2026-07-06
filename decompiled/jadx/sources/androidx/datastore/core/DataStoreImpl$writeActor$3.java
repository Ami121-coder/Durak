package androidx.datastore.core;

import androidx.datastore.core.p;
import com.badlogic.gdx.net.HttpStatus;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "J", f = "-", l = {HttpStatus.SC_MULTI_STATUS}, m = "%")
/* loaded from: classes.dex */
public final class DataStoreImpl$writeActor$3 extends SuspendLambda implements l7.p {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeActor$3(DataStoreImpl dataStoreImpl, e7.c cVar) {
        super(2, cVar);
        this.this$0 = dataStoreImpl;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        DataStoreImpl$writeActor$3 dataStoreImpl$writeActor$3 = new DataStoreImpl$writeActor$3(this.this$0, cVar);
        dataStoreImpl$writeActor$3.L$0 = obj;
        return dataStoreImpl$writeActor$3;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(p.a aVar, e7.c cVar) {
        return create(aVar, cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object t4;
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 == 0) {
            kotlin.g.b(obj);
            p.a aVar = (p.a) this.L$0;
            DataStoreImpl dataStoreImpl = this.this$0;
            this.label = 1;
            t4 = dataStoreImpl.t(aVar, this);
            if (t4 == f4) {
                return f4;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        return z6.q.a;
    }
}
