package z3;

import androidx.appcompat.app.b0;
import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: s, reason: collision with root package name */
    private static final String f15024s = androidx.work.k.f("WorkSpec");

    /* renamed from: t, reason: collision with root package name */
    public static final o.a f15025t = new a();
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public WorkInfo$State f15026b;

    /* renamed from: c, reason: collision with root package name */
    public String f15027c;

    /* renamed from: d, reason: collision with root package name */
    public String f15028d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.work.d f15029e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.work.d f15030f;

    /* renamed from: g, reason: collision with root package name */
    public long f15031g;

    /* renamed from: h, reason: collision with root package name */
    public long f15032h;

    /* renamed from: i, reason: collision with root package name */
    public long f15033i;

    /* renamed from: j, reason: collision with root package name */
    public androidx.work.b f15034j;

    /* renamed from: k, reason: collision with root package name */
    public int f15035k;

    /* renamed from: l, reason: collision with root package name */
    public BackoffPolicy f15036l;

    /* renamed from: m, reason: collision with root package name */
    public long f15037m;

    /* renamed from: n, reason: collision with root package name */
    public long f15038n;

    /* renamed from: o, reason: collision with root package name */
    public long f15039o;

    /* renamed from: p, reason: collision with root package name */
    public long f15040p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f15041q;

    /* renamed from: r, reason: collision with root package name */
    public OutOfQuotaPolicy f15042r;

    /* loaded from: classes.dex */
    class a implements o.a {
        a() {
        }

        @Override // o.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List apply(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            b0.a(it.next());
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public String a;

        /* renamed from: b, reason: collision with root package name */
        public WorkInfo$State f15043b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f15043b != bVar.f15043b) {
                return false;
            }
            return this.a.equals(bVar.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.f15043b.hashCode();
        }
    }

    public p(String str, String str2) {
        this.f15026b = WorkInfo$State.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.f8541c;
        this.f15029e = dVar;
        this.f15030f = dVar;
        this.f15034j = androidx.work.b.f8524i;
        this.f15036l = BackoffPolicy.EXPONENTIAL;
        this.f15037m = 30000L;
        this.f15040p = -1L;
        this.f15042r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = str;
        this.f15027c = str2;
    }

    public p(p pVar) {
        this.f15026b = WorkInfo$State.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.f8541c;
        this.f15029e = dVar;
        this.f15030f = dVar;
        this.f15034j = androidx.work.b.f8524i;
        this.f15036l = BackoffPolicy.EXPONENTIAL;
        this.f15037m = 30000L;
        this.f15040p = -1L;
        this.f15042r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = pVar.a;
        this.f15027c = pVar.f15027c;
        this.f15026b = pVar.f15026b;
        this.f15028d = pVar.f15028d;
        this.f15029e = new androidx.work.d(pVar.f15029e);
        this.f15030f = new androidx.work.d(pVar.f15030f);
        this.f15031g = pVar.f15031g;
        this.f15032h = pVar.f15032h;
        this.f15033i = pVar.f15033i;
        this.f15034j = new androidx.work.b(pVar.f15034j);
        this.f15035k = pVar.f15035k;
        this.f15036l = pVar.f15036l;
        this.f15037m = pVar.f15037m;
        this.f15038n = pVar.f15038n;
        this.f15039o = pVar.f15039o;
        this.f15040p = pVar.f15040p;
        this.f15041q = pVar.f15041q;
        this.f15042r = pVar.f15042r;
    }

    public long a() {
        if (c()) {
            return this.f15038n + Math.min(18000000L, this.f15036l == BackoffPolicy.LINEAR ? this.f15037m * this.f15035k : Math.scalb((float) this.f15037m, this.f15035k - 1));
        }
        if (!d()) {
            long j2 = this.f15038n;
            if (j2 == 0) {
                j2 = System.currentTimeMillis();
            }
            return j2 + this.f15031g;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = this.f15038n;
        long j5 = j4 == 0 ? currentTimeMillis + this.f15031g : j4;
        long j6 = this.f15033i;
        long j7 = this.f15032h;
        if (j6 != j7) {
            return j5 + j7 + (j4 == 0 ? j6 * (-1) : 0L);
        }
        return j5 + (j4 != 0 ? j7 : 0L);
    }

    public boolean b() {
        return !androidx.work.b.f8524i.equals(this.f15034j);
    }

    public boolean c() {
        return this.f15026b == WorkInfo$State.ENQUEUED && this.f15035k > 0;
    }

    public boolean d() {
        return this.f15032h != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f15031g != pVar.f15031g || this.f15032h != pVar.f15032h || this.f15033i != pVar.f15033i || this.f15035k != pVar.f15035k || this.f15037m != pVar.f15037m || this.f15038n != pVar.f15038n || this.f15039o != pVar.f15039o || this.f15040p != pVar.f15040p || this.f15041q != pVar.f15041q || !this.a.equals(pVar.a) || this.f15026b != pVar.f15026b || !this.f15027c.equals(pVar.f15027c)) {
            return false;
        }
        String str = this.f15028d;
        if (str == null ? pVar.f15028d == null : str.equals(pVar.f15028d)) {
            return this.f15029e.equals(pVar.f15029e) && this.f15030f.equals(pVar.f15030f) && this.f15034j.equals(pVar.f15034j) && this.f15036l == pVar.f15036l && this.f15042r == pVar.f15042r;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.a.hashCode() * 31) + this.f15026b.hashCode()) * 31) + this.f15027c.hashCode()) * 31;
        String str = this.f15028d;
        int hashCode2 = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f15029e.hashCode()) * 31) + this.f15030f.hashCode()) * 31;
        long j2 = this.f15031g;
        int i4 = (hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j4 = this.f15032h;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f15033i;
        int hashCode3 = (((((((i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f15034j.hashCode()) * 31) + this.f15035k) * 31) + this.f15036l.hashCode()) * 31;
        long j6 = this.f15037m;
        int i6 = (hashCode3 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f15038n;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.f15039o;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f15040p;
        return ((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f15041q ? 1 : 0)) * 31) + this.f15042r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.a + "}";
    }
}
