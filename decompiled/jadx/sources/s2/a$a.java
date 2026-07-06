package s2;

import android.graphics.Bitmap;
import java.util.Arrays;
import x0.a;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class a$a {
    private final b0 a = new b0();

    /* renamed from: b, reason: collision with root package name */
    private final int[] f13556b = new int[256];

    /* renamed from: c, reason: collision with root package name */
    private boolean f13557c;

    /* renamed from: d, reason: collision with root package name */
    private int f13558d;

    /* renamed from: e, reason: collision with root package name */
    private int f13559e;

    /* renamed from: f, reason: collision with root package name */
    private int f13560f;

    /* renamed from: g, reason: collision with root package name */
    private int f13561g;

    /* renamed from: h, reason: collision with root package name */
    private int f13562h;

    /* renamed from: i, reason: collision with root package name */
    private int f13563i;

    /* JADX INFO: Access modifiers changed from: private */
    public void e(b0 b0Var, int i4) {
        int K;
        if (i4 < 4) {
            return;
        }
        b0Var.V(3);
        int i5 = i4 - 4;
        if ((b0Var.H() & 128) != 0) {
            if (i5 < 7 || (K = b0Var.K()) < 4) {
                return;
            }
            this.f13562h = b0Var.N();
            this.f13563i = b0Var.N();
            this.a.Q(K - 4);
            i5 = i4 - 11;
        }
        int f4 = this.a.f();
        int g4 = this.a.g();
        if (f4 >= g4 || i5 <= 0) {
            return;
        }
        int min = Math.min(i5, g4 - f4);
        b0Var.l(this.a.e(), f4, min);
        this.a.U(f4 + min);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(b0 b0Var, int i4) {
        if (i4 < 19) {
            return;
        }
        this.f13558d = b0Var.N();
        this.f13559e = b0Var.N();
        b0Var.V(11);
        this.f13560f = b0Var.N();
        this.f13561g = b0Var.N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(b0 b0Var, int i4) {
        if (i4 % 5 != 2) {
            return;
        }
        b0Var.V(2);
        Arrays.fill(this.f13556b, 0);
        int i5 = i4 / 5;
        for (int i6 = 0; i6 < i5; i6++) {
            int H = b0Var.H();
            int H2 = b0Var.H();
            int H3 = b0Var.H();
            int H4 = b0Var.H();
            double d3 = H2;
            double d4 = H3 - 128;
            double d5 = H4 - 128;
            this.f13556b[H] = (n0.o((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255) << 8) | (b0Var.H() << 24) | (n0.o((int) ((1.402d * d4) + d3), 0, 255) << 16) | n0.o((int) (d3 + (d5 * 1.772d)), 0, 255);
        }
        this.f13557c = true;
    }

    public a d() {
        int i4;
        if (this.f13558d == 0 || this.f13559e == 0 || this.f13562h == 0 || this.f13563i == 0 || this.a.g() == 0 || this.a.f() != this.a.g() || !this.f13557c) {
            return null;
        }
        this.a.U(0);
        int i5 = this.f13562h * this.f13563i;
        int[] iArr = new int[i5];
        int i6 = 0;
        while (i6 < i5) {
            int H = this.a.H();
            if (H != 0) {
                i4 = i6 + 1;
                iArr[i6] = this.f13556b[H];
            } else {
                int H2 = this.a.H();
                if (H2 != 0) {
                    i4 = ((H2 & 64) == 0 ? H2 & 63 : ((H2 & 63) << 8) | this.a.H()) + i6;
                    Arrays.fill(iArr, i6, i4, (H2 & 128) == 0 ? this.f13556b[0] : this.f13556b[this.a.H()]);
                }
            }
            i6 = i4;
        }
        return new a.b().f(Bitmap.createBitmap(iArr, this.f13562h, this.f13563i, Bitmap.Config.ARGB_8888)).k(this.f13560f / this.f13558d).l(0).h(this.f13561g / this.f13559e, 0).i(0).n(this.f13562h / this.f13558d).g(this.f13563i / this.f13559e).a();
    }

    public void h() {
        this.f13558d = 0;
        this.f13559e = 0;
        this.f13560f = 0;
        this.f13561g = 0;
        this.f13562h = 0;
        this.f13563i = 0;
        this.a.Q(0);
        this.f13557c = false;
    }
}
