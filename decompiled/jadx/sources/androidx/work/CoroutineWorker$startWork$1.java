package androidx.work;

import androidx.work.ListenableWorker;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;

@kotlin.coroutines.jvm.internal.d(c = "\u0089", f = "\u0088", l = {68}, m = "%")
/* loaded from: classes.dex */
final class CoroutineWorker$startWork$1 extends SuspendLambda implements l7.p {
    int label;
    final /* synthetic */ CoroutineWorker this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker$startWork$1(CoroutineWorker coroutineWorker, e7.c cVar) {
        super(2, cVar);
        this.this$0 = coroutineWorker;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        return new CoroutineWorker$startWork$1(this.this$0, cVar);
    }

    public final Object invoke(n0 n0Var, e7.c cVar) {
        return create(n0Var, cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        try {
            if (i4 == 0) {
                kotlin.g.b(obj);
                CoroutineWorker coroutineWorker = this.this$0;
                this.label = 1;
                obj = coroutineWorker.doWork(this);
                if (obj == f4) {
                    return f4;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            this.this$0.getFuture$work_runtime_ktx_release().o((ListenableWorker.a) obj);
        } catch (Throwable th) {
            this.this$0.getFuture$work_runtime_ktx_release().p(th);
        }
        return z6.q.a;
    }
}
