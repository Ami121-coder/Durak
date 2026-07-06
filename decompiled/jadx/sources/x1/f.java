package x1;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import y0.b0;

/* loaded from: classes.dex */
final class f implements a {
    public final ImmutableList a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14498b;

    private f(int i4, ImmutableList immutableList) {
        this.f14498b = i4;
        this.a = immutableList;
    }

    private static a a(int i4, int i5, b0 b0Var) {
        switch (i4) {
            case 1718776947:
                return g.d(i5, b0Var);
            case 1751742049:
                return c.b(b0Var);
            case 1752331379:
                return d.c(b0Var);
            case 1852994675:
                return h.a(b0Var);
            default:
                return null;
        }
    }

    public static f c(int i4, b0 b0Var) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int g4 = b0Var.g();
        int i5 = -2;
        while (b0Var.a() > 8) {
            int u2 = b0Var.u();
            int f4 = b0Var.f() + b0Var.u();
            b0Var.T(f4);
            a c2 = u2 == 1414744396 ? c(b0Var.u(), b0Var) : a(u2, i5, b0Var);
            if (c2 != null) {
                if (c2.getType() == 1752331379) {
                    i5 = ((d) c2).b();
                }
                builder.add(c2);
            }
            b0Var.U(f4);
            b0Var.T(g4);
        }
        return new f(i4, builder.build());
    }

    public a b(Class cls) {
        UnmodifiableIterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.getClass() == cls) {
                return aVar;
            }
        }
        return null;
    }

    @Override // x1.a
    public int getType() {
        return this.f14498b;
    }
}
