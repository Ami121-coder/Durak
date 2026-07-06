package androidx.datastore.core;

import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.h;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.w1;

/* loaded from: classes.dex */
public final class SimpleActor {
    private final n0 a;

    /* renamed from: b, reason: collision with root package name */
    private final l7.p f4838b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlinx.coroutines.channels.d f4839c;

    /* renamed from: d, reason: collision with root package name */
    private final b f4840d;

    public SimpleActor(n0 n0Var, final l7.l lVar, final l7.p pVar, l7.p pVar2) {
        kotlin.jvm.internal.p.i(n0Var, "scope");
        kotlin.jvm.internal.p.i(lVar, "onComplete");
        kotlin.jvm.internal.p.i(pVar, "onUndeliveredElement");
        kotlin.jvm.internal.p.i(pVar2, "consumeMessage");
        this.a = n0Var;
        this.f4838b = pVar2;
        this.f4839c = kotlinx.coroutines.channels.g.b(Integer.MAX_VALUE, (BufferOverflow) null, (l7.l) null, 6, (Object) null);
        this.f4840d = new b(0);
        w1 w1Var = n0Var.getCoroutineContext().get(w1.Q6);
        if (w1Var != null) {
            w1Var.j(new l7.l() { // from class: androidx.datastore.core.SimpleActor.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return z6.q.a;
                }

                public final void invoke(Throwable th) {
                    z6.q qVar;
                    lVar.invoke(th);
                    this.f4839c.z(th);
                    do {
                        Object f4 = kotlinx.coroutines.channels.h.f(this.f4839c.t());
                        if (f4 != null) {
                            pVar.invoke(f4, th);
                            qVar = z6.q.a;
                        } else {
                            qVar = null;
                        }
                    } while (qVar != null);
                }
            });
        }
    }

    public final void e(Object obj) {
        Object o2 = this.f4839c.o(obj);
        if (o2 instanceof h.a) {
            Throwable e4 = kotlinx.coroutines.channels.h.e(o2);
            if (e4 != null) {
                throw e4;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!kotlinx.coroutines.channels.h.i(o2)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f4840d.c() == 0) {
            kotlinx.coroutines.i.d(this.a, (kotlin.coroutines.d) null, (CoroutineStart) null, new SimpleActor$offer$2(this, null), 3, (Object) null);
        }
    }
}
