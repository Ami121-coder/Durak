package androidx.privacysandbox.ads.adservices.java.measurement;

import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import c3.n;
import c3.o;
import com.badlogic.gdx.Input;
import e7.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlin.g;
import kotlinx.coroutines.n0;
import l7.p;
import z6.q;

@d(c = "u", f = "q", l = {Input.Keys.NUMPAD_7}, m = "%")
/* loaded from: classes.dex */
final class MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1 extends SuspendLambda implements p {
    final /* synthetic */ o $request;
    int label;
    final /* synthetic */ MeasurementManagerFutures.Api33Ext5JavaImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1(MeasurementManagerFutures.Api33Ext5JavaImpl api33Ext5JavaImpl, o oVar, c cVar) {
        super(2, cVar);
        this.this$0 = api33Ext5JavaImpl;
    }

    public final c create(Object obj, c cVar) {
        return new MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1(this.this$0, null, cVar);
    }

    public final Object invoke(n0 n0Var, c cVar) {
        return create(n0Var, cVar).invokeSuspend(q.a);
    }

    public final Object invokeSuspend(Object obj) {
        n nVar;
        Object f4 = a.f();
        int i4 = this.label;
        if (i4 == 0) {
            g.b(obj);
            nVar = this.this$0.f7608b;
            this.label = 1;
            if (nVar.e(null, this) == f4) {
                return f4;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return q.a;
    }
}
