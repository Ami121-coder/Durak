package l2;

import android.util.Pair;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import v1.m0;
import y0.n0;

/* loaded from: classes.dex */
final class c implements g {
    private final long[] a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f12669b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12670c;

    private c(long[] jArr, long[] jArr2, long j2) {
        this.a = jArr;
        this.f12669b = jArr2;
        this.f12670c = j2 == -9223372036854775807L ? n0.G0(jArr2[jArr2.length - 1]) : j2;
    }

    public static c b(long j2, MlltFrame mlltFrame, long j4) {
        int length = mlltFrame.f7544f.length;
        int i4 = length + 1;
        long[] jArr = new long[i4];
        long[] jArr2 = new long[i4];
        jArr[0] = j2;
        long j5 = 0;
        jArr2[0] = 0;
        for (int i5 = 1; i5 <= length; i5++) {
            int i6 = i5 - 1;
            j2 += mlltFrame.f7542d + mlltFrame.f7544f[i6];
            j5 += mlltFrame.f7543e + mlltFrame.f7545g[i6];
            jArr[i5] = j2;
            jArr2[i5] = j5;
        }
        return new c(jArr, jArr2, j4);
    }

    private static Pair c(long j2, long[] jArr, long[] jArr2) {
        int g4 = n0.g(jArr, j2, true, true);
        long j4 = jArr[g4];
        long j5 = jArr2[g4];
        int i4 = g4 + 1;
        if (i4 == jArr.length) {
            return Pair.create(Long.valueOf(j4), Long.valueOf(j5));
        }
        return Pair.create(Long.valueOf(j2), Long.valueOf(((long) ((jArr[i4] == j4 ? 0.0d : (j2 - j4) / (r6 - j4)) * (jArr2[i4] - j5))) + j5));
    }

    @Override // l2.g
    public long a(long j2) {
        return n0.G0(((Long) c(j2, this.a, this.f12669b).second).longValue());
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        Pair c2 = c(n0.j1(n0.p(j2, 0L, this.f12670c)), this.f12669b, this.a);
        return new m0.a(new v1.n0(n0.G0(((Long) c2.first).longValue()), ((Long) c2.second).longValue()));
    }

    @Override // l2.g
    public long g() {
        return -1L;
    }

    @Override // v1.m0
    public boolean h() {
        return true;
    }

    @Override // l2.g
    public int j() {
        return -2147483647;
    }

    @Override // v1.m0
    public long k() {
        return this.f12670c;
    }
}
