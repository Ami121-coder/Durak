package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.coroutines.jvm.internal.d(c = "8", f = "-", l = {72, 74, 100}, m = "%")
/* loaded from: classes.dex */
public final class DataStoreImpl$data$1 extends SuspendLambda implements l7.p {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.d(c = "2", f = "-", l = {102}, m = "%")
    /* renamed from: androidx.datastore.core.DataStoreImpl$data$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements l7.p {
        int label;
        final /* synthetic */ DataStoreImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DataStoreImpl dataStoreImpl, e7.c cVar) {
            super(2, cVar);
            this.this$0 = dataStoreImpl;
        }

        public final e7.c create(Object obj, e7.c cVar) {
            return new AnonymousClass1(this.this$0, cVar);
        }

        public final Object invoke(kotlinx.coroutines.flow.d dVar, e7.c cVar) {
            return create(dVar, cVar).invokeSuspend(z6.q.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object u2;
            Object f4 = kotlin.coroutines.intrinsics.a.f();
            int i4 = this.label;
            if (i4 == 0) {
                kotlin.g.b(obj);
                DataStoreImpl dataStoreImpl = this.this$0;
                this.label = 1;
                u2 = dataStoreImpl.u(this);
                if (u2 == f4) {
                    return f4;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            return z6.q.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.d(c = "3", f = "-", l = {}, m = "%")
    /* renamed from: androidx.datastore.core.DataStoreImpl$data$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements l7.p {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(e7.c cVar) {
            super(2, cVar);
        }

        public final e7.c create(Object obj, e7.c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(t tVar, e7.c cVar) {
            return create(tVar, cVar).invokeSuspend(z6.q.a);
        }

        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            return kotlin.coroutines.jvm.internal.a.a(!(((t) this.L$0) instanceof k));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.d(c = "4", f = "-", l = {}, m = "%")
    /* renamed from: androidx.datastore.core.DataStoreImpl$data$1$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements l7.p {
        final /* synthetic */ t $startState;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(t tVar, e7.c cVar) {
            super(2, cVar);
            this.$startState = tVar;
        }

        public final e7.c create(Object obj, e7.c cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$startState, cVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(t tVar, e7.c cVar) {
            return create(tVar, cVar).invokeSuspend(z6.q.a);
        }

        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            t tVar = (t) this.L$0;
            return kotlin.coroutines.jvm.internal.a.a((tVar instanceof e) && tVar.a() <= this.$startState.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.d(c = "5", f = "-", l = {116}, m = "%")
    /* renamed from: androidx.datastore.core.DataStoreImpl$data$1$5, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass5 extends SuspendLambda implements l7.q {
        int label;
        final /* synthetic */ DataStoreImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(DataStoreImpl dataStoreImpl, e7.c cVar) {
            super(3, cVar);
            this.this$0 = dataStoreImpl;
        }

        public final Object invoke(kotlinx.coroutines.flow.d dVar, Throwable th, e7.c cVar) {
            return new AnonymousClass5(this.this$0, cVar).invokeSuspend(z6.q.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object p4;
            Object f4 = kotlin.coroutines.intrinsics.a.f();
            int i4 = this.label;
            if (i4 == 0) {
                kotlin.g.b(obj);
                DataStoreImpl dataStoreImpl = this.this$0;
                this.label = 1;
                p4 = dataStoreImpl.p(this);
                if (p4 == f4) {
                    return f4;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            return z6.q.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$data$1(DataStoreImpl dataStoreImpl, e7.c cVar) {
        super(2, cVar);
        this.this$0 = dataStoreImpl;
    }

    public final e7.c create(Object obj, e7.c cVar) {
        DataStoreImpl$data$1 dataStoreImpl$data$1 = new DataStoreImpl$data$1(this.this$0, cVar);
        dataStoreImpl$data$1.L$0 = obj;
        return dataStoreImpl$data$1;
    }

    public final Object invoke(kotlinx.coroutines.flow.d dVar, e7.c cVar) {
        return create(dVar, cVar).invokeSuspend(z6.q.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.f()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.g.b(r9)
            goto Lbd
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            java.lang.Object r1 = r8.L$1
            androidx.datastore.core.t r1 = (androidx.datastore.core.t) r1
            java.lang.Object r3 = r8.L$0
            kotlinx.coroutines.flow.d r3 = (kotlinx.coroutines.flow.d) r3
            kotlin.g.b(r9)
            goto L66
        L2a:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.flow.d r1 = (kotlinx.coroutines.flow.d) r1
            kotlin.g.b(r9)
            goto L4a
        L32:
            kotlin.g.b(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.flow.d r9 = (kotlinx.coroutines.flow.d) r9
            androidx.datastore.core.DataStoreImpl r1 = r8.this$0
            r8.L$0 = r9
            r8.label = r4
            r4 = 0
            java.lang.Object r1 = androidx.datastore.core.DataStoreImpl.o(r1, r4, r8)
            if (r1 != r0) goto L47
            return r0
        L47:
            r7 = r1
            r1 = r9
            r9 = r7
        L4a:
            androidx.datastore.core.t r9 = (androidx.datastore.core.t) r9
            boolean r4 = r9 instanceof androidx.datastore.core.e
            if (r4 == 0) goto L69
            r4 = r9
            androidx.datastore.core.e r4 = (androidx.datastore.core.e) r4
            java.lang.Object r4 = r4.c()
            r8.L$0 = r1
            r8.L$1 = r9
            r8.label = r3
            java.lang.Object r3 = r1.emit(r4, r8)
            if (r3 != r0) goto L64
            return r0
        L64:
            r3 = r1
            r1 = r9
        L66:
            r9 = r1
            r1 = r3
            goto L78
        L69:
            boolean r3 = r9 instanceof androidx.datastore.core.w
            if (r3 != 0) goto Lc7
            boolean r3 = r9 instanceof androidx.datastore.core.q
            if (r3 != 0) goto Lc0
            boolean r3 = r9 instanceof androidx.datastore.core.k
            if (r3 == 0) goto L78
            z6.q r9 = z6.q.a
            return r9
        L78:
            androidx.datastore.core.DataStoreImpl r3 = r8.this$0
            androidx.datastore.core.i r3 = androidx.datastore.core.DataStoreImpl.d(r3)
            kotlinx.coroutines.flow.c r3 = r3.b()
            androidx.datastore.core.DataStoreImpl$data$1$1 r4 = new androidx.datastore.core.DataStoreImpl$data$1$1
            androidx.datastore.core.DataStoreImpl r5 = r8.this$0
            r6 = 0
            r4.<init>(r5, r6)
            kotlinx.coroutines.flow.c r3 = kotlinx.coroutines.flow.e.B(r3, r4)
            androidx.datastore.core.DataStoreImpl$data$1$2 r4 = new androidx.datastore.core.DataStoreImpl$data$1$2
            r4.<init>(r6)
            kotlinx.coroutines.flow.c r3 = kotlinx.coroutines.flow.e.H(r3, r4)
            androidx.datastore.core.DataStoreImpl$data$1$3 r4 = new androidx.datastore.core.DataStoreImpl$data$1$3
            r4.<init>(r9, r6)
            kotlinx.coroutines.flow.c r9 = kotlinx.coroutines.flow.e.m(r3, r4)
            androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1 r3 = new androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1
            r3.<init>()
            androidx.datastore.core.DataStoreImpl$data$1$5 r9 = new androidx.datastore.core.DataStoreImpl$data$1$5
            androidx.datastore.core.DataStoreImpl r4 = r8.this$0
            r9.<init>(r4, r6)
            kotlinx.coroutines.flow.c r9 = kotlinx.coroutines.flow.e.z(r3, r9)
            r8.L$0 = r6
            r8.L$1 = r6
            r8.label = r2
            java.lang.Object r9 = kotlinx.coroutines.flow.e.o(r1, r9, r8)
            if (r9 != r0) goto Lbd
            return r0
        Lbd:
            z6.q r9 = z6.q.a
            return r9
        Lc0:
            androidx.datastore.core.q r9 = (androidx.datastore.core.q) r9
            java.lang.Throwable r9 = r9.b()
            throw r9
        Lc7:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$data$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
