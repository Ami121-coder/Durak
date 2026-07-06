package m2;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import y0.b0;

/* loaded from: classes.dex */
public abstract class q {
    private static int a(int i4, b0 b0Var, int i5) {
        if (i4 == 12) {
            return 240;
        }
        if (i4 == 13) {
            return 120;
        }
        if (i4 == 21 && b0Var.a() >= 8 && b0Var.f() + 8 <= i5) {
            int q4 = b0Var.q();
            int q5 = b0Var.q();
            if (q4 >= 12 && q5 == 1936877170) {
                return b0Var.I();
            }
        }
        return -2147483647;
    }

    public static Metadata b(b0 b0Var, int i4) {
        b0Var.V(12);
        while (b0Var.f() < i4) {
            int f4 = b0Var.f();
            int q4 = b0Var.q();
            if (b0Var.q() == 1935766900) {
                if (q4 < 16) {
                    return null;
                }
                b0Var.V(4);
                int i5 = -1;
                int i6 = 0;
                for (int i7 = 0; i7 < 2; i7++) {
                    int H = b0Var.H();
                    int H2 = b0Var.H();
                    if (H == 0) {
                        i5 = H2;
                    } else if (H == 1) {
                        i6 = H2;
                    }
                }
                int a = a(i5, b0Var, i4);
                if (a == -2147483647) {
                    return null;
                }
                return new Metadata(new SmtaMetadataEntry(a, i6));
            }
            b0Var.U(f4 + q4);
        }
        return null;
    }
}
