package y2;

import android.util.SparseArray;
import androidx.media3.common.a;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import y0.b0;
import y0.e;
import y2.k0;

/* loaded from: classes.dex */
public final class j implements k0.c {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final List f14696b;

    public j(int i4) {
        this(i4, ImmutableList.of());
    }

    public j(int i4, List list) {
        this.a = i4;
        this.f14696b = list;
    }

    private f0 c(k0.b bVar) {
        return new f0(e(bVar));
    }

    private m0 d(k0.b bVar) {
        return new m0(e(bVar));
    }

    private List e(k0.b bVar) {
        String str;
        int i4;
        if (f(32)) {
            return this.f14696b;
        }
        b0 b0Var = new b0(bVar.f14722e);
        List list = this.f14696b;
        while (b0Var.a() > 0) {
            int H = b0Var.H();
            int f4 = b0Var.f() + b0Var.H();
            if (H == 134) {
                list = new ArrayList();
                int H2 = b0Var.H() & 31;
                for (int i5 = 0; i5 < H2; i5++) {
                    String E = b0Var.E(3);
                    int H3 = b0Var.H();
                    boolean z4 = (H3 & 128) != 0;
                    if (z4) {
                        i4 = H3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i4 = 1;
                    }
                    byte H4 = (byte) b0Var.H();
                    b0Var.V(1);
                    list.add(new a.b().o0(str).e0(E).L(i4).b0(z4 ? e.b((H4 & 64) != 0) : null).K());
                }
            }
            b0Var.U(f4);
        }
        return list;
    }

    private boolean f(int i4) {
        return (i4 & this.a) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x002e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0031. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    @Override // y2.k0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public y2.k0 a(int r5, y2.k0.b r6) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.j.a(int, y2.k0$b):y2.k0");
    }

    @Override // y2.k0.c
    public SparseArray b() {
        return new SparseArray();
    }
}
