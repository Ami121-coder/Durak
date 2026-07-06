package q1;

import androidx.media3.exoplayer.r2;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.List;

/* loaded from: classes.dex */
final class n$h extends n$i implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    private final int f13213f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13214g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f13215h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f13216i;

    /* renamed from: j, reason: collision with root package name */
    private final int f13217j;

    /* renamed from: k, reason: collision with root package name */
    private final int f13218k;

    /* renamed from: l, reason: collision with root package name */
    private final int f13219l;

    /* renamed from: m, reason: collision with root package name */
    private final int f13220m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f13221n;

    public n$h(int i4, v0.c0 c0Var, int i5, n$e n_e, int i6, String str) {
        super(i4, c0Var, i5);
        int i7;
        int i8 = 0;
        this.f13214g = r2.k(i6, false);
        int i9 = this.f13225e.f5717e & (~n_e.f13876v);
        this.f13215h = (i9 & 1) != 0;
        this.f13216i = (i9 & 2) != 0;
        ImmutableList of = n_e.f13874t.isEmpty() ? ImmutableList.of("") : n_e.f13874t;
        int i10 = 0;
        while (true) {
            if (i10 >= of.size()) {
                i10 = Integer.MAX_VALUE;
                i7 = 0;
                break;
            } else {
                i7 = n.E(this.f13225e, (String) of.get(i10), n_e.f13877w);
                if (i7 > 0) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f13217j = i10;
        this.f13218k = i7;
        int w2 = n.w(this.f13225e.f5718f, n_e.f13875u);
        this.f13219l = w2;
        this.f13221n = (this.f13225e.f5718f & 1088) != 0;
        int E = n.E(this.f13225e, str, n.U(str) == null);
        this.f13220m = E;
        boolean z4 = i7 > 0 || (n_e.f13874t.isEmpty() && w2 > 0) || this.f13215h || (this.f13216i && E > 0);
        if (r2.k(i6, n_e.f13203u0) && z4) {
            i8 = 1;
        }
        this.f13213f = i8;
    }

    public static int c(List list, List list2) {
        return ((n$h) list.get(0)).compareTo((n$h) list2.get(0));
    }

    public static ImmutableList f(int i4, v0.c0 c0Var, n$e n_e, int[] iArr, String str) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i5 = 0; i5 < c0Var.a; i5++) {
            builder.add(new n$h(i4, c0Var, i5, n_e, iArr[i5], str));
        }
        return builder.build();
    }

    @Override // q1.n$i
    public int a() {
        return this.f13213f;
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(n$h n_h) {
        ComparisonChain compare = ComparisonChain.start().compareFalseFirst(this.f13214g, n_h.f13214g).compare(Integer.valueOf(this.f13217j), Integer.valueOf(n_h.f13217j), Ordering.natural().reverse()).compare(this.f13218k, n_h.f13218k).compare(this.f13219l, n_h.f13219l).compareFalseFirst(this.f13215h, n_h.f13215h).compare(Boolean.valueOf(this.f13216i), Boolean.valueOf(n_h.f13216i), this.f13218k == 0 ? Ordering.natural() : Ordering.natural().reverse()).compare(this.f13220m, n_h.f13220m);
        if (this.f13219l == 0) {
            compare = compare.compareTrueFirst(this.f13221n, n_h.f13221n);
        }
        return compare.result();
    }

    @Override // q1.n$i
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean b(n$h n_h) {
        return false;
    }
}
