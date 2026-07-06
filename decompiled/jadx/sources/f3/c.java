package f3;

import j3.e;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class c implements e, j3.d {

    /* renamed from: j, reason: collision with root package name */
    static final TreeMap f9038j = new TreeMap();

    /* renamed from: b, reason: collision with root package name */
    private volatile String f9039b;

    /* renamed from: c, reason: collision with root package name */
    final long[] f9040c;

    /* renamed from: d, reason: collision with root package name */
    final double[] f9041d;

    /* renamed from: e, reason: collision with root package name */
    final String[] f9042e;

    /* renamed from: f, reason: collision with root package name */
    final byte[][] f9043f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f9044g;

    /* renamed from: h, reason: collision with root package name */
    final int f9045h;

    /* renamed from: i, reason: collision with root package name */
    int f9046i;

    private c(int i4) {
        this.f9045h = i4;
        int i5 = i4 + 1;
        this.f9044g = new int[i5];
        this.f9040c = new long[i5];
        this.f9041d = new double[i5];
        this.f9042e = new String[i5];
        this.f9043f = new byte[i5];
    }

    public static c c(String str, int i4) {
        TreeMap treeMap = f9038j;
        synchronized (treeMap) {
            try {
                Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i4));
                if (ceilingEntry == null) {
                    c cVar = new c(i4);
                    cVar.e(str, i4);
                    return cVar;
                }
                treeMap.remove(ceilingEntry.getKey());
                c cVar2 = (c) ceilingEntry.getValue();
                cVar2.e(str, i4);
                return cVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void f() {
        TreeMap treeMap = f9038j;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i4 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i4;
        }
    }

    @Override // j3.d
    public void F(int i4, String str) {
        this.f9044g[i4] = 4;
        this.f9042e[i4] = str;
    }

    @Override // j3.d
    public void M(int i4, long j2) {
        this.f9044g[i4] = 2;
        this.f9040c[i4] = j2;
    }

    @Override // j3.d
    public void N(int i4, byte[] bArr) {
        this.f9044g[i4] = 5;
        this.f9043f[i4] = bArr;
    }

    @Override // j3.d
    public void T(int i4) {
        this.f9044g[i4] = 1;
    }

    @Override // j3.e
    public void a(j3.d dVar) {
        for (int i4 = 1; i4 <= this.f9046i; i4++) {
            int i5 = this.f9044g[i4];
            if (i5 == 1) {
                dVar.T(i4);
            } else if (i5 == 2) {
                dVar.M(i4, this.f9040c[i4]);
            } else if (i5 == 3) {
                dVar.l(i4, this.f9041d[i4]);
            } else if (i5 == 4) {
                dVar.F(i4, this.f9042e[i4]);
            } else if (i5 == 5) {
                dVar.N(i4, this.f9043f[i4]);
            }
        }
    }

    @Override // j3.e
    public String b() {
        return this.f9039b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    void e(String str, int i4) {
        this.f9039b = str;
        this.f9046i = i4;
    }

    @Override // j3.d
    public void l(int i4, double d3) {
        this.f9044g[i4] = 3;
        this.f9041d[i4] = d3;
    }

    public void release() {
        TreeMap treeMap = f9038j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f9045h), this);
            f();
        }
    }
}
