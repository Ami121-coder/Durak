package c3;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import androidx.core.os.t;
import e7.c;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.i;
import z6.q;

/* loaded from: classes.dex */
public abstract class n {
    public static final b a = new b(null);

    /* loaded from: classes.dex */
    private static final class a extends n {

        /* renamed from: b, reason: collision with root package name */
        private final MeasurementManager f8762b;

        public a(MeasurementManager measurementManager) {
            kotlin.jvm.internal.p.i(measurementManager, "mMeasurementManager");
            this.f8762b = measurementManager;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r2) {
            /*
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.p.i(r2, r0)
                java.lang.Class r0 = c3.f.a()
                java.lang.Object r2 = r2.getSystemService(r0)
                java.lang.String r0 = "context.getSystemService…:class.java\n            )"
                kotlin.jvm.internal.p.h(r2, r0)
                android.adservices.measurement.MeasurementManager r2 = c3.g.a(r2)
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c3.n.a.<init>(android.content.Context):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DeletionRequest k(c3.a aVar) {
            k.a();
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WebSourceRegistrationRequest l(o oVar) {
            l.a();
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WebTriggerRegistrationRequest m(p pVar) {
            c.a();
            throw null;
        }

        @Override // c3.n
        public Object a(c3.a aVar, c cVar) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(kotlin.coroutines.intrinsics.a.c(cVar), 1);
            pVar.H();
            e.a(this.f8762b, k(aVar), new m(), t.a(pVar));
            Object A = pVar.A();
            if (A == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return A == kotlin.coroutines.intrinsics.a.f() ? A : q.a;
        }

        @Override // c3.n
        public Object b(c cVar) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(kotlin.coroutines.intrinsics.a.c(cVar), 1);
            pVar.H();
            h.a(this.f8762b, new m(), t.a(pVar));
            Object A = pVar.A();
            if (A == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return A;
        }

        @Override // c3.n
        public Object c(Uri uri, InputEvent inputEvent, c cVar) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(kotlin.coroutines.intrinsics.a.c(cVar), 1);
            pVar.H();
            c3.b.a(this.f8762b, uri, inputEvent, new m(), t.a(pVar));
            Object A = pVar.A();
            if (A == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return A == kotlin.coroutines.intrinsics.a.f() ? A : q.a;
        }

        @Override // c3.n
        public Object d(Uri uri, c cVar) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(kotlin.coroutines.intrinsics.a.c(cVar), 1);
            pVar.H();
            i.a(this.f8762b, uri, new m(), t.a(pVar));
            Object A = pVar.A();
            if (A == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return A == kotlin.coroutines.intrinsics.a.f() ? A : q.a;
        }

        @Override // c3.n
        public Object e(o oVar, c cVar) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(kotlin.coroutines.intrinsics.a.c(cVar), 1);
            pVar.H();
            d.a(this.f8762b, l(oVar), new m(), t.a(pVar));
            Object A = pVar.A();
            if (A == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return A == kotlin.coroutines.intrinsics.a.f() ? A : q.a;
        }

        @Override // c3.n
        public Object f(p pVar, c cVar) {
            kotlinx.coroutines.p pVar2 = new kotlinx.coroutines.p(kotlin.coroutines.intrinsics.a.c(cVar), 1);
            pVar2.H();
            j.a(this.f8762b, m(pVar), new m(), t.a(pVar2));
            Object A = pVar2.A();
            if (A == kotlin.coroutines.intrinsics.a.f()) {
                f.c(cVar);
            }
            return A == kotlin.coroutines.intrinsics.a.f() ? A : q.a;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        public final n a(Context context) {
            kotlin.jvm.internal.p.i(context, "context");
            StringBuilder sb = new StringBuilder();
            sb.append("AdServicesInfo.version=");
            b3.a aVar = b3.a.a;
            sb.append(aVar.a());
            Log.d("MeasurementManager", sb.toString());
            if (aVar.a() >= 5) {
                return new a(context);
            }
            return null;
        }
    }

    public abstract Object a(c3.a aVar, c cVar);

    public abstract Object b(c cVar);

    public abstract Object c(Uri uri, InputEvent inputEvent, c cVar);

    public abstract Object d(Uri uri, c cVar);

    public abstract Object e(o oVar, c cVar);

    public abstract Object f(p pVar, c cVar);
}
