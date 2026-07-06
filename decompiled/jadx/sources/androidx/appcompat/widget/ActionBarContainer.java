package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    private boolean f2496b;

    /* renamed from: c, reason: collision with root package name */
    private View f2497c;

    /* renamed from: d, reason: collision with root package name */
    private View f2498d;

    /* renamed from: e, reason: collision with root package name */
    private View f2499e;

    /* renamed from: f, reason: collision with root package name */
    Drawable f2500f;

    /* renamed from: g, reason: collision with root package name */
    Drawable f2501g;

    /* renamed from: h, reason: collision with root package name */
    Drawable f2502h;

    /* renamed from: i, reason: collision with root package name */
    boolean f2503i;

    /* renamed from: j, reason: collision with root package name */
    boolean f2504j;

    /* renamed from: k, reason: collision with root package name */
    private int f2505k;

    /* loaded from: classes.dex */
    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.j.a);
        this.f2500f = obtainStyledAttributes.getDrawable(g.j.f9184b);
        this.f2501g = obtainStyledAttributes.getDrawable(g.j.f9192d);
        this.f2505k = obtainStyledAttributes.getDimensionPixelSize(g.j.f9221j, -1);
        boolean z4 = true;
        if (getId() == g.f.N) {
            this.f2503i = true;
            this.f2502h = obtainStyledAttributes.getDrawable(g.j.f9188c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f2503i ? this.f2500f != null || this.f2501g != null : this.f2502h != null) {
            z4 = false;
        }
        setWillNotDraw(z4);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2500f;
        if (drawable != null && drawable.isStateful()) {
            this.f2500f.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2501g;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2501g.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2502h;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f2502h.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f2497c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2500f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2501g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2502h;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2498d = findViewById(g.f.a);
        this.f2499e = findViewById(g.f.f9122f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f2496b || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        Drawable drawable;
        super.onLayout(z4, i4, i5, i6, i7);
        View view = this.f2497c;
        boolean z5 = true;
        boolean z6 = false;
        boolean z7 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i8 = layoutParams.bottomMargin;
            view.layout(i4, measuredHeight2 - i8, i6, measuredHeight - i8);
        }
        if (this.f2503i) {
            Drawable drawable2 = this.f2502h;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            z5 = z6;
        } else {
            if (this.f2500f != null) {
                if (this.f2498d.getVisibility() == 0) {
                    this.f2500f.setBounds(this.f2498d.getLeft(), this.f2498d.getTop(), this.f2498d.getRight(), this.f2498d.getBottom());
                } else {
                    View view2 = this.f2499e;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f2500f.setBounds(0, 0, 0, 0);
                    } else {
                        this.f2500f.setBounds(this.f2499e.getLeft(), this.f2499e.getTop(), this.f2499e.getRight(), this.f2499e.getBottom());
                    }
                }
                z6 = true;
            }
            this.f2504j = z7;
            if (z7 && (drawable = this.f2501g) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            z5 = z6;
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i4, int i5) {
        int i6;
        if (this.f2498d == null && View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE && (i6 = this.f2505k) >= 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i6, View.MeasureSpec.getSize(i5)), RecyclerView.UNDEFINED_DURATION);
        }
        super.onMeasure(i4, i5);
        if (this.f2498d == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        View view = this.f2497c;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!b(this.f2498d) ? a(this.f2498d) : !b(this.f2499e) ? a(this.f2499e) : 0) + a(this.f2497c), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i5) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f2500f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2500f);
        }
        this.f2500f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2498d;
            if (view != null) {
                this.f2500f.setBounds(view.getLeft(), this.f2498d.getTop(), this.f2498d.getRight(), this.f2498d.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f2503i ? !(this.f2500f != null || this.f2501g != null) : this.f2502h == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2502h;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2502h);
        }
        this.f2502h = drawable;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2503i && (drawable2 = this.f2502h) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f2503i ? !(this.f2500f != null || this.f2501g != null) : this.f2502h == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2501g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2501g);
        }
        this.f2501g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2504j && (drawable2 = this.f2501g) != null) {
                drawable2.setBounds(this.f2497c.getLeft(), this.f2497c.getTop(), this.f2497c.getRight(), this.f2497c.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f2503i ? !(this.f2500f != null || this.f2501g != null) : this.f2502h == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(j0 j0Var) {
        View view = this.f2497c;
        if (view != null) {
            removeView(view);
        }
        this.f2497c = j0Var;
    }

    public void setTransitioning(boolean z4) {
        this.f2496b = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z4 = i4 == 0;
        Drawable drawable = this.f2500f;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f2501g;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.f2502h;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i4) {
        if (i4 != 0) {
            return super.startActionModeForChild(view, callback, i4);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f2500f && !this.f2503i) || (drawable == this.f2501g && this.f2504j) || ((drawable == this.f2502h && this.f2503i) || super.verifyDrawable(drawable));
    }
}
