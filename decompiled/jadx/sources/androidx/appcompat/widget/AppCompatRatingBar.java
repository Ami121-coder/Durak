package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: b, reason: collision with root package name */
    private final l f2641b;

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a.G);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        l0.a(this, getContext());
        l lVar = new l(this);
        this.f2641b = lVar;
        lVar.c(attributeSet, i4);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        Bitmap b2 = this.f2641b.b();
        if (b2 != null) {
            setMeasuredDimension(View.resolveSizeAndState(b2.getWidth() * getNumStars(), i4, 0), getMeasuredHeight());
        }
    }
}
