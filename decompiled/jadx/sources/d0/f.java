package d0;

import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public class f extends e {

    /* renamed from: c, reason: collision with root package name */
    private final Object f8868c;

    public f(int i4) {
        super(i4);
        this.f8868c = new Object();
    }

    @Override // d0.e, d0.d
    public boolean a(Object obj) {
        boolean a;
        p.i(obj, "instance");
        synchronized (this.f8868c) {
            a = super.a(obj);
        }
        return a;
    }

    @Override // d0.e, d0.d
    public Object b() {
        Object b2;
        synchronized (this.f8868c) {
            b2 = super.b();
        }
        return b2;
    }
}
