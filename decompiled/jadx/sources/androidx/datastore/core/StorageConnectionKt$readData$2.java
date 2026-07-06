package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

@kotlin.coroutines.jvm.internal.d(c = "^", f = "_", l = {74}, m = "%")
/* loaded from: classes.dex */
final class StorageConnectionKt$readData$2 extends SuspendLambda implements l7.q {
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StorageConnectionKt$readData$2(e7.c cVar) {
        super(3, cVar);
    }

    public final Object g(r rVar, boolean z4, e7.c cVar) {
        StorageConnectionKt$readData$2 storageConnectionKt$readData$2 = new StorageConnectionKt$readData$2(cVar);
        storageConnectionKt$readData$2.L$0 = rVar;
        return storageConnectionKt$readData$2.invokeSuspend(z6.q.a);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return g((r) obj, ((Boolean) obj2).booleanValue(), (e7.c) obj3);
    }

    public final Object invokeSuspend(Object obj) {
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 == 0) {
            kotlin.g.b(obj);
            r rVar = (r) this.L$0;
            this.label = 1;
            obj = rVar.c(this);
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
