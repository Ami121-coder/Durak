package androidx.recyclerview.widget;

import androidx.recyclerview.widget.a;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o {
    final a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        a.b a(int i4, int i5, int i6, Object obj);

        void b(a.b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(a aVar) {
        this.a = aVar;
    }

    private int a(List list) {
        boolean z4 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((a.b) list.get(size)).a != 8) {
                z4 = true;
            } else if (z4) {
                return size;
            }
        }
        return -1;
    }

    private void c(List list, int i4, a.b bVar, int i5, a.b bVar2) {
        int i6 = bVar.f7813d;
        int i7 = bVar2.f7811b;
        int i8 = i6 < i7 ? -1 : 0;
        int i9 = bVar.f7811b;
        if (i9 < i7) {
            i8++;
        }
        if (i7 <= i9) {
            bVar.f7811b = i9 + bVar2.f7813d;
        }
        int i10 = bVar2.f7811b;
        if (i10 <= i6) {
            bVar.f7813d = i6 + bVar2.f7813d;
        }
        bVar2.f7811b = i10 + i8;
        list.set(i4, bVar2);
        list.set(i5, bVar);
    }

    private void d(List list, int i4, int i5) {
        a.b bVar = (a.b) list.get(i4);
        a.b bVar2 = (a.b) list.get(i5);
        int i6 = bVar2.a;
        if (i6 == 1) {
            c(list, i4, bVar, i5, bVar2);
        } else if (i6 == 2) {
            e(list, i4, bVar, i5, bVar2);
        } else {
            if (i6 != 4) {
                return;
            }
            f(list, i4, bVar, i5, bVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(List list) {
        while (true) {
            int a3 = a(list);
            if (a3 == -1) {
                return;
            } else {
                d(list, a3, a3 + 1);
            }
        }
    }

    void e(List list, int i4, a.b bVar, int i5, a.b bVar2) {
        boolean z4;
        int i6 = bVar.f7811b;
        int i7 = bVar.f7813d;
        boolean z5 = false;
        if (i6 < i7) {
            if (bVar2.f7811b == i6 && bVar2.f7813d == i7 - i6) {
                z4 = false;
                z5 = true;
            } else {
                z4 = false;
            }
        } else if (bVar2.f7811b == i7 + 1 && bVar2.f7813d == i6 - i7) {
            z4 = true;
            z5 = true;
        } else {
            z4 = true;
        }
        int i8 = bVar2.f7811b;
        if (i7 < i8) {
            bVar2.f7811b = i8 - 1;
        } else {
            int i9 = bVar2.f7813d;
            if (i7 < i8 + i9) {
                bVar2.f7813d = i9 - 1;
                bVar.a = 2;
                bVar.f7813d = 1;
                if (bVar2.f7813d == 0) {
                    list.remove(i5);
                    this.a.b(bVar2);
                    return;
                }
                return;
            }
        }
        int i10 = bVar.f7811b;
        int i11 = bVar2.f7811b;
        a.b bVar3 = null;
        if (i10 <= i11) {
            bVar2.f7811b = i11 + 1;
        } else {
            int i12 = bVar2.f7813d;
            if (i10 < i11 + i12) {
                bVar3 = this.a.a(2, i10 + 1, (i11 + i12) - i10, null);
                bVar2.f7813d = bVar.f7811b - bVar2.f7811b;
            }
        }
        if (z5) {
            list.set(i4, bVar2);
            list.remove(i5);
            this.a.b(bVar);
            return;
        }
        if (z4) {
            if (bVar3 != null) {
                int i13 = bVar.f7811b;
                if (i13 > bVar3.f7811b) {
                    bVar.f7811b = i13 - bVar3.f7813d;
                }
                int i14 = bVar.f7813d;
                if (i14 > bVar3.f7811b) {
                    bVar.f7813d = i14 - bVar3.f7813d;
                }
            }
            int i15 = bVar.f7811b;
            if (i15 > bVar2.f7811b) {
                bVar.f7811b = i15 - bVar2.f7813d;
            }
            int i16 = bVar.f7813d;
            if (i16 > bVar2.f7811b) {
                bVar.f7813d = i16 - bVar2.f7813d;
            }
        } else {
            if (bVar3 != null) {
                int i17 = bVar.f7811b;
                if (i17 >= bVar3.f7811b) {
                    bVar.f7811b = i17 - bVar3.f7813d;
                }
                int i18 = bVar.f7813d;
                if (i18 >= bVar3.f7811b) {
                    bVar.f7813d = i18 - bVar3.f7813d;
                }
            }
            int i19 = bVar.f7811b;
            if (i19 >= bVar2.f7811b) {
                bVar.f7811b = i19 - bVar2.f7813d;
            }
            int i20 = bVar.f7813d;
            if (i20 >= bVar2.f7811b) {
                bVar.f7813d = i20 - bVar2.f7813d;
            }
        }
        list.set(i4, bVar2);
        if (bVar.f7811b != bVar.f7813d) {
            list.set(i5, bVar);
        } else {
            list.remove(i5);
        }
        if (bVar3 != null) {
            list.add(i4, bVar3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void f(java.util.List r9, int r10, androidx.recyclerview.widget.a.b r11, int r12, androidx.recyclerview.widget.a.b r13) {
        /*
            r8 = this;
            int r0 = r11.f7813d
            int r1 = r13.f7811b
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.f7811b = r1
            goto L20
        Ld:
            int r5 = r13.f7813d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.f7813d = r5
            androidx.recyclerview.widget.o$a r0 = r8.a
            int r1 = r11.f7811b
            java.lang.Object r5 = r13.f7812c
            androidx.recyclerview.widget.a$b r0 = r0.a(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.f7811b
            int r5 = r13.f7811b
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.f7811b = r5
            goto L41
        L2b:
            int r6 = r13.f7813d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.o$a r4 = r8.a
            int r1 = r1 + r3
            java.lang.Object r3 = r13.f7812c
            androidx.recyclerview.widget.a$b r4 = r4.a(r2, r1, r5, r3)
            int r1 = r13.f7813d
            int r1 = r1 - r5
            r13.f7813d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f7813d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.o$a r11 = r8.a
            r11.b(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.o.f(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }
}
