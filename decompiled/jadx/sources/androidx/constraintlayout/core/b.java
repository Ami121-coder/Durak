package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.d;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b implements d.a {

    /* renamed from: e, reason: collision with root package name */
    public a f3228e;
    SolverVariable a = null;

    /* renamed from: b, reason: collision with root package name */
    float f3225b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    boolean f3226c = false;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f3227d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    boolean f3229f = false;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(SolverVariable solverVariable);

        SolverVariable b(int i4);

        void c(SolverVariable solverVariable, float f4, boolean z4);

        void clear();

        void d();

        float e(SolverVariable solverVariable, boolean z4);

        int f();

        float g(b bVar, boolean z4);

        void h(SolverVariable solverVariable, float f4);

        float i(int i4);

        float j(SolverVariable solverVariable);

        void k(float f4);
    }

    public b() {
    }

    public b(c cVar) {
        this.f3228e = new androidx.constraintlayout.core.a(this, cVar);
    }

    private boolean u(SolverVariable solverVariable, d dVar) {
        return solverVariable.f3203n <= 1;
    }

    private SolverVariable w(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int f4 = this.f3228e.f();
        SolverVariable solverVariable2 = null;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < f4; i4++) {
            float i5 = this.f3228e.i(i4);
            if (i5 < 0.0f) {
                SolverVariable b2 = this.f3228e.b(i4);
                if ((zArr == null || !zArr[b2.f3193d]) && b2 != solverVariable && (((type = b2.f3200k) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && i5 < f5)) {
                    f5 = i5;
                    solverVariable2 = b2;
                }
            }
        }
        return solverVariable2;
    }

    public void A(d dVar, SolverVariable solverVariable, boolean z4) {
        if (solverVariable == null || !solverVariable.f3197h) {
            return;
        }
        this.f3225b += solverVariable.f3196g * this.f3228e.j(solverVariable);
        this.f3228e.e(solverVariable, z4);
        if (z4) {
            solverVariable.e(this);
        }
        if (d.f3235u && this.f3228e.f() == 0) {
            this.f3229f = true;
            dVar.f3240b = true;
        }
    }

    public void B(d dVar, b bVar, boolean z4) {
        this.f3225b += bVar.f3225b * this.f3228e.g(bVar, z4);
        if (z4) {
            bVar.a.e(this);
        }
        if (d.f3235u && this.a != null && this.f3228e.f() == 0) {
            this.f3229f = true;
            dVar.f3240b = true;
        }
    }

    public void C(d dVar, SolverVariable solverVariable, boolean z4) {
        if (solverVariable == null || !solverVariable.f3204o) {
            return;
        }
        float j2 = this.f3228e.j(solverVariable);
        this.f3225b += solverVariable.f3206q * j2;
        this.f3228e.e(solverVariable, z4);
        if (z4) {
            solverVariable.e(this);
        }
        this.f3228e.c(dVar.f3253o.f3232d[solverVariable.f3205p], j2, z4);
        if (d.f3235u && this.f3228e.f() == 0) {
            this.f3229f = true;
            dVar.f3240b = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f3246h.length == 0) {
            return;
        }
        boolean z4 = false;
        while (!z4) {
            int f4 = this.f3228e.f();
            for (int i4 = 0; i4 < f4; i4++) {
                SolverVariable b2 = this.f3228e.b(i4);
                if (b2.f3194e != -1 || b2.f3197h || b2.f3204o) {
                    this.f3227d.add(b2);
                }
            }
            int size = this.f3227d.size();
            if (size > 0) {
                for (int i5 = 0; i5 < size; i5++) {
                    SolverVariable solverVariable = (SolverVariable) this.f3227d.get(i5);
                    if (solverVariable.f3197h) {
                        A(dVar, solverVariable, true);
                    } else if (solverVariable.f3204o) {
                        C(dVar, solverVariable, true);
                    } else {
                        B(dVar, dVar.f3246h[solverVariable.f3194e], true);
                    }
                }
                this.f3227d.clear();
            } else {
                z4 = true;
            }
        }
        if (d.f3235u && this.a != null && this.f3228e.f() == 0) {
            this.f3229f = true;
            dVar.f3240b = true;
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public void a(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.a = null;
            this.f3228e.clear();
            for (int i4 = 0; i4 < bVar.f3228e.f(); i4++) {
                this.f3228e.c(bVar.f3228e.b(i4), bVar.f3228e.i(i4), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable b(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // androidx.constraintlayout.core.d.a
    public void c(SolverVariable solverVariable) {
        int i4 = solverVariable.f3195f;
        float f4 = 1.0f;
        if (i4 != 1) {
            if (i4 == 2) {
                f4 = 1000.0f;
            } else if (i4 == 3) {
                f4 = 1000000.0f;
            } else if (i4 == 4) {
                f4 = 1.0E9f;
            } else if (i4 == 5) {
                f4 = 1.0E12f;
            }
        }
        this.f3228e.h(solverVariable, f4);
    }

    @Override // androidx.constraintlayout.core.d.a
    public void clear() {
        this.f3228e.clear();
        this.a = null;
        this.f3225b = 0.0f;
    }

    public b d(d dVar, int i4) {
        this.f3228e.h(dVar.o(i4, "ep"), 1.0f);
        this.f3228e.h(dVar.o(i4, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b e(SolverVariable solverVariable, int i4) {
        this.f3228e.h(solverVariable, i4);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f(d dVar) {
        boolean z4;
        SolverVariable g4 = g(dVar);
        if (g4 == null) {
            z4 = true;
        } else {
            x(g4);
            z4 = false;
        }
        if (this.f3228e.f() == 0) {
            this.f3229f = true;
        }
        return z4;
    }

    SolverVariable g(d dVar) {
        boolean u2;
        boolean u4;
        int f4 = this.f3228e.f();
        SolverVariable solverVariable = null;
        float f5 = 0.0f;
        float f6 = 0.0f;
        boolean z4 = false;
        boolean z5 = false;
        SolverVariable solverVariable2 = null;
        for (int i4 = 0; i4 < f4; i4++) {
            float i5 = this.f3228e.i(i4);
            SolverVariable b2 = this.f3228e.b(i4);
            if (b2.f3200k == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null) {
                    u4 = u(b2, dVar);
                } else if (f5 > i5) {
                    u4 = u(b2, dVar);
                } else if (!z4 && u(b2, dVar)) {
                    f5 = i5;
                    solverVariable = b2;
                    z4 = true;
                }
                z4 = u4;
                f5 = i5;
                solverVariable = b2;
            } else if (solverVariable == null && i5 < 0.0f) {
                if (solverVariable2 == null) {
                    u2 = u(b2, dVar);
                } else if (f6 > i5) {
                    u2 = u(b2, dVar);
                } else if (!z5 && u(b2, dVar)) {
                    f6 = i5;
                    solverVariable2 = b2;
                    z5 = true;
                }
                z5 = u2;
                f6 = i5;
                solverVariable2 = b2;
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable getKey() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b h(SolverVariable solverVariable, SolverVariable solverVariable2, int i4, float f4, SolverVariable solverVariable3, SolverVariable solverVariable4, int i5) {
        if (solverVariable2 == solverVariable3) {
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable4, 1.0f);
            this.f3228e.h(solverVariable2, -2.0f);
            return this;
        }
        if (f4 == 0.5f) {
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable2, -1.0f);
            this.f3228e.h(solverVariable3, -1.0f);
            this.f3228e.h(solverVariable4, 1.0f);
            if (i4 > 0 || i5 > 0) {
                this.f3225b = (-i4) + i5;
            }
        } else if (f4 <= 0.0f) {
            this.f3228e.h(solverVariable, -1.0f);
            this.f3228e.h(solverVariable2, 1.0f);
            this.f3225b = i4;
        } else if (f4 >= 1.0f) {
            this.f3228e.h(solverVariable4, -1.0f);
            this.f3228e.h(solverVariable3, 1.0f);
            this.f3225b = -i5;
        } else {
            float f5 = 1.0f - f4;
            this.f3228e.h(solverVariable, f5 * 1.0f);
            this.f3228e.h(solverVariable2, f5 * (-1.0f));
            this.f3228e.h(solverVariable3, (-1.0f) * f4);
            this.f3228e.h(solverVariable4, 1.0f * f4);
            if (i4 > 0 || i5 > 0) {
                this.f3225b = ((-i4) * f5) + (i5 * f4);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b i(SolverVariable solverVariable, int i4) {
        this.a = solverVariable;
        float f4 = i4;
        solverVariable.f3196g = f4;
        this.f3225b = f4;
        this.f3229f = true;
        return this;
    }

    @Override // androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        return this.a == null && this.f3225b == 0.0f && this.f3228e.f() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b j(SolverVariable solverVariable, SolverVariable solverVariable2, float f4) {
        this.f3228e.h(solverVariable, -1.0f);
        this.f3228e.h(solverVariable2, f4);
        return this;
    }

    public b k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f4) {
        this.f3228e.h(solverVariable, -1.0f);
        this.f3228e.h(solverVariable2, 1.0f);
        this.f3228e.h(solverVariable3, f4);
        this.f3228e.h(solverVariable4, -f4);
        return this;
    }

    public b l(float f4, float f5, float f6, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f3225b = 0.0f;
        if (f5 == 0.0f || f4 == f6) {
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable2, -1.0f);
            this.f3228e.h(solverVariable4, 1.0f);
            this.f3228e.h(solverVariable3, -1.0f);
        } else if (f4 == 0.0f) {
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable2, -1.0f);
        } else if (f6 == 0.0f) {
            this.f3228e.h(solverVariable3, 1.0f);
            this.f3228e.h(solverVariable4, -1.0f);
        } else {
            float f7 = (f4 / f5) / (f6 / f5);
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable2, -1.0f);
            this.f3228e.h(solverVariable4, f7);
            this.f3228e.h(solverVariable3, -f7);
        }
        return this;
    }

    public b m(SolverVariable solverVariable, int i4) {
        if (i4 < 0) {
            this.f3225b = i4 * (-1);
            this.f3228e.h(solverVariable, 1.0f);
        } else {
            this.f3225b = i4;
            this.f3228e.h(solverVariable, -1.0f);
        }
        return this;
    }

    public b n(SolverVariable solverVariable, SolverVariable solverVariable2, int i4) {
        boolean z4 = false;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z4 = true;
            }
            this.f3225b = i4;
        }
        if (z4) {
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable2, -1.0f);
        } else {
            this.f3228e.h(solverVariable, -1.0f);
            this.f3228e.h(solverVariable2, 1.0f);
        }
        return this;
    }

    public b o(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i4) {
        boolean z4 = false;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z4 = true;
            }
            this.f3225b = i4;
        }
        if (z4) {
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable2, -1.0f);
            this.f3228e.h(solverVariable3, -1.0f);
        } else {
            this.f3228e.h(solverVariable, -1.0f);
            this.f3228e.h(solverVariable2, 1.0f);
            this.f3228e.h(solverVariable3, 1.0f);
        }
        return this;
    }

    public b p(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i4) {
        boolean z4 = false;
        if (i4 != 0) {
            if (i4 < 0) {
                i4 *= -1;
                z4 = true;
            }
            this.f3225b = i4;
        }
        if (z4) {
            this.f3228e.h(solverVariable, 1.0f);
            this.f3228e.h(solverVariable2, -1.0f);
            this.f3228e.h(solverVariable3, 1.0f);
        } else {
            this.f3228e.h(solverVariable, -1.0f);
            this.f3228e.h(solverVariable2, 1.0f);
            this.f3228e.h(solverVariable3, -1.0f);
        }
        return this;
    }

    public b q(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f4) {
        this.f3228e.h(solverVariable3, 0.5f);
        this.f3228e.h(solverVariable4, 0.5f);
        this.f3228e.h(solverVariable, -0.5f);
        this.f3228e.h(solverVariable2, -0.5f);
        this.f3225b = -f4;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        float f4 = this.f3225b;
        if (f4 < 0.0f) {
            this.f3225b = f4 * (-1.0f);
            this.f3228e.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s() {
        SolverVariable solverVariable = this.a;
        return solverVariable != null && (solverVariable.f3200k == SolverVariable.Type.UNRESTRICTED || this.f3225b >= 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean t(SolverVariable solverVariable) {
        return this.f3228e.a(solverVariable);
    }

    public String toString() {
        return z();
    }

    public SolverVariable v(SolverVariable solverVariable) {
        return w(null, solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.a;
        if (solverVariable2 != null) {
            this.f3228e.h(solverVariable2, -1.0f);
            this.a.f3194e = -1;
            this.a = null;
        }
        float e4 = this.f3228e.e(solverVariable, true) * (-1.0f);
        this.a = solverVariable;
        if (e4 == 1.0f) {
            return;
        }
        this.f3225b /= e4;
        this.f3228e.k(e4);
    }

    public void y() {
        this.a = null;
        this.f3228e.clear();
        this.f3225b = 0.0f;
        this.f3229f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String z() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.z():java.lang.String");
    }
}
