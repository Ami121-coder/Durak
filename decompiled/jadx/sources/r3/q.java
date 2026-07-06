package r3;

import android.webkit.SafeBrowsingResponse;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import q3.d;
import r3.a;

/* loaded from: classes.dex */
public class q extends d {
    private SafeBrowsingResponse a;

    /* renamed from: b, reason: collision with root package name */
    private SafeBrowsingResponseBoundaryInterface f13391b;

    public q(SafeBrowsingResponse safeBrowsingResponse) {
        this.a = safeBrowsingResponse;
    }

    public q(InvocationHandler invocationHandler) {
        this.f13391b = (SafeBrowsingResponseBoundaryInterface) r8.a.a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    private SafeBrowsingResponseBoundaryInterface b() {
        if (this.f13391b == null) {
            this.f13391b = (SafeBrowsingResponseBoundaryInterface) r8.a.a(SafeBrowsingResponseBoundaryInterface.class, y.c().b(this.a));
        }
        return this.f13391b;
    }

    private SafeBrowsingResponse c() {
        if (this.a == null) {
            this.a = y.c().a(Proxy.getInvocationHandler(this.f13391b));
        }
        return this.a;
    }

    @Override // q3.d
    public void a(boolean z4) {
        a.f fVar = x.f13430z;
        if (fVar.b()) {
            g.a(c(), z4);
        } else {
            if (!fVar.c()) {
                throw x.a();
            }
            b().showInterstitial(z4);
        }
    }
}
