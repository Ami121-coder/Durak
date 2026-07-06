package v0;

import com.badlogic.gdx.graphics.GL20;
import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: f, reason: collision with root package name */
    private static final String f13841f = n0.t0(0);

    /* renamed from: g, reason: collision with root package name */
    private static final String f13842g = n0.t0(1);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13843b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13844c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.a[] f13845d;

    /* renamed from: e, reason: collision with root package name */
    private int f13846e;

    public c0(String str, androidx.media3.common.a... aVarArr) {
        y0.a.a(aVarArr.length > 0);
        this.f13843b = str;
        this.f13845d = aVarArr;
        this.a = aVarArr.length;
        int i4 = u.i(aVarArr[0].f5726n);
        this.f13844c = i4 == -1 ? u.i(aVarArr[0].f5725m) : i4;
        f();
    }

    public c0(androidx.media3.common.a... aVarArr) {
        this("", aVarArr);
    }

    private static void c(String str, String str2, String str3, int i4) {
        y0.n.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i4 + ")"));
    }

    private static String d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int e(int i4) {
        return i4 | GL20.GL_COLOR_BUFFER_BIT;
    }

    private void f() {
        String d3 = d(this.f13845d[0].f5716d);
        int e4 = e(this.f13845d[0].f5718f);
        int i4 = 1;
        while (true) {
            androidx.media3.common.a[] aVarArr = this.f13845d;
            if (i4 >= aVarArr.length) {
                return;
            }
            if (!d3.equals(d(aVarArr[i4].f5716d))) {
                androidx.media3.common.a[] aVarArr2 = this.f13845d;
                c("languages", aVarArr2[0].f5716d, aVarArr2[i4].f5716d, i4);
                return;
            } else {
                if (e4 != e(this.f13845d[i4].f5718f)) {
                    c("role flags", Integer.toBinaryString(this.f13845d[0].f5718f), Integer.toBinaryString(this.f13845d[i4].f5718f), i4);
                    return;
                }
                i4++;
            }
        }
    }

    public androidx.media3.common.a a(int i4) {
        return this.f13845d[i4];
    }

    public int b(androidx.media3.common.a aVar) {
        int i4 = 0;
        while (true) {
            androidx.media3.common.a[] aVarArr = this.f13845d;
            if (i4 >= aVarArr.length) {
                return -1;
            }
            if (aVar == aVarArr[i4]) {
                return i4;
            }
            i4++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f13843b.equals(c0Var.f13843b) && Arrays.equals(this.f13845d, c0Var.f13845d);
    }

    public int hashCode() {
        if (this.f13846e == 0) {
            this.f13846e = ((527 + this.f13843b.hashCode()) * 31) + Arrays.hashCode(this.f13845d);
        }
        return this.f13846e;
    }
}
