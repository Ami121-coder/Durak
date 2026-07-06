package androidx.media3.common.audio;

import com.badlogic.gdx.net.HttpStatus;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
final class c {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5780b;

    /* renamed from: c, reason: collision with root package name */
    private final float f5781c;

    /* renamed from: d, reason: collision with root package name */
    private final float f5782d;

    /* renamed from: e, reason: collision with root package name */
    private final float f5783e;

    /* renamed from: f, reason: collision with root package name */
    private final int f5784f;

    /* renamed from: g, reason: collision with root package name */
    private final int f5785g;

    /* renamed from: h, reason: collision with root package name */
    private final int f5786h;

    /* renamed from: i, reason: collision with root package name */
    private final short[] f5787i;

    /* renamed from: j, reason: collision with root package name */
    private short[] f5788j;

    /* renamed from: k, reason: collision with root package name */
    private int f5789k;

    /* renamed from: l, reason: collision with root package name */
    private short[] f5790l;

    /* renamed from: m, reason: collision with root package name */
    private int f5791m;

    /* renamed from: n, reason: collision with root package name */
    private short[] f5792n;

    /* renamed from: o, reason: collision with root package name */
    private int f5793o;

    /* renamed from: p, reason: collision with root package name */
    private int f5794p;

    /* renamed from: q, reason: collision with root package name */
    private int f5795q;

    /* renamed from: r, reason: collision with root package name */
    private int f5796r;

    /* renamed from: s, reason: collision with root package name */
    private int f5797s;

    /* renamed from: t, reason: collision with root package name */
    private int f5798t;

    /* renamed from: u, reason: collision with root package name */
    private int f5799u;

    /* renamed from: v, reason: collision with root package name */
    private int f5800v;

    public c(int i4, int i5, float f4, float f5, int i6) {
        this.a = i4;
        this.f5780b = i5;
        this.f5781c = f4;
        this.f5782d = f5;
        this.f5783e = i4 / i6;
        this.f5784f = i4 / HttpStatus.SC_BAD_REQUEST;
        int i7 = i4 / 65;
        this.f5785g = i7;
        int i8 = i7 * 2;
        this.f5786h = i8;
        this.f5787i = new short[i8];
        this.f5788j = new short[i8 * i5];
        this.f5790l = new short[i8 * i5];
        this.f5792n = new short[i8 * i5];
    }

    private void a(float f4, int i4) {
        int i5;
        int i6;
        if (this.f5791m == i4) {
            return;
        }
        int i7 = this.a;
        int i8 = (int) (i7 / f4);
        while (true) {
            if (i8 <= 16384 && i7 <= 16384) {
                break;
            }
            i8 /= 2;
            i7 /= 2;
        }
        o(i4);
        int i9 = 0;
        while (true) {
            int i10 = this.f5793o;
            if (i9 >= i10 - 1) {
                u(i10 - 1);
                return;
            }
            while (true) {
                i5 = this.f5794p;
                int i11 = (i5 + 1) * i8;
                i6 = this.f5795q;
                if (i11 <= i6 * i7) {
                    break;
                }
                this.f5790l = f(this.f5790l, this.f5791m, 1);
                int i12 = 0;
                while (true) {
                    int i13 = this.f5780b;
                    if (i12 < i13) {
                        this.f5790l[(this.f5791m * i13) + i12] = n(this.f5792n, (i13 * i9) + i12, i7, i8);
                        i12++;
                    }
                }
                this.f5795q++;
                this.f5791m++;
            }
            int i14 = i5 + 1;
            this.f5794p = i14;
            if (i14 == i7) {
                this.f5794p = 0;
                y0.a.g(i6 == i8);
                this.f5795q = 0;
            }
            i9++;
        }
    }

    private void b(float f4) {
        int w2;
        int i4 = this.f5789k;
        if (i4 < this.f5786h) {
            return;
        }
        int i5 = 0;
        do {
            if (this.f5796r > 0) {
                w2 = c(i5);
            } else {
                int g4 = g(this.f5788j, i5);
                w2 = ((double) f4) > 1.0d ? g4 + w(this.f5788j, i5, f4, g4) : m(this.f5788j, i5, f4, g4);
            }
            i5 += w2;
        } while (this.f5786h + i5 <= i4);
        v(i5);
    }

    private int c(int i4) {
        int min = Math.min(this.f5786h, this.f5796r);
        d(this.f5788j, i4, min);
        this.f5796r -= min;
        return min;
    }

    private void d(short[] sArr, int i4, int i5) {
        short[] f4 = f(this.f5790l, this.f5791m, i5);
        this.f5790l = f4;
        int i6 = this.f5780b;
        System.arraycopy(sArr, i4 * i6, f4, this.f5791m * i6, i6 * i5);
        this.f5791m += i5;
    }

    private void e(short[] sArr, int i4, int i5) {
        int i6 = this.f5786h / i5;
        int i7 = this.f5780b;
        int i8 = i5 * i7;
        int i9 = i4 * i7;
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < i8; i12++) {
                i11 += sArr[(i10 * i8) + i9 + i12];
            }
            this.f5787i[i10] = (short) (i11 / i8);
        }
    }

    private short[] f(short[] sArr, int i4, int i5) {
        int length = sArr.length;
        int i6 = this.f5780b;
        int i7 = length / i6;
        return i4 + i5 <= i7 ? sArr : Arrays.copyOf(sArr, (((i7 * 3) / 2) + i5) * i6);
    }

    private int g(short[] sArr, int i4) {
        int i5;
        int i6 = this.a;
        int i7 = i6 > 4000 ? i6 / 4000 : 1;
        if (this.f5780b == 1 && i7 == 1) {
            i5 = h(sArr, i4, this.f5784f, this.f5785g);
        } else {
            e(sArr, i4, i7);
            int h4 = h(this.f5787i, 0, this.f5784f / i7, this.f5785g / i7);
            if (i7 != 1) {
                int i8 = h4 * i7;
                int i9 = i7 * 4;
                int i10 = i8 - i9;
                int i11 = i8 + i9;
                int i12 = this.f5784f;
                if (i10 < i12) {
                    i10 = i12;
                }
                int i13 = this.f5785g;
                if (i11 > i13) {
                    i11 = i13;
                }
                if (this.f5780b == 1) {
                    i5 = h(sArr, i4, i10, i11);
                } else {
                    e(sArr, i4, 1);
                    i5 = h(this.f5787i, 0, i10, i11);
                }
            } else {
                i5 = h4;
            }
        }
        int i14 = q(this.f5799u, this.f5800v) ? this.f5797s : i5;
        this.f5798t = this.f5799u;
        this.f5797s = i5;
        return i14;
    }

    private int h(short[] sArr, int i4, int i5, int i6) {
        int i7 = i4 * this.f5780b;
        int i8 = 255;
        int i9 = 1;
        int i10 = 0;
        int i11 = 0;
        while (i5 <= i6) {
            int i12 = 0;
            for (int i13 = 0; i13 < i5; i13++) {
                i12 += Math.abs(sArr[i7 + i13] - sArr[(i7 + i5) + i13]);
            }
            if (i12 * i10 < i9 * i5) {
                i10 = i5;
                i9 = i12;
            }
            if (i12 * i8 > i11 * i5) {
                i8 = i5;
                i11 = i12;
            }
            i5++;
        }
        this.f5799u = i9 / i10;
        this.f5800v = i11 / i8;
        return i10;
    }

    private int m(short[] sArr, int i4, float f4, int i5) {
        int i6;
        if (f4 < 0.5f) {
            i6 = (int) ((i5 * f4) / (1.0f - f4));
        } else {
            this.f5796r = (int) ((i5 * ((2.0f * f4) - 1.0f)) / (1.0f - f4));
            i6 = i5;
        }
        int i7 = i5 + i6;
        short[] f5 = f(this.f5790l, this.f5791m, i7);
        this.f5790l = f5;
        int i8 = this.f5780b;
        System.arraycopy(sArr, i4 * i8, f5, this.f5791m * i8, i8 * i5);
        p(i6, this.f5780b, this.f5790l, this.f5791m + i5, sArr, i4 + i5, sArr, i4);
        this.f5791m += i7;
        return i6;
    }

    private short n(short[] sArr, int i4, int i5, int i6) {
        short s4 = sArr[i4];
        short s5 = sArr[i4 + this.f5780b];
        int i7 = this.f5795q * i5;
        int i8 = this.f5794p;
        int i9 = i8 * i6;
        int i10 = (i8 + 1) * i6;
        int i11 = i10 - i7;
        int i12 = i10 - i9;
        return (short) (((s4 * i11) + ((i12 - i11) * s5)) / i12);
    }

    private void o(int i4) {
        int i5 = this.f5791m - i4;
        short[] f4 = f(this.f5792n, this.f5793o, i5);
        this.f5792n = f4;
        short[] sArr = this.f5790l;
        int i6 = this.f5780b;
        System.arraycopy(sArr, i4 * i6, f4, this.f5793o * i6, i6 * i5);
        this.f5791m = i4;
        this.f5793o += i5;
    }

    private static void p(int i4, int i5, short[] sArr, int i6, short[] sArr2, int i7, short[] sArr3, int i8) {
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i6 * i5) + i9;
            int i11 = (i8 * i5) + i9;
            int i12 = (i7 * i5) + i9;
            for (int i13 = 0; i13 < i4; i13++) {
                sArr[i10] = (short) (((sArr2[i12] * (i4 - i13)) + (sArr3[i11] * i13)) / i4);
                i10 += i5;
                i12 += i5;
                i11 += i5;
            }
        }
    }

    private boolean q(int i4, int i5) {
        return i4 != 0 && this.f5797s != 0 && i5 <= i4 * 3 && i4 * 2 > this.f5798t * 3;
    }

    private void r() {
        int i4 = this.f5791m;
        float f4 = this.f5781c;
        float f5 = this.f5782d;
        float f6 = f4 / f5;
        float f7 = this.f5783e * f5;
        double d3 = f6;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            b(f6);
        } else {
            d(this.f5788j, 0, this.f5789k);
            this.f5789k = 0;
        }
        if (f7 != 1.0f) {
            a(f7, i4);
        }
    }

    private void u(int i4) {
        if (i4 == 0) {
            return;
        }
        short[] sArr = this.f5792n;
        int i5 = this.f5780b;
        System.arraycopy(sArr, i4 * i5, sArr, 0, (this.f5793o - i4) * i5);
        this.f5793o -= i4;
    }

    private void v(int i4) {
        int i5 = this.f5789k - i4;
        short[] sArr = this.f5788j;
        int i6 = this.f5780b;
        System.arraycopy(sArr, i4 * i6, sArr, 0, i6 * i5);
        this.f5789k = i5;
    }

    private int w(short[] sArr, int i4, float f4, int i5) {
        int i6;
        if (f4 >= 2.0f) {
            i6 = (int) (i5 / (f4 - 1.0f));
        } else {
            this.f5796r = (int) ((i5 * (2.0f - f4)) / (f4 - 1.0f));
            i6 = i5;
        }
        short[] f5 = f(this.f5790l, this.f5791m, i6);
        this.f5790l = f5;
        p(i6, this.f5780b, f5, this.f5791m, sArr, i4, sArr, i4 + i5);
        this.f5791m += i6;
        return i6;
    }

    public void i() {
        this.f5789k = 0;
        this.f5791m = 0;
        this.f5793o = 0;
        this.f5794p = 0;
        this.f5795q = 0;
        this.f5796r = 0;
        this.f5797s = 0;
        this.f5798t = 0;
        this.f5799u = 0;
        this.f5800v = 0;
    }

    public void j(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f5780b, this.f5791m);
        shortBuffer.put(this.f5790l, 0, this.f5780b * min);
        int i4 = this.f5791m - min;
        this.f5791m = i4;
        short[] sArr = this.f5790l;
        int i5 = this.f5780b;
        System.arraycopy(sArr, min * i5, sArr, 0, i4 * i5);
    }

    public int k() {
        return this.f5791m * this.f5780b * 2;
    }

    public int l() {
        return this.f5789k * this.f5780b * 2;
    }

    public void s() {
        int i4;
        int i5 = this.f5789k;
        float f4 = this.f5781c;
        float f5 = this.f5782d;
        int i6 = this.f5791m + ((int) ((((i5 / (f4 / f5)) + this.f5793o) / (this.f5783e * f5)) + 0.5f));
        this.f5788j = f(this.f5788j, i5, (this.f5786h * 2) + i5);
        int i7 = 0;
        while (true) {
            i4 = this.f5786h;
            int i8 = this.f5780b;
            if (i7 >= i4 * 2 * i8) {
                break;
            }
            this.f5788j[(i8 * i5) + i7] = 0;
            i7++;
        }
        this.f5789k += i4 * 2;
        r();
        if (this.f5791m > i6) {
            this.f5791m = i6;
        }
        this.f5789k = 0;
        this.f5796r = 0;
        this.f5793o = 0;
    }

    public void t(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i4 = this.f5780b;
        int i5 = remaining / i4;
        short[] f4 = f(this.f5788j, this.f5789k, i5);
        this.f5788j = f4;
        shortBuffer.get(f4, this.f5789k * this.f5780b, ((i4 * i5) * 2) / 2);
        this.f5789k += i5;
        r();
    }
}
