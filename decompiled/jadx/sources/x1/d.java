package x1;

import y0.b0;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
final class d implements a {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14482b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14483c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14484d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14485e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14486f;

    private d(int i4, int i5, int i6, int i7, int i8, int i9) {
        this.a = i4;
        this.f14482b = i5;
        this.f14483c = i6;
        this.f14484d = i7;
        this.f14485e = i8;
        this.f14486f = i9;
    }

    public static d c(b0 b0Var) {
        int u2 = b0Var.u();
        b0Var.V(12);
        int u4 = b0Var.u();
        int u5 = b0Var.u();
        int u6 = b0Var.u();
        b0Var.V(4);
        int u7 = b0Var.u();
        int u8 = b0Var.u();
        b0Var.V(8);
        return new d(u2, u4, u5, u6, u7, u8);
    }

    public long a() {
        return n0.S0(this.f14485e, this.f14483c * 1000000, this.f14484d);
    }

    public int b() {
        int i4 = this.a;
        if (i4 == 1935960438) {
            return 2;
        }
        if (i4 == 1935963489) {
            return 1;
        }
        if (i4 == 1937012852) {
            return 3;
        }
        n.h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.a));
        return -1;
    }

    @Override // x1.a
    public int getType() {
        return 1752331379;
    }
}
