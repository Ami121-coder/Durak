package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.f;

/* loaded from: classes.dex */
public class ReactiveGuide extends View implements f.a {

    /* renamed from: b, reason: collision with root package name */
    private int f4142b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4143c;

    /* renamed from: d, reason: collision with root package name */
    private int f4144d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4145e;

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4142b = -1;
        this.f4143c = false;
        this.f4144d = 0;
        this.f4145e = true;
        super.setVisibility(8);
        a(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f4142b = -1;
        this.f4143c = false;
        this.f4144d = 0;
        this.f4145e = true;
        super.setVisibility(8);
        a(attributeSet);
    }

    private void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4290f3);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.f4309j3) {
                    this.f4142b = obtainStyledAttributes.getResourceId(index, this.f4142b);
                } else if (index == e.f4295g3) {
                    this.f4143c = obtainStyledAttributes.getBoolean(index, this.f4143c);
                } else if (index == e.f4305i3) {
                    this.f4144d = obtainStyledAttributes.getResourceId(index, this.f4144d);
                } else if (index == e.f4300h3) {
                    this.f4145e = obtainStyledAttributes.getBoolean(index, this.f4145e);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f4142b != -1) {
            ConstraintLayout.getSharedValues().a(this.f4142b, this);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.f4144d;
    }

    public int getAttributeId() {
        return this.f4142b;
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z4) {
        this.f4143c = z4;
    }

    public void setApplyToConstraintSetId(int i4) {
        this.f4144d = i4;
    }

    public void setAttributeId(int i4) {
        f sharedValues = ConstraintLayout.getSharedValues();
        int i5 = this.f4142b;
        if (i5 != -1) {
            sharedValues.b(i5, this);
        }
        this.f4142b = i4;
        if (i4 != -1) {
            sharedValues.a(i4, this);
        }
    }

    public void setGuidelineBegin(int i4) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.a = i4;
        setLayoutParams(layoutParams);
    }

    public void setGuidelineEnd(int i4) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f4081b = i4;
        setLayoutParams(layoutParams);
    }

    public void setGuidelinePercent(float f4) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f4083c = f4;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
    }
}
