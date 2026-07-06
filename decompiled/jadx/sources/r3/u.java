package r3;

import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import q3.f;
import q3.i;

/* loaded from: classes.dex */
public class u implements WebMessageListenerBoundaryInterface {

    /* renamed from: b, reason: collision with root package name */
    private final i.a f13395b;

    public u(i.a aVar) {
        this.f13395b = aVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z4, InvocationHandler invocationHandler2) {
        f b2 = t.b((WebMessageBoundaryInterface) r8.a.a(WebMessageBoundaryInterface.class, invocationHandler));
        if (b2 != null) {
            this.f13395b.onPostMessage(webView, b2, uri, z4, n.b(invocationHandler2));
        }
    }
}
