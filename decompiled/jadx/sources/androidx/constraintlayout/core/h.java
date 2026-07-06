package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import java.util.Arrays;

/* loaded from: classes.dex */
public class h implements b.a {

    /* renamed from: n, reason: collision with root package name */
    private static float f3267n = 0.001f;
    private final int a = -1;

    /* renamed from: b, reason: collision with root package name */
    private int f3268b = 16;

    /* renamed from: c, reason: collision with root package name */
    private int f3269c = 16;

    /* renamed from: d, reason: collision with root package name */
    int[] f3270d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    int[] f3271e = new int[16];

    /* renamed from: f, reason: collision with root package name */
    int[] f3272f = new int[16];

    /* renamed from: g, reason: collision with root package name */
    float[] f3273g = new float[16];

    /* renamed from: h, reason: collision with root package name */
    int[] f3274h = new int[16];

    /* renamed from: i, reason: collision with root package name */
    int[] f3275i = new int[16];

    /* renamed from: j, reason: collision with root package name */
    int f3276j = 0;

    /* renamed from: k, reason: collision with root package name */
    int f3277k = -1;

    /* renamed from: l, reason: collision with root package name */
    private final b f3278l;

    /* renamed from: m, reason: collision with root package name */
    protected final c f3279m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(b bVar, c cVar) {
        this.f3278l = bVar;
        this.f3279m = cVar;
        clear();
    }

    private void l(SolverVariable solverVariable, int i4) {
        int[] iArr;
        int i5 = solverVariable.f3193d % this.f3269c;
        int[] iArr2 = this.f3270d;
        int i6 = iArr2[i5];
        if (i6 == -1) {
            iArr2[i5] = i4;
        } else {
            while (true) {
                iArr = this.f3271e;
                int i7 = iArr[i6];
                if (i7 == -1) {
                    break;
                } else {
                    i6 = i7;
                }
            }
            iArr[i6] = i4;
        }
        this.f3271e[i4] = -1;
    }

    private void m(int i4, SolverVariable solverVariable, float f4) {
        this.f3272f[i4] = solverVariable.f3193d;
        this.f3273g[i4] = f4;
        this.f3274h[i4] = -1;
        this.f3275i[i4] = -1;
        solverVariable.a(this.f3278l);
        solverVariable.f3203n++;
        this.f3276j++;
    }

    private int n() {
        for (int i4 = 0; i4 < this.f3268b; i4++) {
            if (this.f3272f[i4] == -1) {
                return i4;
            }
        }
        return -1;
    }

    private void o() {
        int i4 = this.f3268b * 2;
        this.f3272f = Arrays.copyOf(this.f3272f, i4);
        this.f3273g = Arrays.copyOf(this.f3273g, i4);
        this.f3274h = Arrays.copyOf(this.f3274h, i4);
        this.f3275i = Arrays.copyOf(this.f3275i, i4);
        this.f3271e = Arrays.copyOf(this.f3271e, i4);
        for (int i5 = this.f3268b; i5 < i4; i5++) {
            this.f3272f[i5] = -1;
            this.f3271e[i5] = -1;
        }
        this.f3268b = i4;
    }

    private void q(int i4, SolverVariable solverVariable, float f4) {
        int n4 = n();
        m(n4, solverVariable, f4);
        if (i4 != -1) {
            this.f3274h[n4] = i4;
            int[] iArr = this.f3275i;
            iArr[n4] = iArr[i4];
            iArr[i4] = n4;
        } else {
            this.f3274h[n4] = -1;
            if (this.f3276j > 0) {
                this.f3275i[n4] = this.f3277k;
                this.f3277k = n4;
            } else {
                this.f3275i[n4] = -1;
            }
        }
        int i5 = this.f3275i[n4];
        if (i5 != -1) {
            this.f3274h[i5] = n4;
        }
        l(solverVariable, n4);
    }

    private void r(SolverVariable solverVariable) {
        int[] iArr;
        int i4;
        int i5 = solverVariable.f3193d;
        int i6 = i5 % this.f3269c;
        int[] iArr2 = this.f3270d;
        int i7 = iArr2[i6];
        if (i7 == -1) {
            return;
        }
        if (this.f3272f[i7] == i5) {
            int[] iArr3 = this.f3271e;
            iArr2[i6] = iArr3[i7];
            iArr3[i7] = -1;
            return;
        }
        while (true) {
            iArr = this.f3271e;
            i4 = iArr[i7];
            if (i4 == -1 || this.f3272f[i4] == i5) {
                break;
            } else {
                i7 = i4;
            }
        }
        if (i4 == -1 || this.f3272f[i4] != i5) {
            return;
        }
        iArr[i7] = iArr[i4];
        iArr[i4] = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean a(SolverVariable solverVariable) {
        return p(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable b(int i4) {
        int i5 = this.f3276j;
        if (i5 == 0) {
            return null;
        }
        int i6 = this.f3277k;
        for (int i7 = 0; i7 < i5; i7++) {
            if (i7 == i4 && i6 != -1) {
                return this.f3279m.f3232d[this.f3272f[i6]];
            }
            i6 = this.f3275i[i6];
            if (i6 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void c(SolverVariable solverVariable, float f4, boolean z4) {
        float f5 = f3267n;
        if (f4 <= (-f5) || f4 >= f5) {
            int p4 = p(solverVariable);
            if (p4 == -1) {
                h(solverVariable, f4);
                return;
            }
            float[] fArr = this.f3273g;
            float f6 = fArr[p4] + f4;
            fArr[p4] = f6;
            float f7 = f3267n;
            if (f6 <= (-f7) || f6 >= f7) {
                return;
            }
            fArr[p4] = 0.0f;
            e(solverVariable, z4);
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void clear() {
        int i4 = this.f3276j;
        for (int i5 = 0; i5 < i4; i5++) {
            SolverVariable b2 = b(i5);
            if (b2 != null) {
                b2.e(this.f3278l);
            }
        }
        for (int i6 = 0; i6 < this.f3268b; i6++) {
            this.f3272f[i6] = -1;
            this.f3271e[i6] = -1;
        }
        for (int i7 = 0; i7 < this.f3269c; i7++) {
            this.f3270d[i7] = -1;
        }
        this.f3276j = 0;
        this.f3277k = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void d() {
        int i4 = this.f3276j;
        int i5 = this.f3277k;
        for (int i6 = 0; i6 < i4; i6++) {
            float[] fArr = this.f3273g;
            fArr[i5] = fArr[i5] * (-1.0f);
            i5 = this.f3275i[i5];
            if (i5 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float e(SolverVariable solverVariable, boolean z4) {
        int p4 = p(solverVariable);
        if (p4 == -1) {
            return 0.0f;
        }
        r(solverVariable);
        float f4 = this.f3273g[p4];
        if (this.f3277k == p4) {
            this.f3277k = this.f3275i[p4];
        }
        this.f3272f[p4] = -1;
        int[] iArr = this.f3274h;
        int i4 = iArr[p4];
        if (i4 != -1) {
            int[] iArr2 = this.f3275i;
            iArr2[i4] = iArr2[p4];
        }
        int i5 = this.f3275i[p4];
        if (i5 != -1) {
            iArr[i5] = iArr[p4];
        }
        this.f3276j--;
        solverVariable.f3203n--;
        if (z4) {
            solverVariable.e(this.f3278l);
        }
        return f4;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int f() {
        return this.f3276j;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float g(b bVar, boolean z4) {
        float j2 = j(bVar.a);
        e(bVar.a, z4);
        h hVar = (h) bVar.f3228e;
        int f4 = hVar.f();
        int i4 = 0;
        int i5 = 0;
        while (i4 < f4) {
            int i6 = hVar.f3272f[i5];
            if (i6 != -1) {
                c(this.f3279m.f3232d[i6], hVar.f3273g[i5] * j2, z4);
                i4++;
            }
            i5++;
        }
        return j2;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void h(SolverVariable solverVariable, float f4) {
        float f5 = f3267n;
        if (f4 > (-f5) && f4 < f5) {
            e(solverVariable, true);
            return;
        }
        if (this.f3276j == 0) {
            m(0, solverVariable, f4);
            l(solverVariable, 0);
            this.f3277k = 0;
            return;
        }
        int p4 = p(solverVariable);
        if (p4 != -1) {
            this.f3273g[p4] = f4;
            return;
        }
        if (this.f3276j + 1 >= this.f3268b) {
            o();
        }
        int i4 = this.f3276j;
        int i5 = this.f3277k;
        int i6 = -1;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = this.f3272f[i5];
            int i9 = solverVariable.f3193d;
            if (i8 == i9) {
                this.f3273g[i5] = f4;
                return;
            }
            if (i8 < i9) {
                i6 = i5;
            }
            i5 = this.f3275i[i5];
            if (i5 == -1) {
                break;
            }
        }
        q(i6, solverVariable, f4);
    }

    @Override // androidx.constraintlayout.core.b.a
    public float i(int i4) {
        int i5 = this.f3276j;
        int i6 = this.f3277k;
        for (int i7 = 0; i7 < i5; i7++) {
            if (i7 == i4) {
                return this.f3273g[i6];
            }
            i6 = this.f3275i[i6];
            if (i6 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float j(SolverVariable solverVariable) {
        int p4 = p(solverVariable);
        if (p4 != -1) {
            return this.f3273g[p4];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f4) {
        int i4 = this.f3276j;
        int i5 = this.f3277k;
        for (int i6 = 0; i6 < i4; i6++) {
            float[] fArr = this.f3273g;
            fArr[i5] = fArr[i5] / f4;
            i5 = this.f3275i[i5];
            if (i5 == -1) {
                return;
            }
        }
    }

    public int p(SolverVariable solverVariable) {
        if (this.f3276j != 0 && solverVariable != null) {
            int i4 = solverVariable.f3193d;
            int i5 = this.f3270d[i4 % this.f3269c];
            if (i5 == -1) {
                return -1;
            }
            if (this.f3272f[i5] == i4) {
                return i5;
            }
            do {
                i5 = this.f3271e[i5];
                if (i5 == -1) {
                    break;
                }
            } while (this.f3272f[i5] != i4);
            if (i5 != -1 && this.f3272f[i5] == i4) {
                return i5;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i4 = this.f3276j;
        for (int i5 = 0; i5 < i4; i5++) {
            SolverVariable b2 = b(i5);
            if (b2 != null) {
                String str2 = str + b2 + " = " + i(i5) + " ";
                int p4 = p(b2);
                String str3 = str2 + "[p: ";
                String str4 = (this.f3274h[p4] != -1 ? str3 + this.f3279m.f3232d[this.f3272f[this.f3274h[p4]]] : str3 + "none") + ", n: ";
                str = (this.f3275i[p4] != -1 ? str4 + this.f3279m.f3232d[this.f3272f[this.f3275i[p4]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
