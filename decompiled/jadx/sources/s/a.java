package s;

import java.util.Arrays;

/* loaded from: classes.dex */
public class a extends b {
    private final double[] a;

    /* renamed from: b, reason: collision with root package name */
    C0130a[] f13432b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13433c = true;

    /* renamed from: s.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0130a {

        /* renamed from: s, reason: collision with root package name */
        private static double[] f13434s = new double[91];
        double[] a;

        /* renamed from: b, reason: collision with root package name */
        double f13435b;

        /* renamed from: c, reason: collision with root package name */
        double f13436c;

        /* renamed from: d, reason: collision with root package name */
        double f13437d;

        /* renamed from: e, reason: collision with root package name */
        double f13438e;

        /* renamed from: f, reason: collision with root package name */
        double f13439f;

        /* renamed from: g, reason: collision with root package name */
        double f13440g;

        /* renamed from: h, reason: collision with root package name */
        double f13441h;

        /* renamed from: i, reason: collision with root package name */
        double f13442i;

        /* renamed from: j, reason: collision with root package name */
        double f13443j;

        /* renamed from: k, reason: collision with root package name */
        double f13444k;

        /* renamed from: l, reason: collision with root package name */
        double f13445l;

        /* renamed from: m, reason: collision with root package name */
        double f13446m;

        /* renamed from: n, reason: collision with root package name */
        double f13447n;

        /* renamed from: o, reason: collision with root package name */
        double f13448o;

        /* renamed from: p, reason: collision with root package name */
        double f13449p;

        /* renamed from: q, reason: collision with root package name */
        boolean f13450q;

        /* renamed from: r, reason: collision with root package name */
        boolean f13451r;

        C0130a(int i4, double d3, double d4, double d5, double d6, double d7, double d8) {
            this.f13451r = false;
            double d9 = d7 - d5;
            double d10 = d8 - d6;
            if (i4 == 1) {
                this.f13450q = true;
            } else if (i4 == 4) {
                this.f13450q = d10 > 0.0d;
            } else if (i4 != 5) {
                this.f13450q = false;
            } else {
                this.f13450q = d10 < 0.0d;
            }
            this.f13436c = d3;
            this.f13437d = d4;
            this.f13442i = 1.0d / (d4 - d3);
            if (3 == i4) {
                this.f13451r = true;
            }
            if (!this.f13451r && Math.abs(d9) >= 0.001d && Math.abs(d10) >= 0.001d) {
                this.a = new double[101];
                boolean z4 = this.f13450q;
                this.f13443j = d9 * (z4 ? -1 : 1);
                this.f13444k = d10 * (z4 ? 1 : -1);
                this.f13445l = z4 ? d7 : d5;
                this.f13446m = z4 ? d6 : d8;
                a(d5, d6, d7, d8);
                this.f13447n = this.f13435b * this.f13442i;
                return;
            }
            this.f13451r = true;
            this.f13438e = d5;
            this.f13439f = d7;
            this.f13440g = d6;
            this.f13441h = d8;
            double hypot = Math.hypot(d10, d9);
            this.f13435b = hypot;
            this.f13447n = hypot * this.f13442i;
            double d11 = this.f13437d;
            double d12 = this.f13436c;
            this.f13445l = d9 / (d11 - d12);
            this.f13446m = d10 / (d11 - d12);
        }

        private void a(double d3, double d4, double d5, double d6) {
            double d7;
            double d8 = d5 - d3;
            double d9 = d4 - d6;
            int i4 = 0;
            double d10 = 0.0d;
            double d11 = 0.0d;
            double d12 = 0.0d;
            while (true) {
                if (i4 >= f13434s.length) {
                    break;
                }
                double d13 = d10;
                double radians = Math.toRadians((i4 * 90.0d) / (r15.length - 1));
                double sin = Math.sin(radians) * d8;
                double cos = Math.cos(radians) * d9;
                if (i4 > 0) {
                    d7 = Math.hypot(sin - d11, cos - d12) + d13;
                    f13434s[i4] = d7;
                } else {
                    d7 = d13;
                }
                i4++;
                d12 = cos;
                d10 = d7;
                d11 = sin;
            }
            double d14 = d10;
            this.f13435b = d14;
            int i5 = 0;
            while (true) {
                double[] dArr = f13434s;
                if (i5 >= dArr.length) {
                    break;
                }
                dArr[i5] = dArr[i5] / d14;
                i5++;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= this.a.length) {
                    return;
                }
                double length = i6 / (r1.length - 1);
                int binarySearch = Arrays.binarySearch(f13434s, length);
                if (binarySearch >= 0) {
                    this.a[i6] = binarySearch / (f13434s.length - 1);
                } else if (binarySearch == -1) {
                    this.a[i6] = 0.0d;
                } else {
                    int i7 = -binarySearch;
                    int i8 = i7 - 2;
                    double[] dArr2 = f13434s;
                    double d15 = dArr2[i8];
                    this.a[i6] = (i8 + ((length - d15) / (dArr2[i7 - 1] - d15))) / (dArr2.length - 1);
                }
                i6++;
            }
        }

        double b() {
            double d3 = this.f13443j * this.f13449p;
            double hypot = this.f13447n / Math.hypot(d3, (-this.f13444k) * this.f13448o);
            if (this.f13450q) {
                d3 = -d3;
            }
            return d3 * hypot;
        }

        double c() {
            double d3 = this.f13443j * this.f13449p;
            double d4 = (-this.f13444k) * this.f13448o;
            double hypot = this.f13447n / Math.hypot(d3, d4);
            return this.f13450q ? (-d4) * hypot : d4 * hypot;
        }

        public double d(double d3) {
            return this.f13445l;
        }

        public double e(double d3) {
            return this.f13446m;
        }

        public double f(double d3) {
            double d4 = (d3 - this.f13436c) * this.f13442i;
            double d5 = this.f13438e;
            return d5 + (d4 * (this.f13439f - d5));
        }

        public double g(double d3) {
            double d4 = (d3 - this.f13436c) * this.f13442i;
            double d5 = this.f13440g;
            return d5 + (d4 * (this.f13441h - d5));
        }

        double h() {
            return this.f13445l + (this.f13443j * this.f13448o);
        }

        double i() {
            return this.f13446m + (this.f13444k * this.f13449p);
        }

        double j(double d3) {
            if (d3 <= 0.0d) {
                return 0.0d;
            }
            if (d3 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.a;
            double length = d3 * (dArr.length - 1);
            int i4 = (int) length;
            double d4 = length - i4;
            double d5 = dArr[i4];
            return d5 + (d4 * (dArr[i4 + 1] - d5));
        }

        void k(double d3) {
            double j2 = j((this.f13450q ? this.f13437d - d3 : d3 - this.f13436c) * this.f13442i) * 1.5707963267948966d;
            this.f13448o = Math.sin(j2);
            this.f13449p = Math.cos(j2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r5 == 1) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(int[] r25, double[] r26, double[][] r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r24.<init>()
            r2 = 1
            r0.f13433c = r2
            r0.a = r1
            int r3 = r1.length
            int r3 = r3 - r2
            s.a$a[] r3 = new s.a.C0130a[r3]
            r0.f13432b = r3
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L16:
            s.a$a[] r7 = r0.f13432b
            int r8 = r7.length
            if (r4 >= r8) goto L58
            r8 = r25[r4]
            r9 = 3
            if (r8 == 0) goto L2e
            if (r8 == r2) goto L37
            r10 = 2
            if (r8 == r10) goto L35
            if (r8 == r9) goto L30
            r9 = 4
            if (r8 == r9) goto L2e
            r9 = 5
            if (r8 == r9) goto L2e
            goto L39
        L2e:
            r6 = r9
            goto L39
        L30:
            if (r5 != r2) goto L37
            goto L35
        L33:
            r6 = r5
            goto L39
        L35:
            r5 = r10
            goto L33
        L37:
            r5 = r2
            goto L33
        L39:
            s.a$a r22 = new s.a$a
            r10 = r1[r4]
            int r23 = r4 + 1
            r12 = r1[r23]
            r8 = r27[r4]
            r14 = r8[r3]
            r16 = r8[r2]
            r8 = r27[r23]
            r18 = r8[r3]
            r20 = r8[r2]
            r8 = r22
            r9 = r6
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r22
            r4 = r23
            goto L16
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.a.<init>(int[], double[], double[][]):void");
    }

    @Override // s.b
    public double c(double d3, int i4) {
        double g4;
        double e4;
        double i5;
        double c2;
        double g5;
        double e5;
        int i6 = 0;
        if (this.f13433c) {
            C0130a[] c0130aArr = this.f13432b;
            C0130a c0130a = c0130aArr[0];
            double d4 = c0130a.f13436c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (c0130a.f13451r) {
                    if (i4 == 0) {
                        g5 = c0130a.f(d4);
                        e5 = this.f13432b[0].d(d4);
                    } else {
                        g5 = c0130a.g(d4);
                        e5 = this.f13432b[0].e(d4);
                    }
                    return g5 + (d5 * e5);
                }
                c0130a.k(d4);
                if (i4 == 0) {
                    i5 = this.f13432b[0].h();
                    c2 = this.f13432b[0].b();
                } else {
                    i5 = this.f13432b[0].i();
                    c2 = this.f13432b[0].c();
                }
                return i5 + (d5 * c2);
            }
            if (d3 > c0130aArr[c0130aArr.length - 1].f13437d) {
                double d6 = c0130aArr[c0130aArr.length - 1].f13437d;
                double d7 = d3 - d6;
                int length = c0130aArr.length - 1;
                if (i4 == 0) {
                    g4 = c0130aArr[length].f(d6);
                    e4 = this.f13432b[length].d(d6);
                } else {
                    g4 = c0130aArr[length].g(d6);
                    e4 = this.f13432b[length].e(d6);
                }
                return g4 + (d7 * e4);
            }
        } else {
            C0130a[] c0130aArr2 = this.f13432b;
            double d8 = c0130aArr2[0].f13436c;
            if (d3 < d8) {
                d3 = d8;
            } else if (d3 > c0130aArr2[c0130aArr2.length - 1].f13437d) {
                d3 = c0130aArr2[c0130aArr2.length - 1].f13437d;
            }
        }
        while (true) {
            C0130a[] c0130aArr3 = this.f13432b;
            if (i6 >= c0130aArr3.length) {
                return Double.NaN;
            }
            C0130a c0130a2 = c0130aArr3[i6];
            if (d3 <= c0130a2.f13437d) {
                if (c0130a2.f13451r) {
                    return i4 == 0 ? c0130a2.f(d3) : c0130a2.g(d3);
                }
                c0130a2.k(d3);
                return i4 == 0 ? this.f13432b[i6].h() : this.f13432b[i6].i();
            }
            i6++;
        }
    }

    @Override // s.b
    public void d(double d3, double[] dArr) {
        if (this.f13433c) {
            C0130a[] c0130aArr = this.f13432b;
            C0130a c0130a = c0130aArr[0];
            double d4 = c0130a.f13436c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (c0130a.f13451r) {
                    dArr[0] = c0130a.f(d4) + (this.f13432b[0].d(d4) * d5);
                    dArr[1] = this.f13432b[0].g(d4) + (d5 * this.f13432b[0].e(d4));
                    return;
                } else {
                    c0130a.k(d4);
                    dArr[0] = this.f13432b[0].h() + (this.f13432b[0].b() * d5);
                    dArr[1] = this.f13432b[0].i() + (d5 * this.f13432b[0].c());
                    return;
                }
            }
            if (d3 > c0130aArr[c0130aArr.length - 1].f13437d) {
                double d6 = c0130aArr[c0130aArr.length - 1].f13437d;
                double d7 = d3 - d6;
                int length = c0130aArr.length - 1;
                C0130a c0130a2 = c0130aArr[length];
                if (c0130a2.f13451r) {
                    dArr[0] = c0130a2.f(d6) + (this.f13432b[length].d(d6) * d7);
                    dArr[1] = this.f13432b[length].g(d6) + (d7 * this.f13432b[length].e(d6));
                    return;
                } else {
                    c0130a2.k(d3);
                    dArr[0] = this.f13432b[length].h() + (this.f13432b[length].b() * d7);
                    dArr[1] = this.f13432b[length].i() + (d7 * this.f13432b[length].c());
                    return;
                }
            }
        } else {
            C0130a[] c0130aArr2 = this.f13432b;
            double d8 = c0130aArr2[0].f13436c;
            if (d3 < d8) {
                d3 = d8;
            }
            if (d3 > c0130aArr2[c0130aArr2.length - 1].f13437d) {
                d3 = c0130aArr2[c0130aArr2.length - 1].f13437d;
            }
        }
        int i4 = 0;
        while (true) {
            C0130a[] c0130aArr3 = this.f13432b;
            if (i4 >= c0130aArr3.length) {
                return;
            }
            C0130a c0130a3 = c0130aArr3[i4];
            if (d3 <= c0130a3.f13437d) {
                if (c0130a3.f13451r) {
                    dArr[0] = c0130a3.f(d3);
                    dArr[1] = this.f13432b[i4].g(d3);
                    return;
                } else {
                    c0130a3.k(d3);
                    dArr[0] = this.f13432b[i4].h();
                    dArr[1] = this.f13432b[i4].i();
                    return;
                }
            }
            i4++;
        }
    }

    @Override // s.b
    public void e(double d3, float[] fArr) {
        if (this.f13433c) {
            C0130a[] c0130aArr = this.f13432b;
            C0130a c0130a = c0130aArr[0];
            double d4 = c0130a.f13436c;
            if (d3 < d4) {
                double d5 = d3 - d4;
                if (c0130a.f13451r) {
                    fArr[0] = (float) (c0130a.f(d4) + (this.f13432b[0].d(d4) * d5));
                    fArr[1] = (float) (this.f13432b[0].g(d4) + (d5 * this.f13432b[0].e(d4)));
                    return;
                } else {
                    c0130a.k(d4);
                    fArr[0] = (float) (this.f13432b[0].h() + (this.f13432b[0].b() * d5));
                    fArr[1] = (float) (this.f13432b[0].i() + (d5 * this.f13432b[0].c()));
                    return;
                }
            }
            if (d3 > c0130aArr[c0130aArr.length - 1].f13437d) {
                double d6 = c0130aArr[c0130aArr.length - 1].f13437d;
                double d7 = d3 - d6;
                int length = c0130aArr.length - 1;
                C0130a c0130a2 = c0130aArr[length];
                if (c0130a2.f13451r) {
                    fArr[0] = (float) (c0130a2.f(d6) + (this.f13432b[length].d(d6) * d7));
                    fArr[1] = (float) (this.f13432b[length].g(d6) + (d7 * this.f13432b[length].e(d6)));
                    return;
                } else {
                    c0130a2.k(d3);
                    fArr[0] = (float) this.f13432b[length].h();
                    fArr[1] = (float) this.f13432b[length].i();
                    return;
                }
            }
        } else {
            C0130a[] c0130aArr2 = this.f13432b;
            double d8 = c0130aArr2[0].f13436c;
            if (d3 < d8) {
                d3 = d8;
            } else if (d3 > c0130aArr2[c0130aArr2.length - 1].f13437d) {
                d3 = c0130aArr2[c0130aArr2.length - 1].f13437d;
            }
        }
        int i4 = 0;
        while (true) {
            C0130a[] c0130aArr3 = this.f13432b;
            if (i4 >= c0130aArr3.length) {
                return;
            }
            C0130a c0130a3 = c0130aArr3[i4];
            if (d3 <= c0130a3.f13437d) {
                if (c0130a3.f13451r) {
                    fArr[0] = (float) c0130a3.f(d3);
                    fArr[1] = (float) this.f13432b[i4].g(d3);
                    return;
                } else {
                    c0130a3.k(d3);
                    fArr[0] = (float) this.f13432b[i4].h();
                    fArr[1] = (float) this.f13432b[i4].i();
                    return;
                }
            }
            i4++;
        }
    }

    @Override // s.b
    public double f(double d3, int i4) {
        C0130a[] c0130aArr = this.f13432b;
        int i5 = 0;
        double d4 = c0130aArr[0].f13436c;
        if (d3 < d4) {
            d3 = d4;
        }
        if (d3 > c0130aArr[c0130aArr.length - 1].f13437d) {
            d3 = c0130aArr[c0130aArr.length - 1].f13437d;
        }
        while (true) {
            C0130a[] c0130aArr2 = this.f13432b;
            if (i5 >= c0130aArr2.length) {
                return Double.NaN;
            }
            C0130a c0130a = c0130aArr2[i5];
            if (d3 <= c0130a.f13437d) {
                if (c0130a.f13451r) {
                    return i4 == 0 ? c0130a.d(d3) : c0130a.e(d3);
                }
                c0130a.k(d3);
                return i4 == 0 ? this.f13432b[i5].b() : this.f13432b[i5].c();
            }
            i5++;
        }
    }

    @Override // s.b
    public void g(double d3, double[] dArr) {
        C0130a[] c0130aArr = this.f13432b;
        double d4 = c0130aArr[0].f13436c;
        if (d3 < d4) {
            d3 = d4;
        } else if (d3 > c0130aArr[c0130aArr.length - 1].f13437d) {
            d3 = c0130aArr[c0130aArr.length - 1].f13437d;
        }
        int i4 = 0;
        while (true) {
            C0130a[] c0130aArr2 = this.f13432b;
            if (i4 >= c0130aArr2.length) {
                return;
            }
            C0130a c0130a = c0130aArr2[i4];
            if (d3 <= c0130a.f13437d) {
                if (c0130a.f13451r) {
                    dArr[0] = c0130a.d(d3);
                    dArr[1] = this.f13432b[i4].e(d3);
                    return;
                } else {
                    c0130a.k(d3);
                    dArr[0] = this.f13432b[i4].b();
                    dArr[1] = this.f13432b[i4].c();
                    return;
                }
            }
            i4++;
        }
    }

    @Override // s.b
    public double[] h() {
        return this.a;
    }
}
