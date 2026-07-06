package f2;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTable;
import com.google.common.base.Charsets;
import e2.b;
import e2.c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import y0.a0;

/* loaded from: classes.dex */
public final class a extends c {
    private static Metadata c(a0 a0Var) {
        a0Var.r(12);
        int d3 = (a0Var.d() + a0Var.h(12)) - 4;
        a0Var.r(44);
        a0Var.s(a0Var.h(12));
        a0Var.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String str = null;
            if (a0Var.d() >= d3) {
                break;
            }
            a0Var.r(48);
            int h4 = a0Var.h(8);
            a0Var.r(4);
            int d4 = a0Var.d() + a0Var.h(12);
            String str2 = null;
            while (a0Var.d() < d4) {
                int h5 = a0Var.h(8);
                int h6 = a0Var.h(8);
                int d5 = a0Var.d() + h6;
                if (h5 == 2) {
                    int h7 = a0Var.h(16);
                    a0Var.r(8);
                    if (h7 != 3) {
                    }
                    while (a0Var.d() < d5) {
                        str = a0Var.l(a0Var.h(8), Charsets.US_ASCII);
                        int h8 = a0Var.h(8);
                        for (int i4 = 0; i4 < h8; i4++) {
                            a0Var.s(a0Var.h(8));
                        }
                    }
                } else if (h5 == 21) {
                    str2 = a0Var.l(h6, Charsets.US_ASCII);
                }
                a0Var.p(d5 * 8);
            }
            a0Var.p(d4 * 8);
            if (str != null && str2 != null) {
                arrayList.add(new AppInfoTable(h4, str + str2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // e2.c
    protected Metadata b(b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new a0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
