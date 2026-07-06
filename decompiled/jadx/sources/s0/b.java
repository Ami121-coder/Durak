package s0;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
abstract class b implements Interpolator {
    private final float[] a;

    /* renamed from: b, reason: collision with root package name */
    private final float f13550b;

    /* JADX INFO: Access modifiers changed from: protected */
    public b(float[] fArr) {
        this.a = fArr;
        this.f13550b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f4) {
        if (f4 >= 1.0f) {
            return 1.0f;
        }
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.a;
        int min = Math.min((int) ((fArr.length - 1) * f4), fArr.length - 2);
        float f5 = this.f13550b;
        float f6 = (f4 - (min * f5)) / f5;
        float[] fArr2 = this.a;
        float f7 = fArr2[min];
        return f7 + (f6 * (fArr2[min + 1] - f7));
    }
}
