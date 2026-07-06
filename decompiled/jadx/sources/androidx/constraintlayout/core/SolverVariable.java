package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class SolverVariable implements Comparable {

    /* renamed from: s, reason: collision with root package name */
    private static int f3190s = 1;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3191b;

    /* renamed from: c, reason: collision with root package name */
    private String f3192c;

    /* renamed from: g, reason: collision with root package name */
    public float f3196g;

    /* renamed from: k, reason: collision with root package name */
    Type f3200k;

    /* renamed from: d, reason: collision with root package name */
    public int f3193d = -1;

    /* renamed from: e, reason: collision with root package name */
    int f3194e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f3195f = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3197h = false;

    /* renamed from: i, reason: collision with root package name */
    float[] f3198i = new float[9];

    /* renamed from: j, reason: collision with root package name */
    float[] f3199j = new float[9];

    /* renamed from: l, reason: collision with root package name */
    b[] f3201l = new b[16];

    /* renamed from: m, reason: collision with root package name */
    int f3202m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f3203n = 0;

    /* renamed from: o, reason: collision with root package name */
    boolean f3204o = false;

    /* renamed from: p, reason: collision with root package name */
    int f3205p = -1;

    /* renamed from: q, reason: collision with root package name */
    float f3206q = 0.0f;

    /* renamed from: r, reason: collision with root package name */
    HashSet f3207r = null;

    /* loaded from: classes.dex */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f3200k = type;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        f3190s++;
    }

    public final void a(b bVar) {
        int i4 = 0;
        while (true) {
            int i5 = this.f3202m;
            if (i4 >= i5) {
                b[] bVarArr = this.f3201l;
                if (i5 >= bVarArr.length) {
                    this.f3201l = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f3201l;
                int i6 = this.f3202m;
                bVarArr2[i6] = bVar;
                this.f3202m = i6 + 1;
                return;
            }
            if (this.f3201l[i4] == bVar) {
                return;
            } else {
                i4++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(SolverVariable solverVariable) {
        return this.f3193d - solverVariable.f3193d;
    }

    public final void e(b bVar) {
        int i4 = this.f3202m;
        int i5 = 0;
        while (i5 < i4) {
            if (this.f3201l[i5] == bVar) {
                while (i5 < i4 - 1) {
                    b[] bVarArr = this.f3201l;
                    int i6 = i5 + 1;
                    bVarArr[i5] = bVarArr[i6];
                    i5 = i6;
                }
                this.f3202m--;
                return;
            }
            i5++;
        }
    }

    public void f() {
        this.f3192c = null;
        this.f3200k = Type.UNKNOWN;
        this.f3195f = 0;
        this.f3193d = -1;
        this.f3194e = -1;
        this.f3196g = 0.0f;
        this.f3197h = false;
        this.f3204o = false;
        this.f3205p = -1;
        this.f3206q = 0.0f;
        int i4 = this.f3202m;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f3201l[i5] = null;
        }
        this.f3202m = 0;
        this.f3203n = 0;
        this.f3191b = false;
        Arrays.fill(this.f3199j, 0.0f);
    }

    public void g(d dVar, float f4) {
        this.f3196g = f4;
        this.f3197h = true;
        this.f3204o = false;
        this.f3205p = -1;
        this.f3206q = 0.0f;
        int i4 = this.f3202m;
        this.f3194e = -1;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f3201l[i5].A(dVar, this, false);
        }
        this.f3202m = 0;
    }

    public void h(Type type, String str) {
        this.f3200k = type;
    }

    public final void i(d dVar, b bVar) {
        int i4 = this.f3202m;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f3201l[i5].B(dVar, bVar, false);
        }
        this.f3202m = 0;
    }

    public String toString() {
        if (this.f3192c != null) {
            return "" + this.f3192c;
        }
        return "" + this.f3193d;
    }
}
