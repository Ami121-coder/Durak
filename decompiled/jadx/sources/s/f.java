package s;

/* loaded from: classes.dex */
public class f extends b {
    private double[] a;

    /* renamed from: b, reason: collision with root package name */
    private double[][] f13487b;

    /* renamed from: c, reason: collision with root package name */
    private double f13488c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13489d = true;

    /* renamed from: e, reason: collision with root package name */
    double[] f13490e;

    public f(double[] dArr, double[][] dArr2) {
        this.f13488c = Double.NaN;
        int length = dArr2[0].length;
        this.f13490e = new double[length];
        this.a = dArr;
        this.f13487b = dArr2;
        if (length <= 2) {
            return;
        }
        int i4 = 0;
        double d3 = 0.0d;
        while (true) {
            double d4 = d3;
            if (i4 >= dArr.length) {
                this.f13488c = 0.0d;
                return;
            }
            double d5 = dArr2[i4][0];
            if (i4 > 0) {
                Math.hypot(d5 - d3, d5 - d4);
            }
            i4++;
            d3 = d5;
        }
    }

    @Override // s.b
    public double c(double d3, int i4) {
        double d4;
        double d5;
        double f4;
        double[] dArr = this.a;
        int length = dArr.length;
        int i5 = 0;
        if (this.f13489d) {
            double d6 = dArr[0];
            if (d3 <= d6) {
                d4 = this.f13487b[0][i4];
                d5 = d3 - d6;
                f4 = f(d6, i4);
            } else {
                int i6 = length - 1;
                double d7 = dArr[i6];
                if (d3 >= d7) {
                    d4 = this.f13487b[i6][i4];
                    d5 = d3 - d7;
                    f4 = f(d7, i4);
                }
            }
            return d4 + (d5 * f4);
        }
        if (d3 <= dArr[0]) {
            return this.f13487b[0][i4];
        }
        int i7 = length - 1;
        if (d3 >= dArr[i7]) {
            return this.f13487b[i7][i4];
        }
        while (i5 < length - 1) {
            double[] dArr2 = this.a;
            double d8 = dArr2[i5];
            if (d3 == d8) {
                return this.f13487b[i5][i4];
            }
            int i8 = i5 + 1;
            double d9 = dArr2[i8];
            if (d3 < d9) {
                double d10 = (d3 - d8) / (d9 - d8);
                double[][] dArr3 = this.f13487b;
                return (dArr3[i5][i4] * (1.0d - d10)) + (dArr3[i8][i4] * d10);
            }
            i5 = i8;
        }
        return 0.0d;
    }

    @Override // s.b
    public void d(double d3, double[] dArr) {
        double[] dArr2 = this.a;
        int length = dArr2.length;
        int i4 = 0;
        int length2 = this.f13487b[0].length;
        if (this.f13489d) {
            double d4 = dArr2[0];
            if (d3 <= d4) {
                g(d4, this.f13490e);
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.f13487b[0][i5] + ((d3 - this.a[0]) * this.f13490e[i5]);
                }
                return;
            }
            int i6 = length - 1;
            double d5 = dArr2[i6];
            if (d3 >= d5) {
                g(d5, this.f13490e);
                while (i4 < length2) {
                    dArr[i4] = this.f13487b[i6][i4] + ((d3 - this.a[i6]) * this.f13490e[i4]);
                    i4++;
                }
                return;
            }
        } else {
            if (d3 <= dArr2[0]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f13487b[0][i7];
                }
                return;
            }
            int i8 = length - 1;
            if (d3 >= dArr2[i8]) {
                while (i4 < length2) {
                    dArr[i4] = this.f13487b[i8][i4];
                    i4++;
                }
                return;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            if (d3 == this.a[i9]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = this.f13487b[i9][i10];
                }
            }
            double[] dArr3 = this.a;
            int i11 = i9 + 1;
            double d6 = dArr3[i11];
            if (d3 < d6) {
                double d7 = dArr3[i9];
                double d8 = (d3 - d7) / (d6 - d7);
                while (i4 < length2) {
                    double[][] dArr4 = this.f13487b;
                    dArr[i4] = (dArr4[i9][i4] * (1.0d - d8)) + (dArr4[i11][i4] * d8);
                    i4++;
                }
                return;
            }
            i9 = i11;
        }
    }

    @Override // s.b
    public void e(double d3, float[] fArr) {
        double[] dArr = this.a;
        int length = dArr.length;
        int i4 = 0;
        int length2 = this.f13487b[0].length;
        if (this.f13489d) {
            double d4 = dArr[0];
            if (d3 <= d4) {
                g(d4, this.f13490e);
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) (this.f13487b[0][i5] + ((d3 - this.a[0]) * this.f13490e[i5]));
                }
                return;
            }
            int i6 = length - 1;
            double d5 = dArr[i6];
            if (d3 >= d5) {
                g(d5, this.f13490e);
                while (i4 < length2) {
                    fArr[i4] = (float) (this.f13487b[i6][i4] + ((d3 - this.a[i6]) * this.f13490e[i4]));
                    i4++;
                }
                return;
            }
        } else {
            if (d3 <= dArr[0]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) this.f13487b[0][i7];
                }
                return;
            }
            int i8 = length - 1;
            if (d3 >= dArr[i8]) {
                while (i4 < length2) {
                    fArr[i4] = (float) this.f13487b[i8][i4];
                    i4++;
                }
                return;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            if (d3 == this.a[i9]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) this.f13487b[i9][i10];
                }
            }
            double[] dArr2 = this.a;
            int i11 = i9 + 1;
            double d6 = dArr2[i11];
            if (d3 < d6) {
                double d7 = dArr2[i9];
                double d8 = (d3 - d7) / (d6 - d7);
                while (i4 < length2) {
                    double[][] dArr3 = this.f13487b;
                    fArr[i4] = (float) ((dArr3[i9][i4] * (1.0d - d8)) + (dArr3[i11][i4] * d8));
                    i4++;
                }
                return;
            }
            i9 = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0012, code lost:
    
        if (r8 >= r3) goto L4;
     */
    @Override // s.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double f(double r8, int r10) {
        /*
            r7 = this;
            double[] r0 = r7.a
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r8 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L15
            goto La
        L15:
            int r0 = r1 + (-1)
            if (r2 >= r0) goto L35
            double[] r0 = r7.a
            int r3 = r2 + 1
            r4 = r0[r3]
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 > 0) goto L33
            r8 = r0[r2]
            double r4 = r4 - r8
            double[][] r8 = r7.f13487b
            r9 = r8[r2]
            r0 = r9[r10]
            r8 = r8[r3]
            r9 = r8[r10]
            double r9 = r9 - r0
            double r9 = r9 / r4
            return r9
        L33:
            r2 = r3
            goto L15
        L35:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: s.f.f(double, int):double");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0017, code lost:
    
        if (r13 >= r4) goto L4;
     */
    @Override // s.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(double r13, double[] r15) {
        /*
            r12 = this;
            double[] r0 = r12.a
            int r1 = r0.length
            double[][] r2 = r12.f13487b
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r13 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            r0 = r3
        L1b:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L41
            double[] r4 = r12.a
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r8 > 0) goto L3f
            r13 = r4[r0]
            double r6 = r6 - r13
        L2c:
            if (r3 >= r2) goto L41
            double[][] r13 = r12.f13487b
            r14 = r13[r0]
            r8 = r14[r3]
            r13 = r13[r5]
            r10 = r13[r3]
            double r10 = r10 - r8
            double r10 = r10 / r6
            r15[r3] = r10
            int r3 = r3 + 1
            goto L2c
        L3f:
            r0 = r5
            goto L1b
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.f.g(double, double[]):void");
    }

    @Override // s.b
    public double[] h() {
        return this.a;
    }
}
