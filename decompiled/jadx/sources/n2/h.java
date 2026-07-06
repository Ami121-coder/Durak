package n2;

import androidx.media3.common.Metadata;
import androidx.media3.common.a;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import n2.i;
import v1.k0;
import v1.v0;
import y0.b0;

/* loaded from: classes.dex */
final class h extends i {

    /* renamed from: o, reason: collision with root package name */
    private static final byte[] f12883o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p, reason: collision with root package name */
    private static final byte[] f12884p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n, reason: collision with root package name */
    private boolean f12885n;

    h() {
    }

    private static boolean n(b0 b0Var, byte[] bArr) {
        if (b0Var.a() < bArr.length) {
            return false;
        }
        int f4 = b0Var.f();
        byte[] bArr2 = new byte[bArr.length];
        b0Var.l(bArr2, 0, bArr.length);
        b0Var.U(f4);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(b0 b0Var) {
        return n(b0Var, f12883o);
    }

    @Override // n2.i
    protected long f(b0 b0Var) {
        return c(k0.e(b0Var.e()));
    }

    @Override // n2.i
    protected boolean i(b0 b0Var, long j2, i.b bVar) {
        if (n(b0Var, f12883o)) {
            byte[] copyOf = Arrays.copyOf(b0Var.e(), b0Var.g());
            int c2 = k0.c(copyOf);
            List a = k0.a(copyOf);
            if (bVar.a != null) {
                return true;
            }
            bVar.a = new a.b().o0("audio/opus").N(c2).p0(48000).b0(a).K();
            return true;
        }
        byte[] bArr = f12884p;
        if (!n(b0Var, bArr)) {
            y0.a.i(bVar.a);
            return false;
        }
        y0.a.i(bVar.a);
        if (this.f12885n) {
            return true;
        }
        this.f12885n = true;
        b0Var.V(bArr.length);
        Metadata d3 = v0.d(ImmutableList.copyOf(v0.k(b0Var, false, false).f14273b));
        if (d3 == null) {
            return true;
        }
        bVar.a = bVar.a.a().h0(d3.b(bVar.a.f5723k)).K();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n2.i
    public void l(boolean z4) {
        super.l(z4);
        if (z4) {
            this.f12885n = false;
        }
    }
}
