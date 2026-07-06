package y2;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL31;
import java.util.ArrayList;
import java.util.Arrays;
import y0.b0;
import y0.n0;
import y2.k0;

/* loaded from: classes.dex */
class j0$a implements d0 {
    private final y0.a0 a = new y0.a0(new byte[4]);

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ j0 f14697b;

    public j0$a(j0 j0Var) {
        this.f14697b = j0Var;
    }

    @Override // y2.d0
    public void a(b0 b0Var) {
        if (b0Var.H() == 0 && (b0Var.H() & 128) != 0) {
            b0Var.V(6);
            int a = b0Var.a() / 4;
            for (int i4 = 0; i4 < a; i4++) {
                b0Var.k(this.a, 4);
                int h4 = this.a.h(16);
                this.a.r(3);
                if (h4 == 0) {
                    this.a.r(13);
                } else {
                    final int h5 = this.a.h(13);
                    if (j0.d(this.f14697b).get(h5) == null) {
                        SparseArray d3 = j0.d(this.f14697b);
                        final j0 j0Var = this.f14697b;
                        d3.put(h5, new e0(new d0(j0Var, h5) { // from class: y2.j0$b
                            private final y0.a0 a = new y0.a0(new byte[5]);

                            /* renamed from: b, reason: collision with root package name */
                            private final SparseArray f14698b = new SparseArray();

                            /* renamed from: c, reason: collision with root package name */
                            private final SparseIntArray f14699c = new SparseIntArray();

                            /* renamed from: d, reason: collision with root package name */
                            private final int f14700d;

                            /* renamed from: e, reason: collision with root package name */
                            final /* synthetic */ j0 f14701e;

                            {
                                this.f14700d = h5;
                            }

                            private k0.b c(b0 b0Var2, int i5) {
                                int i6;
                                int f4 = b0Var2.f();
                                int i7 = f4 + i5;
                                int i8 = -1;
                                String str = null;
                                ArrayList arrayList = null;
                                int i9 = 0;
                                while (b0Var2.f() < i7) {
                                    int H = b0Var2.H();
                                    int f5 = b0Var2.f() + b0Var2.H();
                                    if (f5 > i7) {
                                        break;
                                    }
                                    if (H == 5) {
                                        long J = b0Var2.J();
                                        if (J != 1094921523) {
                                            if (J != 1161904947) {
                                                if (J != 1094921524) {
                                                    if (J == 1212503619) {
                                                        i8 = 36;
                                                    }
                                                }
                                                i8 = 172;
                                            }
                                            i8 = 135;
                                        }
                                        i8 = 129;
                                    } else {
                                        if (H != 106) {
                                            if (H != 122) {
                                                if (H == 127) {
                                                    int H2 = b0Var2.H();
                                                    if (H2 != 21) {
                                                        if (H2 == 14) {
                                                            i8 = Input.Keys.F6;
                                                        } else if (H2 == 33) {
                                                            i8 = Input.Keys.F9;
                                                        }
                                                    }
                                                    i8 = 172;
                                                } else {
                                                    if (H == 123) {
                                                        i6 = Input.Keys.F8;
                                                    } else if (H == 10) {
                                                        String trim = b0Var2.E(3).trim();
                                                        i9 = b0Var2.H();
                                                        str = trim;
                                                    } else if (H == 89) {
                                                        ArrayList arrayList2 = new ArrayList();
                                                        while (b0Var2.f() < f5) {
                                                            String trim2 = b0Var2.E(3).trim();
                                                            int H3 = b0Var2.H();
                                                            byte[] bArr = new byte[4];
                                                            b0Var2.l(bArr, 0, 4);
                                                            arrayList2.add(new k0.a(trim2, H3, bArr));
                                                        }
                                                        arrayList = arrayList2;
                                                        i8 = 89;
                                                    } else if (H == 111) {
                                                        i6 = 257;
                                                    }
                                                    i8 = i6;
                                                }
                                            }
                                            i8 = 135;
                                        }
                                        i8 = 129;
                                    }
                                    b0Var2.V(f5 - b0Var2.f());
                                }
                                b0Var2.U(i7);
                                return new k0.b(i8, str, i9, arrayList, Arrays.copyOfRange(b0Var2.e(), f4, i7));
                            }

                            @Override // y2.d0
                            public void a(b0 b0Var2) {
                                y0.g0 g0Var;
                                if (b0Var2.H() != 2) {
                                    return;
                                }
                                if (j0.m(this.f14701e) == 1 || j0.m(this.f14701e) == 2 || j0.g(this.f14701e) == 1) {
                                    g0Var = (y0.g0) j0.n(this.f14701e).get(0);
                                } else {
                                    g0Var = new y0.g0(((y0.g0) j0.n(this.f14701e).get(0)).d());
                                    j0.n(this.f14701e).add(g0Var);
                                }
                                if ((b0Var2.H() & 128) == 0) {
                                    return;
                                }
                                b0Var2.V(1);
                                int N = b0Var2.N();
                                int i5 = 3;
                                b0Var2.V(3);
                                b0Var2.k(this.a, 2);
                                this.a.r(3);
                                int i6 = 13;
                                j0.o(this.f14701e, this.a.h(13));
                                b0Var2.k(this.a, 2);
                                int i7 = 4;
                                this.a.r(4);
                                b0Var2.V(this.a.h(12));
                                if (j0.m(this.f14701e) == 2 && j0.p(this.f14701e) == null) {
                                    k0.b bVar = new k0.b(21, null, 0, null, n0.f);
                                    j0 j0Var2 = this.f14701e;
                                    j0.q(j0Var2, j0.r(j0Var2).a(21, bVar));
                                    if (j0.p(this.f14701e) != null) {
                                        j0.p(this.f14701e).b(g0Var, j0.s(this.f14701e), new k0.d(N, 21, GL31.GL_SHADER_STORAGE_BARRIER_BIT));
                                    }
                                }
                                this.f14698b.clear();
                                this.f14699c.clear();
                                int a3 = b0Var2.a();
                                while (a3 > 0) {
                                    b0Var2.k(this.a, 5);
                                    int h6 = this.a.h(8);
                                    this.a.r(i5);
                                    int h7 = this.a.h(i6);
                                    this.a.r(i7);
                                    int h8 = this.a.h(12);
                                    k0.b c2 = c(b0Var2, h8);
                                    if (h6 == 6 || h6 == 5) {
                                        h6 = c2.a;
                                    }
                                    a3 -= h8 + 5;
                                    int i8 = j0.m(this.f14701e) == 2 ? h6 : h7;
                                    if (!j0.t(this.f14701e).get(i8)) {
                                        k0 p4 = (j0.m(this.f14701e) == 2 && h6 == 21) ? j0.p(this.f14701e) : j0.r(this.f14701e).a(h6, c2);
                                        if (j0.m(this.f14701e) != 2 || h7 < this.f14699c.get(i8, GL31.GL_SHADER_STORAGE_BARRIER_BIT)) {
                                            this.f14699c.put(i8, h7);
                                            this.f14698b.put(i8, p4);
                                        }
                                    }
                                    i5 = 3;
                                    i7 = 4;
                                    i6 = 13;
                                }
                                int size = this.f14699c.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    int keyAt = this.f14699c.keyAt(i9);
                                    int valueAt = this.f14699c.valueAt(i9);
                                    j0.t(this.f14701e).put(keyAt, true);
                                    j0.u(this.f14701e).put(valueAt, true);
                                    k0 k0Var = (k0) this.f14698b.valueAt(i9);
                                    if (k0Var != null) {
                                        if (k0Var != j0.p(this.f14701e)) {
                                            k0Var.b(g0Var, j0.s(this.f14701e), new k0.d(N, keyAt, GL31.GL_SHADER_STORAGE_BARRIER_BIT));
                                        }
                                        j0.d(this.f14701e).put(valueAt, k0Var);
                                    }
                                }
                                if (j0.m(this.f14701e) == 2) {
                                    if (j0.h(this.f14701e)) {
                                        return;
                                    }
                                    j0.s(this.f14701e).i();
                                    j0.k(this.f14701e, 0);
                                    j0.j(this.f14701e, true);
                                    return;
                                }
                                j0.d(this.f14701e).remove(this.f14700d);
                                j0 j0Var3 = this.f14701e;
                                j0.k(j0Var3, j0.m(j0Var3) == 1 ? 0 : j0.g(this.f14701e) - 1);
                                if (j0.g(this.f14701e) == 0) {
                                    j0.s(this.f14701e).i();
                                    j0.j(this.f14701e, true);
                                }
                            }

                            @Override // y2.d0
                            public void b(y0.g0 g0Var, v1.t tVar, k0.d dVar) {
                            }
                        }));
                        j0.l(this.f14697b);
                    }
                }
            }
            if (j0.m(this.f14697b) != 2) {
                j0.d(this.f14697b).remove(0);
            }
        }
    }

    @Override // y2.d0
    public void b(y0.g0 g0Var, v1.t tVar, k0.d dVar) {
    }
}
