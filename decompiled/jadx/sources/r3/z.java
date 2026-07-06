package r3;

import android.webkit.WebViewClient;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import q3.i;

/* loaded from: classes.dex */
public class z {
    final WebViewProviderBoundaryInterface a;

    public z(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.a = webViewProviderBoundaryInterface;
    }

    public r a(String str, String[] strArr) {
        return r.a(this.a.addDocumentStartJavaScript(str, strArr));
    }

    public void b(String str, String[] strArr, i.a aVar) {
        this.a.addWebMessageListener(str, strArr, r8.a.c(new u(aVar)));
    }

    public WebViewClient c() {
        return this.a.getWebViewClient();
    }

    public void d(String str) {
        this.a.removeWebMessageListener(str);
    }

    public void e(boolean z4) {
        this.a.setAudioMuted(z4);
    }

    public void f(String str) {
        this.a.setProfile(str);
    }
}
