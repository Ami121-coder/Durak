package o1;

/* loaded from: classes.dex */
public abstract class l extends e {

    /* renamed from: j, reason: collision with root package name */
    public final long f13007j;

    public l(androidx.media3.datasource.a aVar, b1.h hVar, androidx.media3.common.a aVar2, int i4, Object obj, long j2, long j4, long j5) {
        super(aVar, hVar, 1, aVar2, i4, obj, j2, j4);
        y0.a.e(aVar2);
        this.f13007j = j5;
    }

    public long e() {
        long j2 = this.f13007j;
        if (j2 != -1) {
            return 1 + j2;
        }
        return -1L;
    }

    public abstract boolean f();
}
