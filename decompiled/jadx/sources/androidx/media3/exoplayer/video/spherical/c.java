package androidx.media3.exoplayer.video.spherical;

/* loaded from: classes.dex */
final class c {
    public final a a;

    /* renamed from: b, reason: collision with root package name */
    public final a f7322b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7323c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7324d;

    /* loaded from: classes.dex */
    public static final class a {
        private final b[] a;

        public a(b... bVarArr) {
            this.a = bVarArr;
        }

        public b a(int i4) {
            return this.a[i4];
        }

        public int b() {
            return this.a.length;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7325b;

        /* renamed from: c, reason: collision with root package name */
        public final float[] f7326c;

        /* renamed from: d, reason: collision with root package name */
        public final float[] f7327d;

        public b(int i4, float[] fArr, float[] fArr2, int i5) {
            this.a = i4;
            y0.a.a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f7326c = fArr;
            this.f7327d = fArr2;
            this.f7325b = i5;
        }

        public int a() {
            return this.f7326c.length / 3;
        }
    }

    public c(a aVar, int i4) {
        this(aVar, aVar, i4);
    }

    public c(a aVar, a aVar2, int i4) {
        this.a = aVar;
        this.f7322b = aVar2;
        this.f7323c = i4;
        this.f7324d = aVar == aVar2;
    }

    public static c a(float f4, int i4, int i5, float f5, float f6, int i6) {
        float f7;
        float f8;
        int i7;
        int i8;
        float[] fArr;
        int i9 = i4;
        int i10 = 1;
        y0.a.a(f4 > 0.0f);
        y0.a.a(i9 >= 1);
        y0.a.a(i5 >= 1);
        y0.a.a(f5 > 0.0f && f5 <= 180.0f);
        y0.a.a(f6 > 0.0f && f6 <= 360.0f);
        float radians = (float) Math.toRadians(f5);
        float radians2 = (float) Math.toRadians(f6);
        float f9 = radians / i9;
        float f10 = radians2 / i5;
        int i11 = i5 + 1;
        int i12 = ((i11 * 2) + 2) * i9;
        float[] fArr2 = new float[i12 * 3];
        float[] fArr3 = new float[i12 * 2];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < i9) {
            float f11 = radians / 2.0f;
            float f12 = (i13 * f9) - f11;
            int i16 = i13 + 1;
            float f13 = (i16 * f9) - f11;
            int i17 = 0;
            while (i17 < i11) {
                int i18 = i16;
                float f14 = f12;
                int i19 = i15;
                int i20 = 0;
                int i21 = 2;
                while (i20 < i21) {
                    if (i20 == 0) {
                        f7 = f14;
                        f8 = f13;
                    } else {
                        f7 = f13;
                        f8 = f7;
                    }
                    float f15 = i17 * f10;
                    float f16 = f10;
                    float f17 = radians;
                    double d3 = f4;
                    int i22 = i17;
                    float f18 = f9;
                    double d4 = (f15 + 3.1415927f) - (radians2 / 2.0f);
                    double d5 = f7;
                    int i23 = i11;
                    float[] fArr4 = fArr3;
                    fArr2[i14] = -((float) (Math.sin(d4) * d3 * Math.cos(d5)));
                    float f19 = radians2;
                    int i24 = i20;
                    fArr2[i14 + 1] = (float) (d3 * Math.sin(d5));
                    int i25 = i14 + 3;
                    fArr2[i14 + 2] = (float) (d3 * Math.cos(d4) * Math.cos(d5));
                    fArr4[i19] = f15 / f19;
                    int i26 = i19 + 2;
                    fArr4[i19 + 1] = ((i13 + i24) * f18) / f17;
                    if (i22 == 0 && i24 == 0) {
                        i8 = i24;
                        i7 = i22;
                    } else {
                        i7 = i22;
                        i8 = i24;
                        if (i7 != i5 || i8 != 1) {
                            fArr = fArr4;
                            i21 = 2;
                            i14 = i25;
                            i19 = i26;
                            i20 = i8 + 1;
                            fArr3 = fArr;
                            radians2 = f19;
                            f13 = f8;
                            f10 = f16;
                            f9 = f18;
                            i11 = i23;
                            i17 = i7;
                            radians = f17;
                        }
                    }
                    System.arraycopy(fArr2, i14, fArr2, i25, 3);
                    i14 += 6;
                    fArr = fArr4;
                    i21 = 2;
                    System.arraycopy(fArr, i19, fArr, i26, 2);
                    i19 += 4;
                    i20 = i8 + 1;
                    fArr3 = fArr;
                    radians2 = f19;
                    f13 = f8;
                    f10 = f16;
                    f9 = f18;
                    i11 = i23;
                    i17 = i7;
                    radians = f17;
                }
                i17++;
                i16 = i18;
                f12 = f14;
                i15 = i19;
                radians2 = radians2;
                f10 = f10;
                radians = radians;
                i11 = i11;
            }
            i9 = i4;
            i13 = i16;
            i10 = 1;
        }
        int i27 = i10;
        b[] bVarArr = new b[i27];
        bVarArr[0] = new b(0, fArr2, fArr3, i27);
        return new c(new a(bVarArr), i6);
    }

    public static c b(int i4) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, i4);
    }
}
