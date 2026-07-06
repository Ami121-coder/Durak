package q1;

import androidx.media3.exoplayer.r2;
import com.badlogic.gdx.graphics.GL20;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.Collections;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
final class n$j extends n$i {

    /* renamed from: f, reason: collision with root package name */
    private final boolean f13226f;

    /* renamed from: g, reason: collision with root package name */
    private final n$e f13227g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f13228h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f13229i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f13230j;

    /* renamed from: k, reason: collision with root package name */
    private final int f13231k;

    /* renamed from: l, reason: collision with root package name */
    private final int f13232l;

    /* renamed from: m, reason: collision with root package name */
    private final int f13233m;

    /* renamed from: n, reason: collision with root package name */
    private final int f13234n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f13235o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f13236p;

    /* renamed from: q, reason: collision with root package name */
    private final int f13237q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f13238r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f13239s;

    /* renamed from: t, reason: collision with root package name */
    private final int f13240t;

    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n$j(int r5, v0.c0 r6, int r7, q1.n$e r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.n$j.<init>(int, v0.c0, int, q1.n$e, int, int, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(n$j n_j, n$j n_j2) {
        ComparisonChain compareFalseFirst = ComparisonChain.start().compareFalseFirst(n_j.f13229i, n_j2.f13229i).compare(n_j.f13234n, n_j2.f13234n).compareFalseFirst(n_j.f13235o, n_j2.f13235o).compareFalseFirst(n_j.f13230j, n_j2.f13230j).compareFalseFirst(n_j.f13226f, n_j2.f13226f).compareFalseFirst(n_j.f13228h, n_j2.f13228h).compare(Integer.valueOf(n_j.f13233m), Integer.valueOf(n_j2.f13233m), Ordering.natural().reverse()).compareFalseFirst(n_j.f13238r, n_j2.f13238r).compareFalseFirst(n_j.f13239s, n_j2.f13239s);
        if (n_j.f13238r && n_j.f13239s) {
            compareFalseFirst = compareFalseFirst.compare(n_j.f13240t, n_j2.f13240t);
        }
        return compareFalseFirst.result();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(n$j n_j, n$j n_j2) {
        Ordering y4 = (n_j.f13226f && n_j.f13229i) ? n.y() : n.y().reverse();
        ComparisonChain start = ComparisonChain.start();
        if (n_j.f13227g.f13879y) {
            start = start.compare(Integer.valueOf(n_j.f13231k), Integer.valueOf(n_j2.f13231k), n.y().reverse());
        }
        return start.compare(Integer.valueOf(n_j.f13232l), Integer.valueOf(n_j2.f13232l), y4).compare(Integer.valueOf(n_j.f13231k), Integer.valueOf(n_j2.f13231k), y4).result();
    }

    public static int h(List list, List list2) {
        return ComparisonChain.start().compare((n$j) Collections.max(list, new v()), (n$j) Collections.max(list2, new v()), new v()).compare(list.size(), list2.size()).compare((n$j) Collections.max(list, new w()), (n$j) Collections.max(list2, new w()), new w()).result();
    }

    public static ImmutableList i(int i4, v0.c0 c0Var, n$e n_e, int[] iArr, int i5) {
        int v4 = n.v(c0Var, n_e.f13863i, n_e.f13864j, n_e.f13865k);
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i6 = 0; i6 < c0Var.a; i6++) {
            int d3 = c0Var.a(i6).d();
            builder.add(new n$j(i4, c0Var, i6, n_e, iArr[i6], i5, v4 == Integer.MAX_VALUE || (d3 != -1 && d3 <= v4)));
        }
        return builder.build();
    }

    private int j(int i4, int i5) {
        if ((this.f13225e.f5718f & GL20.GL_COLOR_BUFFER_BIT) != 0 || !r2.k(i4, this.f13227g.f13203u0)) {
            return 0;
        }
        if (!this.f13226f && !this.f13227g.f13193j0) {
            return 0;
        }
        if (r2.k(i4, false) && this.f13228h && this.f13226f && this.f13225e.f5721i != -1) {
            n$e n_e = this.f13227g;
            if (!n_e.f13880z && !n_e.f13879y && (i4 & i5) != 0) {
                return 2;
            }
        }
        return 1;
    }

    @Override // q1.n$i
    public int a() {
        return this.f13237q;
    }

    @Override // q1.n$i
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public boolean b(n$j n_j) {
        return (this.f13236p || n0.c(this.f13225e.f5726n, n_j.f13225e.f5726n)) && (this.f13227g.f13196m0 || (this.f13238r == n_j.f13238r && this.f13239s == n_j.f13239s));
    }
}
