package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "B", f = "-", l = {306, 309}, m = "%")
/* loaded from: classes.dex */
public final class DataStoreImpl$readDataAndUpdateCache$4 extends SuspendLambda implements l7.p {
    final /* synthetic */ int $cachedVersion;
    Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$4(DataStoreImpl dataStoreImpl, int i4, e7.c cVar) {
        super(2, cVar);
        this.this$0 = dataStoreImpl;
        this.$cachedVersion = i4;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(this.this$0, this.$cachedVersion, cVar);
        dataStoreImpl$readDataAndUpdateCache$4.Z$0 = ((Boolean) obj).booleanValue();
        return dataStoreImpl$readDataAndUpdateCache$4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (e7.c) obj2);
    }

    public final Object invoke(boolean z4, e7.c cVar) {
        return create(Boolean.valueOf(z4), cVar).invokeSuspend(z6.q.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        int i4;
        boolean z4;
        t tVar;
        boolean z5;
        Object f4 = kotlin.coroutines.intrinsics.a.f();
        boolean z6 = this.label;
        try {
        } catch (Throwable th2) {
            if (z6 != 0) {
                m r4 = this.this$0.r();
                this.L$0 = th2;
                this.Z$0 = z6;
                this.label = 2;
                Object version = r4.getVersion(this);
                if (version == f4) {
                    return f4;
                }
                z4 = z6;
                th = th2;
                obj = version;
            } else {
                boolean z7 = z6;
                th = th2;
                i4 = this.$cachedVersion;
                z4 = z7;
            }
        }
        if (z6 == 0) {
            kotlin.g.b(obj);
            boolean z8 = this.Z$0;
            DataStoreImpl dataStoreImpl = this.this$0;
            this.Z$0 = z8;
            this.label = 1;
            obj = dataStoreImpl.y(z8, this);
            z6 = z8;
            if (obj == f4) {
                return f4;
            }
        } else {
            if (z6 != 1) {
                if (z6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z4 = this.Z$0;
                th = (Throwable) this.L$0;
                kotlin.g.b(obj);
                i4 = ((Number) obj).intValue();
                q qVar = new q(th, i4);
                z5 = z4;
                tVar = qVar;
                return z6.g.a(tVar, kotlin.coroutines.jvm.internal.a.a(z5));
            }
            boolean z9 = this.Z$0;
            kotlin.g.b(obj);
            z6 = z9;
        }
        tVar = (t) obj;
        z5 = z6;
        return z6.g.a(tVar, kotlin.coroutines.jvm.internal.a.a(z5));
    }
}
