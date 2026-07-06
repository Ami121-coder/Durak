package d0;

import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public class e implements d {
    private final Object[] a;

    /* renamed from: b, reason: collision with root package name */
    private int f8867b;

    public e(int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.a = new Object[i4];
    }

    private final boolean c(Object obj) {
        int i4 = this.f8867b;
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.a[i5] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // d0.d
    public boolean a(Object obj) {
        p.i(obj, "instance");
        if (c(obj)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i4 = this.f8867b;
        Object[] objArr = this.a;
        if (i4 >= objArr.length) {
            return false;
        }
        objArr[i4] = obj;
        this.f8867b = i4 + 1;
        return true;
    }

    @Override // d0.d
    public Object b() {
        int i4 = this.f8867b;
        if (i4 <= 0) {
            return null;
        }
        int i5 = i4 - 1;
        Object obj = this.a[i5];
        p.g(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.a[i5] = null;
        this.f8867b--;
        return obj;
    }
}
