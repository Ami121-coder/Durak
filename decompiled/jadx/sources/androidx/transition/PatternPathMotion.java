package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {
    private Path a;

    /* renamed from: b, reason: collision with root package name */
    private final Path f8148b = new Path();

    /* renamed from: c, reason: collision with root package name */
    private final Matrix f8149c = new Matrix();

    @SuppressLint({"RestrictedApi"})
    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f8237k);
        try {
            String i4 = androidx.core.content.res.k.i(obtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (i4 == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            c(androidx.core.graphics.d.e(i4));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private static float b(float f4, float f5) {
        return (float) Math.sqrt((f4 * f4) + (f5 * f5));
    }

    @Override // androidx.transition.PathMotion
    public Path a(float f4, float f5, float f6, float f7) {
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        float b2 = b(f8, f9);
        double atan2 = Math.atan2(f9, f8);
        this.f8149c.setScale(b2, b2);
        this.f8149c.postRotate((float) Math.toDegrees(atan2));
        this.f8149c.postTranslate(f4, f5);
        Path path = new Path();
        this.f8148b.transform(this.f8149c, path);
        return path;
    }

    public void c(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f4 = fArr[0];
        float f5 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f6 = fArr[0];
        float f7 = fArr[1];
        if (f6 == f4 && f7 == f5) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.f8149c.setTranslate(-f6, -f7);
        float f8 = f4 - f6;
        float f9 = f5 - f7;
        float b2 = 1.0f / b(f8, f9);
        this.f8149c.postScale(b2, b2);
        this.f8149c.postRotate((float) Math.toDegrees(-Math.atan2(f9, f8)));
        path.transform(this.f8149c, this.f8148b);
        this.a = path;
    }
}
