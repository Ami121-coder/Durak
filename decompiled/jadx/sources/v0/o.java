package v0;

import android.util.SparseBooleanArray;
import y0.n0;

/* loaded from: classes.dex */
public final class o {
    private final SparseBooleanArray a;

    /* loaded from: classes.dex */
    public static final class b {
        private final SparseBooleanArray a = new SparseBooleanArray();

        /* renamed from: b, reason: collision with root package name */
        private boolean f13967b;

        public b a(int i4) {
            y0.a.g(!this.f13967b);
            this.a.append(i4, true);
            return this;
        }

        public b b(o oVar) {
            for (int i4 = 0; i4 < oVar.c(); i4++) {
                a(oVar.b(i4));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i4 : iArr) {
                a(i4);
            }
            return this;
        }

        public b d(int i4, boolean z4) {
            return z4 ? a(i4) : this;
        }

        public o e() {
            y0.a.g(!this.f13967b);
            this.f13967b = true;
            return new o(this.a);
        }
    }

    private o(SparseBooleanArray sparseBooleanArray) {
        this.a = sparseBooleanArray;
    }

    public boolean a(int i4) {
        return this.a.get(i4);
    }

    public int b(int i4) {
        y0.a.c(i4, 0, c());
        return this.a.keyAt(i4);
    }

    public int c() {
        return this.a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (n0.a >= 24) {
            return this.a.equals(oVar.a);
        }
        if (c() != oVar.c()) {
            return false;
        }
        for (int i4 = 0; i4 < c(); i4++) {
            if (b(i4) != oVar.b(i4)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (n0.a >= 24) {
            return this.a.hashCode();
        }
        int c2 = c();
        for (int i4 = 0; i4 < c(); i4++) {
            c2 = (c2 * 31) + b(i4);
        }
        return c2;
    }
}
