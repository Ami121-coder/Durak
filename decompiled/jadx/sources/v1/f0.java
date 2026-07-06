package v1;

import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.List;
import z0.a;

/* loaded from: classes.dex */
public final class f0 {
    public final List a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14196b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14197c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14198d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14199e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14200f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14201g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14202h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14203i;

    /* renamed from: j, reason: collision with root package name */
    public final float f14204j;

    /* renamed from: k, reason: collision with root package name */
    public final int f14205k;

    /* renamed from: l, reason: collision with root package name */
    public final String f14206l;

    private f0(List list, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f4, int i12, String str) {
        this.a = list;
        this.f14196b = i4;
        this.f14197c = i5;
        this.f14198d = i6;
        this.f14199e = i7;
        this.f14200f = i8;
        this.f14201g = i9;
        this.f14202h = i10;
        this.f14203i = i11;
        this.f14204j = f4;
        this.f14205k = i12;
        this.f14206l = str;
    }

    public static f0 a(y0.b0 b0Var) {
        int i4;
        int i5;
        try {
            b0Var.V(21);
            int H = b0Var.H() & 3;
            int H2 = b0Var.H();
            int f4 = b0Var.f();
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < H2; i8++) {
                b0Var.V(1);
                int N = b0Var.N();
                for (int i9 = 0; i9 < N; i9++) {
                    int N2 = b0Var.N();
                    i7 += N2 + 4;
                    b0Var.V(N2);
                }
            }
            b0Var.U(f4);
            byte[] bArr = new byte[i7];
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f5 = 1.0f;
            String str = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < H2) {
                int H3 = b0Var.H() & 63;
                int N3 = b0Var.N();
                int i20 = i6;
                while (i20 < N3) {
                    int N4 = b0Var.N();
                    byte[] bArr2 = z0.a.a;
                    int i21 = H2;
                    System.arraycopy(bArr2, i6, bArr, i19, bArr2.length);
                    int length = i19 + bArr2.length;
                    System.arraycopy(b0Var.e(), b0Var.f(), bArr, length, N4);
                    if (H3 == 33 && i20 == 0) {
                        a.C0148a h4 = z0.a.h(bArr, length, length + N4);
                        int i22 = h4.f14941k;
                        i11 = h4.f14942l;
                        i12 = h4.f14936f + 8;
                        i13 = h4.f14937g + 8;
                        int i23 = h4.f14945o;
                        int i24 = h4.f14946p;
                        int i25 = h4.f14947q;
                        float f6 = h4.f14943m;
                        int i26 = h4.f14944n;
                        i4 = H3;
                        i5 = N3;
                        i10 = i22;
                        str = y0.e.c(h4.a, h4.f14932b, h4.f14933c, h4.f14934d, h4.f14938h, h4.f14939i);
                        i15 = i24;
                        i14 = i23;
                        i17 = i26;
                        f5 = f6;
                        i16 = i25;
                    } else {
                        i4 = H3;
                        i5 = N3;
                    }
                    i19 = length + N4;
                    b0Var.V(N4);
                    i20++;
                    H2 = i21;
                    H3 = i4;
                    N3 = i5;
                    i6 = 0;
                }
                i18++;
                i6 = 0;
            }
            return new f0(i7 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), H + 1, i10, i11, i12, i13, i14, i15, i16, f5, i17, str);
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw ParserException.a("Error parsing HEVC config", e4);
        }
    }
}
