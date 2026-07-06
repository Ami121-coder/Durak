package androidx.privacysandbox.ads.adservices.java.measurement;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import c3.n;
import c3.o;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.d;
import kotlin.jvm.internal.p;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import z6.q;

/* loaded from: classes.dex */
public abstract class MeasurementManagerFutures {
    public static final a a = new a(null);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Api33Ext5JavaImpl extends MeasurementManagerFutures {

        /* renamed from: b, reason: collision with root package name */
        private final n f7608b;

        public Api33Ext5JavaImpl(n nVar) {
            p.i(nVar, "mMeasurementManager");
            this.f7608b = nVar;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        public ListenableFuture<Integer> b() {
            return CoroutineAdapterKt.c(i.b(o0.a(a1.a()), (d) null, (CoroutineStart) null, new MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1(this, null), 3, (Object) null), null, 1, null);
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        public ListenableFuture<q> c(Uri uri, InputEvent inputEvent) {
            p.i(uri, "attributionSource");
            return CoroutineAdapterKt.c(i.b(o0.a(a1.a()), (d) null, (CoroutineStart) null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1(this, uri, inputEvent, null), 3, (Object) null), null, 1, null);
        }

        public ListenableFuture<q> e(c3.a aVar) {
            p.i(aVar, "deletionRequest");
            return CoroutineAdapterKt.c(i.b(o0.a(a1.a()), (d) null, (CoroutineStart) null, new MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1(this, aVar, null), 3, (Object) null), null, 1, null);
        }

        public ListenableFuture<q> f(Uri uri) {
            p.i(uri, "trigger");
            return CoroutineAdapterKt.c(i.b(o0.a(a1.a()), (d) null, (CoroutineStart) null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1(this, uri, null), 3, (Object) null), null, 1, null);
        }

        public ListenableFuture<q> g(o oVar) {
            p.i(oVar, "request");
            return CoroutineAdapterKt.c(i.b(o0.a(a1.a()), (d) null, (CoroutineStart) null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1(this, oVar, null), 3, (Object) null), null, 1, null);
        }

        public ListenableFuture<q> h(c3.p pVar) {
            p.i(pVar, "request");
            return CoroutineAdapterKt.c(i.b(o0.a(a1.a()), (d) null, (CoroutineStart) null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1(this, pVar, null), 3, (Object) null), null, 1, null);
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
            this();
        }

        public final MeasurementManagerFutures a(Context context) {
            p.i(context, "context");
            n a = n.a.a(context);
            if (a != null) {
                return new Api33Ext5JavaImpl(a);
            }
            return null;
        }
    }

    public static final MeasurementManagerFutures a(Context context) {
        return a.a(context);
    }

    public abstract ListenableFuture b();

    public abstract ListenableFuture c(Uri uri, InputEvent inputEvent);
}
