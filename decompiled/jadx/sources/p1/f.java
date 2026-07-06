package p1;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class f implements a {
    private final ArrayList a = new ArrayList();

    private int f(long j2) {
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            if (j2 < ((p2.e) this.a.get(i4)).f13089b) {
                return i4;
            }
        }
        return this.a.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    @Override // p1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(p2.e r10, long r11) {
        /*
            r9 = this;
            long r0 = r10.f13089b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r4 = 1
            if (r0 == 0) goto Lf
            r0 = r4
            goto L10
        Lf:
            r0 = r1
        L10:
            y0.a.a(r0)
            long r5 = r10.f13089b
            int r0 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r0 > 0) goto L25
            long r5 = r10.f13091d
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L23
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 >= 0) goto L25
        L23:
            r0 = r4
            goto L26
        L25:
            r0 = r1
        L26:
            java.util.ArrayList r2 = r9.a
            int r2 = r2.size()
            int r2 = r2 - r4
        L2d:
            if (r2 < 0) goto L58
            long r5 = r10.f13089b
            java.util.ArrayList r3 = r9.a
            java.lang.Object r3 = r3.get(r2)
            p2.e r3 = (p2.e) r3
            long r7 = r3.f13089b
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 < 0) goto L46
            java.util.ArrayList r11 = r9.a
            int r2 = r2 + r4
            r11.add(r2, r10)
            return r0
        L46:
            java.util.ArrayList r3 = r9.a
            java.lang.Object r3 = r3.get(r2)
            p2.e r3 = (p2.e) r3
            long r5 = r3.f13089b
            int r3 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r3 > 0) goto L55
            r0 = r1
        L55:
            int r2 = r2 + (-1)
            goto L2d
        L58:
            java.util.ArrayList r11 = r9.a
            r11.add(r1, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.f.a(p2.e, long):boolean");
    }

    @Override // p1.a
    public ImmutableList b(long j2) {
        int f4 = f(j2);
        if (f4 == 0) {
            return ImmutableList.of();
        }
        p2.e eVar = (p2.e) this.a.get(f4 - 1);
        long j4 = eVar.f13091d;
        return (j4 == -9223372036854775807L || j2 < j4) ? eVar.a : ImmutableList.of();
    }

    @Override // p1.a
    public long c(long j2) {
        if (this.a.isEmpty() || j2 < ((p2.e) this.a.get(0)).f13089b) {
            return -9223372036854775807L;
        }
        for (int i4 = 1; i4 < this.a.size(); i4++) {
            long j4 = ((p2.e) this.a.get(i4)).f13089b;
            if (j2 == j4) {
                return j4;
            }
            if (j2 < j4) {
                p2.e eVar = (p2.e) this.a.get(i4 - 1);
                long j5 = eVar.f13091d;
                return (j5 == -9223372036854775807L || j5 > j2) ? eVar.f13089b : j5;
            }
        }
        p2.e eVar2 = (p2.e) Iterables.getLast(this.a);
        long j6 = eVar2.f13091d;
        return (j6 == -9223372036854775807L || j2 < j6) ? eVar2.f13089b : j6;
    }

    @Override // p1.a
    public void clear() {
        this.a.clear();
    }

    @Override // p1.a
    public long d(long j2) {
        if (this.a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j2 < ((p2.e) this.a.get(0)).f13089b) {
            return ((p2.e) this.a.get(0)).f13089b;
        }
        for (int i4 = 1; i4 < this.a.size(); i4++) {
            p2.e eVar = (p2.e) this.a.get(i4);
            if (j2 < eVar.f13089b) {
                long j4 = ((p2.e) this.a.get(i4 - 1)).f13091d;
                return (j4 == -9223372036854775807L || j4 <= j2 || j4 >= eVar.f13089b) ? eVar.f13089b : j4;
            }
        }
        long j5 = ((p2.e) Iterables.getLast(this.a)).f13091d;
        if (j5 == -9223372036854775807L || j2 >= j5) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    @Override // p1.a
    public void e(long j2) {
        int f4 = f(j2);
        if (f4 > 0) {
            this.a.subList(0, f4).clear();
        }
    }
}
