package androidx.lifecycle;

import androidx.lifecycle.g0;

/* loaded from: classes.dex */
public abstract /* synthetic */ class h0 {
    public static f0 a(g0.b bVar, Class cls) {
        kotlin.jvm.internal.p.i(cls, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public static f0 b(g0.b bVar, Class cls, u0.a aVar) {
        kotlin.jvm.internal.p.i(cls, "modelClass");
        kotlin.jvm.internal.p.i(aVar, "extras");
        return bVar.b(cls);
    }
}
