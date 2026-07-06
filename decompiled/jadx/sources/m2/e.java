package m2;

import com.badlogic.gdx.graphics.GL31;
import y0.n0;

/* loaded from: classes.dex */
abstract class e {

    /* loaded from: classes.dex */
    public static final class b {
        public final long[] a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f12721b;

        /* renamed from: c, reason: collision with root package name */
        public final int f12722c;

        /* renamed from: d, reason: collision with root package name */
        public final long[] f12723d;

        /* renamed from: e, reason: collision with root package name */
        public final int[] f12724e;

        /* renamed from: f, reason: collision with root package name */
        public final long f12725f;

        private b(long[] jArr, int[] iArr, int i4, long[] jArr2, int[] iArr2, long j2) {
            this.a = jArr;
            this.f12721b = iArr;
            this.f12722c = i4;
            this.f12723d = jArr2;
            this.f12724e = iArr2;
            this.f12725f = j2;
        }
    }

    public static b a(int i4, long[] jArr, int[] iArr, long j2) {
        int i5 = GL31.GL_SHADER_STORAGE_BARRIER_BIT / i4;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += n0.j(i7, i5);
        }
        long[] jArr2 = new long[i6];
        int[] iArr2 = new int[i6];
        long[] jArr3 = new long[i6];
        int[] iArr3 = new int[i6];
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            long j4 = jArr[i11];
            while (i12 > 0) {
                int min = Math.min(i5, i12);
                jArr2[i9] = j4;
                int i13 = i4 * min;
                iArr2[i9] = i13;
                i10 = Math.max(i10, i13);
                jArr3[i9] = i8 * j2;
                iArr3[i9] = 1;
                j4 += iArr2[i9];
                i8 += min;
                i12 -= min;
                i9++;
            }
        }
        return new b(jArr2, iArr2, i10, jArr3, iArr3, j2 * i8);
    }
}
