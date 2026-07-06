package s;

/* loaded from: classes.dex */
public abstract class b {

    /* loaded from: classes.dex */
    static class a extends b {
        double a;

        /* renamed from: b, reason: collision with root package name */
        double[] f13452b;

        a(double d3, double[] dArr) {
            this.a = d3;
            this.f13452b = dArr;
        }

        @Override // s.b
        public double c(double d3, int i4) {
            return this.f13452b[i4];
        }

        @Override // s.b
        public void d(double d3, double[] dArr) {
            double[] dArr2 = this.f13452b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // s.b
        public void e(double d3, float[] fArr) {
            int i4 = 0;
            while (true) {
                double[] dArr = this.f13452b;
                if (i4 >= dArr.length) {
                    return;
                }
                fArr[i4] = (float) dArr[i4];
                i4++;
            }
        }

        @Override // s.b
        public double f(double d3, int i4) {
            return 0.0d;
        }

        @Override // s.b
        public void g(double d3, double[] dArr) {
            for (int i4 = 0; i4 < this.f13452b.length; i4++) {
                dArr[i4] = 0.0d;
            }
        }

        @Override // s.b
        public double[] h() {
            return new double[]{this.a};
        }
    }

    public static b a(int i4, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i4 = 2;
        }
        return i4 != 0 ? i4 != 2 ? new f(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new g(dArr, dArr2);
    }

    public static b b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new s.a(iArr, dArr, dArr2);
    }

    public abstract double c(double d3, int i4);

    public abstract void d(double d3, double[] dArr);

    public abstract void e(double d3, float[] fArr);

    public abstract double f(double d3, int i4);

    public abstract void g(double d3, double[] dArr);

    public abstract double[] h();
}
