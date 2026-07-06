package q1;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.HashMap;
import java.util.Map;
import v0.d0;
import y0.n0;

/* loaded from: classes.dex */
public final class n$e extends v0.d0 {
    public static final n$e A0;
    public static final n$e B0;
    private static final String C0;
    private static final String D0;
    private static final String E0;
    private static final String F0;
    private static final String G0;
    private static final String H0;
    private static final String I0;
    private static final String J0;
    private static final String K0;
    private static final String L0;
    private static final String M0;
    private static final String N0;
    private static final String O0;
    private static final String P0;
    private static final String Q0;
    private static final String R0;
    private static final String S0;
    private static final String T0;
    private static final String U0;

    /* renamed from: j0, reason: collision with root package name */
    public final boolean f13193j0;

    /* renamed from: k0, reason: collision with root package name */
    public final boolean f13194k0;

    /* renamed from: l0, reason: collision with root package name */
    public final boolean f13195l0;

    /* renamed from: m0, reason: collision with root package name */
    public final boolean f13196m0;

    /* renamed from: n0, reason: collision with root package name */
    public final boolean f13197n0;

    /* renamed from: o0, reason: collision with root package name */
    public final boolean f13198o0;

    /* renamed from: p0, reason: collision with root package name */
    public final boolean f13199p0;

    /* renamed from: q0, reason: collision with root package name */
    public final boolean f13200q0;
    public final boolean r0;

    /* renamed from: s0, reason: collision with root package name */
    public final boolean f13201s0;

    /* renamed from: t0, reason: collision with root package name */
    public final boolean f13202t0;

    /* renamed from: u0, reason: collision with root package name */
    public final boolean f13203u0;

    /* renamed from: v0, reason: collision with root package name */
    public final boolean f13204v0;

    /* renamed from: w0, reason: collision with root package name */
    public final boolean f13205w0;

    /* renamed from: x0, reason: collision with root package name */
    public final boolean f13206x0;

    /* renamed from: y0, reason: collision with root package name */
    private final SparseArray f13207y0;

    /* renamed from: z0, reason: collision with root package name */
    private final SparseBooleanArray f13208z0;

    /* loaded from: classes.dex */
    public static final class a extends d0.c {
        private boolean C;
        private boolean D;
        private boolean E;
        private boolean F;
        private boolean G;
        private boolean H;
        private boolean I;
        private boolean J;
        private boolean K;
        private boolean L;
        private boolean M;
        private boolean N;
        private boolean O;
        private boolean P;
        private boolean Q;
        private final SparseArray R;
        private final SparseBooleanArray S;

        public a() {
            this.R = new SparseArray();
            this.S = new SparseBooleanArray();
            b0();
        }

        public a(Context context) {
            super(context);
            this.R = new SparseArray();
            this.S = new SparseBooleanArray();
            b0();
        }

        private a(n$e n_e) {
            super(n_e);
            this.C = n_e.f13193j0;
            this.D = n_e.f13194k0;
            this.E = n_e.f13195l0;
            this.F = n_e.f13196m0;
            this.G = n_e.f13197n0;
            this.H = n_e.f13198o0;
            this.I = n_e.f13199p0;
            this.J = n_e.f13200q0;
            this.K = n_e.r0;
            this.L = n_e.f13201s0;
            this.M = n_e.f13202t0;
            this.N = n_e.f13203u0;
            this.O = n_e.f13204v0;
            this.P = n_e.f13205w0;
            this.Q = n_e.f13206x0;
            this.R = a0(n_e.f13207y0);
            this.S = n_e.f13208z0.clone();
        }

        private static SparseArray a0(SparseArray sparseArray) {
            SparseArray sparseArray2 = new SparseArray();
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                sparseArray2.put(sparseArray.keyAt(i4), new HashMap((Map) sparseArray.valueAt(i4)));
            }
            return sparseArray2;
        }

        private void b0() {
            this.C = true;
            this.D = false;
            this.E = true;
            this.F = false;
            this.G = true;
            this.H = false;
            this.I = false;
            this.J = false;
            this.K = false;
            this.L = true;
            this.M = true;
            this.N = true;
            this.O = false;
            this.P = true;
            this.Q = false;
        }

        @Override // v0.d0.c
        /* renamed from: Z, reason: merged with bridge method [inline-methods] */
        public n$e C() {
            return new n$e(this);
        }

        protected a c0(v0.d0 d0Var) {
            super.E(d0Var);
            return this;
        }

        @Override // v0.d0.c
        /* renamed from: d0, reason: merged with bridge method [inline-methods] */
        public a F(Context context) {
            super.F(context);
            return this;
        }

        @Override // v0.d0.c
        /* renamed from: e0, reason: merged with bridge method [inline-methods] */
        public a G(int i4, int i5, boolean z4) {
            super.G(i4, i5, z4);
            return this;
        }

        @Override // v0.d0.c
        /* renamed from: f0, reason: merged with bridge method [inline-methods] */
        public a H(Context context, boolean z4) {
            super.H(context, z4);
            return this;
        }
    }

    static {
        n$e C = new a().C();
        A0 = C;
        B0 = C;
        C0 = n0.t0(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
        D0 = n0.t0(1001);
        E0 = n0.t0(1002);
        F0 = n0.t0(1003);
        G0 = n0.t0(1004);
        H0 = n0.t0(1005);
        I0 = n0.t0(1006);
        J0 = n0.t0(1007);
        K0 = n0.t0(1008);
        L0 = n0.t0(1009);
        M0 = n0.t0(1010);
        N0 = n0.t0(1011);
        O0 = n0.t0(1012);
        P0 = n0.t0(1013);
        Q0 = n0.t0(1014);
        R0 = n0.t0(1015);
        S0 = n0.t0(1016);
        T0 = n0.t0(1017);
        U0 = n0.t0(1018);
    }

    private n$e(a aVar) {
        super(aVar);
        this.f13193j0 = aVar.C;
        this.f13194k0 = aVar.D;
        this.f13195l0 = aVar.E;
        this.f13196m0 = aVar.F;
        this.f13197n0 = aVar.G;
        this.f13198o0 = aVar.H;
        this.f13199p0 = aVar.I;
        this.f13200q0 = aVar.J;
        this.r0 = aVar.K;
        this.f13201s0 = aVar.L;
        this.f13202t0 = aVar.M;
        this.f13203u0 = aVar.N;
        this.f13204v0 = aVar.O;
        this.f13205w0 = aVar.P;
        this.f13206x0 = aVar.Q;
        this.f13207y0 = aVar.R;
        this.f13208z0 = aVar.S;
    }

    private static boolean c(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
        int size = sparseBooleanArray.size();
        if (sparseBooleanArray2.size() != size) {
            return false;
        }
        for (int i4 = 0; i4 < size; i4++) {
            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i4)) < 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(SparseArray sparseArray, SparseArray sparseArray2) {
        int size = sparseArray.size();
        if (sparseArray2.size() != size) {
            return false;
        }
        for (int i4 = 0; i4 < size; i4++) {
            int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i4));
            if (indexOfKey < 0 || !e((Map) sparseArray.valueAt(i4), (Map) sparseArray2.valueAt(indexOfKey))) {
                return false;
            }
        }
        return true;
    }

    private static boolean e(Map map, Map map2) {
        if (map2.size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            n1.y yVar = (n1.y) entry.getKey();
            if (!map2.containsKey(yVar) || !n0.c(entry.getValue(), map2.get(yVar))) {
                return false;
            }
        }
        return true;
    }

    public static n$e g(Context context) {
        return new a(context).C();
    }

    @Override // v0.d0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n$e.class != obj.getClass()) {
            return false;
        }
        n$e n_e = (n$e) obj;
        return super.equals(n_e) && this.f13193j0 == n_e.f13193j0 && this.f13194k0 == n_e.f13194k0 && this.f13195l0 == n_e.f13195l0 && this.f13196m0 == n_e.f13196m0 && this.f13197n0 == n_e.f13197n0 && this.f13198o0 == n_e.f13198o0 && this.f13199p0 == n_e.f13199p0 && this.f13200q0 == n_e.f13200q0 && this.r0 == n_e.r0 && this.f13201s0 == n_e.f13201s0 && this.f13202t0 == n_e.f13202t0 && this.f13203u0 == n_e.f13203u0 && this.f13204v0 == n_e.f13204v0 && this.f13205w0 == n_e.f13205w0 && this.f13206x0 == n_e.f13206x0 && c(this.f13208z0, n_e.f13208z0) && d(this.f13207y0, n_e.f13207y0);
    }

    public a f() {
        return new a();
    }

    public boolean h(int i4) {
        return this.f13208z0.get(i4);
    }

    @Override // v0.d0
    public int hashCode() {
        return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f13193j0 ? 1 : 0)) * 31) + (this.f13194k0 ? 1 : 0)) * 31) + (this.f13195l0 ? 1 : 0)) * 31) + (this.f13196m0 ? 1 : 0)) * 31) + (this.f13197n0 ? 1 : 0)) * 31) + (this.f13198o0 ? 1 : 0)) * 31) + (this.f13199p0 ? 1 : 0)) * 31) + (this.f13200q0 ? 1 : 0)) * 31) + (this.r0 ? 1 : 0)) * 31) + (this.f13201s0 ? 1 : 0)) * 31) + (this.f13202t0 ? 1 : 0)) * 31) + (this.f13203u0 ? 1 : 0)) * 31) + (this.f13204v0 ? 1 : 0)) * 31) + (this.f13205w0 ? 1 : 0)) * 31) + (this.f13206x0 ? 1 : 0);
    }

    public n$f i(int i4, n1.y yVar) {
        Map map = (Map) this.f13207y0.get(i4);
        if (map == null) {
            return null;
        }
        androidx.appcompat.app.b0.a(map.get(yVar));
        return null;
    }

    public boolean j(int i4, n1.y yVar) {
        Map map = (Map) this.f13207y0.get(i4);
        return map != null && map.containsKey(yVar);
    }
}
