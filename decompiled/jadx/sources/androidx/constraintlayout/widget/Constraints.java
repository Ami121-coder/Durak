package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: b, reason: collision with root package name */
    b f4134b;

    /* loaded from: classes.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {
        public float A0;
        public float B0;
        public float C0;
        public float D0;
        public float E0;
        public float F0;
        public float G0;
        public float H0;
        public float I0;
        public float J0;

        /* renamed from: x0, reason: collision with root package name */
        public float f4135x0;

        /* renamed from: y0, reason: collision with root package name */
        public boolean f4136y0;

        /* renamed from: z0, reason: collision with root package name */
        public float f4137z0;

        public LayoutParams(int i4, int i5) {
            super(i4, i5);
            this.f4135x0 = 1.0f;
            this.f4136y0 = false;
            this.f4137z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 1.0f;
            this.E0 = 1.0f;
            this.F0 = 0.0f;
            this.G0 = 0.0f;
            this.H0 = 0.0f;
            this.I0 = 0.0f;
            this.J0 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4135x0 = 1.0f;
            this.f4136y0 = false;
            this.f4137z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 1.0f;
            this.E0 = 1.0f;
            this.F0 = 0.0f;
            this.G0 = 0.0f;
            this.H0 = 0.0f;
            this.I0 = 0.0f;
            this.J0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.N4);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.O4) {
                    this.f4135x0 = obtainStyledAttributes.getFloat(index, this.f4135x0);
                } else if (index == e.Z4) {
                    this.f4137z0 = obtainStyledAttributes.getFloat(index, this.f4137z0);
                    this.f4136y0 = true;
                } else if (index == e.W4) {
                    this.B0 = obtainStyledAttributes.getFloat(index, this.B0);
                } else if (index == e.X4) {
                    this.C0 = obtainStyledAttributes.getFloat(index, this.C0);
                } else if (index == e.V4) {
                    this.A0 = obtainStyledAttributes.getFloat(index, this.A0);
                } else if (index == e.T4) {
                    this.D0 = obtainStyledAttributes.getFloat(index, this.D0);
                } else if (index == e.U4) {
                    this.E0 = obtainStyledAttributes.getFloat(index, this.E0);
                } else if (index == e.P4) {
                    this.F0 = obtainStyledAttributes.getFloat(index, this.F0);
                } else if (index == e.Q4) {
                    this.G0 = obtainStyledAttributes.getFloat(index, this.G0);
                } else if (index == e.R4) {
                    this.H0 = obtainStyledAttributes.getFloat(index, this.H0);
                } else if (index == e.S4) {
                    this.I0 = obtainStyledAttributes.getFloat(index, this.I0);
                } else if (index == e.Y4) {
                    this.J0 = obtainStyledAttributes.getFloat(index, this.J0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        c();
        super.setVisibility(8);
    }

    private void c() {
        Log.v("Constraints", " ################# init");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public b getConstraintSet() {
        if (this.f4134b == null) {
            this.f4134b = new b();
        }
        this.f4134b.q(this);
        return this.f4134b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
    }
}
