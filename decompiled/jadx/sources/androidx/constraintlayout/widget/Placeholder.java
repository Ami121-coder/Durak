package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: b, reason: collision with root package name */
    private int f4139b;

    /* renamed from: c, reason: collision with root package name */
    private View f4140c;

    /* renamed from: d, reason: collision with root package name */
    private int f4141d;

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4139b = -1;
        this.f4140c = null;
        this.f4141d = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f4139b = -1;
        this.f4140c = null;
        this.f4141d = 4;
        a(attributeSet);
    }

    private void a(AttributeSet attributeSet) {
        super.setVisibility(this.f4141d);
        this.f4139b = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.f4314k3);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.f4319l3) {
                    this.f4139b = obtainStyledAttributes.getResourceId(index, this.f4139b);
                } else if (index == e.f4324m3) {
                    this.f4141d = obtainStyledAttributes.getInt(index, this.f4141d);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f4140c == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f4140c.getLayoutParams();
        layoutParams2.f4121v0.o1(0);
        ConstraintWidget.DimensionBehaviour C = layoutParams.f4121v0.C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        if (C != dimensionBehaviour) {
            layoutParams.f4121v0.p1(layoutParams2.f4121v0.Y());
        }
        if (layoutParams.f4121v0.V() != dimensionBehaviour) {
            layoutParams.f4121v0.Q0(layoutParams2.f4121v0.z());
        }
        layoutParams2.f4121v0.o1(8);
    }

    public void c(ConstraintLayout constraintLayout) {
        if (this.f4139b == -1 && !isInEditMode()) {
            setVisibility(this.f4141d);
        }
        View findViewById = constraintLayout.findViewById(this.f4139b);
        this.f4140c = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.LayoutParams) findViewById.getLayoutParams()).f4098j0 = true;
            this.f4140c.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f4140c;
    }

    public int getEmptyVisibility() {
        return this.f4141d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((height / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i4) {
        View findViewById;
        if (this.f4139b == i4) {
            return;
        }
        View view = this.f4140c;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.f4140c.getLayoutParams()).f4098j0 = false;
            this.f4140c = null;
        }
        this.f4139b = i4;
        if (i4 == -1 || (findViewById = ((View) getParent()).findViewById(i4)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i4) {
        this.f4141d = i4;
    }
}
