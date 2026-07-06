package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements e.b, androidx.appcompat.view.menu.k {
    private int A;
    d B;

    /* renamed from: q, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f2571q;

    /* renamed from: r, reason: collision with root package name */
    private Context f2572r;

    /* renamed from: s, reason: collision with root package name */
    private int f2573s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2574t;

    /* renamed from: u, reason: collision with root package name */
    private ActionMenuPresenter f2575u;

    /* renamed from: v, reason: collision with root package name */
    private j.a f2576v;

    /* renamed from: w, reason: collision with root package name */
    e.a f2577w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f2578x;

    /* renamed from: y, reason: collision with root package name */
    private int f2579y;

    /* renamed from: z, reason: collision with root package name */
    private int f2580z;

    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {
        public boolean a;

        /* renamed from: b, reason: collision with root package name */
        public int f2581b;

        /* renamed from: c, reason: collision with root package name */
        public int f2582c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f2583d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f2584e;

        /* renamed from: f, reason: collision with root package name */
        boolean f2585f;

        public LayoutParams(int i4, int i5) {
            super(i4, i5);
            this.a = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.a = layoutParams.a;
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        boolean a();

        boolean b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements j.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            d dVar = ActionMenuView.this.B;
            return dVar != null && dVar.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            e.a aVar = ActionMenuView.this.f2577w;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f4 = context.getResources().getDisplayMetrics().density;
        this.f2580z = (int) (56.0f * f4);
        this.A = (int) (f4 * 4.0f);
        this.f2572r = context;
        this.f2573s = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int J(View view, int i4, int i5, int i6, int i7) {
        int i8;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i6) - i7, View.MeasureSpec.getMode(i6));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z4 = false;
        boolean z5 = actionMenuItemView != null && actionMenuItemView.f();
        if (i5 > 0) {
            i8 = 2;
            if (!z5 || i5 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i5 * i4, RecyclerView.UNDEFINED_DURATION), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i9 = measuredWidth / i4;
                if (measuredWidth % i4 != 0) {
                    i9++;
                }
                if (!z5 || i9 >= 2) {
                    i8 = i9;
                }
                if (!layoutParams.a && z5) {
                    z4 = true;
                }
                layoutParams.f2583d = z4;
                layoutParams.f2581b = i8;
                view.measure(View.MeasureSpec.makeMeasureSpec(i4 * i8, 1073741824), makeMeasureSpec);
                return i8;
            }
        }
        i8 = 0;
        if (!layoutParams.a) {
            z4 = true;
        }
        layoutParams.f2583d = z4;
        layoutParams.f2581b = i8;
        view.measure(View.MeasureSpec.makeMeasureSpec(i4 * i8, 1073741824), makeMeasureSpec);
        return i8;
    }

    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v14 */
    private void K(int i4, int i5) {
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        boolean z5;
        boolean z6;
        int i10;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, paddingTop, -2);
        int i11 = size - paddingLeft;
        int i12 = this.f2580z;
        int i13 = i11 / i12;
        int i14 = i11 % i12;
        if (i13 == 0) {
            setMeasuredDimension(i11, 0);
            return;
        }
        int i15 = i12 + (i14 / i13);
        int childCount = getChildCount();
        int i16 = 0;
        int i17 = 0;
        boolean z7 = false;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        long j2 = 0;
        while (i17 < childCount) {
            View childAt = getChildAt(i17);
            int i21 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z8 = childAt instanceof ActionMenuItemView;
                int i22 = i18 + 1;
                if (z8) {
                    int i23 = this.A;
                    i10 = i22;
                    r14 = 0;
                    childAt.setPadding(i23, 0, i23, 0);
                } else {
                    i10 = i22;
                    r14 = 0;
                }
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.f2585f = r14;
                layoutParams.f2582c = r14;
                layoutParams.f2581b = r14;
                layoutParams.f2583d = r14;
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = r14;
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = r14;
                layoutParams.f2584e = z8 && ((ActionMenuItemView) childAt).f();
                int J = J(childAt, i15, layoutParams.a ? 1 : i13, childMeasureSpec, paddingTop);
                i19 = Math.max(i19, J);
                if (layoutParams.f2583d) {
                    i20++;
                }
                if (layoutParams.a) {
                    z7 = true;
                }
                i13 -= J;
                i16 = Math.max(i16, childAt.getMeasuredHeight());
                if (J == 1) {
                    j2 |= 1 << i17;
                    i16 = i16;
                }
                i18 = i10;
            }
            i17++;
            size2 = i21;
        }
        int i24 = size2;
        boolean z9 = z7 && i18 == 2;
        boolean z10 = false;
        while (i20 > 0 && i13 > 0) {
            int i25 = Integer.MAX_VALUE;
            int i26 = 0;
            int i27 = 0;
            long j4 = 0;
            while (i27 < childCount) {
                boolean z11 = z10;
                LayoutParams layoutParams2 = (LayoutParams) getChildAt(i27).getLayoutParams();
                int i28 = i16;
                if (layoutParams2.f2583d) {
                    int i29 = layoutParams2.f2581b;
                    if (i29 < i25) {
                        j4 = 1 << i27;
                        i25 = i29;
                        i26 = 1;
                    } else if (i29 == i25) {
                        i26++;
                        j4 |= 1 << i27;
                    }
                }
                i27++;
                i16 = i28;
                z10 = z11;
            }
            z4 = z10;
            i8 = i16;
            j2 |= j4;
            if (i26 > i13) {
                i6 = mode;
                i7 = i11;
                break;
            }
            int i30 = i25 + 1;
            int i31 = 0;
            while (i31 < childCount) {
                View childAt2 = getChildAt(i31);
                LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                int i32 = i11;
                int i33 = mode;
                long j5 = 1 << i31;
                if ((j4 & j5) == 0) {
                    if (layoutParams3.f2581b == i30) {
                        j2 |= j5;
                    }
                    z6 = z9;
                } else {
                    if (z9 && layoutParams3.f2584e && i13 == 1) {
                        int i34 = this.A;
                        z6 = z9;
                        childAt2.setPadding(i34 + i15, 0, i34, 0);
                    } else {
                        z6 = z9;
                    }
                    layoutParams3.f2581b++;
                    layoutParams3.f2585f = true;
                    i13--;
                }
                i31++;
                mode = i33;
                i11 = i32;
                z9 = z6;
            }
            i16 = i8;
            z10 = true;
        }
        i6 = mode;
        i7 = i11;
        z4 = z10;
        i8 = i16;
        boolean z12 = !z7 && i18 == 1;
        if (i13 <= 0 || j2 == 0 || (i13 >= i18 - 1 && !z12 && i19 <= 1)) {
            i9 = 0;
            z5 = z4;
        } else {
            float bitCount = Long.bitCount(j2);
            if (z12) {
                i9 = 0;
            } else {
                i9 = 0;
                if ((j2 & 1) != 0 && !((LayoutParams) getChildAt(0).getLayoutParams()).f2584e) {
                    bitCount -= 0.5f;
                }
                int i35 = childCount - 1;
                if ((j2 & (1 << i35)) != 0 && !((LayoutParams) getChildAt(i35).getLayoutParams()).f2584e) {
                    bitCount -= 0.5f;
                }
            }
            int i36 = bitCount > 0.0f ? (int) ((i13 * i15) / bitCount) : i9;
            z5 = z4;
            for (int i37 = i9; i37 < childCount; i37++) {
                if ((j2 & (1 << i37)) != 0) {
                    View childAt3 = getChildAt(i37);
                    LayoutParams layoutParams4 = (LayoutParams) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        layoutParams4.f2582c = i36;
                        layoutParams4.f2585f = true;
                        if (i37 == 0 && !layoutParams4.f2584e) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = (-i36) / 2;
                        }
                        z5 = true;
                    } else if (layoutParams4.a) {
                        layoutParams4.f2582c = i36;
                        layoutParams4.f2585f = true;
                        ((LinearLayout.LayoutParams) layoutParams4).rightMargin = (-i36) / 2;
                        z5 = true;
                    } else {
                        if (i37 != 0) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = i36 / 2;
                        }
                        if (i37 != childCount - 1) {
                            ((LinearLayout.LayoutParams) layoutParams4).rightMargin = i36 / 2;
                        }
                    }
                }
            }
        }
        if (z5) {
            for (int i38 = i9; i38 < childCount; i38++) {
                View childAt4 = getChildAt(i38);
                LayoutParams layoutParams5 = (LayoutParams) childAt4.getLayoutParams();
                if (layoutParams5.f2585f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((layoutParams5.f2581b * i15) + layoutParams5.f2582c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i7, i6 != 1073741824 ? i8 : i24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : new LayoutParams(layoutParams);
        if (((LinearLayout.LayoutParams) layoutParams2).gravity <= 0) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        return layoutParams2;
    }

    public LayoutParams D() {
        LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.a = true;
        return generateDefaultLayoutParams;
    }

    protected boolean E(int i4) {
        boolean z4 = false;
        if (i4 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i4 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i4);
        if (i4 < getChildCount() && (childAt instanceof a)) {
            z4 = ((a) childAt).a();
        }
        return (i4 <= 0 || !(childAt2 instanceof a)) ? z4 : z4 | ((a) childAt2).b();
    }

    public boolean F() {
        ActionMenuPresenter actionMenuPresenter = this.f2575u;
        return actionMenuPresenter != null && actionMenuPresenter.C();
    }

    public boolean G() {
        ActionMenuPresenter actionMenuPresenter = this.f2575u;
        return actionMenuPresenter != null && actionMenuPresenter.E();
    }

    public boolean H() {
        ActionMenuPresenter actionMenuPresenter = this.f2575u;
        return actionMenuPresenter != null && actionMenuPresenter.F();
    }

    public boolean I() {
        return this.f2574t;
    }

    public androidx.appcompat.view.menu.e L() {
        return this.f2571q;
    }

    public void M(j.a aVar, e.a aVar2) {
        this.f2576v = aVar;
        this.f2577w = aVar2;
    }

    public boolean N() {
        ActionMenuPresenter actionMenuPresenter = this.f2575u;
        return actionMenuPresenter != null && actionMenuPresenter.L();
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(androidx.appcompat.view.menu.e eVar) {
        this.f2571q = eVar;
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean c(androidx.appcompat.view.menu.g gVar) {
        return this.f2571q.M(gVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f2571q == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f2571q = eVar;
            eVar.S(new c());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f2575u = actionMenuPresenter;
            actionMenuPresenter.K(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f2575u;
            j.a aVar = this.f2576v;
            if (aVar == null) {
                aVar = new b();
            }
            actionMenuPresenter2.c(aVar);
            this.f2571q.c(this.f2575u, this.f2572r);
            this.f2575u.I(this);
        }
        return this.f2571q;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f2575u.B();
    }

    public int getPopupTheme() {
        return this.f2573s;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f2575u;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.f(false);
            if (this.f2575u.F()) {
                this.f2575u.C();
                this.f2575u.L();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int width;
        int i8;
        if (!this.f2578x) {
            super.onLayout(z4, i4, i5, i6, i7);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i7 - i5) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i6 - i4;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean b2 = a1.b(this);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (E(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b2) {
                        i8 = getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        width = i8 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        i8 = width - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(i8, i14, width, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin) + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    E(i13);
                    i12++;
                }
            }
        }
        if (childCount == 1 && i11 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i15 = (i10 / 2) - (measuredWidth2 / 2);
            int i16 = i9 - (measuredHeight2 / 2);
            childAt2.layout(i15, i16, measuredWidth2 + i15, measuredHeight2 + i16);
            return;
        }
        int i17 = i12 - (i11 ^ 1);
        int max = Math.max(0, i17 > 0 ? paddingRight / i17 : 0);
        if (b2) {
            int width2 = getWidth() - getPaddingRight();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt3 = getChildAt(i18);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.a) {
                    int i19 = width2 - ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i20 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i19 - measuredWidth3, i20, i19, measuredHeight3 + i20);
                    width2 = i19 - ((measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt4 = getChildAt(i21);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.a) {
                int i22 = paddingLeft + ((LinearLayout.LayoutParams) layoutParams3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i23 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i22, i23, i22 + measuredWidth4, measuredHeight4 + i23);
                paddingLeft = i22 + measuredWidth4 + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + max;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i4, int i5) {
        androidx.appcompat.view.menu.e eVar;
        boolean z4 = this.f2578x;
        boolean z5 = View.MeasureSpec.getMode(i4) == 1073741824;
        this.f2578x = z5;
        if (z4 != z5) {
            this.f2579y = 0;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (this.f2578x && (eVar = this.f2571q) != null && size != this.f2579y) {
            this.f2579y = size;
            eVar.L(true);
        }
        int childCount = getChildCount();
        if (this.f2578x && childCount > 0) {
            K(i4, i5);
            return;
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
            ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
        }
        super.onMeasure(i4, i5);
    }

    public void setExpandedActionViewsExclusive(boolean z4) {
        this.f2575u.H(z4);
    }

    public void setOnMenuItemClickListener(d dVar) {
        this.B = dVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f2575u.J(drawable);
    }

    public void setOverflowReserved(boolean z4) {
        this.f2574t = z4;
    }

    public void setPopupTheme(int i4) {
        if (this.f2573s != i4) {
            this.f2573s = i4;
            if (i4 == 0) {
                this.f2572r = getContext();
            } else {
                this.f2572r = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f2575u = actionMenuPresenter;
        actionMenuPresenter.I(this);
    }

    public void z() {
        ActionMenuPresenter actionMenuPresenter = this.f2575u;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.z();
        }
    }
}
