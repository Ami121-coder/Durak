package o1;

import androidx.media3.exoplayer.source.e0;
import o1.f;
import v1.s0;

/* loaded from: classes.dex */
public final class c implements f.b {
    private final int[] a;

    /* renamed from: b, reason: collision with root package name */
    private final e0[] f12941b;

    public c(int[] iArr, e0[] e0VarArr) {
        this.a = iArr;
        this.f12941b = e0VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.f12941b.length];
        int i4 = 0;
        while (true) {
            e0[] e0VarArr = this.f12941b;
            if (i4 >= e0VarArr.length) {
                return iArr;
            }
            iArr[i4] = e0VarArr[i4].H();
            i4++;
        }
    }

    public void b(long j2) {
        for (e0 e0Var : this.f12941b) {
            e0Var.a0(j2);
        }
    }

    @Override // o1.f.b
    public s0 d(int i4, int i5) {
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                y0.n.c("BaseMediaChunkOutput", "Unmatched track of type: " + i5);
                return new v1.n();
            }
            if (i5 == iArr[i6]) {
                return this.f12941b[i6];
            }
            i6++;
        }
    }
}
