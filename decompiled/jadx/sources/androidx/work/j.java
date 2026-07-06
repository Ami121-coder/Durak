package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Result;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ kotlinx.coroutines.n f8661b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ListenableFuture f8662c;

    public j(kotlinx.coroutines.n nVar, ListenableFuture listenableFuture) {
        this.f8661b = nVar;
        this.f8662c = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f8661b.resumeWith(Result.b(this.f8662c.get()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.f8661b.n(cause);
                return;
            }
            kotlinx.coroutines.n nVar = this.f8661b;
            Result.a aVar = Result.b;
            nVar.resumeWith(Result.b(kotlin.g.a(cause)));
        }
    }
}
