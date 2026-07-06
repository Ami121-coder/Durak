package androidx.media3.exoplayer.video.spherical;

import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;
import y0.f0;

/* loaded from: classes.dex */
final class a {
    private final float[] a = new float[16];

    /* renamed from: b, reason: collision with root package name */
    private final float[] f7313b = new float[16];

    /* renamed from: c, reason: collision with root package name */
    private final f0 f7314c = new f0();

    /* renamed from: d, reason: collision with root package name */
    private boolean f7315d;

    public static void a(float[] fArr, float[] fArr2) {
        GlUtil.k(fArr);
        float f4 = fArr2[10];
        float f5 = fArr2[8];
        float sqrt = (float) Math.sqrt((f4 * f4) + (f5 * f5));
        float f6 = fArr2[10];
        fArr[0] = f6 / sqrt;
        float f7 = fArr2[8];
        fArr[2] = f7 / sqrt;
        fArr[8] = (-f7) / sqrt;
        fArr[10] = f6 / sqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f4 = fArr2[0];
        float f5 = -fArr2[1];
        float f6 = -fArr2[2];
        float length = Matrix.length(f4, f5, f6);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f4 / length, f5 / length, f6 / length);
        } else {
            GlUtil.k(fArr);
        }
    }

    public boolean c(float[] fArr, long j2) {
        float[] fArr2 = (float[]) this.f7314c.j(j2);
        if (fArr2 == null) {
            return false;
        }
        b(this.f7313b, fArr2);
        if (!this.f7315d) {
            a(this.a, this.f7313b);
            this.f7315d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.a, 0, this.f7313b, 0);
        return true;
    }

    public void d() {
        this.f7314c.c();
        this.f7315d = false;
    }

    public void e(long j2, float[] fArr) {
        this.f7314c.a(j2, fArr);
    }
}
