package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: g, reason: collision with root package name */
    private static final float f8085g = (float) Math.tan(Math.toRadians(35.0d));
    private float a;

    /* renamed from: b, reason: collision with root package name */
    private float f8086b;

    /* renamed from: c, reason: collision with root package name */
    private float f8087c;

    /* renamed from: d, reason: collision with root package name */
    private float f8088d;

    /* renamed from: e, reason: collision with root package name */
    private float f8089e;

    /* renamed from: f, reason: collision with root package name */
    private float f8090f;

    @SuppressLint({"RestrictedApi"})
    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0.0f;
        this.f8086b = 0.0f;
        this.f8087c = 70.0f;
        this.f8088d = 0.0f;
        this.f8089e = 0.0f;
        this.f8090f = f8085g;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f8236j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        d(androidx.core.content.res.k.f(obtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        c(androidx.core.content.res.k.f(obtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        b(androidx.core.content.res.k.f(obtainStyledAttributes, xmlPullParser, "maximumAngle", 2, 70.0f));
        obtainStyledAttributes.recycle();
    }

    private static float e(float f4) {
        if (f4 < 0.0f || f4 > 90.0f) {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
        return (float) Math.tan(Math.toRadians(f4 / 2.0f));
    }

    @Override // androidx.transition.PathMotion
    public Path a(float f4, float f5, float f6, float f7) {
        float f8;
        float f9;
        float f10;
        Path path = new Path();
        path.moveTo(f4, f5);
        float f11 = f6 - f4;
        float f12 = f7 - f5;
        float f13 = (f11 * f11) + (f12 * f12);
        float f14 = (f4 + f6) / 2.0f;
        float f15 = (f5 + f7) / 2.0f;
        float f16 = 0.25f * f13;
        boolean z4 = f5 > f7;
        if (Math.abs(f11) < Math.abs(f12)) {
            float abs = Math.abs(f13 / (f12 * 2.0f));
            if (z4) {
                f9 = abs + f7;
                f8 = f6;
            } else {
                f9 = abs + f5;
                f8 = f4;
            }
            f10 = this.f8089e;
        } else {
            float f17 = f13 / (f11 * 2.0f);
            if (z4) {
                f9 = f5;
                f8 = f17 + f4;
            } else {
                f8 = f6 - f17;
                f9 = f7;
            }
            f10 = this.f8088d;
        }
        float f18 = f16 * f10 * f10;
        float f19 = f14 - f8;
        float f20 = f15 - f9;
        float f21 = (f19 * f19) + (f20 * f20);
        float f22 = this.f8090f;
        float f23 = f16 * f22 * f22;
        if (f21 >= f18) {
            f18 = f21 > f23 ? f23 : 0.0f;
        }
        if (f18 != 0.0f) {
            float sqrt = (float) Math.sqrt(f18 / f21);
            f8 = ((f8 - f14) * sqrt) + f14;
            f9 = f15 + (sqrt * (f9 - f15));
        }
        path.cubicTo((f4 + f8) / 2.0f, (f5 + f9) / 2.0f, (f8 + f6) / 2.0f, (f9 + f7) / 2.0f, f6, f7);
        return path;
    }

    public void b(float f4) {
        this.f8087c = f4;
        this.f8090f = e(f4);
    }

    public void c(float f4) {
        this.a = f4;
        this.f8088d = e(f4);
    }

    public void d(float f4) {
        this.f8086b = f4;
        this.f8089e = e(f4);
    }
}
