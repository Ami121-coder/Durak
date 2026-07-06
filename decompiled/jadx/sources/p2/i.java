package p2;

import java.util.List;

/* loaded from: classes.dex */
public abstract class i {
    private static int a(k kVar, long j2) {
        if (j2 == -9223372036854775807L) {
            return 0;
        }
        int a = kVar.a(j2);
        if (a == -1) {
            a = kVar.e();
        }
        return (a <= 0 || kVar.c(a + (-1)) != j2) ? a : a - 1;
    }

    private static void b(k kVar, int i4, y0.h hVar) {
        long c2 = kVar.c(i4);
        List b2 = kVar.b(c2);
        if (b2.isEmpty()) {
            return;
        }
        if (i4 == kVar.e() - 1) {
            throw new IllegalStateException();
        }
        long c4 = kVar.c(i4 + 1) - kVar.c(i4);
        if (c4 > 0) {
            hVar.accept(new e(b2, c2, c4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[LOOP:0: B:11:0x003d->B:13:0x0043, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(p2.k r11, p2.s.b r12, y0.h r13) {
        /*
            long r0 = r12.a
            int r0 = a(r11, r0)
            long r1 = r12.a
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L3b
            int r1 = r11.e()
            if (r0 >= r1) goto L3b
            long r3 = r12.a
            java.util.List r6 = r11.b(r3)
            long r3 = r11.c(r0)
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L3b
            long r7 = r12.a
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 >= 0) goto L3b
            p2.e r1 = new p2.e
            long r9 = r3 - r7
            r5 = r1
            r5.<init>(r6, r7, r9)
            r13.accept(r1)
            r1 = 1
            goto L3c
        L3b:
            r1 = r2
        L3c:
            r3 = r0
        L3d:
            int r4 = r11.e()
            if (r3 >= r4) goto L49
            b(r11, r3, r13)
            int r3 = r3 + 1
            goto L3d
        L49:
            boolean r3 = r12.f13103b
            if (r3 == 0) goto L76
            if (r1 == 0) goto L51
            int r0 = r0 + (-1)
        L51:
            if (r2 >= r0) goto L59
            b(r11, r2, r13)
            int r2 = r2 + 1
            goto L51
        L59:
            if (r1 == 0) goto L76
            p2.e r1 = new p2.e
            long r2 = r12.a
            java.util.List r4 = r11.b(r2)
            long r5 = r11.c(r0)
            long r2 = r12.a
            long r11 = r11.c(r0)
            long r7 = r2 - r11
            r3 = r1
            r3.<init>(r4, r5, r7)
            r13.accept(r1)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p2.i.c(p2.k, p2.s$b, y0.h):void");
    }
}
