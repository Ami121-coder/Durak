package q1;

import androidx.media3.exoplayer.r2;
import com.google.common.collect.ComparisonChain;

/* loaded from: classes.dex */
final class n$d implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13191b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13192c;

    public n$d(androidx.media3.common.a aVar, int i4) {
        this.f13191b = (aVar.f5717e & 1) != 0;
        this.f13192c = r2.k(i4, false);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(n$d n_d) {
        return ComparisonChain.start().compareFalseFirst(this.f13192c, n_d.f13192c).compareFalseFirst(this.f13191b, n_d.f13191b).result();
    }
}
