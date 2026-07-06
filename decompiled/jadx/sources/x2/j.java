package x2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p2.k;
import x0.a;
import y0.n0;

/* loaded from: classes.dex */
final class j implements k {

    /* renamed from: b, reason: collision with root package name */
    private final List f14540b;

    /* renamed from: c, reason: collision with root package name */
    private final long[] f14541c;

    /* renamed from: d, reason: collision with root package name */
    private final long[] f14542d;

    public j(List list) {
        this.f14540b = Collections.unmodifiableList(new ArrayList(list));
        this.f14541c = new long[list.size() * 2];
        for (int i4 = 0; i4 < list.size(); i4++) {
            d dVar = (d) list.get(i4);
            int i5 = i4 * 2;
            long[] jArr = this.f14541c;
            jArr[i5] = dVar.f14518b;
            jArr[i5 + 1] = dVar.f14519c;
        }
        long[] jArr2 = this.f14541c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f14542d = copyOf;
        Arrays.sort(copyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(d dVar, d dVar2) {
        return Long.compare(dVar.f14518b, dVar2.f14518b);
    }

    @Override // p2.k
    public int a(long j2) {
        int d3 = n0.d(this.f14542d, j2, false, false);
        if (d3 < this.f14542d.length) {
            return d3;
        }
        return -1;
    }

    @Override // p2.k
    public List b(long j2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < this.f14540b.size(); i4++) {
            long[] jArr = this.f14541c;
            int i5 = i4 * 2;
            if (jArr[i5] <= j2 && j2 < jArr[i5 + 1]) {
                d dVar = (d) this.f14540b.get(i4);
                a aVar = dVar.a;
                if (aVar.f14431e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new i());
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            arrayList.add(((d) arrayList2.get(i6)).a.a().h((-1) - i6, 1).a());
        }
        return arrayList;
    }

    @Override // p2.k
    public long c(int i4) {
        y0.a.a(i4 >= 0);
        y0.a.a(i4 < this.f14542d.length);
        return this.f14542d[i4];
    }

    @Override // p2.k
    public int e() {
        return this.f14542d.length;
    }
}
