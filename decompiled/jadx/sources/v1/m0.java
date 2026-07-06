package v1;

/* loaded from: classes.dex */
public interface m0 {

    /* loaded from: classes.dex */
    public static final class a {
        public final n0 a;

        /* renamed from: b, reason: collision with root package name */
        public final n0 f14241b;

        public a(n0 n0Var) {
            this(n0Var, n0Var);
        }

        public a(n0 n0Var, n0 n0Var2) {
            this.a = (n0) y0.a.e(n0Var);
            this.f14241b = (n0) y0.a.e(n0Var2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.f14241b.equals(aVar.f14241b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.f14241b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            if (this.a.equals(this.f14241b)) {
                str = "";
            } else {
                str = ", " + this.f14241b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class b implements m0 {
        private final long a;

        /* renamed from: b, reason: collision with root package name */
        private final a f14242b;

        public b(long j2) {
            this(j2, 0L);
        }

        public b(long j2, long j4) {
            this.a = j2;
            this.f14242b = new a(j4 == 0 ? n0.f14243c : new n0(0L, j4));
        }

        @Override // v1.m0
        public a d(long j2) {
            return this.f14242b;
        }

        @Override // v1.m0
        public boolean h() {
            return false;
        }

        @Override // v1.m0
        public long k() {
            return this.a;
        }
    }

    a d(long j2);

    boolean h();

    long k();
}
