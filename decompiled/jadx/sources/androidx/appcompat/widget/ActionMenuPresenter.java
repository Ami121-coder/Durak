package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ActionMenuPresenter extends androidx.appcompat.view.menu.a implements b.a {
    a A;
    c B;
    private b C;
    final f D;
    int E;

    /* renamed from: l, reason: collision with root package name */
    d f2547l;

    /* renamed from: m, reason: collision with root package name */
    private Drawable f2548m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2549n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2550o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f2551p;

    /* renamed from: q, reason: collision with root package name */
    private int f2552q;

    /* renamed from: r, reason: collision with root package name */
    private int f2553r;

    /* renamed from: s, reason: collision with root package name */
    private int f2554s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2555t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f2556u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f2557v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f2558w;

    /* renamed from: x, reason: collision with root package name */
    private int f2559x;

    /* renamed from: y, reason: collision with root package name */
    private final SparseBooleanArray f2560y;

    /* renamed from: z, reason: collision with root package name */
    e f2561z;

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"\u0002"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        public int f2562b;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i4) {
                return new SavedState[i4];
            }
        }

        SavedState(Parcel parcel) {
            this.f2562b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            parcel.writeInt(this.f2562b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, g.a.f9056i);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = ActionMenuPresenter.this.f2547l;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f2354j : view2);
            }
            j(ActionMenuPresenter.this.D);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.appcompat.view.menu.i
        public void e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.A = null;
            actionMenuPresenter.E = 0;
            super.e();
        }
    }

    /* loaded from: classes.dex */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public l.e a() {
            a aVar = ActionMenuPresenter.this.A;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private e f2564b;

        public c(e eVar) {
            this.f2564b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f2348d != null) {
                ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f2348d.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f2354j;
            if (view != null && view.getWindowToken() != null && this.f2564b.m()) {
                ActionMenuPresenter.this.f2561z = this.f2564b;
            }
            ActionMenuPresenter.this.B = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends AppCompatImageView implements ActionMenuView.a {

        /* loaded from: classes.dex */
        class a extends c0 {

            /* renamed from: k, reason: collision with root package name */
            final /* synthetic */ ActionMenuPresenter f2567k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f2567k = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.c0
            public l.e b() {
                e eVar = ActionMenuPresenter.this.f2561z;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.c0
            public boolean c() {
                ActionMenuPresenter.this.L();
                return true;
            }

            @Override // androidx.appcompat.widget.c0
            public boolean d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.B != null) {
                    return false;
                }
                actionMenuPresenter.C();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, g.a.f9055h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            u0.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.L();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i4, int i5, int i6, int i7) {
            boolean frame = super.setFrame(i4, i5, i6, i7);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.k(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z4) {
            super(context, eVar, view, z4, g.a.f9056i);
            h(8388613);
            j(ActionMenuPresenter.this.D);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.appcompat.view.menu.i
        public void e() {
            if (((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f2348d != null) {
                ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f2348d.close();
            }
            ActionMenuPresenter.this.f2561z = null;
            super.e();
        }
    }

    /* loaded from: classes.dex */
    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            j.a n4 = ActionMenuPresenter.this.n();
            if (n4 != null) {
                n4.a(eVar, z4);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f2348d) {
                return false;
            }
            ActionMenuPresenter.this.E = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            j.a n4 = ActionMenuPresenter.this.n();
            if (n4 != null) {
                return n4.b(eVar);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, g.g.f9144c, g.g.f9143b);
        this.f2560y = new SparseBooleanArray();
        this.D = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View A(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f2354j;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable B() {
        d dVar = this.f2547l;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f2549n) {
            return this.f2548m;
        }
        return null;
    }

    public boolean C() {
        Object obj;
        c cVar = this.B;
        if (cVar != null && (obj = this.f2354j) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.B = null;
            return true;
        }
        e eVar = this.f2561z;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean D() {
        a aVar = this.A;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean E() {
        return this.B != null || F();
    }

    public boolean F() {
        e eVar = this.f2561z;
        return eVar != null && eVar.d();
    }

    public void G(Configuration configuration) {
        if (!this.f2555t) {
            this.f2554s = androidx.appcompat.view.a.b(this.f2347c).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f2348d;
        if (eVar != null) {
            eVar.L(true);
        }
    }

    public void H(boolean z4) {
        this.f2558w = z4;
    }

    public void I(ActionMenuView actionMenuView) {
        this.f2354j = actionMenuView;
        actionMenuView.a(this.f2348d);
    }

    public void J(Drawable drawable) {
        d dVar = this.f2547l;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f2549n = true;
            this.f2548m = drawable;
        }
    }

    public void K(boolean z4) {
        this.f2550o = z4;
        this.f2551p = true;
    }

    public boolean L() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f2550o || F() || (eVar = this.f2348d) == null || this.f2354j == null || this.B != null || eVar.z().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f2347c, this.f2348d, this.f2547l, true));
        this.B = cVar;
        ((View) this.f2354j).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void a(androidx.appcompat.view.menu.e eVar, boolean z4) {
        z();
        super.a(eVar, z4);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean d(androidx.appcompat.view.menu.m mVar) {
        boolean z4 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.f0() != this.f2348d) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.f0();
        }
        View A = A(mVar2.getItem());
        if (A == null) {
            return false;
        }
        this.E = mVar.getItem().getItemId();
        int size = mVar.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i4);
            if (item.isVisible() && item.getIcon() != null) {
                z4 = true;
                break;
            }
            i4++;
        }
        a aVar = new a(this.f2347c, mVar, A);
        this.A = aVar;
        aVar.g(z4);
        this.A.k();
        super.d(mVar);
        return true;
    }

    @Override // androidx.core.view.b.a
    public void e(boolean z4) {
        if (z4) {
            super.d(null);
            return;
        }
        androidx.appcompat.view.menu.e eVar = this.f2348d;
        if (eVar != null) {
            eVar.e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void f(boolean z4) {
        super.f(z4);
        ((View) this.f2354j).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f2348d;
        boolean z5 = false;
        if (eVar != null) {
            ArrayList s4 = eVar.s();
            int size = s4.size();
            for (int i4 = 0; i4 < size; i4++) {
                androidx.core.view.b a3 = ((androidx.appcompat.view.menu.g) s4.get(i4)).a();
                if (a3 != null) {
                    a3.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f2348d;
        ArrayList z6 = eVar2 != null ? eVar2.z() : null;
        if (this.f2550o && z6 != null) {
            int size2 = z6.size();
            if (size2 == 1) {
                z5 = !((androidx.appcompat.view.menu.g) z6.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z5 = true;
            }
        }
        if (z5) {
            if (this.f2547l == null) {
                this.f2547l = new d(this.f2346b);
            }
            ViewGroup viewGroup = (ViewGroup) this.f2547l.getParent();
            if (viewGroup != this.f2354j) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f2547l);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f2354j;
                actionMenuView.addView(this.f2547l, actionMenuView.D());
            }
        } else {
            d dVar = this.f2547l;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f2354j;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f2547l);
                }
            }
        }
        ((ActionMenuView) this.f2354j).setOverflowReserved(this.f2550o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        ArrayList arrayList;
        int i4;
        int i5;
        int i6;
        boolean z4;
        int i7;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.e eVar = actionMenuPresenter.f2348d;
        View view = null;
        ?? r32 = 0;
        if (eVar != null) {
            arrayList = eVar.E();
            i4 = arrayList.size();
        } else {
            arrayList = null;
            i4 = 0;
        }
        int i8 = actionMenuPresenter.f2554s;
        int i9 = actionMenuPresenter.f2553r;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f2354j;
        boolean z5 = false;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i4; i12++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayList.get(i12);
            if (gVar.o()) {
                i10++;
            } else if (gVar.n()) {
                i11++;
            } else {
                z5 = true;
            }
            if (actionMenuPresenter.f2558w && gVar.isActionViewExpanded()) {
                i8 = 0;
            }
        }
        if (actionMenuPresenter.f2550o && (z5 || i11 + i10 > i8)) {
            i8--;
        }
        int i13 = i8 - i10;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f2560y;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f2556u) {
            int i14 = actionMenuPresenter.f2559x;
            i6 = i9 / i14;
            i5 = i14 + ((i9 % i14) / i6);
        } else {
            i5 = 0;
            i6 = 0;
        }
        int i15 = 0;
        int i16 = 0;
        while (i15 < i4) {
            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayList.get(i15);
            if (gVar2.o()) {
                View o2 = actionMenuPresenter.o(gVar2, view, viewGroup);
                if (actionMenuPresenter.f2556u) {
                    i6 -= ActionMenuView.J(o2, i5, i6, makeMeasureSpec, r32);
                } else {
                    o2.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = o2.getMeasuredWidth();
                i9 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                z4 = r32;
                i7 = i4;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z6 = sparseBooleanArray.get(groupId2);
                boolean z7 = (i13 > 0 || z6) && i9 > 0 && (!actionMenuPresenter.f2556u || i6 > 0);
                boolean z8 = z7;
                i7 = i4;
                if (z7) {
                    View o4 = actionMenuPresenter.o(gVar2, null, viewGroup);
                    if (actionMenuPresenter.f2556u) {
                        int J = ActionMenuView.J(o4, i5, i6, makeMeasureSpec, 0);
                        i6 -= J;
                        if (J == 0) {
                            z8 = false;
                        }
                    } else {
                        o4.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z9 = z8;
                    int measuredWidth2 = o4.getMeasuredWidth();
                    i9 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    z7 = z9 & (!actionMenuPresenter.f2556u ? i9 + i16 <= 0 : i9 < 0);
                }
                if (z7 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z6) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i17 = 0; i17 < i15; i17++) {
                        androidx.appcompat.view.menu.g gVar3 = (androidx.appcompat.view.menu.g) arrayList.get(i17);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i13++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z7) {
                    i13--;
                }
                gVar2.u(z7);
                z4 = false;
            } else {
                z4 = r32;
                i7 = i4;
                gVar2.u(z4);
            }
            i15++;
            r32 = z4;
            i4 = i7;
            view = null;
            actionMenuPresenter = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void i(Context context, androidx.appcompat.view.menu.e eVar) {
        super.i(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b2 = androidx.appcompat.view.a.b(context);
        if (!this.f2551p) {
            this.f2550o = b2.f();
        }
        if (!this.f2557v) {
            this.f2552q = b2.c();
        }
        if (!this.f2555t) {
            this.f2554s = b2.d();
        }
        int i4 = this.f2552q;
        if (this.f2550o) {
            if (this.f2547l == null) {
                d dVar = new d(this.f2346b);
                this.f2547l = dVar;
                if (this.f2549n) {
                    dVar.setImageDrawable(this.f2548m);
                    this.f2548m = null;
                    this.f2549n = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2547l.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.f2547l.getMeasuredWidth();
        } else {
            this.f2547l = null;
        }
        this.f2553r = i4;
        this.f2559x = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a
    public void k(androidx.appcompat.view.menu.g gVar, k.a aVar) {
        aVar.c(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f2354j);
        if (this.C == null) {
            this.C = new b();
        }
        actionMenuItemView.setPopupCallback(this.C);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean m(ViewGroup viewGroup, int i4) {
        if (viewGroup.getChildAt(i4) == this.f2547l) {
            return false;
        }
        return super.m(viewGroup, i4);
    }

    @Override // androidx.appcompat.view.menu.a
    public View o(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.o(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k p(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f2354j;
        androidx.appcompat.view.menu.k p4 = super.p(viewGroup);
        if (kVar != p4) {
            ((ActionMenuView) p4).setPresenter(this);
        }
        return p4;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean r(int i4, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean z() {
        return C() | D();
    }
}
