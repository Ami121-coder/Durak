package androidx.datastore.core;

import com.badlogic.gdx.net.HttpStatus;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "A", f = "-", l = {298, HttpStatus.SC_MULTIPLE_CHOICES}, m = "%")
/* loaded from: classes.dex */
public final class DataStoreImpl$readDataAndUpdateCache$3 extends SuspendLambda implements l7.l {
    Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$3(DataStoreImpl dataStoreImpl, e7.c cVar) {
        super(1, cVar);
        this.this$0 = dataStoreImpl;
    }

    public final e7.c create(e7.c cVar) {
        return new DataStoreImpl$readDataAndUpdateCache$3(this.this$0, cVar);
    }

    public final Object invoke(e7.c cVar) {
        return create(cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Throwable th;
        t tVar;
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        try {
        } catch (Throwable th2) {
            m r4 = this.this$0.r();
            this.L$0 = th2;
            this.label = 2;
            Object version = r4.getVersion(this);
            if (version == f4) {
                return f4;
            }
            th = th2;
            obj = version;
        }
        if (i4 == 0) {
            kotlin.g.b(obj);
            DataStoreImpl dataStoreImpl = this.this$0;
            this.label = 1;
            obj = dataStoreImpl.y(true, this);
            if (obj == f4) {
                return f4;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) this.L$0;
                kotlin.g.b(obj);
                tVar = new q(th, ((Number) obj).intValue());
                return z6.g.a(tVar, kotlin.coroutines.jvm.internal.a.a(true));
            }
            kotlin.g.b(obj);
        }
        tVar = (t) obj;
        return z6.g.a(tVar, kotlin.coroutines.jvm.internal.a.a(true));
    }
}
