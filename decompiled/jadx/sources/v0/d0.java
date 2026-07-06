package v0;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import y0.n0;

/* loaded from: classes.dex */
public class d0 {
    public static final d0 C;
    public static final d0 D;
    private static final String E;
    private static final String F;
    private static final String G;
    private static final String H;
    private static final String I;
    private static final String J;
    private static final String K;
    private static final String L;
    private static final String M;
    private static final String N;
    private static final String O;
    private static final String P;
    private static final String Q;
    private static final String R;
    private static final String S;
    private static final String T;
    private static final String U;
    private static final String V;
    private static final String W;
    private static final String X;
    private static final String Y;
    private static final String Z;

    /* renamed from: a0, reason: collision with root package name */
    private static final String f13847a0;

    /* renamed from: b0, reason: collision with root package name */
    private static final String f13848b0;

    /* renamed from: c0, reason: collision with root package name */
    private static final String f13849c0;

    /* renamed from: d0, reason: collision with root package name */
    private static final String f13850d0;

    /* renamed from: e0, reason: collision with root package name */
    private static final String f13851e0;

    /* renamed from: f0, reason: collision with root package name */
    private static final String f13852f0;

    /* renamed from: g0, reason: collision with root package name */
    private static final String f13853g0;

    /* renamed from: h0, reason: collision with root package name */
    private static final String f13854h0;

    /* renamed from: i0, reason: collision with root package name */
    private static final String f13855i0;
    public final ImmutableMap A;
    public final ImmutableSet B;
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13856b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13857c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13858d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13859e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13860f;

    /* renamed from: g, reason: collision with root package name */
    public final int f13861g;

    /* renamed from: h, reason: collision with root package name */
    public final int f13862h;

    /* renamed from: i, reason: collision with root package name */
    public final int f13863i;

    /* renamed from: j, reason: collision with root package name */
    public final int f13864j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f13865k;

    /* renamed from: l, reason: collision with root package name */
    public final ImmutableList f13866l;

    /* renamed from: m, reason: collision with root package name */
    public final int f13867m;

    /* renamed from: n, reason: collision with root package name */
    public final ImmutableList f13868n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13869o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13870p;

    /* renamed from: q, reason: collision with root package name */
    public final int f13871q;

    /* renamed from: r, reason: collision with root package name */
    public final ImmutableList f13872r;

    /* renamed from: s, reason: collision with root package name */
    public final b f13873s;

    /* renamed from: t, reason: collision with root package name */
    public final ImmutableList f13874t;

    /* renamed from: u, reason: collision with root package name */
    public final int f13875u;

    /* renamed from: v, reason: collision with root package name */
    public final int f13876v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f13877w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f13878x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f13879y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f13880z;

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: d, reason: collision with root package name */
        public static final b f13881d = new a().d();

        /* renamed from: e, reason: collision with root package name */
        private static final String f13882e = n0.t0(1);

        /* renamed from: f, reason: collision with root package name */
        private static final String f13883f = n0.t0(2);

        /* renamed from: g, reason: collision with root package name */
        private static final String f13884g = n0.t0(3);
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f13885b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f13886c;

        /* loaded from: classes.dex */
        public static final class a {
            private int a = 0;

            /* renamed from: b, reason: collision with root package name */
            private boolean f13887b = false;

            /* renamed from: c, reason: collision with root package name */
            private boolean f13888c = false;

            public b d() {
                return new b(this);
            }
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.f13885b = aVar.f13887b;
            this.f13886c = aVar.f13888c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.f13885b == bVar.f13885b && this.f13886c == bVar.f13886c;
        }

        public int hashCode() {
            return ((((this.a + 31) * 31) + (this.f13885b ? 1 : 0)) * 31) + (this.f13886c ? 1 : 0);
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        private HashMap A;
        private HashSet B;
        private int a;

        /* renamed from: b, reason: collision with root package name */
        private int f13889b;

        /* renamed from: c, reason: collision with root package name */
        private int f13890c;

        /* renamed from: d, reason: collision with root package name */
        private int f13891d;

        /* renamed from: e, reason: collision with root package name */
        private int f13892e;

        /* renamed from: f, reason: collision with root package name */
        private int f13893f;

        /* renamed from: g, reason: collision with root package name */
        private int f13894g;

        /* renamed from: h, reason: collision with root package name */
        private int f13895h;

        /* renamed from: i, reason: collision with root package name */
        private int f13896i;

        /* renamed from: j, reason: collision with root package name */
        private int f13897j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f13898k;

        /* renamed from: l, reason: collision with root package name */
        private ImmutableList f13899l;

        /* renamed from: m, reason: collision with root package name */
        private int f13900m;

        /* renamed from: n, reason: collision with root package name */
        private ImmutableList f13901n;

        /* renamed from: o, reason: collision with root package name */
        private int f13902o;

        /* renamed from: p, reason: collision with root package name */
        private int f13903p;

        /* renamed from: q, reason: collision with root package name */
        private int f13904q;

        /* renamed from: r, reason: collision with root package name */
        private ImmutableList f13905r;

        /* renamed from: s, reason: collision with root package name */
        private b f13906s;

        /* renamed from: t, reason: collision with root package name */
        private ImmutableList f13907t;

        /* renamed from: u, reason: collision with root package name */
        private int f13908u;

        /* renamed from: v, reason: collision with root package name */
        private int f13909v;

        /* renamed from: w, reason: collision with root package name */
        private boolean f13910w;

        /* renamed from: x, reason: collision with root package name */
        private boolean f13911x;

        /* renamed from: y, reason: collision with root package name */
        private boolean f13912y;

        /* renamed from: z, reason: collision with root package name */
        private boolean f13913z;

        public c() {
            this.a = Integer.MAX_VALUE;
            this.f13889b = Integer.MAX_VALUE;
            this.f13890c = Integer.MAX_VALUE;
            this.f13891d = Integer.MAX_VALUE;
            this.f13896i = Integer.MAX_VALUE;
            this.f13897j = Integer.MAX_VALUE;
            this.f13898k = true;
            this.f13899l = ImmutableList.of();
            this.f13900m = 0;
            this.f13901n = ImmutableList.of();
            this.f13902o = 0;
            this.f13903p = Integer.MAX_VALUE;
            this.f13904q = Integer.MAX_VALUE;
            this.f13905r = ImmutableList.of();
            this.f13906s = b.f13881d;
            this.f13907t = ImmutableList.of();
            this.f13908u = 0;
            this.f13909v = 0;
            this.f13910w = false;
            this.f13911x = false;
            this.f13912y = false;
            this.f13913z = false;
            this.A = new HashMap();
            this.B = new HashSet();
        }

        public c(Context context) {
            this();
            F(context);
            H(context, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public c(d0 d0Var) {
            D(d0Var);
        }

        private void D(d0 d0Var) {
            this.a = d0Var.a;
            this.f13889b = d0Var.f13856b;
            this.f13890c = d0Var.f13857c;
            this.f13891d = d0Var.f13858d;
            this.f13892e = d0Var.f13859e;
            this.f13893f = d0Var.f13860f;
            this.f13894g = d0Var.f13861g;
            this.f13895h = d0Var.f13862h;
            this.f13896i = d0Var.f13863i;
            this.f13897j = d0Var.f13864j;
            this.f13898k = d0Var.f13865k;
            this.f13899l = d0Var.f13866l;
            this.f13900m = d0Var.f13867m;
            this.f13901n = d0Var.f13868n;
            this.f13902o = d0Var.f13869o;
            this.f13903p = d0Var.f13870p;
            this.f13904q = d0Var.f13871q;
            this.f13905r = d0Var.f13872r;
            this.f13906s = d0Var.f13873s;
            this.f13907t = d0Var.f13874t;
            this.f13908u = d0Var.f13875u;
            this.f13909v = d0Var.f13876v;
            this.f13910w = d0Var.f13877w;
            this.f13911x = d0Var.f13878x;
            this.f13912y = d0Var.f13879y;
            this.f13913z = d0Var.f13880z;
            this.B = new HashSet((Collection) d0Var.B);
            this.A = new HashMap((Map) d0Var.A);
        }

        public d0 C() {
            return new d0(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public c E(d0 d0Var) {
            D(d0Var);
            return this;
        }

        public c F(Context context) {
            CaptioningManager captioningManager;
            if ((n0.a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f13908u = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f13907t = ImmutableList.of(n0.X(locale));
                }
            }
            return this;
        }

        public c G(int i4, int i5, boolean z4) {
            this.f13896i = i4;
            this.f13897j = i5;
            this.f13898k = z4;
            return this;
        }

        public c H(Context context, boolean z4) {
            Point Q = n0.Q(context);
            return G(Q.x, Q.y, z4);
        }
    }

    static {
        d0 C2 = new c().C();
        C = C2;
        D = C2;
        E = n0.t0(1);
        F = n0.t0(2);
        G = n0.t0(3);
        H = n0.t0(4);
        I = n0.t0(5);
        J = n0.t0(6);
        K = n0.t0(7);
        L = n0.t0(8);
        M = n0.t0(9);
        N = n0.t0(10);
        O = n0.t0(11);
        P = n0.t0(12);
        Q = n0.t0(13);
        R = n0.t0(14);
        S = n0.t0(15);
        T = n0.t0(16);
        U = n0.t0(17);
        V = n0.t0(18);
        W = n0.t0(19);
        X = n0.t0(20);
        Y = n0.t0(21);
        Z = n0.t0(22);
        f13847a0 = n0.t0(23);
        f13848b0 = n0.t0(24);
        f13849c0 = n0.t0(25);
        f13850d0 = n0.t0(26);
        f13851e0 = n0.t0(27);
        f13852f0 = n0.t0(28);
        f13853g0 = n0.t0(29);
        f13854h0 = n0.t0(30);
        f13855i0 = n0.t0(31);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d0(c cVar) {
        this.a = cVar.a;
        this.f13856b = cVar.f13889b;
        this.f13857c = cVar.f13890c;
        this.f13858d = cVar.f13891d;
        this.f13859e = cVar.f13892e;
        this.f13860f = cVar.f13893f;
        this.f13861g = cVar.f13894g;
        this.f13862h = cVar.f13895h;
        this.f13863i = cVar.f13896i;
        this.f13864j = cVar.f13897j;
        this.f13865k = cVar.f13898k;
        this.f13866l = cVar.f13899l;
        this.f13867m = cVar.f13900m;
        this.f13868n = cVar.f13901n;
        this.f13869o = cVar.f13902o;
        this.f13870p = cVar.f13903p;
        this.f13871q = cVar.f13904q;
        this.f13872r = cVar.f13905r;
        this.f13873s = cVar.f13906s;
        this.f13874t = cVar.f13907t;
        this.f13875u = cVar.f13908u;
        this.f13876v = cVar.f13909v;
        this.f13877w = cVar.f13910w;
        this.f13878x = cVar.f13911x;
        this.f13879y = cVar.f13912y;
        this.f13880z = cVar.f13913z;
        this.A = ImmutableMap.copyOf(cVar.A);
        this.B = ImmutableSet.copyOf(cVar.B);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.a == d0Var.a && this.f13856b == d0Var.f13856b && this.f13857c == d0Var.f13857c && this.f13858d == d0Var.f13858d && this.f13859e == d0Var.f13859e && this.f13860f == d0Var.f13860f && this.f13861g == d0Var.f13861g && this.f13862h == d0Var.f13862h && this.f13865k == d0Var.f13865k && this.f13863i == d0Var.f13863i && this.f13864j == d0Var.f13864j && this.f13866l.equals(d0Var.f13866l) && this.f13867m == d0Var.f13867m && this.f13868n.equals(d0Var.f13868n) && this.f13869o == d0Var.f13869o && this.f13870p == d0Var.f13870p && this.f13871q == d0Var.f13871q && this.f13872r.equals(d0Var.f13872r) && this.f13873s.equals(d0Var.f13873s) && this.f13874t.equals(d0Var.f13874t) && this.f13875u == d0Var.f13875u && this.f13876v == d0Var.f13876v && this.f13877w == d0Var.f13877w && this.f13878x == d0Var.f13878x && this.f13879y == d0Var.f13879y && this.f13880z == d0Var.f13880z && this.A.equals(d0Var.A) && this.B.equals(d0Var.B);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((this.a + 31) * 31) + this.f13856b) * 31) + this.f13857c) * 31) + this.f13858d) * 31) + this.f13859e) * 31) + this.f13860f) * 31) + this.f13861g) * 31) + this.f13862h) * 31) + (this.f13865k ? 1 : 0)) * 31) + this.f13863i) * 31) + this.f13864j) * 31) + this.f13866l.hashCode()) * 31) + this.f13867m) * 31) + this.f13868n.hashCode()) * 31) + this.f13869o) * 31) + this.f13870p) * 31) + this.f13871q) * 31) + this.f13872r.hashCode()) * 31) + this.f13873s.hashCode()) * 31) + this.f13874t.hashCode()) * 31) + this.f13875u) * 31) + this.f13876v) * 31) + (this.f13877w ? 1 : 0)) * 31) + (this.f13878x ? 1 : 0)) * 31) + (this.f13879y ? 1 : 0)) * 31) + (this.f13880z ? 1 : 0)) * 31) + this.A.hashCode()) * 31) + this.B.hashCode();
    }
}
