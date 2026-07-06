package v1;

import androidx.media3.common.ParserException;
import java.util.ArrayList;
import java.util.List;
import z0.a;

/* loaded from: classes.dex */
public final class d {
    public final List a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14164b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14165c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14166d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14167e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14168f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14169g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14170h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14171i;

    /* renamed from: j, reason: collision with root package name */
    public final int f14172j;

    /* renamed from: k, reason: collision with root package name */
    public final float f14173k;

    /* renamed from: l, reason: collision with root package name */
    public final String f14174l;

    private d(List list, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f4, String str) {
        this.a = list;
        this.f14164b = i4;
        this.f14165c = i5;
        this.f14166d = i6;
        this.f14167e = i7;
        this.f14168f = i8;
        this.f14169g = i9;
        this.f14170h = i10;
        this.f14171i = i11;
        this.f14172j = i12;
        this.f14173k = f4;
        this.f14174l = str;
    }

    private static byte[] a(y0.b0 b0Var) {
        int N = b0Var.N();
        int f4 = b0Var.f();
        b0Var.V(N);
        return y0.e.d(b0Var.e(), f4, N);
    }

    public static d b(y0.b0 b0Var) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f4;
        String str;
        int i11;
        try {
            b0Var.V(4);
            int H = (b0Var.H() & 3) + 1;
            if (H == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int H2 = b0Var.H() & 31;
            for (int i12 = 0; i12 < H2; i12++) {
                arrayList.add(a(b0Var));
            }
            int H3 = b0Var.H();
            for (int i13 = 0; i13 < H3; i13++) {
                arrayList.add(a(b0Var));
            }
            if (H2 > 0) {
                a.c l4 = z0.a.l((byte[]) arrayList.get(0), H, ((byte[]) arrayList.get(0)).length);
                int i14 = l4.f14954f;
                int i15 = l4.f14955g;
                int i16 = l4.f14957i + 8;
                int i17 = l4.f14958j + 8;
                int i18 = l4.f14965q;
                int i19 = l4.f14966r;
                int i20 = l4.f14967s;
                int i21 = l4.f14968t;
                float f5 = l4.f14956h;
                str = y0.e.a(l4.a, l4.f14950b, l4.f14951c);
                i10 = i20;
                i11 = i21;
                f4 = f5;
                i7 = i17;
                i8 = i18;
                i9 = i19;
                i4 = i14;
                i5 = i15;
                i6 = i16;
            } else {
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = -1;
                i9 = -1;
                i10 = -1;
                f4 = 1.0f;
                str = null;
                i11 = 16;
            }
            return new d(arrayList, H, i4, i5, i6, i7, i8, i9, i10, i11, f4, str);
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw ParserException.a("Error parsing AVC config", e4);
        }
    }
}
