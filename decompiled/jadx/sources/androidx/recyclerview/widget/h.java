package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class h {
    private static final Comparator a = new a();

    /* loaded from: classes.dex */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.a - dVar2.a;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract boolean areContentsTheSame(int i4, int i5);

        public abstract boolean areItemsTheSame(int i4, int i5);

        public Object getChangePayload(int i4, int i5) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        private final int[] a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7888b;

        c(int i4) {
            int[] iArr = new int[i4];
            this.a = iArr;
            this.f7888b = iArr.length / 2;
        }

        int[] a() {
            return this.a;
        }

        int b(int i4) {
            return this.a[i4 + this.f7888b];
        }

        void c(int i4, int i5) {
            this.a[i4 + this.f7888b] = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7889b;

        /* renamed from: c, reason: collision with root package name */
        public final int f7890c;

        d(int i4, int i5, int i6) {
            this.a = i4;
            this.f7889b = i5;
            this.f7890c = i6;
        }

        int a() {
            return this.a + this.f7890c;
        }

        int b() {
            return this.f7889b + this.f7890c;
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        private final List a;

        /* renamed from: b, reason: collision with root package name */
        private final int[] f7891b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f7892c;

        /* renamed from: d, reason: collision with root package name */
        private final b f7893d;

        /* renamed from: e, reason: collision with root package name */
        private final int f7894e;

        /* renamed from: f, reason: collision with root package name */
        private final int f7895f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f7896g;

        e(b bVar, List list, int[] iArr, int[] iArr2, boolean z4) {
            this.a = list;
            this.f7891b = iArr;
            this.f7892c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f7893d = bVar;
            this.f7894e = bVar.getOldListSize();
            this.f7895f = bVar.getNewListSize();
            this.f7896g = z4;
            a();
            d();
        }

        private void a() {
            d dVar = this.a.isEmpty() ? null : (d) this.a.get(0);
            if (dVar == null || dVar.a != 0 || dVar.f7889b != 0) {
                this.a.add(0, new d(0, 0, 0));
            }
            this.a.add(new d(this.f7894e, this.f7895f, 0));
        }

        private void c(int i4) {
            int size = this.a.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                d dVar = (d) this.a.get(i6);
                while (i5 < dVar.f7889b) {
                    if (this.f7892c[i5] == 0 && this.f7893d.areItemsTheSame(i4, i5)) {
                        int i7 = this.f7893d.areContentsTheSame(i4, i5) ? 8 : 4;
                        this.f7891b[i4] = (i5 << 4) | i7;
                        this.f7892c[i5] = (i4 << 4) | i7;
                        return;
                    }
                    i5++;
                }
                i5 = dVar.b();
            }
        }

        private void d() {
            for (d dVar : this.a) {
                for (int i4 = 0; i4 < dVar.f7890c; i4++) {
                    int i5 = dVar.a + i4;
                    int i6 = dVar.f7889b + i4;
                    int i7 = this.f7893d.areContentsTheSame(i5, i6) ? 1 : 2;
                    this.f7891b[i5] = (i6 << 4) | i7;
                    this.f7892c[i6] = (i5 << 4) | i7;
                }
            }
            if (this.f7896g) {
                e();
            }
        }

        private void e() {
            int i4 = 0;
            for (d dVar : this.a) {
                while (i4 < dVar.a) {
                    if (this.f7891b[i4] == 0) {
                        c(i4);
                    }
                    i4++;
                }
                i4 = dVar.a();
            }
        }

        private static g f(Collection collection, int i4, boolean z4) {
            g gVar;
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    gVar = null;
                    break;
                }
                gVar = (g) it.next();
                if (gVar.a == i4 && gVar.f7898c == z4) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g gVar2 = (g) it.next();
                if (z4) {
                    gVar2.f7897b--;
                } else {
                    gVar2.f7897b++;
                }
            }
            return gVar;
        }

        public void b(n nVar) {
            int i4;
            androidx.recyclerview.widget.e eVar = nVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) nVar : new androidx.recyclerview.widget.e(nVar);
            int i5 = this.f7894e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i6 = this.f7894e;
            int i7 = this.f7895f;
            for (int size = this.a.size() - 1; size >= 0; size--) {
                d dVar = (d) this.a.get(size);
                int a = dVar.a();
                int b2 = dVar.b();
                while (true) {
                    if (i6 <= a) {
                        break;
                    }
                    i6--;
                    int i8 = this.f7891b[i6];
                    if ((i8 & 12) != 0) {
                        int i9 = i8 >> 4;
                        g f4 = f(arrayDeque, i9, false);
                        if (f4 != null) {
                            int i10 = (i5 - f4.f7897b) - 1;
                            eVar.onMoved(i6, i10);
                            if ((i8 & 4) != 0) {
                                eVar.onChanged(i10, 1, this.f7893d.getChangePayload(i6, i9));
                            }
                        } else {
                            arrayDeque.add(new g(i6, (i5 - i6) - 1, true));
                        }
                    } else {
                        eVar.onRemoved(i6, 1);
                        i5--;
                    }
                }
                while (i7 > b2) {
                    i7--;
                    int i11 = this.f7892c[i7];
                    if ((i11 & 12) != 0) {
                        int i12 = i11 >> 4;
                        g f5 = f(arrayDeque, i12, true);
                        if (f5 == null) {
                            arrayDeque.add(new g(i7, i5 - i6, false));
                        } else {
                            eVar.onMoved((i5 - f5.f7897b) - 1, i6);
                            if ((i11 & 4) != 0) {
                                eVar.onChanged(i6, 1, this.f7893d.getChangePayload(i12, i7));
                            }
                        }
                    } else {
                        eVar.onInserted(i6, 1);
                        i5++;
                    }
                }
                int i13 = dVar.a;
                int i14 = dVar.f7889b;
                for (i4 = 0; i4 < dVar.f7890c; i4++) {
                    if ((this.f7891b[i13] & 15) == 2) {
                        eVar.onChanged(i13, 1, this.f7893d.getChangePayload(i13, i14));
                    }
                    i13++;
                    i14++;
                }
                i6 = dVar.a;
                i7 = dVar.f7889b;
            }
            eVar.a();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {
        public abstract boolean areContentsTheSame(Object obj, Object obj2);

        public abstract boolean areItemsTheSame(Object obj, Object obj2);

        public Object getChangePayload(Object obj, Object obj2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g {
        int a;

        /* renamed from: b, reason: collision with root package name */
        int f7897b;

        /* renamed from: c, reason: collision with root package name */
        boolean f7898c;

        g(int i4, int i5, boolean z4) {
            this.a = i4;
            this.f7897b = i5;
            this.f7898c = z4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.h$h, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0068h {
        int a;

        /* renamed from: b, reason: collision with root package name */
        int f7899b;

        /* renamed from: c, reason: collision with root package name */
        int f7900c;

        /* renamed from: d, reason: collision with root package name */
        int f7901d;

        public C0068h() {
        }

        public C0068h(int i4, int i5, int i6, int i7) {
            this.a = i4;
            this.f7899b = i5;
            this.f7900c = i6;
            this.f7901d = i7;
        }

        int a() {
            return this.f7901d - this.f7900c;
        }

        int b() {
            return this.f7899b - this.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        public int f7902b;

        /* renamed from: c, reason: collision with root package name */
        public int f7903c;

        /* renamed from: d, reason: collision with root package name */
        public int f7904d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f7905e;

        i() {
        }

        int a() {
            return Math.min(this.f7903c - this.a, this.f7904d - this.f7902b);
        }

        boolean b() {
            return this.f7904d - this.f7902b != this.f7903c - this.a;
        }

        boolean c() {
            return this.f7904d - this.f7902b > this.f7903c - this.a;
        }

        d d() {
            if (b()) {
                return this.f7905e ? new d(this.a, this.f7902b, a()) : c() ? new d(this.a, this.f7902b + 1, a()) : new d(this.a + 1, this.f7902b, a());
            }
            int i4 = this.a;
            return new d(i4, this.f7902b, this.f7903c - i4);
        }
    }

    private static i a(C0068h c0068h, b bVar, c cVar, c cVar2, int i4) {
        int b2;
        int i5;
        int i6;
        boolean z4 = (c0068h.b() - c0068h.a()) % 2 == 0;
        int b5 = c0068h.b() - c0068h.a();
        int i7 = -i4;
        for (int i8 = i7; i8 <= i4; i8 += 2) {
            if (i8 == i7 || (i8 != i4 && cVar2.b(i8 + 1) < cVar2.b(i8 - 1))) {
                b2 = cVar2.b(i8 + 1);
                i5 = b2;
            } else {
                b2 = cVar2.b(i8 - 1);
                i5 = b2 - 1;
            }
            int i9 = c0068h.f7901d - ((c0068h.f7899b - i5) - i8);
            int i10 = (i4 == 0 || i5 != b2) ? i9 : i9 + 1;
            while (i5 > c0068h.a && i9 > c0068h.f7900c && bVar.areItemsTheSame(i5 - 1, i9 - 1)) {
                i5--;
                i9--;
            }
            cVar2.c(i8, i5);
            if (z4 && (i6 = b5 - i8) >= i7 && i6 <= i4 && cVar.b(i6) >= i5) {
                i iVar = new i();
                iVar.a = i5;
                iVar.f7902b = i9;
                iVar.f7903c = b2;
                iVar.f7904d = i10;
                iVar.f7905e = true;
                return iVar;
            }
        }
        return null;
    }

    public static e b(b bVar) {
        return c(bVar, true);
    }

    public static e c(b bVar, boolean z4) {
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0068h(0, oldListSize, 0, newListSize));
        int i4 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i4);
        c cVar2 = new c(i4);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0068h c0068h = (C0068h) arrayList2.remove(arrayList2.size() - 1);
            i e4 = e(c0068h, bVar, cVar, cVar2);
            if (e4 != null) {
                if (e4.a() > 0) {
                    arrayList.add(e4.d());
                }
                C0068h c0068h2 = arrayList3.isEmpty() ? new C0068h() : (C0068h) arrayList3.remove(arrayList3.size() - 1);
                c0068h2.a = c0068h.a;
                c0068h2.f7900c = c0068h.f7900c;
                c0068h2.f7899b = e4.a;
                c0068h2.f7901d = e4.f7902b;
                arrayList2.add(c0068h2);
                c0068h.f7899b = c0068h.f7899b;
                c0068h.f7901d = c0068h.f7901d;
                c0068h.a = e4.f7903c;
                c0068h.f7900c = e4.f7904d;
                arrayList2.add(c0068h);
            } else {
                arrayList3.add(c0068h);
            }
        }
        Collections.sort(arrayList, a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z4);
    }

    private static i d(C0068h c0068h, b bVar, c cVar, c cVar2, int i4) {
        int b2;
        int i5;
        int i6;
        boolean z4 = Math.abs(c0068h.b() - c0068h.a()) % 2 == 1;
        int b5 = c0068h.b() - c0068h.a();
        int i7 = -i4;
        for (int i8 = i7; i8 <= i4; i8 += 2) {
            if (i8 == i7 || (i8 != i4 && cVar.b(i8 + 1) > cVar.b(i8 - 1))) {
                b2 = cVar.b(i8 + 1);
                i5 = b2;
            } else {
                b2 = cVar.b(i8 - 1);
                i5 = b2 + 1;
            }
            int i9 = (c0068h.f7900c + (i5 - c0068h.a)) - i8;
            int i10 = (i4 == 0 || i5 != b2) ? i9 : i9 - 1;
            while (i5 < c0068h.f7899b && i9 < c0068h.f7901d && bVar.areItemsTheSame(i5, i9)) {
                i5++;
                i9++;
            }
            cVar.c(i8, i5);
            if (z4 && (i6 = b5 - i8) >= i7 + 1 && i6 <= i4 - 1 && cVar2.b(i6) <= i5) {
                i iVar = new i();
                iVar.a = b2;
                iVar.f7902b = i10;
                iVar.f7903c = i5;
                iVar.f7904d = i9;
                iVar.f7905e = false;
                return iVar;
            }
        }
        return null;
    }

    private static i e(C0068h c0068h, b bVar, c cVar, c cVar2) {
        if (c0068h.b() >= 1 && c0068h.a() >= 1) {
            int b2 = ((c0068h.b() + c0068h.a()) + 1) / 2;
            cVar.c(1, c0068h.a);
            cVar2.c(1, c0068h.f7899b);
            for (int i4 = 0; i4 < b2; i4++) {
                i d3 = d(c0068h, bVar, cVar, cVar2, i4);
                if (d3 != null) {
                    return d3;
                }
                i a3 = a(c0068h, bVar, cVar, cVar2, i4);
                if (a3 != null) {
                    return a3;
                }
            }
        }
        return null;
    }
}
