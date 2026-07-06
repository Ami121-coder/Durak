package y0;

/* loaded from: classes.dex */
public final class g0 {
    private long a;

    /* renamed from: b, reason: collision with root package name */
    private long f14588b;

    /* renamed from: c, reason: collision with root package name */
    private long f14589c;

    /* renamed from: d, reason: collision with root package name */
    private final ThreadLocal f14590d = new ThreadLocal();

    public g0(long j2) {
        i(j2);
    }

    public static long h(long j2) {
        return (j2 * 1000000) / 90000;
    }

    public static long j(long j2) {
        return (j2 * 90000) / 1000000;
    }

    public synchronized long a(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!g()) {
                long j4 = this.a;
                if (j4 == 9223372036854775806L) {
                    j4 = ((Long) a.e((Long) this.f14590d.get())).longValue();
                }
                this.f14588b = j4 - j2;
                notifyAll();
            }
            this.f14589c = j2;
            return j2 + this.f14588b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long b(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j4 = this.f14589c;
            if (j4 != -9223372036854775807L) {
                long j5 = j(j4);
                long j6 = (4294967296L + j5) / 8589934592L;
                long j7 = ((j6 - 1) * 8589934592L) + j2;
                j2 += j6 * 8589934592L;
                if (Math.abs(j7 - j5) < Math.abs(j2 - j5)) {
                    j2 = j7;
                }
            }
            return a(h(j2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long c(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j4 = this.f14589c;
        if (j4 != -9223372036854775807L) {
            long j5 = j(j4);
            long j6 = j5 / 8589934592L;
            Long.signum(j6);
            long j7 = (j6 * 8589934592L) + j2;
            j2 += (j6 + 1) * 8589934592L;
            if (j7 >= j5) {
                j2 = j7;
            }
        }
        return a(h(j2));
    }

    public synchronized long d() {
        long j2;
        j2 = this.a;
        if (j2 == Long.MAX_VALUE || j2 == 9223372036854775806L) {
            j2 = -9223372036854775807L;
        }
        return j2;
    }

    public synchronized long e() {
        long j2;
        try {
            j2 = this.f14589c;
        } catch (Throwable th) {
            throw th;
        }
        return j2 != -9223372036854775807L ? j2 + this.f14588b : d();
    }

    public synchronized long f() {
        return this.f14588b;
    }

    public synchronized boolean g() {
        return this.f14588b != -9223372036854775807L;
    }

    public synchronized void i(long j2) {
        this.a = j2;
        this.f14588b = j2 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f14589c = -9223372036854775807L;
    }
}
