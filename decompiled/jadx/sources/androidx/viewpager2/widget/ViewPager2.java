package androidx.viewpager2.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.badlogic.gdx.graphics.GL31;
import e0.w;
import e0.z;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: v, reason: collision with root package name */
    static boolean f8404v = true;

    /* renamed from: b, reason: collision with root package name */
    private final Rect f8405b;

    /* renamed from: c, reason: collision with root package name */
    private final Rect f8406c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.viewpager2.widget.b f8407d;

    /* renamed from: e, reason: collision with root package name */
    int f8408e;

    /* renamed from: f, reason: collision with root package name */
    boolean f8409f;

    /* renamed from: g, reason: collision with root package name */
    private RecyclerView.i f8410g;

    /* renamed from: h, reason: collision with root package name */
    LinearLayoutManager f8411h;

    /* renamed from: i, reason: collision with root package name */
    private int f8412i;

    /* renamed from: j, reason: collision with root package name */
    private Parcelable f8413j;

    /* renamed from: k, reason: collision with root package name */
    RecyclerView f8414k;

    /* renamed from: l, reason: collision with root package name */
    private q f8415l;

    /* renamed from: m, reason: collision with root package name */
    androidx.viewpager2.widget.e f8416m;

    /* renamed from: n, reason: collision with root package name */
    private androidx.viewpager2.widget.b f8417n;

    /* renamed from: o, reason: collision with root package name */
    private androidx.viewpager2.widget.c f8418o;

    /* renamed from: p, reason: collision with root package name */
    private androidx.viewpager2.widget.d f8419p;

    /* renamed from: q, reason: collision with root package name */
    private RecyclerView.l f8420q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f8421r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f8422s;

    /* renamed from: t, reason: collision with root package name */
    private int f8423t;

    /* renamed from: u, reason: collision with root package name */
    e f8424u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        int f8425b;

        /* renamed from: c, reason: collision with root package name */
        int f8426c;

        /* renamed from: d, reason: collision with root package name */
        Parcelable f8427d;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i4) {
                return new SavedState[i4];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            a(parcel, null);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.f8425b = parcel.readInt();
            this.f8426c = parcel.readInt();
            this.f8427d = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            parcel.writeInt(this.f8425b);
            parcel.writeInt(this.f8426c);
            parcel.writeParcelable(this.f8427d, i4);
        }
    }

    /* loaded from: classes.dex */
    class a extends g {
        a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public void e() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f8409f = true;
            viewPager2.f8416m.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends i {
        b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int i4) {
            if (i4 == 0) {
                ViewPager2.this.q();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i4) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f8408e != i4) {
                viewPager2.f8408e = i4;
                viewPager2.f8424u.r();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends i {
        c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i4) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f8414k.requestFocus(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements RecyclerView.p {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void b(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class e {
        private e() {
        }

        /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }

        boolean a() {
            return false;
        }

        boolean b(int i4) {
            return false;
        }

        boolean c(int i4, Bundle bundle) {
            return false;
        }

        boolean d() {
            return false;
        }

        void e(RecyclerView.Adapter adapter) {
        }

        void f(RecyclerView.Adapter adapter) {
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
        }

        void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void j(w wVar) {
        }

        void k(View view, w wVar) {
        }

        boolean l(int i4) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean m(int i4, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        void n() {
        }

        CharSequence o() {
            throw new IllegalStateException("Not implemented.");
        }

        void p(AccessibilityEvent accessibilityEvent) {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }

        void t() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends e {
        f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean b(int i4) {
            return (i4 == 8192 || i4 == 4096) && !ViewPager2.this.f();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void j(w wVar) {
            if (ViewPager2.this.f()) {
                return;
            }
            wVar.d0(w.a.f8931r);
            wVar.d0(w.a.f8930q);
            wVar.D0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean l(int i4) {
            if (b(i4)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence o() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    private static abstract class g extends RecyclerView.i {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void a(int i4, int i5, Object obj) {
            e();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b(int i4, int i5) {
            e();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i4, int i5, int i6) {
            e();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i4, int i5) {
            e();
        }

        public abstract void e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void g(RecyclerView.x xVar, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.g(xVar, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void onInitializeAccessibilityNodeInfo(RecyclerView.t tVar, RecyclerView.x xVar, w wVar) {
            super.onInitializeAccessibilityNodeInfo(tVar, xVar, wVar);
            ViewPager2.this.f8424u.j(wVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.t tVar, RecyclerView.x xVar, View view, w wVar) {
            ViewPager2.this.f8424u.k(view, wVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean performAccessibilityAction(RecyclerView.t tVar, RecyclerView.x xVar, int i4, Bundle bundle) {
            return ViewPager2.this.f8424u.b(i4) ? ViewPager2.this.f8424u.l(i4) : super.performAccessibilityAction(tVar, xVar, i4, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z5) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class i {
        public void onPageScrollStateChanged(int i4) {
        }

        public void onPageScrolled(int i4, float f4, int i5) {
        }

        public void onPageSelected(int i4) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j extends e {

        /* renamed from: b, reason: collision with root package name */
        private final z f8432b;

        /* renamed from: c, reason: collision with root package name */
        private final z f8433c;

        /* renamed from: d, reason: collision with root package name */
        private RecyclerView.i f8434d;

        /* loaded from: classes.dex */
        class a implements z {
            a() {
            }

            @Override // e0.z
            public boolean a(View view, z.a aVar) {
                j.this.x(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* loaded from: classes.dex */
        class b implements z {
            b() {
            }

            @Override // e0.z
            public boolean a(View view, z.a aVar) {
                j.this.x(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* loaded from: classes.dex */
        class c extends g {
            c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g
            public void e() {
                j.this.y();
            }
        }

        j() {
            super(ViewPager2.this, null);
            this.f8432b = new a();
            this.f8433c = new b();
        }

        private void u(w wVar) {
            int i4;
            int i5;
            if (ViewPager2.this.getAdapter() != null) {
                i5 = 1;
                if (ViewPager2.this.getOrientation() == 1) {
                    i5 = ViewPager2.this.getAdapter().getItemCount();
                    i4 = 1;
                } else {
                    i4 = ViewPager2.this.getAdapter().getItemCount();
                }
            } else {
                i4 = 0;
                i5 = 0;
            }
            wVar.o0(w.e.a(i5, i4, false, 0));
        }

        private void v(View view, w wVar) {
            wVar.p0(w.f.a(ViewPager2.this.getOrientation() == 1 ? ViewPager2.this.f8411h.getPosition(view) : 0, 1, ViewPager2.this.getOrientation() == 0 ? ViewPager2.this.f8411h.getPosition(view) : 0, 1, false, false));
        }

        private void w(w wVar) {
            int itemCount;
            RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.f()) {
                return;
            }
            if (ViewPager2.this.f8408e > 0) {
                wVar.a(GL31.GL_SHADER_STORAGE_BARRIER_BIT);
            }
            if (ViewPager2.this.f8408e < itemCount - 1) {
                wVar.a(4096);
            }
            wVar.D0(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean c(int i4, Bundle bundle) {
            return i4 == 8192 || i4 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void e(RecyclerView.Adapter adapter) {
            y();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.f8434d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void f(RecyclerView.Adapter adapter) {
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.f8434d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
            x0.r0(recyclerView, 2);
            this.f8434d = new c();
            if (x0.y(ViewPager2.this) == 0) {
                x0.r0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            w K0 = w.K0(accessibilityNodeInfo);
            u(K0);
            w(K0);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        void k(View view, w wVar) {
            v(view, wVar);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean m(int i4, Bundle bundle) {
            if (!c(i4, bundle)) {
                throw new IllegalStateException();
            }
            x(i4 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void n() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void p(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void q() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void r() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void s() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void t() {
            y();
        }

        void x(int i4) {
            if (ViewPager2.this.f()) {
                ViewPager2.this.m(i4, true);
            }
        }

        void y() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i4 = R.id.accessibilityActionPageLeft;
            x0.c0(viewPager2, R.id.accessibilityActionPageLeft);
            x0.c0(viewPager2, R.id.accessibilityActionPageRight);
            x0.c0(viewPager2, R.id.accessibilityActionPageUp);
            x0.c0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.f()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f8408e < itemCount - 1) {
                    x0.e0(viewPager2, new w.a(R.id.accessibilityActionPageDown, null), null, this.f8432b);
                }
                if (ViewPager2.this.f8408e > 0) {
                    x0.e0(viewPager2, new w.a(R.id.accessibilityActionPageUp, null), null, this.f8433c);
                    return;
                }
                return;
            }
            boolean e4 = ViewPager2.this.e();
            int i5 = e4 ? 16908360 : 16908361;
            if (e4) {
                i4 = 16908361;
            }
            if (ViewPager2.this.f8408e < itemCount - 1) {
                x0.e0(viewPager2, new w.a(i5, null), null, this.f8432b);
            }
            if (ViewPager2.this.f8408e > 0) {
                x0.e0(viewPager2, new w.a(i4, null), null, this.f8433c);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface k {
        void transformPage(View view, float f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class l extends q {
        l() {
        }

        @Override // androidx.recyclerview.widget.q, androidx.recyclerview.widget.u
        public View findSnapView(RecyclerView.o oVar) {
            if (ViewPager2.this.d()) {
                return null;
            }
            return super.findSnapView(oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class m extends RecyclerView {
        m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f8424u.d() ? ViewPager2.this.f8424u.o() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f8408e);
            accessibilityEvent.setToIndex(ViewPager2.this.f8408e);
            ViewPager2.this.f8424u.p(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f() && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class n implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final int f8437b;

        /* renamed from: c, reason: collision with root package name */
        private final RecyclerView f8438c;

        n(int i4, RecyclerView recyclerView) {
            this.f8437b = i4;
            this.f8438c = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8438c.smoothScrollToPosition(this.f8437b);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f8405b = new Rect();
        this.f8406c = new Rect();
        this.f8407d = new androidx.viewpager2.widget.b(3);
        this.f8409f = false;
        this.f8410g = new a();
        this.f8412i = -1;
        this.f8420q = null;
        this.f8421r = false;
        this.f8422s = true;
        this.f8423t = -1;
        c(context, null);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8405b = new Rect();
        this.f8406c = new Rect();
        this.f8407d = new androidx.viewpager2.widget.b(3);
        this.f8409f = false;
        this.f8410g = new a();
        this.f8412i = -1;
        this.f8420q = null;
        this.f8421r = false;
        this.f8422s = true;
        this.f8423t = -1;
        c(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f8405b = new Rect();
        this.f8406c = new Rect();
        this.f8407d = new androidx.viewpager2.widget.b(3);
        this.f8409f = false;
        this.f8410g = new a();
        this.f8412i = -1;
        this.f8420q = null;
        this.f8421r = false;
        this.f8422s = true;
        this.f8423t = -1;
        c(context, attributeSet);
    }

    private RecyclerView.p b() {
        return new d();
    }

    private void c(Context context, AttributeSet attributeSet) {
        this.f8424u = f8404v ? new j() : new f();
        m mVar = new m(context);
        this.f8414k = mVar;
        mVar.setId(x0.l());
        this.f8414k.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f8411h = hVar;
        this.f8414k.setLayoutManager(hVar);
        this.f8414k.setScrollingTouchSlop(1);
        n(context, attributeSet);
        this.f8414k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f8414k.addOnChildAttachStateChangeListener(b());
        androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
        this.f8416m = eVar;
        this.f8418o = new androidx.viewpager2.widget.c(this, eVar, this.f8414k);
        l lVar = new l();
        this.f8415l = lVar;
        lVar.attachToRecyclerView(this.f8414k);
        this.f8414k.addOnScrollListener(this.f8416m);
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(3);
        this.f8417n = bVar;
        this.f8416m.m(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f8417n.a(bVar2);
        this.f8417n.a(cVar);
        this.f8424u.h(this.f8417n, this.f8414k);
        this.f8417n.a(this.f8407d);
        androidx.viewpager2.widget.d dVar = new androidx.viewpager2.widget.d(this.f8411h);
        this.f8419p = dVar;
        this.f8417n.a(dVar);
        RecyclerView recyclerView = this.f8414k;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void g(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f8410g);
        }
    }

    private void k() {
        RecyclerView.Adapter adapter;
        if (this.f8412i == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f8413j != null) {
            this.f8413j = null;
        }
        int max = Math.max(0, Math.min(this.f8412i, adapter.getItemCount() - 1));
        this.f8408e = max;
        this.f8412i = -1;
        this.f8414k.scrollToPosition(max);
        this.f8424u.n();
    }

    private void n(Context context, AttributeSet attributeSet) {
        int[] iArr = p3.a.a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        x0.g0(this, context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        try {
            setOrientation(obtainStyledAttributes.getInt(p3.a.f13115b, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void o(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.f8410g);
        }
    }

    public void a(RecyclerView.n nVar) {
        this.f8414k.addItemDecoration(nVar);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i4) {
        return this.f8414k.canScrollHorizontally(i4);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i4) {
        return this.f8414k.canScrollVertically(i4);
    }

    public boolean d() {
        return this.f8418o.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i4 = ((SavedState) parcelable).f8425b;
            sparseArray.put(this.f8414k.getId(), (Parcelable) sparseArray.get(i4));
            sparseArray.remove(i4);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f8411h.getLayoutDirection() == 1;
    }

    public boolean f() {
        return this.f8422s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f8424u.a() ? this.f8424u.g() : super.getAccessibilityClassName();
    }

    public RecyclerView.Adapter getAdapter() {
        return this.f8414k.getAdapter();
    }

    public int getCurrentItem() {
        return this.f8408e;
    }

    public int getItemDecorationCount() {
        return this.f8414k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f8423t;
    }

    public int getOrientation() {
        return this.f8411h.getOrientation() == 1 ? 1 : 0;
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f8414k;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f8416m.f();
    }

    public void h(i iVar) {
        this.f8407d.a(iVar);
    }

    public void i(int i4) {
        this.f8414k.removeItemDecorationAt(i4);
    }

    public void j() {
        if (this.f8419p.a() == null) {
            return;
        }
        double e4 = this.f8416m.e();
        int i4 = (int) e4;
        float f4 = (float) (e4 - i4);
        this.f8419p.onPageScrolled(i4, f4, Math.round(getPageSize() * f4));
    }

    public void l(int i4, boolean z4) {
        if (d()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m(i4, z4);
    }

    void m(int i4, boolean z4) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f8412i != -1) {
                this.f8412i = Math.max(i4, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int min = Math.min(Math.max(i4, 0), adapter.getItemCount() - 1);
        if (min == this.f8408e && this.f8416m.h()) {
            return;
        }
        int i5 = this.f8408e;
        if (min == i5 && z4) {
            return;
        }
        double d3 = i5;
        this.f8408e = min;
        this.f8424u.r();
        if (!this.f8416m.h()) {
            d3 = this.f8416m.e();
        }
        this.f8416m.k(min, z4);
        if (!z4) {
            this.f8414k.scrollToPosition(min);
            return;
        }
        double d4 = min;
        if (Math.abs(d4 - d3) <= 3.0d) {
            this.f8414k.smoothScrollToPosition(min);
            return;
        }
        this.f8414k.scrollToPosition(d4 > d3 ? min - 3 : min + 3);
        RecyclerView recyclerView = this.f8414k;
        recyclerView.post(new n(min, recyclerView));
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f8424u.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int measuredWidth = this.f8414k.getMeasuredWidth();
        int measuredHeight = this.f8414k.getMeasuredHeight();
        this.f8405b.left = getPaddingLeft();
        this.f8405b.right = (i6 - i4) - getPaddingRight();
        this.f8405b.top = getPaddingTop();
        this.f8405b.bottom = (i7 - i5) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f8405b, this.f8406c);
        RecyclerView recyclerView = this.f8414k;
        Rect rect = this.f8406c;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f8409f) {
            q();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        measureChild(this.f8414k, i4, i5);
        int measuredWidth = this.f8414k.getMeasuredWidth();
        int measuredHeight = this.f8414k.getMeasuredHeight();
        int measuredState = this.f8414k.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i4, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i5, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f8412i = savedState.f8426c;
        this.f8413j = savedState.f8427d;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8425b = this.f8414k.getId();
        int i4 = this.f8412i;
        if (i4 == -1) {
            i4 = this.f8408e;
        }
        savedState.f8426c = i4;
        Parcelable parcelable = this.f8413j;
        if (parcelable != null) {
            savedState.f8427d = parcelable;
        } else {
            this.f8414k.getAdapter();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    public void p(i iVar) {
        this.f8407d.b(iVar);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i4, Bundle bundle) {
        return this.f8424u.c(i4, bundle) ? this.f8424u.m(i4, bundle) : super.performAccessibilityAction(i4, bundle);
    }

    void q() {
        q qVar = this.f8415l;
        if (qVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View findSnapView = qVar.findSnapView(this.f8411h);
        if (findSnapView == null) {
            return;
        }
        int position = this.f8411h.getPosition(findSnapView);
        if (position != this.f8408e && getScrollState() == 0) {
            this.f8417n.onPageSelected(position);
        }
        this.f8409f = false;
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f8414k.getAdapter();
        this.f8424u.f(adapter2);
        o(adapter2);
        this.f8414k.setAdapter(adapter);
        this.f8408e = 0;
        k();
        this.f8424u.e(adapter);
        g(adapter);
    }

    public void setCurrentItem(int i4) {
        l(i4, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i4) {
        super.setLayoutDirection(i4);
        this.f8424u.q();
    }

    public void setOffscreenPageLimit(int i4) {
        if (i4 < 1 && i4 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f8423t = i4;
        this.f8414k.requestLayout();
    }

    public void setOrientation(int i4) {
        this.f8411h.setOrientation(i4);
        this.f8424u.s();
    }

    public void setPageTransformer(k kVar) {
        if (kVar != null) {
            if (!this.f8421r) {
                this.f8420q = this.f8414k.getItemAnimator();
                this.f8421r = true;
            }
            this.f8414k.setItemAnimator(null);
        } else if (this.f8421r) {
            this.f8414k.setItemAnimator(this.f8420q);
            this.f8420q = null;
            this.f8421r = false;
        }
        if (kVar == this.f8419p.a()) {
            return;
        }
        this.f8419p.b(kVar);
        j();
    }

    public void setUserInputEnabled(boolean z4) {
        this.f8422s = z4;
        this.f8424u.t();
    }
}
