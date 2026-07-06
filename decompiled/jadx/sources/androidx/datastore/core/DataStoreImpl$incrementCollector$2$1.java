package androidx.datastore.core;

import androidx.datastore.core.DataStoreImpl;
import com.badlogic.gdx.Input;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = ">", f = "-", l = {Input.Keys.F4, Input.Keys.F5}, m = "%")
/* loaded from: classes.dex */
public final class DataStoreImpl$incrementCollector$2$1 extends SuspendLambda implements l7.p {
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a implements kotlinx.coroutines.flow.d {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ DataStoreImpl f4822b;

        a(DataStoreImpl dataStoreImpl) {
            this.f4822b = dataStoreImpl;
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x000e, code lost:
        
            r2 = r1.f4822b.w(true, r3);
         */
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(z6.q r2, e7.c r3) {
            /*
                r1 = this;
                androidx.datastore.core.DataStoreImpl r2 = r1.f4822b
                androidx.datastore.core.i r2 = androidx.datastore.core.DataStoreImpl.d(r2)
                androidx.datastore.core.t r2 = r2.a()
                boolean r2 = r2 instanceof androidx.datastore.core.k
                if (r2 != 0) goto L1f
                androidx.datastore.core.DataStoreImpl r2 = r1.f4822b
                r0 = 1
                java.lang.Object r2 = androidx.datastore.core.DataStoreImpl.l(r2, r0, r3)
                java.lang.Object r3 = kotlin.coroutines.intrinsics.a.f()
                if (r2 != r3) goto L1c
                return r2
            L1c:
                z6.q r2 = z6.q.a
                return r2
            L1f:
                z6.q r2 = z6.q.a
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$incrementCollector$2$1.a.emit(z6.q, e7.c):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$incrementCollector$2$1(DataStoreImpl dataStoreImpl, e7.c cVar) {
        super(2, cVar);
        this.this$0 = dataStoreImpl;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        return new DataStoreImpl$incrementCollector$2$1(this.this$0, cVar);
    }

    public final Object invoke(n0 n0Var, e7.c cVar) {
        return create(n0Var, cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        DataStoreImpl.InitDataStore initDataStore;
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        if (i4 == 0) {
            kotlin.g.b(obj);
            initDataStore = this.this$0.f4811i;
            this.label = 1;
            if (initDataStore.a(this) == f4) {
                return f4;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
                return z6.q.a;
            }
            kotlin.g.b(obj);
        }
        kotlinx.coroutines.flow.c k4 = kotlinx.coroutines.flow.e.k(this.this$0.r().c());
        a aVar = new a(this.this$0);
        this.label = 2;
        if (k4.collect(aVar, this) == f4) {
            return f4;
        }
        return z6.q.a;
    }
}
