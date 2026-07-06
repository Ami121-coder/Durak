package q1;

import androidx.media3.exoplayer.r2;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes.dex */
final class n$c extends n$i implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    private final int f13189f;

    /* renamed from: g, reason: collision with root package name */
    private final int f13190g;

    public n$c(int i4, v0.c0 c0Var, int i5, n$e n_e, int i6) {
        super(i4, c0Var, i5);
        this.f13189f = r2.k(i6, n_e.f13203u0) ? 1 : 0;
        this.f13190g = this.f13225e.d();
    }

    public static int c(List list, List list2) {
        return ((n$c) list.get(0)).compareTo((n$c) list2.get(0));
    }

    public static ImmutableList f(int i4, v0.c0 c0Var, n$e n_e, int[] iArr) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i5 = 0; i5 < c0Var.a; i5++) {
            builder.add(new n$c(i4, c0Var, i5, n_e, iArr[i5]));
        }
        return builder.build();
    }

    @Override // q1.n$i
    public int a() {
        return this.f13189f;
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(n$c n_c) {
        return Integer.compare(this.f13190g, n_c.f13190g);
    }

    @Override // q1.n$i
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean b(n$c n_c) {
        return false;
    }
}
