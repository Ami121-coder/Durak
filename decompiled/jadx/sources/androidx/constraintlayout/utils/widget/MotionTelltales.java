package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.e;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* renamed from: m, reason: collision with root package name */
    private Paint f4020m;

    /* renamed from: n, reason: collision with root package name */
    MotionLayout f4021n;

    /* renamed from: o, reason: collision with root package name */
    float[] f4022o;

    /* renamed from: p, reason: collision with root package name */
    Matrix f4023p;

    /* renamed from: q, reason: collision with root package name */
    int f4024q;

    /* renamed from: r, reason: collision with root package name */
    int f4025r;

    /* renamed from: s, reason: collision with root package name */
    float f4026s;

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4020m = new Paint();
        this.f4022o = new float[2];
        this.f4023p = new Matrix();
        this.f4024q = 0;
        this.f4025r = -65281;
        this.f4026s = 0.25f;
        a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f4020m = new Paint();
        this.f4022o = new float[2];
        this.f4023p = new Matrix();
        this.f4024q = 0;
        this.f4025r = -65281;
        this.f4026s = 0.25f;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.Y9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.Z9) {
                    this.f4025r = obtainStyledAttributes.getColor(index, this.f4025r);
                } else if (index == e.ba) {
                    this.f4024q = obtainStyledAttributes.getInt(index, this.f4024q);
                } else if (index == e.aa) {
                    this.f4026s = obtainStyledAttributes.getFloat(index, this.f4026s);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f4020m.setColor(this.f4025r);
        this.f4020m.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f4023p);
        if (this.f4021n == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f4021n = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i4 = 0; i4 < 5; i4++) {
            float f4 = fArr[i4];
            for (int i5 = 0; i5 < 5; i5++) {
                float f5 = fArr[i5];
                this.f4021n.r0(this, f5, f4, this.f4022o, this.f4024q);
                this.f4023p.mapVectors(this.f4022o);
                float f6 = width * f5;
                float f7 = height * f4;
                float[] fArr2 = this.f4022o;
                float f8 = fArr2[0];
                float f9 = this.f4026s;
                float f10 = f7 - (fArr2[1] * f9);
                this.f4023p.mapVectors(fArr2);
                canvas.drawLine(f6, f7, f6 - (f8 * f9), f10, this.f4020m);
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f3984g = charSequence.toString();
        requestLayout();
    }
}
