package r3;

import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import q3.h;
import r3.a;

/* loaded from: classes.dex */
public class w extends h {
    private WebResourceError a;

    /* renamed from: b, reason: collision with root package name */
    private WebResourceErrorBoundaryInterface f13396b;

    public w(WebResourceError webResourceError) {
        this.a = webResourceError;
    }

    public w(InvocationHandler invocationHandler) {
        this.f13396b = (WebResourceErrorBoundaryInterface) r8.a.a(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    private WebResourceErrorBoundaryInterface c() {
        if (this.f13396b == null) {
            this.f13396b = (WebResourceErrorBoundaryInterface) r8.a.a(WebResourceErrorBoundaryInterface.class, y.c().d(this.a));
        }
        return this.f13396b;
    }

    private WebResourceError d() {
        if (this.a == null) {
            this.a = y.c().c(Proxy.getInvocationHandler(this.f13396b));
        }
        return this.a;
    }

    @Override // q3.h
    public CharSequence a() {
        a.b bVar = x.f13426v;
        if (bVar.b()) {
            return b.a(d());
        }
        if (bVar.c()) {
            return c().getDescription();
        }
        throw x.a();
    }

    @Override // q3.h
    public int b() {
        a.b bVar = x.f13427w;
        if (bVar.b()) {
            return b.b(d());
        }
        if (bVar.c()) {
            return c().getErrorCode();
        }
        throw x.a();
    }
}
