package v0;

import v0.b0;

/* loaded from: classes.dex */
public abstract class f implements w {
    protected final b0.c a = new b0.c();

    private int B() {
        int u2 = u();
        if (u2 == 1) {
            return 0;
        }
        return u2;
    }

    public final int A() {
        b0 j2 = j();
        if (j2.q()) {
            return -1;
        }
        return j2.l(t(), B(), v());
    }

    @Override // v0.w
    public final boolean f() {
        return z() != -1;
    }

    @Override // v0.w
    public final boolean h() {
        b0 j2 = j();
        return !j2.q() && j2.n(t(), this.a).f13833i;
    }

    @Override // v0.w
    public final boolean isPlaying() {
        return s() == 3 && l() && i() == 0;
    }

    @Override // v0.w
    public final boolean n() {
        return A() != -1;
    }

    @Override // v0.w
    public final boolean q() {
        b0 j2 = j();
        return !j2.q() && j2.n(t(), this.a).f13832h;
    }

    @Override // v0.w
    public final boolean x() {
        b0 j2 = j();
        return !j2.q() && j2.n(t(), this.a).f();
    }

    public final long y() {
        b0 j2 = j();
        if (j2.q()) {
            return -9223372036854775807L;
        }
        return j2.n(t(), this.a).d();
    }

    public final int z() {
        b0 j2 = j();
        if (j2.q()) {
            return -1;
        }
        return j2.e(t(), B(), v());
    }
}
