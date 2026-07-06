package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.Result;

/* loaded from: classes.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Lifecycle.State f5580b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Lifecycle f5581c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ kotlinx.coroutines.n f5582d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ l7.a f5583e;

    @Override // androidx.lifecycle.j
    public void onStateChanged(n nVar, Lifecycle.Event event) {
        Object b2;
        kotlin.jvm.internal.p.i(nVar, "source");
        kotlin.jvm.internal.p.i(event, "event");
        if (event != Lifecycle.Event.Companion.c(this.f5580b)) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.f5581c.removeObserver(this);
                kotlinx.coroutines.n nVar2 = this.f5582d;
                Result.a aVar = Result.b;
                nVar2.resumeWith(Result.b(kotlin.g.a(new LifecycleDestroyedException())));
                return;
            }
            return;
        }
        this.f5581c.removeObserver(this);
        kotlinx.coroutines.n nVar3 = this.f5582d;
        l7.a aVar2 = this.f5583e;
        try {
            Result.a aVar3 = Result.b;
            b2 = Result.b(aVar2.invoke());
        } catch (Throwable th) {
            Result.a aVar4 = Result.b;
            b2 = Result.b(kotlin.g.a(th));
        }
        nVar3.resumeWith(b2);
    }
}
