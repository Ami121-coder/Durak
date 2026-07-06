package e1;

import androidx.media3.exoplayer.source.r;
import e1.c;
import v0.b0;

/* loaded from: classes.dex */
final class o1$a {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private int f8967b;

    /* renamed from: c, reason: collision with root package name */
    private long f8968c;

    /* renamed from: d, reason: collision with root package name */
    private r.b f8969d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8970e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8971f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ o1 f8972g;

    public o1$a(o1 o1Var, String str, int i4, r.b bVar) {
        this.f8972g = o1Var;
        this.a = str;
        this.f8967b = i4;
        this.f8968c = bVar == null ? -1L : bVar.f7060d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        this.f8969d = bVar;
    }

    private int l(b0 b0Var, b0 b0Var2, int i4) {
        if (i4 >= b0Var.p()) {
            if (i4 < b0Var2.p()) {
                return i4;
            }
            return -1;
        }
        b0Var.n(i4, o1.j(this.f8972g));
        for (int i5 = o1.j(this.f8972g).f13838n; i5 <= o1.j(this.f8972g).f13839o; i5++) {
            int b2 = b0Var2.b(b0Var.m(i5));
            if (b2 != -1) {
                return b0Var2.f(b2, o1.k(this.f8972g)).f13811c;
            }
        }
        return -1;
    }

    public boolean i(int i4, r.b bVar) {
        if (bVar == null) {
            return i4 == this.f8967b;
        }
        r.b bVar2 = this.f8969d;
        return bVar2 == null ? !bVar.b() && bVar.f7060d == this.f8968c : bVar.f7060d == bVar2.f7060d && bVar.f7058b == bVar2.f7058b && bVar.f7059c == bVar2.f7059c;
    }

    public boolean j(c.a aVar) {
        r.b bVar = aVar.f8945d;
        if (bVar == null) {
            return this.f8967b != aVar.f8944c;
        }
        long j2 = this.f8968c;
        if (j2 == -1) {
            return false;
        }
        if (bVar.f7060d > j2) {
            return true;
        }
        if (this.f8969d == null) {
            return false;
        }
        int b2 = aVar.f8943b.b(bVar.a);
        int b5 = aVar.f8943b.b(this.f8969d.a);
        r.b bVar2 = aVar.f8945d;
        if (bVar2.f7060d < this.f8969d.f7060d || b2 < b5) {
            return false;
        }
        if (b2 > b5) {
            return true;
        }
        if (!bVar2.b()) {
            int i4 = aVar.f8945d.f7061e;
            return i4 == -1 || i4 > this.f8969d.f7058b;
        }
        r.b bVar3 = aVar.f8945d;
        int i5 = bVar3.f7058b;
        int i6 = bVar3.f7059c;
        r.b bVar4 = this.f8969d;
        int i7 = bVar4.f7058b;
        if (i5 <= i7) {
            return i5 == i7 && i6 > bVar4.f7059c;
        }
        return true;
    }

    public void k(int i4, r.b bVar) {
        if (this.f8968c != -1 || i4 != this.f8967b || bVar == null || bVar.f7060d < o1.i(this.f8972g)) {
            return;
        }
        this.f8968c = bVar.f7060d;
    }

    public boolean m(b0 b0Var, b0 b0Var2) {
        int l4 = l(b0Var, b0Var2, this.f8967b);
        this.f8967b = l4;
        if (l4 == -1) {
            return false;
        }
        r.b bVar = this.f8969d;
        return bVar == null || b0Var2.b(bVar.a) != -1;
    }
}
