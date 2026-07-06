package y0;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f14575c = new c0(-1, -1);

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f14576d = new c0(0, 0);
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14577b;

    public c0(int i4, int i5) {
        a.a((i4 == -1 || i4 >= 0) && (i5 == -1 || i5 >= 0));
        this.a = i4;
        this.f14577b = i5;
    }

    public int a() {
        return this.f14577b;
    }

    public int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.a == c0Var.a && this.f14577b == c0Var.f14577b;
    }

    public int hashCode() {
        int i4 = this.f14577b;
        int i5 = this.a;
        return i4 ^ ((i5 >>> 16) | (i5 << 16));
    }

    public String toString() {
        return this.a + "x" + this.f14577b;
    }
}
