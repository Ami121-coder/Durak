package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes.dex */
public class g extends androidx.constraintlayout.core.b {

    /* renamed from: g, reason: collision with root package name */
    private int f3258g;

    /* renamed from: h, reason: collision with root package name */
    private SolverVariable[] f3259h;

    /* renamed from: i, reason: collision with root package name */
    private SolverVariable[] f3260i;

    /* renamed from: j, reason: collision with root package name */
    private int f3261j;

    /* renamed from: k, reason: collision with root package name */
    b f3262k;

    /* renamed from: l, reason: collision with root package name */
    c f3263l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f3193d - solverVariable2.f3193d;
        }
    }

    /* loaded from: classes.dex */
    class b {
        SolverVariable a;

        /* renamed from: b, reason: collision with root package name */
        g f3265b;

        b(g gVar) {
            this.f3265b = gVar;
        }

        public boolean a(SolverVariable solverVariable, float f4) {
            boolean z4 = true;
            if (!this.a.f3191b) {
                for (int i4 = 0; i4 < 9; i4++) {
                    float f5 = solverVariable.f3199j[i4];
                    if (f5 != 0.0f) {
                        float f6 = f5 * f4;
                        if (Math.abs(f6) < 1.0E-4f) {
                            f6 = 0.0f;
                        }
                        this.a.f3199j[i4] = f6;
                    } else {
                        this.a.f3199j[i4] = 0.0f;
                    }
                }
                return true;
            }
            for (int i5 = 0; i5 < 9; i5++) {
                float[] fArr = this.a.f3199j;
                float f7 = fArr[i5] + (solverVariable.f3199j[i5] * f4);
                fArr[i5] = f7;
                if (Math.abs(f7) < 1.0E-4f) {
                    this.a.f3199j[i5] = 0.0f;
                } else {
                    z4 = false;
                }
            }
            if (z4) {
                g.this.G(this.a);
            }
            return false;
        }

        public void b(SolverVariable solverVariable) {
            this.a = solverVariable;
        }

        public final boolean c() {
            for (int i4 = 8; i4 >= 0; i4--) {
                float f4 = this.a.f3199j[i4];
                if (f4 > 0.0f) {
                    return false;
                }
                if (f4 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(SolverVariable solverVariable) {
            for (int i4 = 8; i4 >= 0; i4--) {
                float f4 = solverVariable.f3199j[i4];
                float f5 = this.a.f3199j[i4];
                if (f5 != f4) {
                    return f5 < f4;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.a.f3199j, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.a != null) {
                for (int i4 = 0; i4 < 9; i4++) {
                    str = str + this.a.f3199j[i4] + " ";
                }
            }
            return str + "] " + this.a;
        }
    }

    public g(c cVar) {
        super(cVar);
        this.f3258g = 128;
        this.f3259h = new SolverVariable[128];
        this.f3260i = new SolverVariable[128];
        this.f3261j = 0;
        this.f3262k = new b(this);
        this.f3263l = cVar;
    }

    private void F(SolverVariable solverVariable) {
        int i4;
        int i5 = this.f3261j + 1;
        SolverVariable[] solverVariableArr = this.f3259h;
        if (i5 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f3259h = solverVariableArr2;
            this.f3260i = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f3259h;
        int i6 = this.f3261j;
        solverVariableArr3[i6] = solverVariable;
        int i7 = i6 + 1;
        this.f3261j = i7;
        if (i7 > 1 && solverVariableArr3[i6].f3193d > solverVariable.f3193d) {
            int i8 = 0;
            while (true) {
                i4 = this.f3261j;
                if (i8 >= i4) {
                    break;
                }
                this.f3260i[i8] = this.f3259h[i8];
                i8++;
            }
            Arrays.sort(this.f3260i, 0, i4, new a());
            for (int i9 = 0; i9 < this.f3261j; i9++) {
                this.f3259h[i9] = this.f3260i[i9];
            }
        }
        solverVariable.f3191b = true;
        solverVariable.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(SolverVariable solverVariable) {
        int i4 = 0;
        while (i4 < this.f3261j) {
            if (this.f3259h[i4] == solverVariable) {
                while (true) {
                    int i5 = this.f3261j;
                    if (i4 >= i5 - 1) {
                        this.f3261j = i5 - 1;
                        solverVariable.f3191b = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f3259h;
                        int i6 = i4 + 1;
                        solverVariableArr[i4] = solverVariableArr[i6];
                        i4 = i6;
                    }
                }
            } else {
                i4++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b
    public void B(d dVar, androidx.constraintlayout.core.b bVar, boolean z4) {
        SolverVariable solverVariable = bVar.a;
        if (solverVariable == null) {
            return;
        }
        b.a aVar = bVar.f3228e;
        int f4 = aVar.f();
        for (int i4 = 0; i4 < f4; i4++) {
            SolverVariable b2 = aVar.b(i4);
            float i5 = aVar.i(i4);
            this.f3262k.b(b2);
            if (this.f3262k.a(solverVariable, i5)) {
                F(b2);
            }
            this.f3225b += bVar.f3225b * i5;
        }
        G(solverVariable);
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public SolverVariable b(d dVar, boolean[] zArr) {
        int i4 = -1;
        for (int i5 = 0; i5 < this.f3261j; i5++) {
            SolverVariable solverVariable = this.f3259h[i5];
            if (!zArr[solverVariable.f3193d]) {
                this.f3262k.b(solverVariable);
                if (i4 == -1) {
                    if (!this.f3262k.c()) {
                    }
                    i4 = i5;
                } else {
                    if (!this.f3262k.d(this.f3259h[i4])) {
                    }
                    i4 = i5;
                }
            }
        }
        if (i4 == -1) {
            return null;
        }
        return this.f3259h[i4];
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void c(SolverVariable solverVariable) {
        this.f3262k.b(solverVariable);
        this.f3262k.e();
        solverVariable.f3199j[solverVariable.f3195f] = 1.0f;
        F(solverVariable);
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void clear() {
        this.f3261j = 0;
        this.f3225b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        return this.f3261j == 0;
    }

    @Override // androidx.constraintlayout.core.b
    public String toString() {
        String str = " goal -> (" + this.f3225b + ") : ";
        for (int i4 = 0; i4 < this.f3261j; i4++) {
            this.f3262k.b(this.f3259h[i4]);
            str = str + this.f3262k + " ";
        }
        return str;
    }
}
