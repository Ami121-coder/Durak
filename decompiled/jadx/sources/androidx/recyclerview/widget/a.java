package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a implements o.a {
    private d0.d a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f7804b;

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f7805c;

    /* renamed from: d, reason: collision with root package name */
    final InterfaceC0065a f7806d;

    /* renamed from: e, reason: collision with root package name */
    Runnable f7807e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f7808f;

    /* renamed from: g, reason: collision with root package name */
    final o f7809g;

    /* renamed from: h, reason: collision with root package name */
    private int f7810h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0065a {
        void a(int i4, int i5);

        void b(b bVar);

        void c(b bVar);

        void d(int i4, int i5);

        void e(int i4, int i5, Object obj);

        RecyclerView.b0 f(int i4);

        void g(int i4, int i5);

        void h(int i4, int i5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b {
        int a;

        /* renamed from: b, reason: collision with root package name */
        int f7811b;

        /* renamed from: c, reason: collision with root package name */
        Object f7812c;

        /* renamed from: d, reason: collision with root package name */
        int f7813d;

        b(int i4, int i5, int i6, Object obj) {
            this.a = i4;
            this.f7811b = i5;
            this.f7813d = i6;
            this.f7812c = obj;
        }

        String a() {
            int i4 = this.a;
            return i4 != 1 ? i4 != 2 ? i4 != 4 ? i4 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i4 = this.a;
            if (i4 != bVar.a) {
                return false;
            }
            if (i4 == 8 && Math.abs(this.f7813d - this.f7811b) == 1 && this.f7813d == bVar.f7811b && this.f7811b == bVar.f7813d) {
                return true;
            }
            if (this.f7813d != bVar.f7813d || this.f7811b != bVar.f7811b) {
                return false;
            }
            Object obj2 = this.f7812c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f7812c)) {
                    return false;
                }
            } else if (bVar.f7812c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.f7811b) * 31) + this.f7813d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f7811b + "c:" + this.f7813d + ",p:" + this.f7812c + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(InterfaceC0065a interfaceC0065a) {
        this(interfaceC0065a, false);
    }

    a(InterfaceC0065a interfaceC0065a, boolean z4) {
        this.a = new d0.e(30);
        this.f7804b = new ArrayList();
        this.f7805c = new ArrayList();
        this.f7810h = 0;
        this.f7806d = interfaceC0065a;
        this.f7808f = z4;
        this.f7809g = new o(this);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z4;
        char c2;
        int i4 = bVar.f7811b;
        int i5 = bVar.f7813d + i4;
        char c4 = 65535;
        int i6 = i4;
        int i7 = 0;
        while (i6 < i5) {
            if (this.f7806d.f(i6) != null || h(i6)) {
                if (c4 == 0) {
                    k(a(2, i4, i7, null));
                    z4 = true;
                } else {
                    z4 = false;
                }
                c2 = 1;
            } else {
                if (c4 == 1) {
                    v(a(2, i4, i7, null));
                    z4 = true;
                } else {
                    z4 = false;
                }
                c2 = 0;
            }
            if (z4) {
                i6 -= i7;
                i5 -= i7;
                i7 = 1;
            } else {
                i7++;
            }
            i6++;
            c4 = c2;
        }
        if (i7 != bVar.f7813d) {
            b(bVar);
            bVar = a(2, i4, i7, null);
        }
        if (c4 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i4 = bVar.f7811b;
        int i5 = bVar.f7813d + i4;
        int i6 = 0;
        boolean z4 = -1;
        int i7 = i4;
        while (i4 < i5) {
            if (this.f7806d.f(i4) != null || h(i4)) {
                if (!z4) {
                    k(a(4, i7, i6, bVar.f7812c));
                    i7 = i4;
                    i6 = 0;
                }
                z4 = true;
            } else {
                if (z4) {
                    v(a(4, i7, i6, bVar.f7812c));
                    i7 = i4;
                    i6 = 0;
                }
                z4 = false;
            }
            i6++;
            i4++;
        }
        if (i6 != bVar.f7813d) {
            Object obj = bVar.f7812c;
            b(bVar);
            bVar = a(4, i7, i6, obj);
        }
        if (z4) {
            v(bVar);
        } else {
            k(bVar);
        }
    }

    private boolean h(int i4) {
        int size = this.f7805c.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = (b) this.f7805c.get(i5);
            int i6 = bVar.a;
            if (i6 == 8) {
                if (n(bVar.f7813d, i5 + 1) == i4) {
                    return true;
                }
            } else if (i6 == 1) {
                int i7 = bVar.f7811b;
                int i8 = bVar.f7813d + i7;
                while (i7 < i8) {
                    if (n(i7, i5 + 1) == i4) {
                        return true;
                    }
                    i7++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i4;
        int i5 = bVar.a;
        if (i5 == 1 || i5 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int z4 = z(bVar.f7811b, i5);
        int i6 = bVar.f7811b;
        int i7 = bVar.a;
        if (i7 == 2) {
            i4 = 0;
        } else {
            if (i7 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i4 = 1;
        }
        int i8 = 1;
        for (int i9 = 1; i9 < bVar.f7813d; i9++) {
            int z5 = z(bVar.f7811b + (i4 * i9), bVar.a);
            int i10 = bVar.a;
            if (i10 == 2 ? z5 != z4 : !(i10 == 4 && z5 == z4 + 1)) {
                b a = a(i10, z4, i8, bVar.f7812c);
                l(a, i6);
                b(a);
                if (bVar.a == 4) {
                    i6 += i8;
                }
                i8 = 1;
                z4 = z5;
            } else {
                i8++;
            }
        }
        Object obj = bVar.f7812c;
        b(bVar);
        if (i8 > 0) {
            b a3 = a(bVar.a, z4, i8, obj);
            l(a3, i6);
            b(a3);
        }
    }

    private void v(b bVar) {
        this.f7805c.add(bVar);
        int i4 = bVar.a;
        if (i4 == 1) {
            this.f7806d.g(bVar.f7811b, bVar.f7813d);
            return;
        }
        if (i4 == 2) {
            this.f7806d.d(bVar.f7811b, bVar.f7813d);
            return;
        }
        if (i4 == 4) {
            this.f7806d.e(bVar.f7811b, bVar.f7813d, bVar.f7812c);
        } else {
            if (i4 == 8) {
                this.f7806d.a(bVar.f7811b, bVar.f7813d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i4, int i5) {
        int i6;
        int i7;
        for (int size = this.f7805c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f7805c.get(size);
            int i8 = bVar.a;
            if (i8 == 8) {
                int i9 = bVar.f7811b;
                int i10 = bVar.f7813d;
                if (i9 < i10) {
                    i7 = i9;
                    i6 = i10;
                } else {
                    i6 = i9;
                    i7 = i10;
                }
                if (i4 < i7 || i4 > i6) {
                    if (i4 < i9) {
                        if (i5 == 1) {
                            bVar.f7811b = i9 + 1;
                            bVar.f7813d = i10 + 1;
                        } else if (i5 == 2) {
                            bVar.f7811b = i9 - 1;
                            bVar.f7813d = i10 - 1;
                        }
                    }
                } else if (i7 == i9) {
                    if (i5 == 1) {
                        bVar.f7813d = i10 + 1;
                    } else if (i5 == 2) {
                        bVar.f7813d = i10 - 1;
                    }
                    i4++;
                } else {
                    if (i5 == 1) {
                        bVar.f7811b = i9 + 1;
                    } else if (i5 == 2) {
                        bVar.f7811b = i9 - 1;
                    }
                    i4--;
                }
            } else {
                int i11 = bVar.f7811b;
                if (i11 <= i4) {
                    if (i8 == 1) {
                        i4 -= bVar.f7813d;
                    } else if (i8 == 2) {
                        i4 += bVar.f7813d;
                    }
                } else if (i5 == 1) {
                    bVar.f7811b = i11 + 1;
                } else if (i5 == 2) {
                    bVar.f7811b = i11 - 1;
                }
            }
        }
        for (int size2 = this.f7805c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f7805c.get(size2);
            if (bVar2.a == 8) {
                int i12 = bVar2.f7813d;
                if (i12 == bVar2.f7811b || i12 < 0) {
                    this.f7805c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f7813d <= 0) {
                this.f7805c.remove(size2);
                b(bVar2);
            }
        }
        return i4;
    }

    @Override // androidx.recyclerview.widget.o.a
    public b a(int i4, int i5, int i6, Object obj) {
        b bVar = (b) this.a.b();
        if (bVar == null) {
            return new b(i4, i5, i6, obj);
        }
        bVar.a = i4;
        bVar.f7811b = i5;
        bVar.f7813d = i6;
        bVar.f7812c = obj;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.o.a
    public void b(b bVar) {
        if (this.f7808f) {
            return;
        }
        bVar.f7812c = null;
        this.a.a(bVar);
    }

    public int e(int i4) {
        int size = this.f7804b.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = (b) this.f7804b.get(i5);
            int i6 = bVar.a;
            if (i6 != 1) {
                if (i6 == 2) {
                    int i7 = bVar.f7811b;
                    if (i7 <= i4) {
                        int i8 = bVar.f7813d;
                        if (i7 + i8 > i4) {
                            return -1;
                        }
                        i4 -= i8;
                    } else {
                        continue;
                    }
                } else if (i6 == 8) {
                    int i9 = bVar.f7811b;
                    if (i9 == i4) {
                        i4 = bVar.f7813d;
                    } else {
                        if (i9 < i4) {
                            i4--;
                        }
                        if (bVar.f7813d <= i4) {
                            i4++;
                        }
                    }
                }
            } else if (bVar.f7811b <= i4) {
                i4 += bVar.f7813d;
            }
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        int size = this.f7805c.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f7806d.c((b) this.f7805c.get(i4));
        }
        x(this.f7805c);
        this.f7810h = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        i();
        int size = this.f7804b.size();
        for (int i4 = 0; i4 < size; i4++) {
            b bVar = (b) this.f7804b.get(i4);
            int i5 = bVar.a;
            if (i5 == 1) {
                this.f7806d.c(bVar);
                this.f7806d.g(bVar.f7811b, bVar.f7813d);
            } else if (i5 == 2) {
                this.f7806d.c(bVar);
                this.f7806d.h(bVar.f7811b, bVar.f7813d);
            } else if (i5 == 4) {
                this.f7806d.c(bVar);
                this.f7806d.e(bVar.f7811b, bVar.f7813d, bVar.f7812c);
            } else if (i5 == 8) {
                this.f7806d.c(bVar);
                this.f7806d.a(bVar.f7811b, bVar.f7813d);
            }
            Runnable runnable = this.f7807e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f7804b);
        this.f7810h = 0;
    }

    void l(b bVar, int i4) {
        this.f7806d.b(bVar);
        int i5 = bVar.a;
        if (i5 == 2) {
            this.f7806d.h(i4, bVar.f7813d);
        } else {
            if (i5 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f7806d.e(i4, bVar.f7813d, bVar.f7812c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(int i4) {
        return n(i4, 0);
    }

    int n(int i4, int i5) {
        int size = this.f7805c.size();
        while (i5 < size) {
            b bVar = (b) this.f7805c.get(i5);
            int i6 = bVar.a;
            if (i6 == 8) {
                int i7 = bVar.f7811b;
                if (i7 == i4) {
                    i4 = bVar.f7813d;
                } else {
                    if (i7 < i4) {
                        i4--;
                    }
                    if (bVar.f7813d <= i4) {
                        i4++;
                    }
                }
            } else {
                int i8 = bVar.f7811b;
                if (i8 > i4) {
                    continue;
                } else if (i6 == 2) {
                    int i9 = bVar.f7813d;
                    if (i4 < i8 + i9) {
                        return -1;
                    }
                    i4 -= i9;
                } else if (i6 == 1) {
                    i4 += bVar.f7813d;
                }
            }
            i5++;
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o(int i4) {
        return (i4 & this.f7810h) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f7804b.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return (this.f7805c.isEmpty() || this.f7804b.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(int i4, int i5, Object obj) {
        if (i5 < 1) {
            return false;
        }
        this.f7804b.add(a(4, i4, i5, obj));
        this.f7810h |= 4;
        return this.f7804b.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s(int i4, int i5) {
        if (i5 < 1) {
            return false;
        }
        this.f7804b.add(a(1, i4, i5, null));
        this.f7810h |= 1;
        return this.f7804b.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean t(int i4, int i5, int i6) {
        if (i4 == i5) {
            return false;
        }
        if (i6 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f7804b.add(a(8, i4, i5, null));
        this.f7810h |= 8;
        return this.f7804b.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean u(int i4, int i5) {
        if (i5 < 1) {
            return false;
        }
        this.f7804b.add(a(2, i4, i5, null));
        this.f7810h |= 2;
        return this.f7804b.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f7809g.b(this.f7804b);
        int size = this.f7804b.size();
        for (int i4 = 0; i4 < size; i4++) {
            b bVar = (b) this.f7804b.get(i4);
            int i5 = bVar.a;
            if (i5 == 1) {
                c(bVar);
            } else if (i5 == 2) {
                f(bVar);
            } else if (i5 == 4) {
                g(bVar);
            } else if (i5 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f7807e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f7804b.clear();
    }

    void x(List list) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            b((b) list.get(i4));
        }
        list.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y() {
        x(this.f7804b);
        x(this.f7805c);
        this.f7810h = 0;
    }
}
