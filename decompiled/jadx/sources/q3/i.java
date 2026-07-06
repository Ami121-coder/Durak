package q3;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import r3.a;
import r3.a0;
import r3.x;
import r3.y;
import r3.z;

/* loaded from: classes.dex */
public abstract class i {
    private static final Uri a = Uri.parse("*");

    /* renamed from: b, reason: collision with root package name */
    private static final Uri f13326b = Uri.parse("");

    /* loaded from: classes.dex */
    public interface a {
        void onPostMessage(WebView webView, f fVar, Uri uri, boolean z4, q3.a aVar);
    }

    public static e a(WebView webView, String str, Set set) {
        if (x.V.c()) {
            return h(webView).a(str, (String[]) set.toArray(new String[0]));
        }
        throw x.a();
    }

    public static void b(WebView webView, String str, Set set, a aVar) {
        if (!x.U.c()) {
            throw x.a();
        }
        h(webView).b(str, (String[]) set.toArray(new String[0]), aVar);
    }

    private static void c(WebView webView) {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("checkThread", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(webView, new Object[0]);
                return;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        }
        Looper b2 = r3.j.b(webView);
        if (b2 == Looper.myLooper()) {
            return;
        }
        throw new RuntimeException("A WebView method was called on thread '" + Thread.currentThread().getName() + "'. All WebView methods must be called on the same thread. (Expected Looper " + b2 + " called on " + Looper.myLooper() + ", FYI main Looper is " + Looper.getMainLooper() + ")");
    }

    private static WebViewProviderBoundaryInterface d(WebView webView) {
        return f().createWebView(webView);
    }

    public static PackageInfo e() {
        if (Build.VERSION.SDK_INT >= 26) {
            return r3.e.a();
        }
        try {
            return g();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static a0 f() {
        return y.d();
    }

    private static PackageInfo g() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
    }

    private static z h(WebView webView) {
        return new z(d(webView));
    }

    public static String i() {
        if (x.X.c()) {
            return f().getStatics().getVariationsHeader();
        }
        throw x.a();
    }

    public static WebViewClient j(WebView webView) {
        a.e eVar = x.H;
        if (eVar.b()) {
            return r3.e.b(webView);
        }
        if (!eVar.c()) {
            throw x.a();
        }
        c(webView);
        return h(webView).c();
    }

    public static boolean k() {
        if (x.R.c()) {
            return f().getStatics().isMultiProcessEnabled();
        }
        throw x.a();
    }

    public static void l(WebView webView, String str) {
        if (!x.U.c()) {
            throw x.a();
        }
        h(webView).d(str);
    }

    public static void m(WebView webView, boolean z4) {
        if (!x.f13407f0.c()) {
            throw x.a();
        }
        h(webView).e(z4);
    }

    public static void n(WebView webView, String str) {
        if (!x.f13401c0.c()) {
            throw x.a();
        }
        h(webView).f(str);
    }
}
