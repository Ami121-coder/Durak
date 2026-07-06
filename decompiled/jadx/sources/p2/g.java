package p2;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import y0.a;
import y0.n0;

/* loaded from: classes.dex */
public final class g implements k {

    /* renamed from: d, reason: collision with root package name */
    private static final Ordering f13092d = Ordering.natural().onResultOf(new f());

    /* renamed from: b, reason: collision with root package name */
    private final ImmutableList f13093b;

    /* renamed from: c, reason: collision with root package name */
    private final long[] f13094c;

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(java.util.List r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = 2
            r2 = 0
            r17.<init>()
            int r3 = r18.size()
            r4 = 1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 != r4) goto L4c
            java.lang.Object r3 = com.google.common.collect.Iterables.getOnlyElement(r18)
            p2.e r3 = (p2.e) r3
            long r7 = r3.f13089b
            long r7 = h(r7)
            long r9 = r3.f13090c
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L34
            com.google.common.collect.ImmutableList r1 = r3.a
            com.google.common.collect.ImmutableList r1 = com.google.common.collect.ImmutableList.of(r1)
            r0.f13093b = r1
            long[] r1 = new long[r4]
            r1[r2] = r7
            r0.f13094c = r1
            goto L4b
        L34:
            com.google.common.collect.ImmutableList r5 = r3.a
            com.google.common.collect.ImmutableList r6 = com.google.common.collect.ImmutableList.of()
            com.google.common.collect.ImmutableList r5 = com.google.common.collect.ImmutableList.of(r5, r6)
            r0.f13093b = r5
            long r5 = r3.f13090c
            long r5 = r5 + r7
            long[] r1 = new long[r1]
            r1[r2] = r7
            r1[r4] = r5
            r0.f13094c = r1
        L4b:
            return
        L4c:
            int r3 = r18.size()
            int r3 = r3 * r1
            long[] r1 = new long[r3]
            r0.f13094c = r1
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.Arrays.fill(r1, r7)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.common.collect.Ordering r3 = p2.g.f13092d
            r7 = r18
            com.google.common.collect.ImmutableList r3 = com.google.common.collect.ImmutableList.sortedCopyOf(r3, r7)
            r7 = r2
        L6b:
            int r8 = r3.size()
            if (r2 >= r8) goto Ld6
            java.lang.Object r8 = r3.get(r2)
            p2.e r8 = (p2.e) r8
            long r9 = r8.f13089b
            long r9 = h(r9)
            long r11 = r8.f13090c
            long r11 = r11 + r9
            if (r7 == 0) goto Lb4
            long[] r13 = r0.f13094c
            int r14 = r7 + (-1)
            r15 = r13[r14]
            int r13 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r13 >= 0) goto L8d
            goto Lb4
        L8d:
            int r13 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r13 != 0) goto La3
            java.lang.Object r13 = r1.get(r14)
            com.google.common.collect.ImmutableList r13 = (com.google.common.collect.ImmutableList) r13
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto La3
            com.google.common.collect.ImmutableList r9 = r8.a
            r1.set(r14, r9)
            goto Lc0
        La3:
            java.lang.String r13 = "CuesWithTimingSubtitle"
            java.lang.String r15 = "Truncating unsupported overlapping cues."
            y0.n.h(r13, r15)
            long[] r13 = r0.f13094c
            r13[r14] = r9
            com.google.common.collect.ImmutableList r9 = r8.a
            r1.set(r14, r9)
            goto Lc0
        Lb4:
            long[] r13 = r0.f13094c
            int r14 = r7 + 1
            r13[r7] = r9
            com.google.common.collect.ImmutableList r7 = r8.a
            r1.add(r7)
            r7 = r14
        Lc0:
            long r8 = r8.f13090c
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 == 0) goto Ld4
            long[] r8 = r0.f13094c
            int r9 = r7 + 1
            r8[r7] = r11
            com.google.common.collect.ImmutableList r7 = com.google.common.collect.ImmutableList.of()
            r1.add(r7)
            r7 = r9
        Ld4:
            int r2 = r2 + r4
            goto L6b
        Ld6:
            com.google.common.collect.ImmutableList r1 = com.google.common.collect.ImmutableList.copyOf(r1)
            r0.f13093b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p2.g.<init>(java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable g(e eVar) {
        return Long.valueOf(h(eVar.f13089b));
    }

    private static long h(long j2) {
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2;
    }

    @Override // p2.k
    public int a(long j2) {
        int d3 = n0.d(this.f13094c, j2, false, false);
        if (d3 < this.f13093b.size()) {
            return d3;
        }
        return -1;
    }

    @Override // p2.k
    public long c(int i4) {
        a.a(i4 < this.f13093b.size());
        return this.f13094c[i4];
    }

    @Override // p2.k
    public int e() {
        return this.f13093b.size();
    }

    @Override // p2.k
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ImmutableList b(long j2) {
        int g4 = n0.g(this.f13094c, j2, true, false);
        return g4 == -1 ? ImmutableList.of() : (ImmutableList) this.f13093b.get(g4);
    }
}
