package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "F", f = "-", l = {218, 226}, m = "%")
/* loaded from: classes.dex */
public final class DataStoreImpl$readState$2 extends SuspendLambda implements l7.p {
    final /* synthetic */ boolean $requireLock;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readState$2(DataStoreImpl dataStoreImpl, boolean z4, e7.c cVar) {
        super(2, cVar);
        this.this$0 = dataStoreImpl;
        this.$requireLock = z4;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        return new DataStoreImpl$readState$2(this.this$0, this.$requireLock, cVar);
    }

    public final Object invoke(n0 n0Var, e7.c cVar) {
        return create(n0Var, cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object v4;
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        try {
            if (i4 == 0) {
                kotlin.g.b(obj);
                if (this.this$0.f4810h.a() instanceof k) {
                    return this.this$0.f4810h.a();
                }
                DataStoreImpl dataStoreImpl = this.this$0;
                this.label = 1;
                v4 = dataStoreImpl.v(this);
                if (v4 == f4) {
                    return f4;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.g.b(obj);
                    return (t) obj;
                }
                kotlin.g.b(obj);
            }
            DataStoreImpl dataStoreImpl2 = this.this$0;
            boolean z4 = this.$requireLock;
            this.label = 2;
            obj = dataStoreImpl2.w(z4, this);
            if (obj == f4) {
                return f4;
            }
            return (t) obj;
        } catch (Throwable th) {
            return new q(th, -1);
        }
    }
}
