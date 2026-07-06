package v1;

import java.io.EOFException;
import v1.s0;

/* loaded from: classes.dex */
public final class n implements s0 {
    private final byte[] a = new byte[4096];

    @Override // v1.s0
    public void a(long j2, int i4, int i5, int i6, s0.a aVar) {
    }

    @Override // v1.s0
    public void b(androidx.media3.common.a aVar) {
    }

    @Override // v1.s0
    public void c(y0.b0 b0Var, int i4, int i5) {
        b0Var.V(i4);
    }

    @Override // v1.s0
    public /* synthetic */ int d(v0.i iVar, int i4, boolean z4) {
        return r0.a(this, iVar, i4, z4);
    }

    @Override // v1.s0
    public /* synthetic */ void e(y0.b0 b0Var, int i4) {
        r0.b(this, b0Var, i4);
    }

    @Override // v1.s0
    public int f(v0.i iVar, int i4, boolean z4, int i5) {
        int read = iVar.read(this.a, 0, Math.min(this.a.length, i4));
        if (read != -1) {
            return read;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }
}
