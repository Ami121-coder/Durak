package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.i {

    /* renamed from: k, reason: collision with root package name */
    private boolean f3577k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f3578l;

    /* renamed from: m, reason: collision with root package name */
    private float f3579m;

    /* renamed from: n, reason: collision with root package name */
    protected View[] f3580n;

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3577k = false;
        this.f3578l = false;
        o(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3577k = false;
        this.f3578l = false;
        o(attributeSet);
    }

    public void A(MotionLayout motionLayout) {
    }

    public void B(Canvas canvas) {
    }

    public void C(Canvas canvas) {
    }

    public void D(MotionLayout motionLayout, HashMap hashMap) {
    }

    public void E(View view, float f4) {
    }

    public void a(MotionLayout motionLayout, int i4, int i5, float f4) {
    }

    public void b(MotionLayout motionLayout, int i4) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void c(MotionLayout motionLayout, int i4, int i5) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void d(MotionLayout motionLayout, int i4, boolean z4, float f4) {
    }

    public float getProgress() {
        return this.f3579m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.e.n9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == androidx.constraintlayout.widget.e.p9) {
                    this.f3577k = obtainStyledAttributes.getBoolean(index, this.f3577k);
                } else if (index == androidx.constraintlayout.widget.e.o9) {
                    this.f3578l = obtainStyledAttributes.getBoolean(index, this.f3578l);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f4) {
        this.f3579m = f4;
        int i4 = 0;
        if (this.f4047c > 0) {
            this.f3580n = n((ConstraintLayout) getParent());
            while (i4 < this.f4047c) {
                E(this.f3580n[i4], f4);
                i4++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i4 < childCount) {
            View childAt = viewGroup.getChildAt(i4);
            if (!(childAt instanceof MotionHelper)) {
                E(childAt, f4);
            }
            i4++;
        }
    }

    public boolean x() {
        return false;
    }

    public boolean y() {
        return this.f3578l;
    }

    public boolean z() {
        return this.f3577k;
    }
}
