package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* loaded from: classes.dex */
class n extends l {

    /* renamed from: d, reason: collision with root package name */
    private final SeekBar f2947d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f2948e;

    /* renamed from: f, reason: collision with root package name */
    private ColorStateList f2949f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f2950g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2951h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2952i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(SeekBar seekBar) {
        super(seekBar);
        this.f2949f = null;
        this.f2950g = null;
        this.f2951h = false;
        this.f2952i = false;
        this.f2947d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f2948e;
        if (drawable != null) {
            if (this.f2951h || this.f2952i) {
                Drawable q4 = androidx.core.graphics.drawable.a.q(drawable.mutate());
                this.f2948e = q4;
                if (this.f2951h) {
                    androidx.core.graphics.drawable.a.n(q4, this.f2949f);
                }
                if (this.f2952i) {
                    androidx.core.graphics.drawable.a.o(this.f2948e, this.f2950g);
                }
                if (this.f2948e.isStateful()) {
                    this.f2948e.setState(this.f2947d.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.l
    public void c(AttributeSet attributeSet, int i4) {
        super.c(attributeSet, i4);
        Context context = this.f2947d.getContext();
        int[] iArr = g.j.V;
        p0 u2 = p0.u(context, attributeSet, iArr, i4, 0);
        SeekBar seekBar = this.f2947d;
        androidx.core.view.x0.g0(seekBar, seekBar.getContext(), iArr, attributeSet, u2.q(), i4, 0);
        Drawable g4 = u2.g(g.j.W);
        if (g4 != null) {
            this.f2947d.setThumb(g4);
        }
        j(u2.f(g.j.X));
        int i5 = g.j.Z;
        if (u2.r(i5)) {
            this.f2950g = z.d(u2.j(i5, -1), this.f2950g);
            this.f2952i = true;
        }
        int i6 = g.j.Y;
        if (u2.r(i6)) {
            this.f2949f = u2.c(i6);
            this.f2951h = true;
        }
        u2.w();
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Canvas canvas) {
        if (this.f2948e != null) {
            int max = this.f2947d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2948e.getIntrinsicWidth();
                int intrinsicHeight = this.f2948e.getIntrinsicHeight();
                int i4 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i5 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2948e.setBounds(-i4, -i5, i4, i5);
                float width = ((this.f2947d.getWidth() - this.f2947d.getPaddingLeft()) - this.f2947d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f2947d.getPaddingLeft(), this.f2947d.getHeight() / 2);
                for (int i6 = 0; i6 <= max; i6++) {
                    this.f2948e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        Drawable drawable = this.f2948e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f2947d.getDrawableState())) {
            this.f2947d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        Drawable drawable = this.f2948e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f2948e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2948e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f2947d);
            androidx.core.graphics.drawable.a.l(drawable, this.f2947d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f2947d.getDrawableState());
            }
            f();
        }
        this.f2947d.invalidate();
    }
}
