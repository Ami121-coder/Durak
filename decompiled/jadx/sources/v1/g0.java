package v1;

import androidx.media3.common.Metadata;
import java.io.EOFException;

/* loaded from: classes.dex */
public final class g0 {
    private final y0.b0 a = new y0.b0(10);

    public Metadata a(s sVar, i2.b$a b_a) {
        Metadata metadata = null;
        int i4 = 0;
        while (true) {
            try {
                sVar.j(this.a.e(), 0, 10);
                this.a.U(0);
                if (this.a.K() != 4801587) {
                    break;
                }
                this.a.V(3);
                int G = this.a.G();
                int i5 = G + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i5];
                    System.arraycopy(this.a.e(), 0, bArr, 0, 10);
                    sVar.j(bArr, 10, G);
                    metadata = new i2.b(b_a).e(bArr, i5);
                } else {
                    sVar.f(G);
                }
                i4 += i5;
            } catch (EOFException unused) {
            }
        }
        sVar.c();
        sVar.f(i4);
        return metadata;
    }
}
