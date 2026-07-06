package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.f1;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f2506j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f2507k;

    /* renamed from: l, reason: collision with root package name */
    private View f2508l;

    /* renamed from: m, reason: collision with root package name */
    private View f2509m;

    /* renamed from: n, reason: collision with root package name */
    private View f2510n;

    /* renamed from: o, reason: collision with root package name */
    private LinearLayout f2511o;

    /* renamed from: p, reason: collision with root package name */
    private TextView f2512p;

    /* renamed from: q, reason: collision with root package name */
    private TextView f2513q;

    /* renamed from: r, reason: collision with root package name */
    private int f2514r;

    /* renamed from: s, reason: collision with root package name */
    private int f2515s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2516t;

    /* renamed from: u, reason: collision with root package name */
    private int f2517u;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f2518b;

        a(androidx.appcompat.view.b bVar) {
            this.f2518b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f2518b.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a.f9054g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        p0 u2 = p0.u(context, attributeSet, g.j.f9290y, i4, 0);
        setBackground(u2.f(g.j.f9294z));
        this.f2514r = u2.m(g.j.D, 0);
        this.f2515s = u2.m(g.j.C, 0);
        this.f2823f = u2.l(g.j.B, 0);
        this.f2517u = u2.m(g.j.A, g.g.f9145d);
        u2.w();
    }

    private void i() {
        if (this.f2511o == null) {
            LayoutInflater.from(getContext()).inflate(g.g.a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2511o = linearLayout;
            this.f2512p = (TextView) linearLayout.findViewById(g.f.f9121e);
            this.f2513q = (TextView) this.f2511o.findViewById(g.f.f9120d);
            if (this.f2514r != 0) {
                this.f2512p.setTextAppearance(getContext(), this.f2514r);
            }
            if (this.f2515s != 0) {
                this.f2513q.setTextAppearance(getContext(), this.f2515s);
            }
        }
        this.f2512p.setText(this.f2506j);
        this.f2513q.setText(this.f2507k);
        boolean isEmpty = TextUtils.isEmpty(this.f2506j);
        boolean isEmpty2 = TextUtils.isEmpty(this.f2507k);
        this.f2513q.setVisibility(!isEmpty2 ? 0 : 8);
        this.f2511o.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f2511o.getParent() == null) {
            addView(this.f2511o);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ f1 f(int i4, long j2) {
        return super.f(i4, j2);
    }

    public void g() {
        if (this.f2508l == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f2507k;
    }

    public CharSequence getTitle() {
        return this.f2506j;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f2508l;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f2517u, (ViewGroup) this, false);
            this.f2508l = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f2508l);
        }
        View findViewById = this.f2508l.findViewById(g.f.f9125i);
        this.f2509m = findViewById;
        findViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
        ActionMenuPresenter actionMenuPresenter = this.f2822e;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.z();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f2822e = actionMenuPresenter2;
        actionMenuPresenter2.K(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f2822e, this.f2820c);
        ActionMenuView actionMenuView = (ActionMenuView) this.f2822e.p(this);
        this.f2821d = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f2821d, layoutParams);
    }

    public boolean j() {
        return this.f2516t;
    }

    public void k() {
        removeAllViews();
        this.f2510n = null;
        this.f2821d = null;
        this.f2822e = null;
        View view = this.f2509m;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        ActionMenuPresenter actionMenuPresenter = this.f2822e;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.L();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f2822e;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.C();
            this.f2822e.D();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        boolean b2 = a1.b(this);
        int paddingRight = b2 ? (i6 - i4) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
        View view = this.f2508l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2508l.getLayoutParams();
            int i8 = b2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i9 = b2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int d3 = androidx.appcompat.widget.a.d(paddingRight, i8, b2);
            paddingRight = androidx.appcompat.widget.a.d(d3 + e(this.f2508l, d3, paddingTop, paddingTop2, b2), i9, b2);
        }
        int i10 = paddingRight;
        LinearLayout linearLayout = this.f2511o;
        if (linearLayout != null && this.f2510n == null && linearLayout.getVisibility() != 8) {
            i10 += e(this.f2511o, i10, paddingTop, paddingTop2, b2);
        }
        int i11 = i10;
        View view2 = this.f2510n;
        if (view2 != null) {
            e(view2, i11, paddingTop, paddingTop2, b2);
        }
        int paddingLeft = b2 ? getPaddingLeft() : (i6 - i4) - getPaddingRight();
        ActionMenuView actionMenuView = this.f2821d;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        if (View.MeasureSpec.getMode(i4) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i5) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i4);
        int i6 = this.f2823f;
        if (i6 <= 0) {
            i6 = View.MeasureSpec.getSize(i5);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i7 = i6 - paddingTop;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, RecyclerView.UNDEFINED_DURATION);
        View view = this.f2508l;
        if (view != null) {
            int c2 = c(view, paddingLeft, makeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2508l.getLayoutParams();
            paddingLeft = c2 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f2821d;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f2821d, paddingLeft, makeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f2511o;
        if (linearLayout != null && this.f2510n == null) {
            if (this.f2516t) {
                this.f2511o.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f2511o.getMeasuredWidth();
                boolean z4 = measuredWidth <= paddingLeft;
                if (z4) {
                    paddingLeft -= measuredWidth;
                }
                this.f2511o.setVisibility(z4 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
            }
        }
        View view2 = this.f2510n;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i8 = layoutParams.width;
            int i9 = i8 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i8 >= 0) {
                paddingLeft = Math.min(i8, paddingLeft);
            }
            int i10 = layoutParams.height;
            int i11 = i10 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i10 >= 0) {
                i7 = Math.min(i10, i7);
            }
            this.f2510n.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i9), View.MeasureSpec.makeMeasureSpec(i7, i11));
        }
        if (this.f2823f > 0) {
            setMeasuredDimension(size, i6);
            return;
        }
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            int measuredHeight = getChildAt(i13).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i12) {
                i12 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i12);
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i4) {
        this.f2823f = i4;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f2510n;
        if (view2 != null) {
            removeView(view2);
        }
        this.f2510n = view;
        if (view != null && (linearLayout = this.f2511o) != null) {
            removeView(linearLayout);
            this.f2511o = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2507k = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f2506j = charSequence;
        i();
        androidx.core.view.x0.k0(this, charSequence);
    }

    public void setTitleOptional(boolean z4) {
        if (z4 != this.f2516t) {
            requestLayout();
        }
        this.f2516t = z4;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i4) {
        super.setVisibility(i4);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
