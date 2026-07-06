package v1;

import androidx.media3.common.Metadata;
import androidx.media3.common.a;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class b0 {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14148b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14149c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14150d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14151e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14152f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14153g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14154h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14155i;

    /* renamed from: j, reason: collision with root package name */
    public final long f14156j;

    /* renamed from: k, reason: collision with root package name */
    public final a f14157k;

    /* renamed from: l, reason: collision with root package name */
    private final Metadata f14158l;

    /* loaded from: classes.dex */
    public static class a {
        public final long[] a;

        /* renamed from: b, reason: collision with root package name */
        public final long[] f14159b;

        public a(long[] jArr, long[] jArr2) {
            this.a = jArr;
            this.f14159b = jArr2;
        }
    }

    private b0(int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j2, a aVar, Metadata metadata) {
        this.a = i4;
        this.f14148b = i5;
        this.f14149c = i6;
        this.f14150d = i7;
        this.f14151e = i8;
        this.f14152f = j(i8);
        this.f14153g = i9;
        this.f14154h = i10;
        this.f14155i = e(i10);
        this.f14156j = j2;
        this.f14157k = aVar;
        this.f14158l = metadata;
    }

    public b0(byte[] bArr, int i4) {
        y0.a0 a0Var = new y0.a0(bArr);
        a0Var.p(i4 * 8);
        this.a = a0Var.h(16);
        this.f14148b = a0Var.h(16);
        this.f14149c = a0Var.h(24);
        this.f14150d = a0Var.h(24);
        int h4 = a0Var.h(20);
        this.f14151e = h4;
        this.f14152f = j(h4);
        this.f14153g = a0Var.h(3) + 1;
        int h5 = a0Var.h(5) + 1;
        this.f14154h = h5;
        this.f14155i = e(h5);
        this.f14156j = a0Var.j(36);
        this.f14157k = null;
        this.f14158l = null;
    }

    private static int e(int i4) {
        if (i4 == 8) {
            return 1;
        }
        if (i4 == 12) {
            return 2;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 != 20) {
            return i4 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int j(int i4) {
        switch (i4) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public b0 a(List list) {
        return new b0(this.a, this.f14148b, this.f14149c, this.f14150d, this.f14151e, this.f14153g, this.f14154h, this.f14156j, this.f14157k, h(new Metadata(list)));
    }

    public b0 b(a aVar) {
        return new b0(this.a, this.f14148b, this.f14149c, this.f14150d, this.f14151e, this.f14153g, this.f14154h, this.f14156j, aVar, this.f14158l);
    }

    public b0 c(List list) {
        return new b0(this.a, this.f14148b, this.f14149c, this.f14150d, this.f14151e, this.f14153g, this.f14154h, this.f14156j, this.f14157k, h(v0.d(list)));
    }

    public long d() {
        long j2;
        long j4;
        int i4 = this.f14150d;
        if (i4 > 0) {
            j2 = (i4 + this.f14149c) / 2;
            j4 = 1;
        } else {
            int i5 = this.a;
            j2 = ((((i5 != this.f14148b || i5 <= 0) ? 4096L : i5) * this.f14153g) * this.f14154h) / 8;
            j4 = 64;
        }
        return j2 + j4;
    }

    public long f() {
        long j2 = this.f14156j;
        if (j2 == 0) {
            return -9223372036854775807L;
        }
        return (j2 * 1000000) / this.f14151e;
    }

    public androidx.media3.common.a g(byte[] bArr, Metadata metadata) {
        bArr[4] = Byte.MIN_VALUE;
        int i4 = this.f14150d;
        if (i4 <= 0) {
            i4 = -1;
        }
        return new a.b().o0("audio/flac").f0(i4).N(this.f14153g).p0(this.f14151e).i0(y0.n0.c0(this.f14154h)).b0(Collections.singletonList(bArr)).h0(h(metadata)).K();
    }

    public Metadata h(Metadata metadata) {
        Metadata metadata2 = this.f14158l;
        return metadata2 == null ? metadata : metadata2.b(metadata);
    }

    public long i(long j2) {
        return y0.n0.p((j2 * this.f14151e) / 1000000, 0L, this.f14156j - 1);
    }
}
