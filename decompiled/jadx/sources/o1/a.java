package o1;

/* loaded from: classes.dex */
public abstract class a extends l {

    /* renamed from: k, reason: collision with root package name */
    public final long f12934k;

    /* renamed from: l, reason: collision with root package name */
    public final long f12935l;

    /* renamed from: m, reason: collision with root package name */
    private c f12936m;

    /* renamed from: n, reason: collision with root package name */
    private int[] f12937n;

    public a(androidx.media3.datasource.a aVar, b1.h hVar, androidx.media3.common.a aVar2, int i4, Object obj, long j2, long j4, long j5, long j6, long j7) {
        super(aVar, hVar, aVar2, i4, obj, j2, j4, j7);
        this.f12934k = j5;
        this.f12935l = j6;
    }

    public final int g(int i4) {
        return ((int[]) y0.a.i(this.f12937n))[i4];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final c h() {
        return (c) y0.a.i(this.f12936m);
    }

    public void i(c cVar) {
        this.f12936m = cVar;
        this.f12937n = cVar.a();
    }
}
