package androidx.datastore.core;

import kotlinx.coroutines.w1;

/* loaded from: classes.dex */
public abstract class RunOnce {
    private final z7.a a = z7.d.b(false, 1, (Object) null);

    /* renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.x f4837b = kotlinx.coroutines.z.c((w1) null, 1, (Object) null);

    public final Object a(e7.c cVar) {
        Object Q = this.f4837b.Q(cVar);
        return Q == kotlin.coroutines.intrinsics.a.f() ? Q : z6.q.a;
    }

    protected abstract Object b(e7.c cVar);

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:25:0x006a, B:27:0x0072, B:30:0x007c), top: B:24:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:25:0x006a, B:27:0x0072, B:30:0x007c), top: B:24:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(e7.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.datastore.core.RunOnce$runIfNeeded$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = (androidx.datastore.core.RunOnce$runIfNeeded$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = new androidx.datastore.core.RunOnce$runIfNeeded$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.L$1
            z7.a r1 = (z7.a) r1
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.RunOnce r0 = (androidx.datastore.core.RunOnce) r0
            kotlin.g.b(r7)     // Catch: java.lang.Throwable -> L35
            goto L8b
        L35:
            r7 = move-exception
            goto L96
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3f:
            java.lang.Object r2 = r0.L$1
            z7.a r2 = (z7.a) r2
            java.lang.Object r4 = r0.L$0
            androidx.datastore.core.RunOnce r4 = (androidx.datastore.core.RunOnce) r4
            kotlin.g.b(r7)
            r7 = r2
            goto L6a
        L4c:
            kotlin.g.b(r7)
            kotlinx.coroutines.x r7 = r6.f4837b
            boolean r7 = r7.c()
            if (r7 == 0) goto L5a
            z6.q r7 = z6.q.a
            return r7
        L5a:
            z7.a r7 = r6.a
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r2 = r7.c(r5, r0)
            if (r2 != r1) goto L69
            return r1
        L69:
            r4 = r6
        L6a:
            kotlinx.coroutines.x r2 = r4.f4837b     // Catch: java.lang.Throwable -> L78
            boolean r2 = r2.c()     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L7c
            z6.q r0 = z6.q.a     // Catch: java.lang.Throwable -> L78
            r7.b(r5)
            return r0
        L78:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L96
        L7c:
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L78
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L78
            r0.label = r3     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r4.b(r0)     // Catch: java.lang.Throwable -> L78
            if (r0 != r1) goto L89
            return r1
        L89:
            r1 = r7
            r0 = r4
        L8b:
            kotlinx.coroutines.x r7 = r0.f4837b     // Catch: java.lang.Throwable -> L35
            z6.q r0 = z6.q.a     // Catch: java.lang.Throwable -> L35
            r7.x(r0)     // Catch: java.lang.Throwable -> L35
            r1.b(r5)
            return r0
        L96:
            r1.b(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.RunOnce.c(e7.c):java.lang.Object");
    }
}
