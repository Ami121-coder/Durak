package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class a extends AbstractFuture {
    private a() {
    }

    public static a s() {
        return new a();
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    public boolean o(Object obj) {
        return super.o(obj);
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    public boolean p(Throwable th) {
        return super.p(th);
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    public boolean q(ListenableFuture listenableFuture) {
        return super.q(listenableFuture);
    }
}
