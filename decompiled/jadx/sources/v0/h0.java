package v0;

import y0.n0;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: e, reason: collision with root package name */
    public static final h0 f13948e = new h0(0, 0);

    /* renamed from: f, reason: collision with root package name */
    private static final String f13949f = n0.t0(0);

    /* renamed from: g, reason: collision with root package name */
    private static final String f13950g = n0.t0(1);

    /* renamed from: h, reason: collision with root package name */
    private static final String f13951h = n0.t0(2);

    /* renamed from: i, reason: collision with root package name */
    private static final String f13952i = n0.t0(3);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13953b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13954c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13955d;

    public h0(int i4, int i5) {
        this(i4, i5, 0, 1.0f);
    }

    public h0(int i4, int i5, int i6, float f4) {
        this.a = i4;
        this.f13953b = i5;
        this.f13954c = i6;
        this.f13955d = f4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.a == h0Var.a && this.f13953b == h0Var.f13953b && this.f13954c == h0Var.f13954c && this.f13955d == h0Var.f13955d;
    }

    public int hashCode() {
        return ((((((217 + this.a) * 31) + this.f13953b) * 31) + this.f13954c) * 31) + Float.floatToRawIntBits(this.f13955d);
    }
}
