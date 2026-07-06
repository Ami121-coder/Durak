package r3;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* loaded from: classes.dex */
public class r implements q3.e {
    private final ScriptHandlerBoundaryInterface a;

    private r(ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface) {
        this.a = scriptHandlerBoundaryInterface;
    }

    public static r a(InvocationHandler invocationHandler) {
        return new r((ScriptHandlerBoundaryInterface) r8.a.a(ScriptHandlerBoundaryInterface.class, invocationHandler));
    }
}
