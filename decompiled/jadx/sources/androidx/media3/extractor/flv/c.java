package androidx.media3.extractor.flv;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import v1.n;
import y0.b0;

/* loaded from: classes.dex */
final class c extends TagPayloadReader {

    /* renamed from: b, reason: collision with root package name */
    private long f7476b;

    /* renamed from: c, reason: collision with root package name */
    private long[] f7477c;

    /* renamed from: d, reason: collision with root package name */
    private long[] f7478d;

    public c() {
        super(new n());
        this.f7476b = -9223372036854775807L;
        this.f7477c = new long[0];
        this.f7478d = new long[0];
    }

    private static Boolean g(b0 b0Var) {
        return Boolean.valueOf(b0Var.H() == 1);
    }

    private static Object h(b0 b0Var, int i4) {
        if (i4 == 0) {
            return j(b0Var);
        }
        if (i4 == 1) {
            return g(b0Var);
        }
        if (i4 == 2) {
            return n(b0Var);
        }
        if (i4 == 3) {
            return l(b0Var);
        }
        if (i4 == 8) {
            return k(b0Var);
        }
        if (i4 == 10) {
            return m(b0Var);
        }
        if (i4 != 11) {
            return null;
        }
        return i(b0Var);
    }

    private static Date i(b0 b0Var) {
        Date date = new Date((long) j(b0Var).doubleValue());
        b0Var.V(2);
        return date;
    }

    private static Double j(b0 b0Var) {
        return Double.valueOf(Double.longBitsToDouble(b0Var.A()));
    }

    private static HashMap k(b0 b0Var) {
        int L = b0Var.L();
        HashMap hashMap = new HashMap(L);
        for (int i4 = 0; i4 < L; i4++) {
            String n4 = n(b0Var);
            Object h4 = h(b0Var, o(b0Var));
            if (h4 != null) {
                hashMap.put(n4, h4);
            }
        }
        return hashMap;
    }

    private static HashMap l(b0 b0Var) {
        HashMap hashMap = new HashMap();
        while (true) {
            String n4 = n(b0Var);
            int o2 = o(b0Var);
            if (o2 == 9) {
                return hashMap;
            }
            Object h4 = h(b0Var, o2);
            if (h4 != null) {
                hashMap.put(n4, h4);
            }
        }
    }

    private static ArrayList m(b0 b0Var) {
        int L = b0Var.L();
        ArrayList arrayList = new ArrayList(L);
        for (int i4 = 0; i4 < L; i4++) {
            Object h4 = h(b0Var, o(b0Var));
            if (h4 != null) {
                arrayList.add(h4);
            }
        }
        return arrayList;
    }

    private static String n(b0 b0Var) {
        int N = b0Var.N();
        int f4 = b0Var.f();
        b0Var.V(N);
        return new String(b0Var.e(), f4, N);
    }

    private static int o(b0 b0Var) {
        return b0Var.H();
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(b0 b0Var) {
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(b0 b0Var, long j2) {
        if (o(b0Var) != 2 || !"onMetaData".equals(n(b0Var)) || b0Var.a() == 0 || o(b0Var) != 8) {
            return false;
        }
        HashMap k4 = k(b0Var);
        Object obj = k4.get("duration");
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.f7476b = (long) (doubleValue * 1000000.0d);
            }
        }
        Object obj2 = k4.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f7477c = new long[size];
                this.f7478d = new long[size];
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj5 = list.get(i4);
                    Object obj6 = list2.get(i4);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f7477c = new long[0];
                        this.f7478d = new long[0];
                        break;
                    }
                    this.f7477c[i4] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f7478d[i4] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f7476b;
    }

    public long[] e() {
        return this.f7478d;
    }

    public long[] f() {
        return this.f7477c;
    }
}
