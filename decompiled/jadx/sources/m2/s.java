package m2;

/* loaded from: classes.dex */
public final class s {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12754b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12755c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12756d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12757e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.common.a f12758f;

    /* renamed from: g, reason: collision with root package name */
    public final int f12759g;

    /* renamed from: h, reason: collision with root package name */
    public final long[] f12760h;

    /* renamed from: i, reason: collision with root package name */
    public final long[] f12761i;

    /* renamed from: j, reason: collision with root package name */
    public final int f12762j;

    /* renamed from: k, reason: collision with root package name */
    private final t[] f12763k;

    public s(int i4, int i5, long j2, long j4, long j5, androidx.media3.common.a aVar, int i6, t[] tVarArr, int i7, long[] jArr, long[] jArr2) {
        this.a = i4;
        this.f12754b = i5;
        this.f12755c = j2;
        this.f12756d = j4;
        this.f12757e = j5;
        this.f12758f = aVar;
        this.f12759g = i6;
        this.f12763k = tVarArr;
        this.f12762j = i7;
        this.f12760h = jArr;
        this.f12761i = jArr2;
    }

    public t a(int i4) {
        t[] tVarArr = this.f12763k;
        if (tVarArr == null) {
            return null;
        }
        return tVarArr[i4];
    }
}
