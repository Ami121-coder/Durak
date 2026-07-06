package u0;

import kotlin.jvm.internal.p;
import l7.l;

/* loaded from: classes.dex */
public final class f {
    private final Class a;

    /* renamed from: b, reason: collision with root package name */
    private final l f13735b;

    public f(Class cls, l lVar) {
        p.i(cls, "clazz");
        p.i(lVar, "initializer");
        this.a = cls;
        this.f13735b = lVar;
    }

    public final Class a() {
        return this.a;
    }

    public final l b() {
        return this.f13735b;
    }
}
