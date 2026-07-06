package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.w {
    private ColorStateList A;
    private ColorStateList B;
    private boolean C;
    private boolean D;
    private final ArrayList E;
    private final ArrayList F;
    private final int[] G;
    final androidx.core.view.z H;
    private ArrayList I;
    private final ActionMenuView.d J;
    private t0 K;
    private ActionMenuPresenter L;
    private f M;
    private j.a N;
    e.a O;
    private boolean P;
    private OnBackInvokedCallback Q;
    private OnBackInvokedDispatcher R;
    private boolean S;
    private final Runnable T;

    /* renamed from: b, reason: collision with root package name */
    ActionMenuView f2781b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f2782c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f2783d;

    /* renamed from: e, reason: collision with root package name */
    private ImageButton f2784e;

    /* renamed from: f, reason: collision with root package name */
    private ImageView f2785f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f2786g;

    /* renamed from: h, reason: collision with root package name */
    private CharSequence f2787h;

    /* renamed from: i, reason: collision with root package name */
    ImageButton f2788i;

    /* renamed from: j, reason: collision with root package name */
    View f2789j;

    /* renamed from: k, reason: collision with root package name */
    private Context f2790k;

    /* renamed from: l, reason: collision with root package name */
    private int f2791l;

    /* renamed from: m, reason: collision with root package name */
    private int f2792m;

    /* renamed from: n, reason: collision with root package name */
    private int f2793n;

    /* renamed from: o, reason: collision with root package name */
    int f2794o;

    /* renamed from: p, reason: collision with root package name */
    private int f2795p;

    /* renamed from: q, reason: collision with root package name */
    private int f2796q;

    /* renamed from: r, reason: collision with root package name */
    private int f2797r;

    /* renamed from: s, reason: collision with root package name */
    private int f2798s;

    /* renamed from: t, reason: collision with root package name */
    private int f2799t;

    /* renamed from: u, reason: collision with root package name */
    private i0 f2800u;

    /* renamed from: v, reason: collision with root package name */
    private int f2801v;

    /* renamed from: w, reason: collision with root package name */
    private int f2802w;

    /* renamed from: x, reason: collision with root package name */
    private int f2803x;

    /* renamed from: y, reason: collision with root package name */
    private CharSequence f2804y;

    /* renamed from: z, reason: collision with root package name */
    private CharSequence f2805z;

    /* loaded from: classes.dex */
    public static class LayoutParams extends ActionBar.LayoutParams {

        /* renamed from: b, reason: collision with root package name */
        int f2806b;

        public LayoutParams(int i4, int i5) {
            super(i4, i5);
            this.f2806b = 0;
            this.a = 8388627;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2806b = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2806b = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2806b = 0;
            a(marginLayoutParams);
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2806b = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f2806b = 0;
            this.f2806b = layoutParams.f2806b;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        int f2807d;

        /* renamed from: e, reason: collision with root package name */
        boolean f2808e;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i4) {
                return new SavedState[i4];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2807d = parcel.readInt();
            this.f2808e = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            parcel.writeInt(this.f2807d);
            parcel.writeInt(this.f2808e ? 1 : 0);
        }
    }

    /* loaded from: classes.dex */
    class a implements ActionMenuView.d {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.d
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.H.j(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e.a aVar = Toolbar.this.O;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.f2781b.H()) {
                Toolbar.this.H.k(eVar);
            }
            e.a aVar = Toolbar.this.O;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.s0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements androidx.appcompat.view.menu.j {

        /* renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.e f2812b;

        /* renamed from: c, reason: collision with root package name */
        androidx.appcompat.view.menu.g f2813c;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean b(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f2788i.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f2788i);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f2788i);
            }
            Toolbar.this.f2789j = gVar.getActionView();
            this.f2813c = gVar;
            ViewParent parent2 = Toolbar.this.f2789j.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f2789j);
                }
                LayoutParams generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.a = (toolbar4.f2794o & 112) | 8388611;
                generateDefaultLayoutParams.f2806b = 2;
                toolbar4.f2789j.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f2789j);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f2789j;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).b();
            }
            Toolbar.this.Q();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean d(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void f(boolean z4) {
            if (this.f2813c != null) {
                androidx.appcompat.view.menu.e eVar = this.f2812b;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        if (this.f2812b.getItem(i4) == this.f2813c) {
                            return;
                        }
                    }
                }
                h(this.f2812b, this.f2813c);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean g() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean h(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f2789j;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).d();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f2789j);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f2788i);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f2789j = null;
            toolbar3.a();
            this.f2813c = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.Q();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void i(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f2812b;
            if (eVar2 != null && (gVar = this.f2813c) != null) {
                eVar2.f(gVar);
            }
            this.f2812b = eVar;
        }
    }

    /* loaded from: classes.dex */
    public interface g {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a.N);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f2803x = 8388627;
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new int[2];
        this.H = new androidx.core.view.z(new Runnable() { // from class: androidx.appcompat.widget.r0
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.y();
            }
        });
        this.I = new ArrayList();
        this.J = new a();
        this.T = new b();
        Context context2 = getContext();
        int[] iArr = g.j.f9205f3;
        p0 u2 = p0.u(context2, attributeSet, iArr, i4, 0);
        androidx.core.view.x0.g0(this, context, iArr, attributeSet, u2.q(), i4, 0);
        this.f2792m = u2.m(g.j.H3, 0);
        this.f2793n = u2.m(g.j.f9293y3, 0);
        this.f2803x = u2.k(g.j.f9210g3, this.f2803x);
        this.f2794o = u2.k(g.j.f9215h3, 48);
        int d3 = u2.d(g.j.B3, 0);
        int i5 = g.j.G3;
        d3 = u2.r(i5) ? u2.d(i5, d3) : d3;
        this.f2799t = d3;
        this.f2798s = d3;
        this.f2797r = d3;
        this.f2796q = d3;
        int d4 = u2.d(g.j.E3, -1);
        if (d4 >= 0) {
            this.f2796q = d4;
        }
        int d5 = u2.d(g.j.D3, -1);
        if (d5 >= 0) {
            this.f2797r = d5;
        }
        int d6 = u2.d(g.j.F3, -1);
        if (d6 >= 0) {
            this.f2798s = d6;
        }
        int d7 = u2.d(g.j.C3, -1);
        if (d7 >= 0) {
            this.f2799t = d7;
        }
        this.f2795p = u2.e(g.j.f9267s3, -1);
        int d8 = u2.d(g.j.f9248o3, RecyclerView.UNDEFINED_DURATION);
        int d9 = u2.d(g.j.f9229k3, RecyclerView.UNDEFINED_DURATION);
        int e4 = u2.e(g.j.f9239m3, 0);
        int e5 = u2.e(g.j.f9244n3, 0);
        h();
        this.f2800u.e(e4, e5);
        if (d8 != Integer.MIN_VALUE || d9 != Integer.MIN_VALUE) {
            this.f2800u.g(d8, d9);
        }
        this.f2801v = u2.d(g.j.f9253p3, RecyclerView.UNDEFINED_DURATION);
        this.f2802w = u2.d(g.j.f9234l3, RecyclerView.UNDEFINED_DURATION);
        this.f2786g = u2.f(g.j.f9224j3);
        this.f2787h = u2.o(g.j.f9220i3);
        CharSequence o2 = u2.o(g.j.A3);
        if (!TextUtils.isEmpty(o2)) {
            setTitle(o2);
        }
        CharSequence o4 = u2.o(g.j.f9289x3);
        if (!TextUtils.isEmpty(o4)) {
            setSubtitle(o4);
        }
        this.f2790k = getContext();
        setPopupTheme(u2.m(g.j.f9284w3, 0));
        Drawable f4 = u2.f(g.j.f9281v3);
        if (f4 != null) {
            setNavigationIcon(f4);
        }
        CharSequence o5 = u2.o(g.j.f9276u3);
        if (!TextUtils.isEmpty(o5)) {
            setNavigationContentDescription(o5);
        }
        Drawable f5 = u2.f(g.j.f9258q3);
        if (f5 != null) {
            setLogo(f5);
        }
        CharSequence o6 = u2.o(g.j.f9262r3);
        if (!TextUtils.isEmpty(o6)) {
            setLogoDescription(o6);
        }
        int i6 = g.j.I3;
        if (u2.r(i6)) {
            setTitleTextColor(u2.c(i6));
        }
        int i7 = g.j.f9297z3;
        if (u2.r(i7)) {
            setSubtitleTextColor(u2.c(i7));
        }
        int i8 = g.j.f9272t3;
        if (u2.r(i8)) {
            x(u2.m(i8, 0));
        }
        u2.w();
    }

    private int C(View view, int i4, int[] iArr, int i5) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int max = i4 + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        int q4 = q(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, q4, max + measuredWidth, view.getMeasuredHeight() + q4);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    private int D(View view, int i4, int[] iArr, int i5) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int max = i4 - Math.max(0, i6);
        iArr[1] = Math.max(0, -i6);
        int q4 = q(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, q4, max, view.getMeasuredHeight() + q4);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    private int E(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i8 = marginLayoutParams.leftMargin - iArr[0];
        int i9 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i8) + Math.max(0, i9);
        iArr[0] = Math.max(0, -i8);
        iArr[1] = Math.max(0, -i9);
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingLeft() + getPaddingRight() + max + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void F(View view, int i4, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i8 >= 0) {
            if (mode != 0) {
                i8 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i8);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.H.h(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.I = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.T);
        post(this.T);
    }

    private boolean N() {
        if (!this.P) {
            return false;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (O(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean O(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i4) {
        boolean z4 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int a3 = androidx.core.view.t.a(i4, getLayoutDirection());
        list.clear();
        if (!z4) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f2806b == 0 && O(childAt) && p(layoutParams.a) == a3) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt2 = getChildAt(i6);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f2806b == 0 && O(childAt2) && p(layoutParams2.a) == a3) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LayoutParams generateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        generateDefaultLayoutParams.f2806b = 1;
        if (!z4 || this.f2789j == null) {
            addView(view, generateDefaultLayoutParams);
        } else {
            view.setLayoutParams(generateDefaultLayoutParams);
            this.F.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i4 = 0; i4 < menu.size(); i4++) {
            arrayList.add(menu.getItem(i4));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f2800u == null) {
            this.f2800u = new i0();
        }
    }

    private void i() {
        if (this.f2785f == null) {
            this.f2785f = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f2781b.L() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f2781b.getMenu();
            if (this.M == null) {
                this.M = new f();
            }
            this.f2781b.setExpandedActionViewsExclusive(true);
            eVar.c(this.M, this.f2790k);
            Q();
        }
    }

    private void k() {
        if (this.f2781b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f2781b = actionMenuView;
            actionMenuView.setPopupTheme(this.f2791l);
            this.f2781b.setOnMenuItemClickListener(this.J);
            this.f2781b.M(this.N, new c());
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.a = (this.f2794o & 112) | 8388613;
            this.f2781b.setLayoutParams(generateDefaultLayoutParams);
            c(this.f2781b, false);
        }
    }

    private void l() {
        if (this.f2784e == null) {
            this.f2784e = new AppCompatImageButton(getContext(), null, g.a.M);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.a = (this.f2794o & 112) | 8388611;
            this.f2784e.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    private int p(int i4) {
        int layoutDirection = getLayoutDirection();
        int a3 = androidx.core.view.t.a(i4, layoutDirection) & 7;
        return (a3 == 1 || a3 == 3 || a3 == 5) ? a3 : layoutDirection == 1 ? 5 : 3;
    }

    private int q(View view, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i4 > 0 ? (measuredHeight - i4) / 2 : 0;
        int r4 = r(layoutParams.a);
        if (r4 == 48) {
            return getPaddingTop() - i5;
        }
        if (r4 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i5;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i6 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (i6 < i7) {
            i6 = i7;
        } else {
            int i8 = (((height - paddingBottom) - measuredHeight) - i6) - paddingTop;
            int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i8 < i9) {
                i6 = Math.max(0, i6 - (i9 - i8));
            }
        }
        return paddingTop + i6;
    }

    private int r(int i4) {
        int i5 = i4 & 112;
        return (i5 == 16 || i5 == 48 || i5 == 80) ? i5 : this.f2803x & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List list, int[] iArr) {
        int i4 = iArr[0];
        int i5 = iArr[1];
        int size = list.size();
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            View view = (View) list.get(i6);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i4;
            int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i5;
            int max = Math.max(0, i8);
            int max2 = Math.max(0, i9);
            int max3 = Math.max(0, -i8);
            int max4 = Math.max(0, -i9);
            i7 += max + view.getMeasuredWidth() + max2;
            i6++;
            i5 = max4;
            i4 = max3;
        }
        return i7;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f2781b;
        return actionMenuView != null && actionMenuView.G();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f2781b;
        return actionMenuView != null && actionMenuView.H();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((LayoutParams) childAt.getLayoutParams()).f2806b != 2 && childAt != this.f2781b) {
                removeViewAt(childCount);
                this.F.add(childAt);
            }
        }
    }

    public void J(int i4, int i5) {
        h();
        this.f2800u.g(i4, i5);
    }

    public void K(androidx.appcompat.view.menu.e eVar, ActionMenuPresenter actionMenuPresenter) {
        if (eVar == null && this.f2781b == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e L = this.f2781b.L();
        if (L == eVar) {
            return;
        }
        if (L != null) {
            L.P(this.L);
            L.P(this.M);
        }
        if (this.M == null) {
            this.M = new f();
        }
        actionMenuPresenter.H(true);
        if (eVar != null) {
            eVar.c(actionMenuPresenter, this.f2790k);
            eVar.c(this.M, this.f2790k);
        } else {
            actionMenuPresenter.i(this.f2790k, null);
            this.M.i(this.f2790k, null);
            actionMenuPresenter.f(true);
            this.M.f(true);
        }
        this.f2781b.setPopupTheme(this.f2791l);
        this.f2781b.setPresenter(actionMenuPresenter);
        this.L = actionMenuPresenter;
        Q();
    }

    public void L(Context context, int i4) {
        this.f2793n = i4;
        TextView textView = this.f2783d;
        if (textView != null) {
            textView.setTextAppearance(context, i4);
        }
    }

    public void M(Context context, int i4) {
        this.f2792m = i4;
        TextView textView = this.f2782c;
        if (textView != null) {
            textView.setTextAppearance(context, i4);
        }
    }

    public boolean P() {
        ActionMenuView actionMenuView = this.f2781b;
        return actionMenuView != null && actionMenuView.N();
    }

    void Q() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a3 = e.a(this);
            boolean z4 = v() && a3 != null && isAttachedToWindow() && this.S;
            if (z4 && this.R == null) {
                if (this.Q == null) {
                    this.Q = e.b(new Runnable() { // from class: androidx.appcompat.widget.q0
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toolbar.this.e();
                        }
                    });
                }
                e.c(a3, this.Q);
                this.R = a3;
                return;
            }
            if (z4 || (onBackInvokedDispatcher = this.R) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.Q);
            this.R = null;
        }
    }

    void a() {
        for (int size = this.F.size() - 1; size >= 0; size--) {
            addView((View) this.F.get(size));
        }
        this.F.clear();
    }

    @Override // androidx.core.view.w
    public void addMenuProvider(androidx.core.view.b0 b0Var) {
        this.H.c(b0Var);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f2781b) != null && actionMenuView.I();
    }

    public void e() {
        f fVar = this.M;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f2813c;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f2781b;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f2788i == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, g.a.M);
            this.f2788i = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f2786g);
            this.f2788i.setContentDescription(this.f2787h);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.a = (this.f2794o & 112) | 8388611;
            generateDefaultLayoutParams.f2806b = 2;
            this.f2788i.setLayoutParams(generateDefaultLayoutParams);
            this.f2788i.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f2788i;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f2788i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        i0 i0Var = this.f2800u;
        if (i0Var != null) {
            return i0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i4 = this.f2802w;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        i0 i0Var = this.f2800u;
        if (i0Var != null) {
            return i0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        i0 i0Var = this.f2800u;
        if (i0Var != null) {
            return i0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        i0 i0Var = this.f2800u;
        if (i0Var != null) {
            return i0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i4 = this.f2801v;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e L;
        ActionMenuView actionMenuView = this.f2781b;
        return (actionMenuView == null || (L = actionMenuView.L()) == null || !L.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f2802w, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f2801v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f2785f;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f2785f;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f2781b.getMenu();
    }

    View getNavButtonView() {
        return this.f2784e;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f2784e;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f2784e;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.L;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f2781b.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f2790k;
    }

    public int getPopupTheme() {
        return this.f2791l;
    }

    public CharSequence getSubtitle() {
        return this.f2805z;
    }

    final TextView getSubtitleTextView() {
        return this.f2783d;
    }

    public CharSequence getTitle() {
        return this.f2804y;
    }

    public int getTitleMarginBottom() {
        return this.f2799t;
    }

    public int getTitleMarginEnd() {
        return this.f2797r;
    }

    public int getTitleMarginStart() {
        return this.f2796q;
    }

    public int getTitleMarginTop() {
        return this.f2798s;
    }

    final TextView getTitleTextView() {
        return this.f2782c;
    }

    public u getWrapper() {
        if (this.K == null) {
            this.K = new t0(this, true);
        }
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ActionBar.LayoutParams ? new LayoutParams((ActionBar.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        Q();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02a1 A[LOOP:0: B:41:0x029f->B:42:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02c3 A[LOOP:1: B:45:0x02c1->B:46:0x02c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02fc A[LOOP:2: B:54:0x02fa->B:55:0x02fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0227  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr = this.G;
        boolean b2 = a1.b(this);
        int i13 = !b2 ? 1 : 0;
        if (O(this.f2784e)) {
            F(this.f2784e, i4, 0, i5, 0, this.f2795p);
            i6 = this.f2784e.getMeasuredWidth() + s(this.f2784e);
            i7 = Math.max(0, this.f2784e.getMeasuredHeight() + t(this.f2784e));
            i8 = View.combineMeasuredStates(0, this.f2784e.getMeasuredState());
        } else {
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if (O(this.f2788i)) {
            F(this.f2788i, i4, 0, i5, 0, this.f2795p);
            i6 = this.f2788i.getMeasuredWidth() + s(this.f2788i);
            i7 = Math.max(i7, this.f2788i.getMeasuredHeight() + t(this.f2788i));
            i8 = View.combineMeasuredStates(i8, this.f2788i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i6);
        iArr[b2 ? 1 : 0] = Math.max(0, currentContentInsetStart - i6);
        if (O(this.f2781b)) {
            F(this.f2781b, i4, max, i5, 0, this.f2795p);
            i9 = this.f2781b.getMeasuredWidth() + s(this.f2781b);
            i7 = Math.max(i7, this.f2781b.getMeasuredHeight() + t(this.f2781b));
            i8 = View.combineMeasuredStates(i8, this.f2781b.getMeasuredState());
        } else {
            i9 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i9);
        iArr[i13] = Math.max(0, currentContentInsetEnd - i9);
        if (O(this.f2789j)) {
            max2 += E(this.f2789j, i4, max2, i5, 0, iArr);
            i7 = Math.max(i7, this.f2789j.getMeasuredHeight() + t(this.f2789j));
            i8 = View.combineMeasuredStates(i8, this.f2789j.getMeasuredState());
        }
        if (O(this.f2785f)) {
            max2 += E(this.f2785f, i4, max2, i5, 0, iArr);
            i7 = Math.max(i7, this.f2785f.getMeasuredHeight() + t(this.f2785f));
            i8 = View.combineMeasuredStates(i8, this.f2785f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (((LayoutParams) childAt.getLayoutParams()).f2806b == 0 && O(childAt)) {
                max2 += E(childAt, i4, max2, i5, 0, iArr);
                i7 = Math.max(i7, childAt.getMeasuredHeight() + t(childAt));
                i8 = View.combineMeasuredStates(i8, childAt.getMeasuredState());
            }
        }
        int i15 = this.f2798s + this.f2799t;
        int i16 = this.f2796q + this.f2797r;
        if (O(this.f2782c)) {
            E(this.f2782c, i4, max2 + i16, i5, i15, iArr);
            int measuredWidth = this.f2782c.getMeasuredWidth() + s(this.f2782c);
            i10 = this.f2782c.getMeasuredHeight() + t(this.f2782c);
            i11 = View.combineMeasuredStates(i8, this.f2782c.getMeasuredState());
            i12 = measuredWidth;
        } else {
            i10 = 0;
            i11 = i8;
            i12 = 0;
        }
        if (O(this.f2783d)) {
            i12 = Math.max(i12, E(this.f2783d, i4, max2 + i16, i5, i10 + i15, iArr));
            i10 += this.f2783d.getMeasuredHeight() + t(this.f2783d);
            i11 = View.combineMeasuredStates(i11, this.f2783d.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max2 + i12 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i4, (-16777216) & i11), N() ? 0 : View.resolveSizeAndState(Math.max(Math.max(i7, i10) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i5, i11 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.c());
        ActionMenuView actionMenuView = this.f2781b;
        androidx.appcompat.view.menu.e L = actionMenuView != null ? actionMenuView.L() : null;
        int i4 = savedState.f2807d;
        if (i4 != 0 && this.M != null && L != null && (findItem = L.findItem(i4)) != null) {
            findItem.expandActionView();
        }
        if (savedState.f2808e) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        h();
        this.f2800u.f(i4 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        f fVar = this.M;
        if (fVar != null && (gVar = fVar.f2813c) != null) {
            savedState.f2807d = gVar.getItemId();
        }
        savedState.f2808e = B();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    @Override // androidx.core.view.w
    public void removeMenuProvider(androidx.core.view.b0 b0Var) {
        this.H.l(b0Var);
    }

    public void setBackInvokedCallbackEnabled(boolean z4) {
        if (this.S != z4) {
            this.S = z4;
            Q();
        }
    }

    public void setCollapseContentDescription(int i4) {
        setCollapseContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f2788i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i4) {
        setCollapseIcon(h.a.b(getContext(), i4));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f2788i.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f2788i;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f2786g);
            }
        }
    }

    public void setCollapsible(boolean z4) {
        this.P = z4;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i4) {
        if (i4 < 0) {
            i4 = RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 != this.f2802w) {
            this.f2802w = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i4) {
        if (i4 < 0) {
            i4 = RecyclerView.UNDEFINED_DURATION;
        }
        if (i4 != this.f2801v) {
            this.f2801v = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i4) {
        setLogo(h.a.b(getContext(), i4));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f2785f)) {
                c(this.f2785f, true);
            }
        } else {
            ImageView imageView = this.f2785f;
            if (imageView != null && z(imageView)) {
                removeView(this.f2785f);
                this.F.remove(this.f2785f);
            }
        }
        ImageView imageView2 = this.f2785f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i4) {
        setLogoDescription(getContext().getText(i4));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f2785f;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i4) {
        setNavigationContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f2784e;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            u0.a(this.f2784e, charSequence);
        }
    }

    public void setNavigationIcon(int i4) {
        setNavigationIcon(h.a.b(getContext(), i4));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f2784e)) {
                c(this.f2784e, true);
            }
        } else {
            ImageButton imageButton = this.f2784e;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f2784e);
                this.F.remove(this.f2784e);
            }
        }
        ImageButton imageButton2 = this.f2784e;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f2784e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(g gVar) {
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f2781b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i4) {
        if (this.f2791l != i4) {
            this.f2791l = i4;
            if (i4 == 0) {
                this.f2790k = getContext();
            } else {
                this.f2790k = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setSubtitle(int i4) {
        setSubtitle(getContext().getText(i4));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2783d;
            if (textView != null && z(textView)) {
                removeView(this.f2783d);
                this.F.remove(this.f2783d);
            }
        } else {
            if (this.f2783d == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f2783d = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2783d.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f2793n;
                if (i4 != 0) {
                    this.f2783d.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.f2783d.setTextColor(colorStateList);
                }
            }
            if (!z(this.f2783d)) {
                c(this.f2783d, true);
            }
        }
        TextView textView2 = this.f2783d;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2805z = charSequence;
    }

    public void setSubtitleTextColor(int i4) {
        setSubtitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        TextView textView = this.f2783d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i4) {
        setTitle(getContext().getText(i4));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2782c;
            if (textView != null && z(textView)) {
                removeView(this.f2782c);
                this.F.remove(this.f2782c);
            }
        } else {
            if (this.f2782c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f2782c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2782c.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f2792m;
                if (i4 != 0) {
                    this.f2782c.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f2782c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f2782c)) {
                c(this.f2782c, true);
            }
        }
        TextView textView2 = this.f2782c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2804y = charSequence;
    }

    public void setTitleMarginBottom(int i4) {
        this.f2799t = i4;
        requestLayout();
    }

    public void setTitleMarginEnd(int i4) {
        this.f2797r = i4;
        requestLayout();
    }

    public void setTitleMarginStart(int i4) {
        this.f2796q = i4;
        requestLayout();
    }

    public void setTitleMarginTop(int i4) {
        this.f2798s = i4;
        requestLayout();
    }

    public void setTitleTextColor(int i4) {
        setTitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f2782c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public boolean v() {
        f fVar = this.M;
        return (fVar == null || fVar.f2813c == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f2781b;
        return actionMenuView != null && actionMenuView.F();
    }

    public void x(int i4) {
        getMenuInflater().inflate(i4, getMenu());
    }

    public void y() {
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        G();
    }
}
