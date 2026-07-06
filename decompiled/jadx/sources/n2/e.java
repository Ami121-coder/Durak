package n2;

import java.util.Arrays;
import v1.s;
import v1.u;
import y0.b0;

/* loaded from: classes.dex */
final class e {
    private final f a = new f();

    /* renamed from: b, reason: collision with root package name */
    private final b0 f12869b = new b0(new byte[65025], 0);

    /* renamed from: c, reason: collision with root package name */
    private int f12870c = -1;

    /* renamed from: d, reason: collision with root package name */
    private int f12871d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f12872e;

    private int a(int i4) {
        int i5;
        int i6 = 0;
        this.f12871d = 0;
        do {
            int i7 = this.f12871d;
            int i8 = i4 + i7;
            f fVar = this.a;
            if (i8 >= fVar.f12878g) {
                break;
            }
            int[] iArr = fVar.f12881j;
            this.f12871d = i7 + 1;
            i5 = iArr[i7 + i4];
            i6 += i5;
        } while (i5 == 255);
        return i6;
    }

    public f b() {
        return this.a;
    }

    public b0 c() {
        return this.f12869b;
    }

    public boolean d(s sVar) {
        int i4;
        y0.a.g(sVar != null);
        if (this.f12872e) {
            this.f12872e = false;
            this.f12869b.Q(0);
        }
        while (!this.f12872e) {
            if (this.f12870c < 0) {
                if (!this.a.c(sVar) || !this.a.a(sVar, true)) {
                    return false;
                }
                f fVar = this.a;
                int i5 = fVar.f12879h;
                if ((fVar.f12873b & 1) == 1 && this.f12869b.g() == 0) {
                    i5 += a(0);
                    i4 = this.f12871d;
                } else {
                    i4 = 0;
                }
                if (!u.e(sVar, i5)) {
                    return false;
                }
                this.f12870c = i4;
            }
            int a = a(this.f12870c);
            int i6 = this.f12870c + this.f12871d;
            if (a > 0) {
                b0 b0Var = this.f12869b;
                b0Var.c(b0Var.g() + a);
                if (!u.d(sVar, this.f12869b.e(), this.f12869b.g(), a)) {
                    return false;
                }
                b0 b0Var2 = this.f12869b;
                b0Var2.T(b0Var2.g() + a);
                this.f12872e = this.a.f12881j[i6 + (-1)] != 255;
            }
            if (i6 == this.a.f12878g) {
                i6 = -1;
            }
            this.f12870c = i6;
        }
        return true;
    }

    public void e() {
        this.a.b();
        this.f12869b.Q(0);
        this.f12870c = -1;
        this.f12872e = false;
    }

    public void f() {
        if (this.f12869b.e().length == 65025) {
            return;
        }
        b0 b0Var = this.f12869b;
        b0Var.S(Arrays.copyOf(b0Var.e(), Math.max(65025, this.f12869b.g())), this.f12869b.g());
    }
}
