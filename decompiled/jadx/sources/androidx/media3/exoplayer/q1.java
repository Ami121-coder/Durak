package androidx.media3.exoplayer;

import com.google.common.base.Objects;

/* loaded from: classes.dex */
public final class q1 {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final float f6781b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6782c;

    /* loaded from: classes.dex */
    public static final class b {
        private long a;

        /* renamed from: b, reason: collision with root package name */
        private float f6783b;

        /* renamed from: c, reason: collision with root package name */
        private long f6784c;

        public b() {
            this.a = -9223372036854775807L;
            this.f6783b = -3.4028235E38f;
            this.f6784c = -9223372036854775807L;
        }

        private b(q1 q1Var) {
            this.a = q1Var.a;
            this.f6783b = q1Var.f6781b;
            this.f6784c = q1Var.f6782c;
        }

        public q1 d() {
            return new q1(this);
        }

        public b e(long j2) {
            y0.a.a(j2 >= 0 || j2 == -9223372036854775807L);
            this.f6784c = j2;
            return this;
        }

        public b f(long j2) {
            this.a = j2;
            return this;
        }

        public b g(float f4) {
            y0.a.a(f4 > 0.0f || f4 == -3.4028235E38f);
            this.f6783b = f4;
            return this;
        }
    }

    private q1(b bVar) {
        this.a = bVar.a;
        this.f6781b = bVar.f6783b;
        this.f6782c = bVar.f6784c;
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.a == q1Var.a && this.f6781b == q1Var.f6781b && this.f6782c == q1Var.f6782c;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.a), Float.valueOf(this.f6781b), Long.valueOf(this.f6782c)});
    }
}
