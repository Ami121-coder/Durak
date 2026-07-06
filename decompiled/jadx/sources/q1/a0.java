package q1;

import android.util.Pair;
import androidx.media3.exoplayer.r2;
import androidx.media3.exoplayer.s2;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.t2;
import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public abstract class a0 extends d0 {

    /* renamed from: c, reason: collision with root package name */
    private a f13153c;

    /* loaded from: classes.dex */
    public static final class a {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final String[] f13154b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f13155c;

        /* renamed from: d, reason: collision with root package name */
        private final n1.y[] f13156d;

        /* renamed from: e, reason: collision with root package name */
        private final int[] f13157e;

        /* renamed from: f, reason: collision with root package name */
        private final int[][][] f13158f;

        /* renamed from: g, reason: collision with root package name */
        private final n1.y f13159g;

        a(String[] strArr, int[] iArr, n1.y[] yVarArr, int[] iArr2, int[][][] iArr3, n1.y yVar) {
            this.f13154b = strArr;
            this.f13155c = iArr;
            this.f13156d = yVarArr;
            this.f13158f = iArr3;
            this.f13157e = iArr2;
            this.f13159g = yVar;
            this.a = iArr.length;
        }

        public int a(int i4, int i5, boolean z4) {
            int i6 = this.f13156d[i4].b(i5).a;
            int[] iArr = new int[i6];
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                int g4 = g(i4, i5, i8);
                if (g4 == 4 || (z4 && g4 == 3)) {
                    iArr[i7] = i8;
                    i7++;
                }
            }
            return b(i4, i5, Arrays.copyOf(iArr, i7));
        }

        public int b(int i4, int i5, int[] iArr) {
            int i6 = 0;
            int i7 = 16;
            String str = null;
            boolean z4 = false;
            int i8 = 0;
            while (i6 < iArr.length) {
                String str2 = this.f13156d[i4].b(i5).a(iArr[i6]).f5726n;
                int i9 = i8 + 1;
                if (i8 == 0) {
                    str = str2;
                } else {
                    z4 |= !n0.c(str, str2);
                }
                i7 = Math.min(i7, r2.e(this.f13158f[i4][i5][i6]));
                i6++;
                i8 = i9;
            }
            return z4 ? Math.min(i7, this.f13157e[i4]) : i7;
        }

        public int c(int i4, int i5, int i6) {
            return this.f13158f[i4][i5][i6];
        }

        public int d() {
            return this.a;
        }

        public int e(int i4) {
            return this.f13155c[i4];
        }

        public n1.y f(int i4) {
            return this.f13156d[i4];
        }

        public int g(int i4, int i5, int i6) {
            return r2.h(c(i4, i5, i6));
        }

        public n1.y h() {
            return this.f13159g;
        }
    }

    private static int l(s2[] s2VarArr, v0.c0 c0Var, int[] iArr, boolean z4) {
        int length = s2VarArr.length;
        int i4 = 0;
        boolean z5 = true;
        for (int i5 = 0; i5 < s2VarArr.length; i5++) {
            s2 s2Var = s2VarArr[i5];
            int i6 = 0;
            for (int i7 = 0; i7 < c0Var.a; i7++) {
                i6 = Math.max(i6, r2.h(s2Var.a(c0Var.a(i7))));
            }
            boolean z6 = iArr[i5] == 0;
            if (i6 > i4 || (i6 == i4 && z4 && !z5 && z6)) {
                length = i5;
                z5 = z6;
                i4 = i6;
            }
        }
        return length;
    }

    private static int[] m(s2 s2Var, v0.c0 c0Var) {
        int[] iArr = new int[c0Var.a];
        for (int i4 = 0; i4 < c0Var.a; i4++) {
            iArr[i4] = s2Var.a(c0Var.a(i4));
        }
        return iArr;
    }

    private static int[] n(s2[] s2VarArr) {
        int length = s2VarArr.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = s2VarArr[i4].x();
        }
        return iArr;
    }

    @Override // q1.d0
    public final void h(Object obj) {
        this.f13153c = (a) obj;
    }

    @Override // q1.d0
    public final e0 j(s2[] s2VarArr, n1.y yVar, r.b bVar, v0.b0 b0Var) {
        int[] iArr = new int[s2VarArr.length + 1];
        int length = s2VarArr.length + 1;
        v0.c0[][] c0VarArr = new v0.c0[length];
        int[][][] iArr2 = new int[s2VarArr.length + 1][];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = yVar.a;
            c0VarArr[i4] = new v0.c0[i5];
            iArr2[i4] = new int[i5];
        }
        int[] n4 = n(s2VarArr);
        for (int i6 = 0; i6 < yVar.a; i6++) {
            v0.c0 b2 = yVar.b(i6);
            int l4 = l(s2VarArr, b2, iArr, b2.f13844c == 5);
            int[] m4 = l4 == s2VarArr.length ? new int[b2.a] : m(s2VarArr[l4], b2);
            int i7 = iArr[l4];
            c0VarArr[l4][i7] = b2;
            iArr2[l4][i7] = m4;
            iArr[l4] = i7 + 1;
        }
        n1.y[] yVarArr = new n1.y[s2VarArr.length];
        String[] strArr = new String[s2VarArr.length];
        int[] iArr3 = new int[s2VarArr.length];
        for (int i8 = 0; i8 < s2VarArr.length; i8++) {
            int i9 = iArr[i8];
            yVarArr[i8] = new n1.y((v0.c0[]) n0.K0(c0VarArr[i8], i9));
            iArr2[i8] = (int[][]) n0.K0(iArr2[i8], i9);
            strArr[i8] = s2VarArr[i8].getName();
            iArr3[i8] = s2VarArr[i8].c();
        }
        a aVar = new a(strArr, iArr3, yVarArr, n4, iArr2, new n1.y((v0.c0[]) n0.K0(c0VarArr[s2VarArr.length], iArr[s2VarArr.length])));
        Pair o2 = o(aVar, iArr2, n4, bVar, b0Var);
        return new e0((t2[]) o2.first, (y[]) o2.second, c0.b(aVar, (b0[]) o2.second), aVar);
    }

    protected abstract Pair o(a aVar, int[][][] iArr, int[] iArr2, r.b bVar, v0.b0 b0Var);
}
