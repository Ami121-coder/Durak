package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class w {
    final androidx.collection.h a = new androidx.collection.h();

    /* renamed from: b, reason: collision with root package name */
    final androidx.collection.f f7963b = new androidx.collection.f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d, reason: collision with root package name */
        static d0.d f7964d = new d0.e(20);
        int a;

        /* renamed from: b, reason: collision with root package name */
        RecyclerView.l.b f7965b;

        /* renamed from: c, reason: collision with root package name */
        RecyclerView.l.b f7966c;

        private a() {
        }

        static void a() {
            do {
            } while (f7964d.b() != null);
        }

        static a b() {
            a aVar = (a) f7964d.b();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.a = 0;
            aVar.f7965b = null;
            aVar.f7966c = null;
            f7964d.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(RecyclerView.b0 b0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void b(RecyclerView.b0 b0Var);

        void c(RecyclerView.b0 b0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void d(RecyclerView.b0 b0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);
    }

    private RecyclerView.l.b l(RecyclerView.b0 b0Var, int i4) {
        a aVar;
        RecyclerView.l.b bVar;
        int f4 = this.a.f(b0Var);
        if (f4 >= 0 && (aVar = (a) this.a.o(f4)) != null) {
            int i5 = aVar.a;
            if ((i5 & i4) != 0) {
                int i6 = (~i4) & i5;
                aVar.a = i6;
                if (i4 == 4) {
                    bVar = aVar.f7965b;
                } else {
                    if (i4 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f7966c;
                }
                if ((i6 & 12) == 0) {
                    this.a.l(f4);
                    a.c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.b0 b0Var, RecyclerView.l.b bVar) {
        a aVar = (a) this.a.get(b0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(b0Var, aVar);
        }
        aVar.a |= 2;
        aVar.f7965b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(RecyclerView.b0 b0Var) {
        a aVar = (a) this.a.get(b0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(b0Var, aVar);
        }
        aVar.a |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(long j2, RecyclerView.b0 b0Var) {
        this.f7963b.j(j2, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(RecyclerView.b0 b0Var, RecyclerView.l.b bVar) {
        a aVar = (a) this.a.get(b0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(b0Var, aVar);
        }
        aVar.f7966c = bVar;
        aVar.a |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(RecyclerView.b0 b0Var, RecyclerView.l.b bVar) {
        a aVar = (a) this.a.get(b0Var);
        if (aVar == null) {
            aVar = a.b();
            this.a.put(b0Var, aVar);
        }
        aVar.f7965b = bVar;
        aVar.a |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.a.clear();
        this.f7963b.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.b0 g(long j2) {
        return (RecyclerView.b0) this.f7963b.f(j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(RecyclerView.b0 b0Var) {
        a aVar = (a) this.a.get(b0Var);
        return (aVar == null || (aVar.a & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(RecyclerView.b0 b0Var) {
        a aVar = (a) this.a.get(b0Var);
        return (aVar == null || (aVar.a & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        a.a();
    }

    public void k(RecyclerView.b0 b0Var) {
        p(b0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.l.b m(RecyclerView.b0 b0Var) {
        return l(b0Var, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.l.b n(RecyclerView.b0 b0Var) {
        return l(b0Var, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(b bVar) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView.b0 b0Var = (RecyclerView.b0) this.a.i(size);
            a aVar = (a) this.a.l(size);
            int i4 = aVar.a;
            if ((i4 & 3) == 3) {
                bVar.b(b0Var);
            } else if ((i4 & 1) != 0) {
                RecyclerView.l.b bVar2 = aVar.f7965b;
                if (bVar2 == null) {
                    bVar.b(b0Var);
                } else {
                    bVar.c(b0Var, bVar2, aVar.f7966c);
                }
            } else if ((i4 & 14) == 14) {
                bVar.a(b0Var, aVar.f7965b, aVar.f7966c);
            } else if ((i4 & 12) == 12) {
                bVar.d(b0Var, aVar.f7965b, aVar.f7966c);
            } else if ((i4 & 4) != 0) {
                bVar.c(b0Var, aVar.f7965b, null);
            } else if ((i4 & 8) != 0) {
                bVar.a(b0Var, aVar.f7965b, aVar.f7966c);
            }
            a.c(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(RecyclerView.b0 b0Var) {
        a aVar = (a) this.a.get(b0Var);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(RecyclerView.b0 b0Var) {
        int m4 = this.f7963b.m() - 1;
        while (true) {
            if (m4 < 0) {
                break;
            }
            if (b0Var == this.f7963b.n(m4)) {
                this.f7963b.l(m4);
                break;
            }
            m4--;
        }
        a aVar = (a) this.a.remove(b0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
