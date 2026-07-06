package n2;

import androidx.media3.common.ParserException;
import v1.s;
import v1.u;
import y0.b0;

/* loaded from: classes.dex */
final class f {
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f12873b;

    /* renamed from: c, reason: collision with root package name */
    public long f12874c;

    /* renamed from: d, reason: collision with root package name */
    public long f12875d;

    /* renamed from: e, reason: collision with root package name */
    public long f12876e;

    /* renamed from: f, reason: collision with root package name */
    public long f12877f;

    /* renamed from: g, reason: collision with root package name */
    public int f12878g;

    /* renamed from: h, reason: collision with root package name */
    public int f12879h;

    /* renamed from: i, reason: collision with root package name */
    public int f12880i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f12881j = new int[255];

    /* renamed from: k, reason: collision with root package name */
    private final b0 f12882k = new b0(255);

    public boolean a(s sVar, boolean z4) {
        b();
        this.f12882k.Q(27);
        if (!u.b(sVar, this.f12882k.e(), 0, 27, z4) || this.f12882k.J() != 1332176723) {
            return false;
        }
        int H = this.f12882k.H();
        this.a = H;
        if (H != 0) {
            if (z4) {
                return false;
            }
            throw ParserException.d("unsupported bit stream revision");
        }
        this.f12873b = this.f12882k.H();
        this.f12874c = this.f12882k.v();
        this.f12875d = this.f12882k.x();
        this.f12876e = this.f12882k.x();
        this.f12877f = this.f12882k.x();
        int H2 = this.f12882k.H();
        this.f12878g = H2;
        this.f12879h = H2 + 27;
        this.f12882k.Q(H2);
        if (!u.b(sVar, this.f12882k.e(), 0, this.f12878g, z4)) {
            return false;
        }
        for (int i4 = 0; i4 < this.f12878g; i4++) {
            this.f12881j[i4] = this.f12882k.H();
            this.f12880i += this.f12881j[i4];
        }
        return true;
    }

    public void b() {
        this.a = 0;
        this.f12873b = 0;
        this.f12874c = 0L;
        this.f12875d = 0L;
        this.f12876e = 0L;
        this.f12877f = 0L;
        this.f12878g = 0;
        this.f12879h = 0;
        this.f12880i = 0;
    }

    public boolean c(s sVar) {
        return d(sVar, -1L);
    }

    public boolean d(s sVar, long j2) {
        y0.a.a(sVar.getPosition() == sVar.e());
        this.f12882k.Q(4);
        while (true) {
            if ((j2 == -1 || sVar.getPosition() + 4 < j2) && u.b(sVar, this.f12882k.e(), 0, 4, true)) {
                this.f12882k.U(0);
                if (this.f12882k.J() == 1332176723) {
                    sVar.c();
                    return true;
                }
                sVar.h(1);
            }
        }
        do {
            if (j2 != -1 && sVar.getPosition() >= j2) {
                break;
            }
        } while (sVar.a(1) != -1);
        return false;
    }
}
