package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class u {
    private static long a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f4621b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f4622c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f4623d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f4624e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f4621b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f4622c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f4623d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f4624e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e4) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e4);
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
