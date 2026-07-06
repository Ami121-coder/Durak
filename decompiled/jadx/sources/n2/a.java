package n2;

import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import v1.m0;
import v1.n0;
import v1.s;
import v1.u;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a implements g {
    private final f a;

    /* renamed from: b, reason: collision with root package name */
    private final long f12853b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12854c;

    /* renamed from: d, reason: collision with root package name */
    private final i f12855d;

    /* renamed from: e, reason: collision with root package name */
    private int f12856e;

    /* renamed from: f, reason: collision with root package name */
    private long f12857f;

    /* renamed from: g, reason: collision with root package name */
    private long f12858g;

    /* renamed from: h, reason: collision with root package name */
    private long f12859h;

    /* renamed from: i, reason: collision with root package name */
    private long f12860i;

    /* renamed from: j, reason: collision with root package name */
    private long f12861j;

    /* renamed from: k, reason: collision with root package name */
    private long f12862k;

    /* renamed from: l, reason: collision with root package name */
    private long f12863l;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class b implements m0 {
        private b() {
        }

        @Override // v1.m0
        public m0.a d(long j2) {
            return new m0.a(new n0(j2, y0.n0.p((a.this.f12853b + BigInteger.valueOf(a.this.f12855d.c(j2)).multiply(BigInteger.valueOf(a.this.f12854c - a.this.f12853b)).divide(BigInteger.valueOf(a.this.f12857f)).longValue()) - 30000, a.this.f12853b, a.this.f12854c - 1)));
        }

        @Override // v1.m0
        public boolean h() {
            return true;
        }

        @Override // v1.m0
        public long k() {
            return a.this.f12855d.b(a.this.f12857f);
        }
    }

    public a(i iVar, long j2, long j4, long j5, long j6, boolean z4) {
        y0.a.a(j2 >= 0 && j4 > j2);
        this.f12855d = iVar;
        this.f12853b = j2;
        this.f12854c = j4;
        if (j5 == j4 - j2 || z4) {
            this.f12857f = j6;
            this.f12856e = 4;
        } else {
            this.f12856e = 0;
        }
        this.a = new f();
    }

    private long i(s sVar) {
        if (this.f12860i == this.f12861j) {
            return -1L;
        }
        long position = sVar.getPosition();
        if (!this.a.d(sVar, this.f12861j)) {
            long j2 = this.f12860i;
            if (j2 != position) {
                return j2;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.a.a(sVar, false);
        sVar.c();
        long j4 = this.f12859h;
        f fVar = this.a;
        long j5 = fVar.f12874c;
        long j6 = j4 - j5;
        int i4 = fVar.f12879h + fVar.f12880i;
        if (0 <= j6 && j6 < 72000) {
            return -1L;
        }
        if (j6 < 0) {
            this.f12861j = position;
            this.f12863l = j5;
        } else {
            this.f12860i = sVar.getPosition() + i4;
            this.f12862k = this.a.f12874c;
        }
        long j7 = this.f12861j;
        long j8 = this.f12860i;
        if (j7 - j8 < 100000) {
            this.f12861j = j8;
            return j8;
        }
        long position2 = sVar.getPosition() - (i4 * (j6 <= 0 ? 2L : 1L));
        long j9 = this.f12861j;
        long j10 = this.f12860i;
        return y0.n0.p(position2 + ((j6 * (j9 - j10)) / (this.f12863l - this.f12862k)), j10, j9 - 1);
    }

    private void k(s sVar) {
        while (true) {
            this.a.c(sVar);
            this.a.a(sVar, false);
            f fVar = this.a;
            if (fVar.f12874c > this.f12859h) {
                sVar.c();
                return;
            } else {
                sVar.h(fVar.f12879h + fVar.f12880i);
                this.f12860i = sVar.getPosition();
                this.f12862k = this.a.f12874c;
            }
        }
    }

    @Override // n2.g
    public long a(s sVar) {
        int i4 = this.f12856e;
        if (i4 == 0) {
            long position = sVar.getPosition();
            this.f12858g = position;
            this.f12856e = 1;
            long j2 = this.f12854c - 65307;
            if (j2 > position) {
                return j2;
            }
        } else if (i4 != 1) {
            if (i4 == 2) {
                long i5 = i(sVar);
                if (i5 != -1) {
                    return i5;
                }
                this.f12856e = 3;
            } else if (i4 != 3) {
                if (i4 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(sVar);
            this.f12856e = 4;
            return -(this.f12862k + 2);
        }
        this.f12857f = j(sVar);
        this.f12856e = 4;
        return this.f12858g;
    }

    @Override // n2.g
    public void c(long j2) {
        this.f12859h = y0.n0.p(j2, 0L, this.f12857f - 1);
        this.f12856e = 2;
        this.f12860i = this.f12853b;
        this.f12861j = this.f12854c;
        this.f12862k = 0L;
        this.f12863l = this.f12857f;
    }

    @Override // n2.g
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f12857f != 0) {
            return new b();
        }
        return null;
    }

    long j(s sVar) {
        this.a.b();
        if (!this.a.c(sVar)) {
            throw new EOFException();
        }
        this.a.a(sVar, false);
        f fVar = this.a;
        sVar.h(fVar.f12879h + fVar.f12880i);
        long j2 = this.a.f12874c;
        while (true) {
            f fVar2 = this.a;
            if ((fVar2.f12873b & 4) == 4 || !fVar2.c(sVar) || sVar.getPosition() >= this.f12854c || !this.a.a(sVar, true)) {
                break;
            }
            f fVar3 = this.a;
            if (!u.e(sVar, fVar3.f12879h + fVar3.f12880i)) {
                break;
            }
            j2 = this.a.f12874c;
        }
        return j2;
    }
}
