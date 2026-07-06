package x1;

import y0.b0;

/* loaded from: classes.dex */
final class c implements a {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14479b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14480c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14481d;

    private c(int i4, int i5, int i6, int i7) {
        this.a = i4;
        this.f14479b = i5;
        this.f14480c = i6;
        this.f14481d = i7;
    }

    public static c b(b0 b0Var) {
        int u2 = b0Var.u();
        b0Var.V(8);
        int u4 = b0Var.u();
        int u5 = b0Var.u();
        b0Var.V(4);
        int u6 = b0Var.u();
        b0Var.V(12);
        return new c(u2, u4, u5, u6);
    }

    public boolean a() {
        return (this.f14479b & 16) == 16;
    }

    @Override // x1.a
    public int getType() {
        return 1751742049;
    }
}
