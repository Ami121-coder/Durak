package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a implements b.a {

    /* renamed from: l, reason: collision with root package name */
    private static float f3214l = 0.001f;

    /* renamed from: b, reason: collision with root package name */
    private final b f3215b;

    /* renamed from: c, reason: collision with root package name */
    protected final c f3216c;
    int a = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f3217d = 8;

    /* renamed from: e, reason: collision with root package name */
    private SolverVariable f3218e = null;

    /* renamed from: f, reason: collision with root package name */
    private int[] f3219f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    private int[] f3220g = new int[8];

    /* renamed from: h, reason: collision with root package name */
    private float[] f3221h = new float[8];

    /* renamed from: i, reason: collision with root package name */
    private int f3222i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f3223j = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3224k = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar, c cVar) {
        this.f3215b = bVar;
        this.f3216c = cVar;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean a(SolverVariable solverVariable) {
        int i4 = this.f3222i;
        if (i4 == -1) {
            return false;
        }
        for (int i5 = 0; i4 != -1 && i5 < this.a; i5++) {
            if (this.f3219f[i4] == solverVariable.f3193d) {
                return true;
            }
            i4 = this.f3220g[i4];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable b(int i4) {
        int i5 = this.f3222i;
        for (int i6 = 0; i5 != -1 && i6 < this.a; i6++) {
            if (i6 == i4) {
                return this.f3216c.f3232d[this.f3219f[i5]];
            }
            i5 = this.f3220g[i5];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void c(SolverVariable solverVariable, float f4, boolean z4) {
        float f5 = f3214l;
        if (f4 <= (-f5) || f4 >= f5) {
            int i4 = this.f3222i;
            if (i4 == -1) {
                this.f3222i = 0;
                this.f3221h[0] = f4;
                this.f3219f[0] = solverVariable.f3193d;
                this.f3220g[0] = -1;
                solverVariable.f3203n++;
                solverVariable.a(this.f3215b);
                this.a++;
                if (this.f3224k) {
                    return;
                }
                int i5 = this.f3223j + 1;
                this.f3223j = i5;
                int[] iArr = this.f3219f;
                if (i5 >= iArr.length) {
                    this.f3224k = true;
                    this.f3223j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i6 = -1;
            for (int i7 = 0; i4 != -1 && i7 < this.a; i7++) {
                int i8 = this.f3219f[i4];
                int i9 = solverVariable.f3193d;
                if (i8 == i9) {
                    float[] fArr = this.f3221h;
                    float f6 = fArr[i4] + f4;
                    float f7 = f3214l;
                    if (f6 > (-f7) && f6 < f7) {
                        f6 = 0.0f;
                    }
                    fArr[i4] = f6;
                    if (f6 == 0.0f) {
                        if (i4 == this.f3222i) {
                            this.f3222i = this.f3220g[i4];
                        } else {
                            int[] iArr2 = this.f3220g;
                            iArr2[i6] = iArr2[i4];
                        }
                        if (z4) {
                            solverVariable.e(this.f3215b);
                        }
                        if (this.f3224k) {
                            this.f3223j = i4;
                        }
                        solverVariable.f3203n--;
                        this.a--;
                        return;
                    }
                    return;
                }
                if (i8 < i9) {
                    i6 = i4;
                }
                i4 = this.f3220g[i4];
            }
            int i10 = this.f3223j;
            int i11 = i10 + 1;
            if (this.f3224k) {
                int[] iArr3 = this.f3219f;
                if (iArr3[i10] != -1) {
                    i10 = iArr3.length;
                }
            } else {
                i10 = i11;
            }
            int[] iArr4 = this.f3219f;
            if (i10 >= iArr4.length && this.a < iArr4.length) {
                int i12 = 0;
                while (true) {
                    int[] iArr5 = this.f3219f;
                    if (i12 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i12] == -1) {
                        i10 = i12;
                        break;
                    }
                    i12++;
                }
            }
            int[] iArr6 = this.f3219f;
            if (i10 >= iArr6.length) {
                i10 = iArr6.length;
                int i13 = this.f3217d * 2;
                this.f3217d = i13;
                this.f3224k = false;
                this.f3223j = i10 - 1;
                this.f3221h = Arrays.copyOf(this.f3221h, i13);
                this.f3219f = Arrays.copyOf(this.f3219f, this.f3217d);
                this.f3220g = Arrays.copyOf(this.f3220g, this.f3217d);
            }
            this.f3219f[i10] = solverVariable.f3193d;
            this.f3221h[i10] = f4;
            if (i6 != -1) {
                int[] iArr7 = this.f3220g;
                iArr7[i10] = iArr7[i6];
                iArr7[i6] = i10;
            } else {
                this.f3220g[i10] = this.f3222i;
                this.f3222i = i10;
            }
            solverVariable.f3203n++;
            solverVariable.a(this.f3215b);
            this.a++;
            if (!this.f3224k) {
                this.f3223j++;
            }
            int i14 = this.f3223j;
            int[] iArr8 = this.f3219f;
            if (i14 >= iArr8.length) {
                this.f3224k = true;
                this.f3223j = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void clear() {
        int i4 = this.f3222i;
        for (int i5 = 0; i4 != -1 && i5 < this.a; i5++) {
            SolverVariable solverVariable = this.f3216c.f3232d[this.f3219f[i4]];
            if (solverVariable != null) {
                solverVariable.e(this.f3215b);
            }
            i4 = this.f3220g[i4];
        }
        this.f3222i = -1;
        this.f3223j = -1;
        this.f3224k = false;
        this.a = 0;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void d() {
        int i4 = this.f3222i;
        for (int i5 = 0; i4 != -1 && i5 < this.a; i5++) {
            float[] fArr = this.f3221h;
            fArr[i4] = fArr[i4] * (-1.0f);
            i4 = this.f3220g[i4];
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float e(SolverVariable solverVariable, boolean z4) {
        if (this.f3218e == solverVariable) {
            this.f3218e = null;
        }
        int i4 = this.f3222i;
        if (i4 == -1) {
            return 0.0f;
        }
        int i5 = 0;
        int i6 = -1;
        while (i4 != -1 && i5 < this.a) {
            if (this.f3219f[i4] == solverVariable.f3193d) {
                if (i4 == this.f3222i) {
                    this.f3222i = this.f3220g[i4];
                } else {
                    int[] iArr = this.f3220g;
                    iArr[i6] = iArr[i4];
                }
                if (z4) {
                    solverVariable.e(this.f3215b);
                }
                solverVariable.f3203n--;
                this.a--;
                this.f3219f[i4] = -1;
                if (this.f3224k) {
                    this.f3223j = i4;
                }
                return this.f3221h[i4];
            }
            i5++;
            i6 = i4;
            i4 = this.f3220g[i4];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int f() {
        return this.a;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float g(b bVar, boolean z4) {
        float j2 = j(bVar.a);
        e(bVar.a, z4);
        b.a aVar = bVar.f3228e;
        int f4 = aVar.f();
        for (int i4 = 0; i4 < f4; i4++) {
            SolverVariable b2 = aVar.b(i4);
            c(b2, aVar.j(b2) * j2, z4);
        }
        return j2;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void h(SolverVariable solverVariable, float f4) {
        if (f4 == 0.0f) {
            e(solverVariable, true);
            return;
        }
        int i4 = this.f3222i;
        if (i4 == -1) {
            this.f3222i = 0;
            this.f3221h[0] = f4;
            this.f3219f[0] = solverVariable.f3193d;
            this.f3220g[0] = -1;
            solverVariable.f3203n++;
            solverVariable.a(this.f3215b);
            this.a++;
            if (this.f3224k) {
                return;
            }
            int i5 = this.f3223j + 1;
            this.f3223j = i5;
            int[] iArr = this.f3219f;
            if (i5 >= iArr.length) {
                this.f3224k = true;
                this.f3223j = iArr.length - 1;
                return;
            }
            return;
        }
        int i6 = -1;
        for (int i7 = 0; i4 != -1 && i7 < this.a; i7++) {
            int i8 = this.f3219f[i4];
            int i9 = solverVariable.f3193d;
            if (i8 == i9) {
                this.f3221h[i4] = f4;
                return;
            }
            if (i8 < i9) {
                i6 = i4;
            }
            i4 = this.f3220g[i4];
        }
        int i10 = this.f3223j;
        int i11 = i10 + 1;
        if (this.f3224k) {
            int[] iArr2 = this.f3219f;
            if (iArr2[i10] != -1) {
                i10 = iArr2.length;
            }
        } else {
            i10 = i11;
        }
        int[] iArr3 = this.f3219f;
        if (i10 >= iArr3.length && this.a < iArr3.length) {
            int i12 = 0;
            while (true) {
                int[] iArr4 = this.f3219f;
                if (i12 >= iArr4.length) {
                    break;
                }
                if (iArr4[i12] == -1) {
                    i10 = i12;
                    break;
                }
                i12++;
            }
        }
        int[] iArr5 = this.f3219f;
        if (i10 >= iArr5.length) {
            i10 = iArr5.length;
            int i13 = this.f3217d * 2;
            this.f3217d = i13;
            this.f3224k = false;
            this.f3223j = i10 - 1;
            this.f3221h = Arrays.copyOf(this.f3221h, i13);
            this.f3219f = Arrays.copyOf(this.f3219f, this.f3217d);
            this.f3220g = Arrays.copyOf(this.f3220g, this.f3217d);
        }
        this.f3219f[i10] = solverVariable.f3193d;
        this.f3221h[i10] = f4;
        if (i6 != -1) {
            int[] iArr6 = this.f3220g;
            iArr6[i10] = iArr6[i6];
            iArr6[i6] = i10;
        } else {
            this.f3220g[i10] = this.f3222i;
            this.f3222i = i10;
        }
        solverVariable.f3203n++;
        solverVariable.a(this.f3215b);
        int i14 = this.a + 1;
        this.a = i14;
        if (!this.f3224k) {
            this.f3223j++;
        }
        int[] iArr7 = this.f3219f;
        if (i14 >= iArr7.length) {
            this.f3224k = true;
        }
        if (this.f3223j >= iArr7.length) {
            this.f3224k = true;
            this.f3223j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float i(int i4) {
        int i5 = this.f3222i;
        for (int i6 = 0; i5 != -1 && i6 < this.a; i6++) {
            if (i6 == i4) {
                return this.f3221h[i5];
            }
            i5 = this.f3220g[i5];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float j(SolverVariable solverVariable) {
        int i4 = this.f3222i;
        for (int i5 = 0; i4 != -1 && i5 < this.a; i5++) {
            if (this.f3219f[i4] == solverVariable.f3193d) {
                return this.f3221h[i4];
            }
            i4 = this.f3220g[i4];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f4) {
        int i4 = this.f3222i;
        for (int i5 = 0; i4 != -1 && i5 < this.a; i5++) {
            float[] fArr = this.f3221h;
            fArr[i4] = fArr[i4] / f4;
            i4 = this.f3220g[i4];
        }
    }

    public String toString() {
        int i4 = this.f3222i;
        String str = "";
        for (int i5 = 0; i4 != -1 && i5 < this.a; i5++) {
            str = ((str + " -> ") + this.f3221h[i4] + " : ") + this.f3216c.f3232d[this.f3219f[i4]];
            i4 = this.f3220g[i4];
        }
        return str;
    }
}
