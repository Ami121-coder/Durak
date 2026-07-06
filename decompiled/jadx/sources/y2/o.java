package y2;

import androidx.media3.common.a;
import java.util.Arrays;
import java.util.Collections;
import v1.s0;
import y0.b0;
import y0.n0;
import y2.k0;

/* loaded from: classes.dex */
public final class o implements m {

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f14753l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final m0 a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f14754b;

    /* renamed from: e, reason: collision with root package name */
    private final w f14757e;

    /* renamed from: f, reason: collision with root package name */
    private b f14758f;

    /* renamed from: g, reason: collision with root package name */
    private long f14759g;

    /* renamed from: h, reason: collision with root package name */
    private String f14760h;

    /* renamed from: i, reason: collision with root package name */
    private s0 f14761i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14762j;

    /* renamed from: c, reason: collision with root package name */
    private final boolean[] f14755c = new boolean[4];

    /* renamed from: d, reason: collision with root package name */
    private final a f14756d = new a(128);

    /* renamed from: k, reason: collision with root package name */
    private long f14763k = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: f, reason: collision with root package name */
        private static final byte[] f14764f = {0, 0, 1};
        private boolean a;

        /* renamed from: b, reason: collision with root package name */
        private int f14765b;

        /* renamed from: c, reason: collision with root package name */
        public int f14766c;

        /* renamed from: d, reason: collision with root package name */
        public int f14767d;

        /* renamed from: e, reason: collision with root package name */
        public byte[] f14768e;

        public a(int i4) {
            this.f14768e = new byte[i4];
        }

        public void a(byte[] bArr, int i4, int i5) {
            if (this.a) {
                int i6 = i5 - i4;
                byte[] bArr2 = this.f14768e;
                int length = bArr2.length;
                int i7 = this.f14766c;
                if (length < i7 + i6) {
                    this.f14768e = Arrays.copyOf(bArr2, (i7 + i6) * 2);
                }
                System.arraycopy(bArr, i4, this.f14768e, this.f14766c, i6);
                this.f14766c += i6;
            }
        }

        public boolean b(int i4, int i5) {
            int i6 = this.f14765b;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i4 == 179 || i4 == 181) {
                                this.f14766c -= i5;
                                this.a = false;
                                return true;
                            }
                        } else if ((i4 & 240) != 32) {
                            y0.n.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f14767d = this.f14766c;
                            this.f14765b = 4;
                        }
                    } else if (i4 > 31) {
                        y0.n.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f14765b = 3;
                    }
                } else if (i4 != 181) {
                    y0.n.h("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f14765b = 2;
                }
            } else if (i4 == 176) {
                this.f14765b = 1;
                this.a = true;
            }
            byte[] bArr = f14764f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.a = false;
            this.f14766c = 0;
            this.f14765b = 0;
        }
    }

    /* loaded from: classes.dex */
    private static final class b {
        private final s0 a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f14769b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f14770c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f14771d;

        /* renamed from: e, reason: collision with root package name */
        private int f14772e;

        /* renamed from: f, reason: collision with root package name */
        private int f14773f;

        /* renamed from: g, reason: collision with root package name */
        private long f14774g;

        /* renamed from: h, reason: collision with root package name */
        private long f14775h;

        public b(s0 s0Var) {
            this.a = s0Var;
        }

        public void a(byte[] bArr, int i4, int i5) {
            if (this.f14770c) {
                int i6 = this.f14773f;
                int i7 = (i4 + 1) - i6;
                if (i7 >= i5) {
                    this.f14773f = i6 + (i5 - i4);
                } else {
                    this.f14771d = ((bArr[i7] & 192) >> 6) == 0;
                    this.f14770c = false;
                }
            }
        }

        public void b(long j2, int i4, boolean z4) {
            y0.a.g(this.f14775h != -9223372036854775807L);
            if (this.f14772e == 182 && z4 && this.f14769b) {
                this.a.a(this.f14775h, this.f14771d ? 1 : 0, (int) (j2 - this.f14774g), i4, null);
            }
            if (this.f14772e != 179) {
                this.f14774g = j2;
            }
        }

        public void c(int i4, long j2) {
            this.f14772e = i4;
            this.f14771d = false;
            this.f14769b = i4 == 182 || i4 == 179;
            this.f14770c = i4 == 182;
            this.f14773f = 0;
            this.f14775h = j2;
        }

        public void d() {
            this.f14769b = false;
            this.f14770c = false;
            this.f14771d = false;
            this.f14772e = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(m0 m0Var) {
        this.a = m0Var;
        if (m0Var != null) {
            this.f14757e = new w(178, 128);
            this.f14754b = new b0();
        } else {
            this.f14757e = null;
            this.f14754b = null;
        }
    }

    private static androidx.media3.common.a b(a aVar, int i4, String str) {
        byte[] copyOf = Arrays.copyOf(aVar.f14768e, aVar.f14766c);
        y0.a0 a0Var = new y0.a0(copyOf);
        a0Var.s(i4);
        a0Var.s(4);
        a0Var.q();
        a0Var.r(8);
        if (a0Var.g()) {
            a0Var.r(4);
            a0Var.r(3);
        }
        int h4 = a0Var.h(4);
        float f4 = 1.0f;
        if (h4 == 15) {
            int h5 = a0Var.h(8);
            int h6 = a0Var.h(8);
            if (h6 == 0) {
                y0.n.h("H263Reader", "Invalid aspect ratio");
            } else {
                f4 = h5 / h6;
            }
        } else {
            float[] fArr = f14753l;
            if (h4 < fArr.length) {
                f4 = fArr[h4];
            } else {
                y0.n.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (a0Var.g()) {
            a0Var.r(2);
            a0Var.r(1);
            if (a0Var.g()) {
                a0Var.r(15);
                a0Var.q();
                a0Var.r(15);
                a0Var.q();
                a0Var.r(15);
                a0Var.q();
                a0Var.r(3);
                a0Var.r(11);
                a0Var.q();
                a0Var.r(15);
                a0Var.q();
            }
        }
        if (a0Var.h(2) != 0) {
            y0.n.h("H263Reader", "Unhandled video object layer shape");
        }
        a0Var.q();
        int h7 = a0Var.h(16);
        a0Var.q();
        if (a0Var.g()) {
            if (h7 == 0) {
                y0.n.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i5 = 0;
                for (int i6 = h7 - 1; i6 > 0; i6 >>= 1) {
                    i5++;
                }
                a0Var.r(i5);
            }
        }
        a0Var.q();
        int h8 = a0Var.h(13);
        a0Var.q();
        int h9 = a0Var.h(13);
        a0Var.q();
        a0Var.q();
        return new a.b().a0(str).o0("video/mp4v-es").v0(h8).Y(h9).k0(f4).b0(Collections.singletonList(copyOf)).K();
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        y0.a.i(this.f14758f);
        y0.a.i(this.f14761i);
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        byte[] e4 = b0Var.e();
        this.f14759g += b0Var.a();
        this.f14761i.e(b0Var, b0Var.a());
        while (true) {
            int c2 = z0.a.c(e4, f4, g4, this.f14755c);
            if (c2 == g4) {
                break;
            }
            int i4 = c2 + 3;
            int i5 = b0Var.e()[i4] & 255;
            int i6 = c2 - f4;
            int i7 = 0;
            if (!this.f14762j) {
                if (i6 > 0) {
                    this.f14756d.a(e4, f4, c2);
                }
                if (this.f14756d.b(i5, i6 < 0 ? -i6 : 0)) {
                    s0 s0Var = this.f14761i;
                    a aVar = this.f14756d;
                    s0Var.b(b(aVar, aVar.f14767d, (String) y0.a.e(this.f14760h)));
                    this.f14762j = true;
                }
            }
            this.f14758f.a(e4, f4, c2);
            w wVar = this.f14757e;
            if (wVar != null) {
                if (i6 > 0) {
                    wVar.a(e4, f4, c2);
                } else {
                    i7 = -i6;
                }
                if (this.f14757e.b(i7)) {
                    w wVar2 = this.f14757e;
                    ((b0) n0.h(this.f14754b)).S(this.f14757e.f14913d, z0.a.r(wVar2.f14913d, wVar2.f14914e));
                    ((m0) n0.h(this.a)).a(this.f14763k, this.f14754b);
                }
                if (i5 == 178 && b0Var.e()[c2 + 2] == 1) {
                    this.f14757e.e(i5);
                }
            }
            int i8 = g4 - c2;
            this.f14758f.b(this.f14759g - i8, i8, this.f14762j);
            this.f14758f.c(i5, this.f14763k);
            f4 = i4;
        }
        if (!this.f14762j) {
            this.f14756d.a(e4, f4, g4);
        }
        this.f14758f.a(e4, f4, g4);
        w wVar3 = this.f14757e;
        if (wVar3 != null) {
            wVar3.a(e4, f4, g4);
        }
    }

    @Override // y2.m
    public void c() {
        z0.a.a(this.f14755c);
        this.f14756d.c();
        b bVar = this.f14758f;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f14757e;
        if (wVar != null) {
            wVar.d();
        }
        this.f14759g = 0L;
        this.f14763k = -9223372036854775807L;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14760h = dVar.b();
        s0 d3 = tVar.d(dVar.c(), 2);
        this.f14761i = d3;
        this.f14758f = new b(d3);
        m0 m0Var = this.a;
        if (m0Var != null) {
            m0Var.b(tVar, dVar);
        }
    }

    @Override // y2.m
    public void e(boolean z4) {
        y0.a.i(this.f14758f);
        if (z4) {
            this.f14758f.b(this.f14759g, 0, this.f14762j);
            this.f14758f.d();
        }
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14763k = j2;
    }
}
