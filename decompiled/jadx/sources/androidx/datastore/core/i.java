package androidx.datastore.core;

/* loaded from: classes.dex */
public final class i {
    private final kotlinx.coroutines.flow.l a;

    public i() {
        w wVar = w.f4851b;
        kotlin.jvm.internal.p.g(wVar, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.a = kotlinx.coroutines.flow.w.a(wVar);
    }

    public final t a() {
        return (t) this.a.getValue();
    }

    public final kotlinx.coroutines.flow.c b() {
        return this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r6.a() > r2.a()) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.datastore.core.t c(androidx.datastore.core.t r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.p.i(r6, r0)
            kotlinx.coroutines.flow.l r0 = r5.a
        L7:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            androidx.datastore.core.t r2 = (androidx.datastore.core.t) r2
            boolean r3 = r2 instanceof androidx.datastore.core.q
            if (r3 == 0) goto L14
            r3 = 1
            goto L1a
        L14:
            androidx.datastore.core.w r3 = androidx.datastore.core.w.f4851b
            boolean r3 = kotlin.jvm.internal.p.e(r2, r3)
        L1a:
            if (r3 == 0) goto L1d
            goto L2b
        L1d:
            boolean r3 = r2 instanceof androidx.datastore.core.e
            if (r3 == 0) goto L2d
            int r3 = r6.a()
            int r4 = r2.a()
            if (r3 <= r4) goto L31
        L2b:
            r2 = r6
            goto L31
        L2d:
            boolean r3 = r2 instanceof androidx.datastore.core.k
            if (r3 == 0) goto L38
        L31:
            boolean r1 = r0.e(r1, r2)
            if (r1 == 0) goto L7
            return r2
        L38:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.i.c(androidx.datastore.core.t):androidx.datastore.core.t");
    }
}
