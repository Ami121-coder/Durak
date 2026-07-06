package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* loaded from: classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Lifecycle.Event f5561b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef f5562c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ n0 f5563d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Lifecycle.Event f5564e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ kotlinx.coroutines.n f5565f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ z7.a f5566g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ l7.p f5567h;

    @kotlin.coroutines.jvm.internal.d(c = "o", f = "n", l = {171, 110}, m = "%")
    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static final class AnonymousClass1 extends SuspendLambda implements l7.p {
        final /* synthetic */ l7.p $block;
        final /* synthetic */ z7.a $mutex;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(z7.a aVar, l7.p pVar, e7.c cVar) {
            super(2, cVar);
            this.$mutex = aVar;
            this.$block = pVar;
        }

        public final e7.c create(Object obj, e7.c cVar) {
            return new AnonymousClass1(this.$mutex, this.$block, cVar);
        }

        public final Object invoke(n0 n0Var, e7.c cVar) {
            return create(n0Var, cVar).invokeSuspend(z6.q.a);
        }

        public final Object invokeSuspend(Object obj) {
            z7.a aVar;
            l7.p pVar;
            z7.a aVar2;
            Throwable th;
            Object f4 = kotlin.coroutines.intrinsics.a.f();
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    kotlin.g.b(obj);
                    aVar = this.$mutex;
                    pVar = this.$block;
                    this.L$0 = aVar;
                    this.L$1 = pVar;
                    this.label = 1;
                    if (aVar.c((Object) null, this) == f4) {
                        return f4;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = (z7.a) this.L$0;
                        try {
                            kotlin.g.b(obj);
                            z6.q qVar = z6.q.a;
                            aVar2.b((Object) null);
                            return z6.q.a;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar2.b((Object) null);
                            throw th;
                        }
                    }
                    pVar = (l7.p) this.L$1;
                    z7.a aVar3 = (z7.a) this.L$0;
                    kotlin.g.b(obj);
                    aVar = aVar3;
                }
                RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(pVar, null);
                this.L$0 = aVar;
                this.L$1 = null;
                this.label = 2;
                if (o0.e(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == f4) {
                    return f4;
                }
                aVar2 = aVar;
                z6.q qVar2 = z6.q.a;
                aVar2.b((Object) null);
                return z6.q.a;
            } catch (Throwable th3) {
                aVar2 = aVar;
                th = th3;
                aVar2.b((Object) null);
                throw th;
            }
        }
    }

    @Override // androidx.lifecycle.j
    public final void onStateChanged(n nVar, Lifecycle.Event event) {
        kotlin.jvm.internal.p.i(nVar, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.i(event, "event");
        if (event == this.f5561b) {
            this.f5562c.element = kotlinx.coroutines.i.d(this.f5563d, (kotlin.coroutines.d) null, (CoroutineStart) null, new AnonymousClass1(this.f5566g, this.f5567h, null), 3, (Object) null);
            return;
        }
        if (event == this.f5564e) {
            w1 w1Var = (w1) this.f5562c.element;
            if (w1Var != null) {
                w1.a.a(w1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f5562c.element = null;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            kotlinx.coroutines.n nVar2 = this.f5565f;
            Result.a aVar = Result.b;
            nVar2.resumeWith(Result.b(z6.q.a));
        }
    }
}
