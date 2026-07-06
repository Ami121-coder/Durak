package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

@kotlin.coroutines.jvm.internal.d(c = "]", f = "Z", l = {}, m = "%")
/* loaded from: classes.dex */
final class SingleProcessCoordinator$updateNotifications$1 extends SuspendLambda implements l7.p {
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleProcessCoordinator$updateNotifications$1(e7.c cVar) {
        super(2, cVar);
    }

    public final e7.c create(Object obj, e7.c cVar) {
        return new SingleProcessCoordinator$updateNotifications$1(cVar);
    }

    public final Object invoke(kotlinx.coroutines.flow.d dVar, e7.c cVar) {
        return create(dVar, cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        return z6.q.a;
    }
}
