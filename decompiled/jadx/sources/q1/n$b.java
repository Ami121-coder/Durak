package q1;

import android.text.TextUtils;
import androidx.media3.exoplayer.r2;
import com.google.common.base.Predicate;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.Collections;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
final class n$b extends n$i implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    private final int f13170f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13171g;

    /* renamed from: h, reason: collision with root package name */
    private final String f13172h;

    /* renamed from: i, reason: collision with root package name */
    private final n$e f13173i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f13174j;

    /* renamed from: k, reason: collision with root package name */
    private final int f13175k;

    /* renamed from: l, reason: collision with root package name */
    private final int f13176l;

    /* renamed from: m, reason: collision with root package name */
    private final int f13177m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f13178n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f13179o;

    /* renamed from: p, reason: collision with root package name */
    private final int f13180p;

    /* renamed from: q, reason: collision with root package name */
    private final int f13181q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f13182r;

    /* renamed from: s, reason: collision with root package name */
    private final int f13183s;

    /* renamed from: t, reason: collision with root package name */
    private final int f13184t;

    /* renamed from: u, reason: collision with root package name */
    private final int f13185u;

    /* renamed from: v, reason: collision with root package name */
    private final int f13186v;

    /* renamed from: w, reason: collision with root package name */
    private final boolean f13187w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f13188x;

    public n$b(int i4, v0.c0 c0Var, int i5, n$e n_e, int i6, boolean z4, Predicate predicate, int i7) {
        super(i4, c0Var, i5);
        int i8;
        int i9;
        int i10;
        this.f13173i = n_e;
        int i11 = n_e.f13201s0 ? 24 : 16;
        this.f13178n = n_e.f13198o0 && (i7 & i11) != 0;
        this.f13172h = n.U(this.f13225e.f5716d);
        this.f13174j = r2.k(i6, false);
        int i12 = 0;
        while (true) {
            i8 = Integer.MAX_VALUE;
            if (i12 >= n_e.f13868n.size()) {
                i9 = 0;
                i12 = Integer.MAX_VALUE;
                break;
            } else {
                i9 = n.E(this.f13225e, (String) n_e.f13868n.get(i12), false);
                if (i9 > 0) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        this.f13176l = i12;
        this.f13175k = i9;
        this.f13177m = n.w(this.f13225e.f5718f, n_e.f13869o);
        androidx.media3.common.a aVar = this.f13225e;
        int i13 = aVar.f5718f;
        this.f13179o = i13 == 0 || (i13 & 1) != 0;
        this.f13182r = (aVar.f5717e & 1) != 0;
        int i14 = aVar.B;
        this.f13183s = i14;
        this.f13184t = aVar.C;
        int i15 = aVar.f5721i;
        this.f13185u = i15;
        this.f13171g = (i15 == -1 || i15 <= n_e.f13871q) && (i14 == -1 || i14 <= n_e.f13870p) && predicate.apply(aVar);
        String[] j02 = n0.j0();
        int i16 = 0;
        while (true) {
            if (i16 >= j02.length) {
                i10 = 0;
                i16 = Integer.MAX_VALUE;
                break;
            } else {
                i10 = n.E(this.f13225e, j02[i16], false);
                if (i10 > 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.f13180p = i16;
        this.f13181q = i10;
        int i17 = 0;
        while (true) {
            if (i17 < n_e.f13872r.size()) {
                String str = this.f13225e.f5726n;
                if (str != null && str.equals(n_e.f13872r.get(i17))) {
                    i8 = i17;
                    break;
                }
                i17++;
            } else {
                break;
            }
        }
        this.f13186v = i8;
        this.f13187w = r2.g(i6) == 128;
        this.f13188x = r2.i(i6) == 64;
        this.f13170f = g(i6, z4, i11);
    }

    public static int c(List list, List list2) {
        return ((n$b) Collections.max(list)).compareTo((n$b) Collections.max(list2));
    }

    public static ImmutableList f(int i4, v0.c0 c0Var, n$e n_e, int[] iArr, boolean z4, Predicate predicate, int i5) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i6 = 0; i6 < c0Var.a; i6++) {
            builder.add(new n$b(i4, c0Var, i6, n_e, iArr[i6], z4, predicate, i5));
        }
        return builder.build();
    }

    private int g(int i4, boolean z4, int i5) {
        if (!r2.k(i4, this.f13173i.f13203u0)) {
            return 0;
        }
        if (!this.f13171g && !this.f13173i.f13197n0) {
            return 0;
        }
        n$e n_e = this.f13173i;
        if (n_e.f13873s.a == 2 && !n.z(n_e, i4, this.f13225e)) {
            return 0;
        }
        if (r2.k(i4, false) && this.f13171g && this.f13225e.f5721i != -1) {
            n$e n_e2 = this.f13173i;
            if (!n_e2.f13880z && !n_e2.f13879y && ((n_e2.f13205w0 || !z4) && n_e2.f13873s.a != 2 && (i4 & i5) != 0)) {
                return 2;
            }
        }
        return 1;
    }

    @Override // q1.n$i
    public int a() {
        return this.f13170f;
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(n$b n_b) {
        Ordering y4 = (this.f13171g && this.f13174j) ? n.y() : n.y().reverse();
        ComparisonChain compare = ComparisonChain.start().compareFalseFirst(this.f13174j, n_b.f13174j).compare(Integer.valueOf(this.f13176l), Integer.valueOf(n_b.f13176l), Ordering.natural().reverse()).compare(this.f13175k, n_b.f13175k).compare(this.f13177m, n_b.f13177m).compareFalseFirst(this.f13182r, n_b.f13182r).compareFalseFirst(this.f13179o, n_b.f13179o).compare(Integer.valueOf(this.f13180p), Integer.valueOf(n_b.f13180p), Ordering.natural().reverse()).compare(this.f13181q, n_b.f13181q).compareFalseFirst(this.f13171g, n_b.f13171g).compare(Integer.valueOf(this.f13186v), Integer.valueOf(n_b.f13186v), Ordering.natural().reverse());
        if (this.f13173i.f13879y) {
            compare = compare.compare(Integer.valueOf(this.f13185u), Integer.valueOf(n_b.f13185u), n.y().reverse());
        }
        ComparisonChain compare2 = compare.compareFalseFirst(this.f13187w, n_b.f13187w).compareFalseFirst(this.f13188x, n_b.f13188x).compare(Integer.valueOf(this.f13183s), Integer.valueOf(n_b.f13183s), y4).compare(Integer.valueOf(this.f13184t), Integer.valueOf(n_b.f13184t), y4);
        if (n0.c(this.f13172h, n_b.f13172h)) {
            compare2 = compare2.compare(Integer.valueOf(this.f13185u), Integer.valueOf(n_b.f13185u), y4);
        }
        return compare2.result();
    }

    @Override // q1.n$i
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean b(n$b n_b) {
        int i4;
        String str;
        int i5;
        if ((this.f13173i.f13200q0 || ((i5 = this.f13225e.B) != -1 && i5 == n_b.f13225e.B)) && (this.f13178n || ((str = this.f13225e.f5726n) != null && TextUtils.equals(str, n_b.f13225e.f5726n)))) {
            n$e n_e = this.f13173i;
            if ((n_e.f13199p0 || ((i4 = this.f13225e.C) != -1 && i4 == n_b.f13225e.C)) && (n_e.r0 || (this.f13187w == n_b.f13187w && this.f13188x == n_b.f13188x))) {
                return true;
            }
        }
        return false;
    }
}
