package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.e;

/* loaded from: classes.dex */
public class MotionButton extends AppCompatButton {

    /* renamed from: e, reason: collision with root package name */
    private float f3990e;

    /* renamed from: f, reason: collision with root package name */
    private float f3991f;

    /* renamed from: g, reason: collision with root package name */
    private Path f3992g;

    /* renamed from: h, reason: collision with root package name */
    ViewOutlineProvider f3993h;

    /* renamed from: i, reason: collision with root package name */
    RectF f3994i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), (Math.min(r3, r4) * MotionButton.this.f3990e) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.f3991f);
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3990e = 0.0f;
        this.f3991f = Float.NaN;
        c(context, attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3990e = 0.0f;
        this.f3991f = Float.NaN;
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.y5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.I5) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == e.J5) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.f3991f;
    }

    public float getRoundPercent() {
        return this.f3990e;
    }

    public void setRound(float f4) {
        if (Float.isNaN(f4)) {
            this.f3991f = f4;
            float f5 = this.f3990e;
            this.f3990e = -1.0f;
            setRoundPercent(f5);
            return;
        }
        boolean z4 = this.f3991f != f4;
        this.f3991f = f4;
        if (f4 != 0.0f) {
            if (this.f3992g == null) {
                this.f3992g = new Path();
            }
            if (this.f3994i == null) {
                this.f3994i = new RectF();
            }
            if (this.f3993h == null) {
                b bVar = new b();
                this.f3993h = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f3994i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3992g.reset();
            Path path = this.f3992g;
            RectF rectF = this.f3994i;
            float f6 = this.f3991f;
            path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f4) {
        boolean z4 = this.f3990e != f4;
        this.f3990e = f4;
        if (f4 != 0.0f) {
            if (this.f3992g == null) {
                this.f3992g = new Path();
            }
            if (this.f3994i == null) {
                this.f3994i = new RectF();
            }
            if (this.f3993h == null) {
                a aVar = new a();
                this.f3993h = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f3990e) / 2.0f;
            this.f3994i.set(0.0f, 0.0f, width, height);
            this.f3992g.reset();
            this.f3992g.addRoundRect(this.f3994i, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }
}
