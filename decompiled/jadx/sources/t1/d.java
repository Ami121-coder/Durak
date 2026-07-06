package t1;

import java.util.Arrays;

/* loaded from: classes.dex */
final class d {

    /* renamed from: c, reason: collision with root package name */
    private boolean f13657c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13658d;

    /* renamed from: f, reason: collision with root package name */
    private int f13660f;
    private a a = new a();

    /* renamed from: b, reason: collision with root package name */
    private a f13656b = new a();

    /* renamed from: e, reason: collision with root package name */
    private long f13659e = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        private long a;

        /* renamed from: b, reason: collision with root package name */
        private long f13661b;

        /* renamed from: c, reason: collision with root package name */
        private long f13662c;

        /* renamed from: d, reason: collision with root package name */
        private long f13663d;

        /* renamed from: e, reason: collision with root package name */
        private long f13664e;

        /* renamed from: f, reason: collision with root package name */
        private long f13665f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean[] f13666g = new boolean[15];

        /* renamed from: h, reason: collision with root package name */
        private int f13667h;

        private static int c(long j2) {
            return (int) (j2 % 15);
        }

        public long a() {
            long j2 = this.f13664e;
            if (j2 == 0) {
                return 0L;
            }
            return this.f13665f / j2;
        }

        public long b() {
            return this.f13665f;
        }

        public boolean d() {
            long j2 = this.f13663d;
            if (j2 == 0) {
                return false;
            }
            return this.f13666g[c(j2 - 1)];
        }

        public boolean e() {
            return this.f13663d > 15 && this.f13667h == 0;
        }

        public void f(long j2) {
            long j4 = this.f13663d;
            if (j4 == 0) {
                this.a = j2;
            } else if (j4 == 1) {
                long j5 = j2 - this.a;
                this.f13661b = j5;
                this.f13665f = j5;
                this.f13664e = 1L;
            } else {
                long j6 = j2 - this.f13662c;
                int c2 = c(j4);
                if (Math.abs(j6 - this.f13661b) <= 1000000) {
                    this.f13664e++;
                    this.f13665f += j6;
                    boolean[] zArr = this.f13666g;
                    if (zArr[c2]) {
                        zArr[c2] = false;
                        this.f13667h--;
                    }
                } else {
                    boolean[] zArr2 = this.f13666g;
                    if (!zArr2[c2]) {
                        zArr2[c2] = true;
                        this.f13667h++;
                    }
                }
            }
            this.f13663d++;
            this.f13662c = j2;
        }

        public void g() {
            this.f13663d = 0L;
            this.f13664e = 0L;
            this.f13665f = 0L;
            this.f13667h = 0;
            Arrays.fill(this.f13666g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f13660f;
    }

    public long d() {
        if (e()) {
            return this.a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.a.e();
    }

    public void f(long j2) {
        this.a.f(j2);
        if (this.a.e() && !this.f13658d) {
            this.f13657c = false;
        } else if (this.f13659e != -9223372036854775807L) {
            if (!this.f13657c || this.f13656b.d()) {
                this.f13656b.g();
                this.f13656b.f(this.f13659e);
            }
            this.f13657c = true;
            this.f13656b.f(j2);
        }
        if (this.f13657c && this.f13656b.e()) {
            a aVar = this.a;
            this.a = this.f13656b;
            this.f13656b = aVar;
            this.f13657c = false;
            this.f13658d = false;
        }
        this.f13659e = j2;
        this.f13660f = this.a.e() ? 0 : this.f13660f + 1;
    }

    public void g() {
        this.a.g();
        this.f13656b.g();
        this.f13657c = false;
        this.f13659e = -9223372036854775807L;
        this.f13660f = 0;
    }
}
