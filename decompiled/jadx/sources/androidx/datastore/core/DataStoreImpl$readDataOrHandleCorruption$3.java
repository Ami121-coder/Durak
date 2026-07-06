package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "E", f = "-", l = {387, 388, 390}, m = "%")
/* loaded from: classes.dex */
public final class DataStoreImpl$readDataOrHandleCorruption$3 extends SuspendLambda implements l7.l {
    final /* synthetic */ Ref.ObjectRef<Object> $newData;
    final /* synthetic */ Ref.IntRef $version;
    Object L$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$3(Ref.ObjectRef objectRef, DataStoreImpl dataStoreImpl, Ref.IntRef intRef, e7.c cVar) {
        super(1, cVar);
        this.$newData = objectRef;
        this.this$0 = dataStoreImpl;
        this.$version = intRef;
    }

    public final e7.c create(e7.c cVar) {
        return new DataStoreImpl$readDataOrHandleCorruption$3(this.$newData, this.this$0, this.$version, cVar);
    }

    public final Object invoke(e7.c cVar) {
        return create(cVar).invokeSuspend(z6.q.a);
    }

    public final Object invokeSuspend(Object obj) {
        Ref.IntRef intRef;
        Ref.ObjectRef<Object> objectRef;
        Ref.IntRef intRef2;
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        int i4 = this.label;
        try {
        } catch (CorruptionException unused) {
            Ref.IntRef intRef3 = this.$version;
            DataStoreImpl dataStoreImpl = this.this$0;
            Object obj2 = this.$newData.element;
            this.L$0 = intRef3;
            this.label = 3;
            Object B = dataStoreImpl.B(obj2, true, this);
            if (B == f4) {
                return f4;
            }
            intRef = intRef3;
            obj = B;
        }
        if (i4 == 0) {
            kotlin.g.b(obj);
            objectRef = this.$newData;
            DataStoreImpl dataStoreImpl2 = this.this$0;
            this.L$0 = objectRef;
            this.label = 1;
            obj = dataStoreImpl2.x(this);
            if (obj == f4) {
                return f4;
            }
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    intRef2 = (Ref.IntRef) this.L$0;
                    kotlin.g.b(obj);
                    intRef2.element = ((Number) obj).intValue();
                    return z6.q.a;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                intRef = (Ref.IntRef) this.L$0;
                kotlin.g.b(obj);
                intRef.element = ((Number) obj).intValue();
                return z6.q.a;
            }
            objectRef = (Ref.ObjectRef) this.L$0;
            kotlin.g.b(obj);
        }
        objectRef.element = obj;
        intRef2 = this.$version;
        m r4 = this.this$0.r();
        this.L$0 = intRef2;
        this.label = 2;
        obj = r4.getVersion(this);
        if (obj == f4) {
            return f4;
        }
        intRef2.element = ((Number) obj).intValue();
        return z6.q.a;
    }
}
