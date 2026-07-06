package androidx.media3.exoplayer;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import v0.b0;

/* loaded from: classes.dex */
final class o2 extends androidx.media3.exoplayer.a {

    /* renamed from: h, reason: collision with root package name */
    private final int f6719h;

    /* renamed from: i, reason: collision with root package name */
    private final int f6720i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f6721j;

    /* renamed from: k, reason: collision with root package name */
    private final int[] f6722k;

    /* renamed from: l, reason: collision with root package name */
    private final v0.b0[] f6723l;

    /* renamed from: m, reason: collision with root package name */
    private final Object[] f6724m;

    /* renamed from: n, reason: collision with root package name */
    private final HashMap f6725n;

    /* loaded from: classes.dex */
    class a extends androidx.media3.exoplayer.source.m {

        /* renamed from: f, reason: collision with root package name */
        private final b0.c f6726f;

        a(v0.b0 b0Var) {
            super(b0Var);
            this.f6726f = new b0.c();
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.b g(int i4, b0.b bVar, boolean z4) {
            b0.b g4 = super.g(i4, bVar, z4);
            if (super.n(g4.f13811c, this.f6726f).f()) {
                g4.t(bVar.a, bVar.f13810b, bVar.f13811c, bVar.f13812d, bVar.f13813e, v0.a.f13759g, true);
            } else {
                g4.f13814f = true;
            }
            return g4;
        }
    }

    public o2(Collection collection, n1.u uVar) {
        this(G(collection), H(collection), uVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o2(v0.b0[] b0VarArr, Object[] objArr, n1.u uVar) {
        super(false, uVar);
        int i4 = 0;
        int length = b0VarArr.length;
        this.f6723l = b0VarArr;
        this.f6721j = new int[length];
        this.f6722k = new int[length];
        this.f6724m = objArr;
        this.f6725n = new HashMap();
        int length2 = b0VarArr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i4 < length2) {
            v0.b0 b0Var = b0VarArr[i4];
            this.f6723l[i7] = b0Var;
            this.f6722k[i7] = i5;
            this.f6721j[i7] = i6;
            i5 += b0Var.p();
            i6 += this.f6723l[i7].i();
            this.f6725n.put(objArr[i7], Integer.valueOf(i7));
            i4++;
            i7++;
        }
        this.f6719h = i5;
        this.f6720i = i6;
    }

    private static v0.b0[] G(Collection collection) {
        v0.b0[] b0VarArr = new v0.b0[collection.size()];
        Iterator it = collection.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            b0VarArr[i4] = ((x1) it.next()).a();
            i4++;
        }
        return b0VarArr;
    }

    private static Object[] H(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            objArr[i4] = ((x1) it.next()).getUid();
            i4++;
        }
        return objArr;
    }

    @Override // androidx.media3.exoplayer.a
    protected int A(int i4) {
        return this.f6722k[i4];
    }

    @Override // androidx.media3.exoplayer.a
    protected v0.b0 D(int i4) {
        return this.f6723l[i4];
    }

    public o2 E(n1.u uVar) {
        v0.b0[] b0VarArr = new v0.b0[this.f6723l.length];
        int i4 = 0;
        while (true) {
            v0.b0[] b0VarArr2 = this.f6723l;
            if (i4 >= b0VarArr2.length) {
                return new o2(b0VarArr, this.f6724m, uVar);
            }
            b0VarArr[i4] = new a(b0VarArr2[i4]);
            i4++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List F() {
        return Arrays.asList(this.f6723l);
    }

    @Override // v0.b0
    public int i() {
        return this.f6720i;
    }

    @Override // v0.b0
    public int p() {
        return this.f6719h;
    }

    @Override // androidx.media3.exoplayer.a
    protected int s(Object obj) {
        Integer num = (Integer) this.f6725n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // androidx.media3.exoplayer.a
    protected int t(int i4) {
        return y0.n0.f(this.f6721j, i4 + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.a
    protected int u(int i4) {
        return y0.n0.f(this.f6722k, i4 + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.a
    protected Object x(int i4) {
        return this.f6724m[i4];
    }

    @Override // androidx.media3.exoplayer.a
    protected int z(int i4) {
        return this.f6721j[i4];
    }
}
