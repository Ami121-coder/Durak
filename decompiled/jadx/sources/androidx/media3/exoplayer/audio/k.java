package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.google.common.primitives.Ints;
import y0.n0;

/* loaded from: classes.dex */
public class k implements DefaultAudioSink.e {

    /* renamed from: b, reason: collision with root package name */
    protected final int f6213b;

    /* renamed from: c, reason: collision with root package name */
    protected final int f6214c;

    /* renamed from: d, reason: collision with root package name */
    protected final int f6215d;

    /* renamed from: e, reason: collision with root package name */
    protected final int f6216e;

    /* renamed from: f, reason: collision with root package name */
    protected final int f6217f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6218g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6219h;

    /* loaded from: classes.dex */
    public static class a {
        private int a = 250000;

        /* renamed from: b, reason: collision with root package name */
        private int f6220b = 750000;

        /* renamed from: c, reason: collision with root package name */
        private int f6221c = 4;

        /* renamed from: d, reason: collision with root package name */
        private int f6222d = 250000;

        /* renamed from: e, reason: collision with root package name */
        private int f6223e = 50000000;

        /* renamed from: f, reason: collision with root package name */
        private int f6224f = 2;

        /* renamed from: g, reason: collision with root package name */
        private int f6225g = 4;

        public k h() {
            return new k(this);
        }
    }

    protected k(a aVar) {
        this.f6213b = aVar.a;
        this.f6214c = aVar.f6220b;
        this.f6215d = aVar.f6221c;
        this.f6216e = aVar.f6222d;
        this.f6217f = aVar.f6223e;
        this.f6218g = aVar.f6224f;
        this.f6219h = aVar.f6225g;
    }

    protected static int b(int i4, int i5, int i6) {
        return Ints.checkedCast(((i4 * i5) * i6) / 1000000);
    }

    protected static int d(int i4) {
        if (i4 == 20) {
            return 63750;
        }
        if (i4 == 30) {
            return 2250000;
        }
        switch (i4) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i4) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.e
    public int a(int i4, int i5, int i6, int i7, int i8, int i9, double d3) {
        return (((Math.max(i4, (int) (c(i4, i5, i6, i7, i8, i9) * d3)) + i7) - 1) / i7) * i7;
    }

    protected int c(int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i6 == 0) {
            return g(i4, i8, i7);
        }
        if (i6 == 1) {
            return e(i5);
        }
        if (i6 == 2) {
            return f(i5, i9);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i4) {
        return Ints.checkedCast((this.f6217f * d(i4)) / 1000000);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected int f(int r4, int r5) {
        /*
            r3 = this;
            int r0 = r3.f6216e
            r1 = 5
            r2 = 8
            if (r4 != r1) goto Lb
            int r1 = r3.f6218g
        L9:
            int r0 = r0 * r1
            goto L10
        Lb:
            if (r4 != r2) goto L10
            int r1 = r3.f6219h
            goto L9
        L10:
            r1 = -1
            if (r5 == r1) goto L1a
            java.math.RoundingMode r4 = java.math.RoundingMode.CEILING
            int r4 = com.google.common.math.IntMath.divide(r5, r2, r4)
            goto L1e
        L1a:
            int r4 = d(r4)
        L1e:
            long r0 = (long) r0
            long r4 = (long) r4
            long r0 = r0 * r4
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r4
            int r4 = com.google.common.primitives.Ints.checkedCast(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.k.f(int, int):int");
    }

    protected int g(int i4, int i5, int i6) {
        return n0.o(i4 * this.f6215d, b(this.f6213b, i5, i6), b(this.f6214c, i5, i6));
    }
}
