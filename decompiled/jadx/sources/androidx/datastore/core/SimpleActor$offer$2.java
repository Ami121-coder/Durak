package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "W", f = "X", l = {121, 121}, m = "%")
/* loaded from: classes.dex */
public final class SimpleActor$offer$2 extends SuspendLambda implements l7.p {
    Object L$0;
    int label;
    final /* synthetic */ SimpleActor this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleActor$offer$2(SimpleActor simpleActor, e7.c cVar) {
        super(2, cVar);
        this.this$0 = simpleActor;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        return new SimpleActor$offer$2(this.this$0, cVar);
    }

    public final Object invoke(n0 n0Var, e7.c cVar) {
        return create(n0Var, cVar).invokeSuspend(z6.q.a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:6:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.f()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.g.b(r6)
            goto L5d
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            java.lang.Object r1 = r5.L$0
            l7.p r1 = (l7.p) r1
            kotlin.g.b(r6)
            goto L51
        L22:
            kotlin.g.b(r6)
            androidx.datastore.core.SimpleActor r6 = r5.this$0
            androidx.datastore.core.b r6 = androidx.datastore.core.SimpleActor.c(r6)
            int r6 = r6.b()
            if (r6 <= 0) goto L6c
        L31:
            androidx.datastore.core.SimpleActor r6 = r5.this$0
            kotlinx.coroutines.n0 r6 = androidx.datastore.core.SimpleActor.d(r6)
            kotlinx.coroutines.o0.f(r6)
            androidx.datastore.core.SimpleActor r6 = r5.this$0
            l7.p r1 = androidx.datastore.core.SimpleActor.a(r6)
            androidx.datastore.core.SimpleActor r6 = r5.this$0
            kotlinx.coroutines.channels.d r6 = androidx.datastore.core.SimpleActor.b(r6)
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = r6.i(r5)
            if (r6 != r0) goto L51
            return r0
        L51:
            r4 = 0
            r5.L$0 = r4
            r5.label = r2
            java.lang.Object r6 = r1.invoke(r6, r5)
            if (r6 != r0) goto L5d
            return r0
        L5d:
            androidx.datastore.core.SimpleActor r6 = r5.this$0
            androidx.datastore.core.b r6 = androidx.datastore.core.SimpleActor.c(r6)
            int r6 = r6.a()
            if (r6 != 0) goto L31
            z6.q r6 = z6.q.a
            return r6
        L6c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.SimpleActor$offer$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
