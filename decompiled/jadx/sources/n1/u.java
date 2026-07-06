package n1;

import java.util.Arrays;
import java.util.Random;

/* loaded from: classes.dex */
public interface u {

    /* loaded from: classes.dex */
    public static class a implements u {
        private final Random a;

        /* renamed from: b, reason: collision with root package name */
        private final int[] f12831b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f12832c;

        public a(int i4) {
            this(i4, new Random());
        }

        private a(int i4, Random random) {
            this(h(i4, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f12831b = iArr;
            this.a = random;
            this.f12832c = new int[iArr.length];
            for (int i4 = 0; i4 < iArr.length; i4++) {
                this.f12832c[iArr[i4]] = i4;
            }
        }

        private static int[] h(int i4, Random random) {
            int[] iArr = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                int nextInt = random.nextInt(i6);
                iArr[i5] = iArr[nextInt];
                iArr[nextInt] = i5;
                i5 = i6;
            }
            return iArr;
        }

        @Override // n1.u
        public u a(int i4, int i5) {
            int i6 = i5 - i4;
            int[] iArr = new int[this.f12831b.length - i6];
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int[] iArr2 = this.f12831b;
                if (i7 >= iArr2.length) {
                    return new a(iArr, new Random(this.a.nextLong()));
                }
                int i9 = iArr2[i7];
                if (i9 < i4 || i9 >= i5) {
                    int i10 = i7 - i8;
                    if (i9 >= i4) {
                        i9 -= i6;
                    }
                    iArr[i10] = i9;
                } else {
                    i8++;
                }
                i7++;
            }
        }

        @Override // n1.u
        public int b(int i4) {
            int i5 = this.f12832c[i4] - 1;
            if (i5 >= 0) {
                return this.f12831b[i5];
            }
            return -1;
        }

        @Override // n1.u
        public int c(int i4) {
            int i5 = this.f12832c[i4] + 1;
            int[] iArr = this.f12831b;
            if (i5 < iArr.length) {
                return iArr[i5];
            }
            return -1;
        }

        @Override // n1.u
        public int d() {
            int[] iArr = this.f12831b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // n1.u
        public u e() {
            return new a(0, new Random(this.a.nextLong()));
        }

        @Override // n1.u
        public int f() {
            int[] iArr = this.f12831b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // n1.u
        public u g(int i4, int i5) {
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            int i6 = 0;
            int i7 = 0;
            while (i7 < i5) {
                iArr[i7] = this.a.nextInt(this.f12831b.length + 1);
                int i8 = i7 + 1;
                int nextInt = this.a.nextInt(i8);
                iArr2[i7] = iArr2[nextInt];
                iArr2[nextInt] = i7 + i4;
                i7 = i8;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f12831b.length + i5];
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int[] iArr4 = this.f12831b;
                if (i6 >= iArr4.length + i5) {
                    return new a(iArr3, new Random(this.a.nextLong()));
                }
                if (i9 >= i5 || i10 != iArr[i9]) {
                    int i11 = i10 + 1;
                    int i12 = iArr4[i10];
                    iArr3[i6] = i12;
                    if (i12 >= i4) {
                        iArr3[i6] = i12 + i5;
                    }
                    i10 = i11;
                } else {
                    iArr3[i6] = iArr2[i9];
                    i9++;
                }
                i6++;
            }
        }

        @Override // n1.u
        public int getLength() {
            return this.f12831b.length;
        }
    }

    u a(int i4, int i5);

    int b(int i4);

    int c(int i4);

    int d();

    u e();

    int f();

    u g(int i4, int i5);

    int getLength();
}
