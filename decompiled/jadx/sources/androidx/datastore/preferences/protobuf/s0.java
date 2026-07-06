package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: c, reason: collision with root package name */
    private static final s0 f5084c = new s0();

    /* renamed from: d, reason: collision with root package name */
    static boolean f5085d = false;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f5086b = new ConcurrentHashMap();
    private final x0 a = new b0();

    private s0() {
    }

    public static s0 a() {
        return f5084c;
    }

    public w0 b(Class cls, w0 w0Var) {
        u.b(cls, "messageType");
        u.b(w0Var, "schema");
        return (w0) this.f5086b.putIfAbsent(cls, w0Var);
    }

    public w0 c(Class cls) {
        u.b(cls, "messageType");
        w0 w0Var = (w0) this.f5086b.get(cls);
        if (w0Var != null) {
            return w0Var;
        }
        w0 createSchema = this.a.createSchema(cls);
        w0 b2 = b(cls, createSchema);
        return b2 != null ? b2 : createSchema;
    }

    public w0 d(Object obj) {
        return c(obj.getClass());
    }
}
