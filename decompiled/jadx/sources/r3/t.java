package r3;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import q3.f;

/* loaded from: classes.dex */
public abstract class t implements WebMessageBoundaryInterface {

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f13394b = {"WEB_MESSAGE_ARRAY_BUFFER"};

    private static q3.g[] a(InvocationHandler[] invocationHandlerArr) {
        q3.g[] gVarArr = new q3.g[invocationHandlerArr.length];
        for (int i4 = 0; i4 < invocationHandlerArr.length; i4++) {
            gVarArr[i4] = new v(invocationHandlerArr[i4]);
        }
        return gVarArr;
    }

    public static f b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        q3.g[] a = a(webMessageBoundaryInterface.getPorts());
        if (!x.C.c()) {
            return new f(webMessageBoundaryInterface.getData(), a);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) r8.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new f(webMessagePayloadBoundaryInterface.getAsString(), a);
        }
        if (type != 1) {
            return null;
        }
        return new f(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), a);
    }
}
