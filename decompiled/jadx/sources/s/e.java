package s;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class e {
    private s.b a;

    /* renamed from: b, reason: collision with root package name */
    private b f13461b;

    /* renamed from: c, reason: collision with root package name */
    private String f13462c;

    /* renamed from: d, reason: collision with root package name */
    private int f13463d = 0;

    /* renamed from: e, reason: collision with root package name */
    private String f13464e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f13465f = 0;

    /* renamed from: g, reason: collision with root package name */
    ArrayList f13466g = new ArrayList();

    /* loaded from: classes.dex */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.a, cVar2.a);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        h f13468b;

        /* renamed from: c, reason: collision with root package name */
        private final int f13469c;

        /* renamed from: d, reason: collision with root package name */
        private final int f13470d;

        /* renamed from: e, reason: collision with root package name */
        private final int f13471e;

        /* renamed from: f, reason: collision with root package name */
        float[] f13472f;

        /* renamed from: g, reason: collision with root package name */
        double[] f13473g;

        /* renamed from: h, reason: collision with root package name */
        float[] f13474h;

        /* renamed from: i, reason: collision with root package name */
        float[] f13475i;

        /* renamed from: j, reason: collision with root package name */
        float[] f13476j;

        /* renamed from: k, reason: collision with root package name */
        float[] f13477k;

        /* renamed from: l, reason: collision with root package name */
        int f13478l;

        /* renamed from: m, reason: collision with root package name */
        s.b f13479m;

        /* renamed from: n, reason: collision with root package name */
        double[] f13480n;

        /* renamed from: o, reason: collision with root package name */
        double[] f13481o;

        /* renamed from: p, reason: collision with root package name */
        float f13482p;

        b(int i4, String str, int i5, int i6) {
            h hVar = new h();
            this.f13468b = hVar;
            this.f13469c = 0;
            this.f13470d = 1;
            this.f13471e = 2;
            this.f13478l = i4;
            this.a = i5;
            hVar.g(i4, str);
            this.f13472f = new float[i6];
            this.f13473g = new double[i6];
            this.f13474h = new float[i6];
            this.f13475i = new float[i6];
            this.f13476j = new float[i6];
            this.f13477k = new float[i6];
        }

        public double a(float f4) {
            s.b bVar = this.f13479m;
            if (bVar != null) {
                double d3 = f4;
                bVar.g(d3, this.f13481o);
                this.f13479m.d(d3, this.f13480n);
            } else {
                double[] dArr = this.f13481o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d4 = f4;
            double e4 = this.f13468b.e(d4, this.f13480n[1]);
            double d5 = this.f13468b.d(d4, this.f13480n[1], this.f13481o[1]);
            double[] dArr2 = this.f13481o;
            return dArr2[0] + (e4 * dArr2[2]) + (d5 * this.f13480n[2]);
        }

        public double b(float f4) {
            s.b bVar = this.f13479m;
            if (bVar != null) {
                bVar.d(f4, this.f13480n);
            } else {
                double[] dArr = this.f13480n;
                dArr[0] = this.f13475i[0];
                dArr[1] = this.f13476j[0];
                dArr[2] = this.f13472f[0];
            }
            double[] dArr2 = this.f13480n;
            return dArr2[0] + (this.f13468b.e(f4, dArr2[1]) * this.f13480n[2]);
        }

        public void c(int i4, int i5, float f4, float f5, float f6, float f7) {
            this.f13473g[i4] = i5 / 100.0d;
            this.f13474h[i4] = f4;
            this.f13475i[i4] = f5;
            this.f13476j[i4] = f6;
            this.f13472f[i4] = f7;
        }

        public void d(float f4) {
            this.f13482p = f4;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f13473g.length, 3);
            float[] fArr = this.f13472f;
            this.f13480n = new double[fArr.length + 2];
            this.f13481o = new double[fArr.length + 2];
            if (this.f13473g[0] > 0.0d) {
                this.f13468b.a(0.0d, this.f13474h[0]);
            }
            double[] dArr2 = this.f13473g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f13468b.a(1.0d, this.f13474h[length]);
            }
            for (int i4 = 0; i4 < dArr.length; i4++) {
                double[] dArr3 = dArr[i4];
                dArr3[0] = this.f13475i[i4];
                dArr3[1] = this.f13476j[i4];
                dArr3[2] = this.f13472f[i4];
                this.f13468b.a(this.f13473g[i4], this.f13474h[i4]);
            }
            this.f13468b.f();
            double[] dArr4 = this.f13473g;
            if (dArr4.length > 1) {
                this.f13479m = s.b.a(0, dArr4, dArr);
            } else {
                this.f13479m = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        int a;

        /* renamed from: b, reason: collision with root package name */
        float f13483b;

        /* renamed from: c, reason: collision with root package name */
        float f13484c;

        /* renamed from: d, reason: collision with root package name */
        float f13485d;

        /* renamed from: e, reason: collision with root package name */
        float f13486e;

        c(int i4, float f4, float f5, float f6, float f7) {
            this.a = i4;
            this.f13483b = f7;
            this.f13484c = f5;
            this.f13485d = f4;
            this.f13486e = f6;
        }
    }

    public float a(float f4) {
        return (float) this.f13461b.b(f4);
    }

    public float b(float f4) {
        return (float) this.f13461b.a(f4);
    }

    protected void c(Object obj) {
    }

    public void d(int i4, int i5, String str, int i6, float f4, float f5, float f6, float f7) {
        this.f13466g.add(new c(i4, f4, f5, f6, f7));
        if (i6 != -1) {
            this.f13465f = i6;
        }
        this.f13463d = i5;
        this.f13464e = str;
    }

    public void e(int i4, int i5, String str, int i6, float f4, float f5, float f6, float f7, Object obj) {
        this.f13466g.add(new c(i4, f4, f5, f6, f7));
        if (i6 != -1) {
            this.f13465f = i6;
        }
        this.f13463d = i5;
        c(obj);
        this.f13464e = str;
    }

    public void f(String str) {
        this.f13462c = str;
    }

    public void g(float f4) {
        int size = this.f13466g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f13466g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f13461b = new b(this.f13463d, this.f13464e, this.f13465f, size);
        Iterator it = this.f13466g.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            float f5 = cVar.f13485d;
            dArr[i4] = f5 * 0.01d;
            double[] dArr3 = dArr2[i4];
            float f6 = cVar.f13483b;
            dArr3[0] = f6;
            float f7 = cVar.f13484c;
            dArr3[1] = f7;
            float f8 = cVar.f13486e;
            dArr3[2] = f8;
            this.f13461b.c(i4, cVar.a, f5, f7, f8, f6);
            i4++;
            dArr2 = dArr2;
        }
        this.f13461b.d(f4);
        this.a = s.b.a(0, dArr, dArr2);
    }

    public boolean h() {
        return this.f13465f == 1;
    }

    public String toString() {
        String str = this.f13462c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator it = this.f13466g.iterator();
        while (it.hasNext()) {
            str = str + "[" + ((c) it.next()).a + " , " + decimalFormat.format(r3.f13483b) + "] ";
        }
        return str;
    }
}
