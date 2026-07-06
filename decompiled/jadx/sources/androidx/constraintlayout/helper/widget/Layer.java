package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    private boolean A;
    private boolean B;

    /* renamed from: k, reason: collision with root package name */
    private float f3552k;

    /* renamed from: l, reason: collision with root package name */
    private float f3553l;

    /* renamed from: m, reason: collision with root package name */
    private float f3554m;

    /* renamed from: n, reason: collision with root package name */
    ConstraintLayout f3555n;

    /* renamed from: o, reason: collision with root package name */
    private float f3556o;

    /* renamed from: p, reason: collision with root package name */
    private float f3557p;

    /* renamed from: q, reason: collision with root package name */
    protected float f3558q;

    /* renamed from: r, reason: collision with root package name */
    protected float f3559r;

    /* renamed from: s, reason: collision with root package name */
    protected float f3560s;

    /* renamed from: t, reason: collision with root package name */
    protected float f3561t;

    /* renamed from: u, reason: collision with root package name */
    protected float f3562u;

    /* renamed from: v, reason: collision with root package name */
    protected float f3563v;

    /* renamed from: w, reason: collision with root package name */
    boolean f3564w;

    /* renamed from: x, reason: collision with root package name */
    View[] f3565x;

    /* renamed from: y, reason: collision with root package name */
    private float f3566y;

    /* renamed from: z, reason: collision with root package name */
    private float f3567z;

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3552k = Float.NaN;
        this.f3553l = Float.NaN;
        this.f3554m = Float.NaN;
        this.f3556o = 1.0f;
        this.f3557p = 1.0f;
        this.f3558q = Float.NaN;
        this.f3559r = Float.NaN;
        this.f3560s = Float.NaN;
        this.f3561t = Float.NaN;
        this.f3562u = Float.NaN;
        this.f3563v = Float.NaN;
        this.f3564w = true;
        this.f3565x = null;
        this.f3566y = 0.0f;
        this.f3567z = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3552k = Float.NaN;
        this.f3553l = Float.NaN;
        this.f3554m = Float.NaN;
        this.f3556o = 1.0f;
        this.f3557p = 1.0f;
        this.f3558q = Float.NaN;
        this.f3559r = Float.NaN;
        this.f3560s = Float.NaN;
        this.f3561t = Float.NaN;
        this.f3562u = Float.NaN;
        this.f3563v = Float.NaN;
        this.f3564w = true;
        this.f3565x = null;
        this.f3566y = 0.0f;
        this.f3567z = 0.0f;
    }

    private void y() {
        int i4;
        if (this.f3555n == null || (i4 = this.f4047c) == 0) {
            return;
        }
        View[] viewArr = this.f3565x;
        if (viewArr == null || viewArr.length != i4) {
            this.f3565x = new View[i4];
        }
        for (int i5 = 0; i5 < this.f4047c; i5++) {
            this.f3565x[i5] = this.f3555n.p(this.f4046b[i5]);
        }
    }

    private void z() {
        if (this.f3555n == null) {
            return;
        }
        if (this.f3565x == null) {
            y();
        }
        x();
        double radians = Float.isNaN(this.f3554m) ? 0.0d : Math.toRadians(this.f3554m);
        float sin = (float) Math.sin(radians);
        float cos = (float) Math.cos(radians);
        float f4 = this.f3556o;
        float f5 = f4 * cos;
        float f6 = this.f3557p;
        float f7 = (-f6) * sin;
        float f8 = f4 * sin;
        float f9 = f6 * cos;
        for (int i4 = 0; i4 < this.f4047c; i4++) {
            View view = this.f3565x[i4];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f10 = left - this.f3558q;
            float f11 = top - this.f3559r;
            float f12 = (((f5 * f10) + (f7 * f11)) - f10) + this.f3566y;
            float f13 = (((f10 * f8) + (f9 * f11)) - f11) + this.f3567z;
            view.setTranslationX(f12);
            view.setTranslationY(f13);
            view.setScaleY(this.f3557p);
            view.setScaleX(this.f3556o);
            if (!Float.isNaN(this.f3554m)) {
                view.setRotation(this.f3554m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void j(ConstraintLayout constraintLayout) {
        i(constraintLayout);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f4050f = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4288f1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.f4322m1) {
                    this.A = true;
                } else if (index == e.f4356t1) {
                    this.B = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3555n = (ConstraintLayout) getParent();
        if (this.A || this.B) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i4 = 0; i4 < this.f4047c; i4++) {
                View p4 = this.f3555n.p(this.f4046b[i4]);
                if (p4 != null) {
                    if (this.A) {
                        p4.setVisibility(visibility);
                    }
                    if (this.B && elevation > 0.0f) {
                        p4.setTranslationZ(p4.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void r(ConstraintLayout constraintLayout) {
        y();
        this.f3558q = Float.NaN;
        this.f3559r = Float.NaN;
        ConstraintWidget b2 = ((ConstraintLayout.LayoutParams) getLayoutParams()).b();
        b2.p1(0);
        b2.Q0(0);
        x();
        layout(((int) this.f3562u) - getPaddingLeft(), ((int) this.f3563v) - getPaddingTop(), ((int) this.f3560s) + getPaddingRight(), ((int) this.f3561t) + getPaddingBottom());
        z();
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        h();
    }

    @Override // android.view.View
    public void setPivotX(float f4) {
        this.f3552k = f4;
        z();
    }

    @Override // android.view.View
    public void setPivotY(float f4) {
        this.f3553l = f4;
        z();
    }

    @Override // android.view.View
    public void setRotation(float f4) {
        this.f3554m = f4;
        z();
    }

    @Override // android.view.View
    public void setScaleX(float f4) {
        this.f3556o = f4;
        z();
    }

    @Override // android.view.View
    public void setScaleY(float f4) {
        this.f3557p = f4;
        z();
    }

    @Override // android.view.View
    public void setTranslationX(float f4) {
        this.f3566y = f4;
        z();
    }

    @Override // android.view.View
    public void setTranslationY(float f4) {
        this.f3567z = f4;
        z();
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void t(ConstraintLayout constraintLayout) {
        this.f3555n = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f3554m = rotation;
        } else {
            if (Float.isNaN(this.f3554m)) {
                return;
            }
            this.f3554m = rotation;
        }
    }

    protected void x() {
        if (this.f3555n == null) {
            return;
        }
        if (this.f3564w || Float.isNaN(this.f3558q) || Float.isNaN(this.f3559r)) {
            if (!Float.isNaN(this.f3552k) && !Float.isNaN(this.f3553l)) {
                this.f3559r = this.f3553l;
                this.f3558q = this.f3552k;
                return;
            }
            View[] n4 = n(this.f3555n);
            int left = n4[0].getLeft();
            int top = n4[0].getTop();
            int right = n4[0].getRight();
            int bottom = n4[0].getBottom();
            for (int i4 = 0; i4 < this.f4047c; i4++) {
                View view = n4[i4];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f3560s = right;
            this.f3561t = bottom;
            this.f3562u = left;
            this.f3563v = top;
            if (Float.isNaN(this.f3552k)) {
                this.f3558q = (left + right) / 2;
            } else {
                this.f3558q = this.f3552k;
            }
            if (Float.isNaN(this.f3553l)) {
                this.f3559r = (top + bottom) / 2;
            } else {
                this.f3559r = this.f3553l;
            }
        }
    }
}
