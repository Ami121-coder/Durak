package v1;

/* loaded from: classes.dex */
public final class o {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14245b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14246c;

    private o(int i4, int i5, String str) {
        this.a = i4;
        this.f14245b = i5;
        this.f14246c = str;
    }

    public static o a(y0.b0 b0Var) {
        String str;
        b0Var.V(2);
        int H = b0Var.H();
        int i4 = H >> 1;
        int H2 = ((b0Var.H() >> 3) & 31) | ((H & 1) << 5);
        if (i4 == 4 || i4 == 5 || i4 == 7) {
            str = "dvhe";
        } else if (i4 == 8) {
            str = "hev1";
        } else {
            if (i4 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i4);
        sb.append(H2 >= 10 ? "." : ".0");
        sb.append(H2);
        return new o(i4, H2, sb.toString());
    }
}
