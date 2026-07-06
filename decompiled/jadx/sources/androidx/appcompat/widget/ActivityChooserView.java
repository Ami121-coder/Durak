package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: b, reason: collision with root package name */
    final f f2587b;

    /* renamed from: c, reason: collision with root package name */
    private final g f2588c;

    /* renamed from: d, reason: collision with root package name */
    private final View f2589d;

    /* renamed from: e, reason: collision with root package name */
    private final Drawable f2590e;

    /* renamed from: f, reason: collision with root package name */
    final FrameLayout f2591f;

    /* renamed from: g, reason: collision with root package name */
    private final ImageView f2592g;

    /* renamed from: h, reason: collision with root package name */
    final FrameLayout f2593h;

    /* renamed from: i, reason: collision with root package name */
    private final ImageView f2594i;

    /* renamed from: j, reason: collision with root package name */
    private final int f2595j;

    /* renamed from: k, reason: collision with root package name */
    androidx.core.view.b f2596k;

    /* renamed from: l, reason: collision with root package name */
    final DataSetObserver f2597l;

    /* renamed from: m, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f2598m;

    /* renamed from: n, reason: collision with root package name */
    private ListPopupWindow f2599n;

    /* renamed from: o, reason: collision with root package name */
    PopupWindow.OnDismissListener f2600o;

    /* renamed from: p, reason: collision with root package name */
    boolean f2601p;

    /* renamed from: q, reason: collision with root package name */
    int f2602q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f2603r;

    /* renamed from: s, reason: collision with root package name */
    private int f2604s;

    /* loaded from: classes.dex */
    public static class InnerLayout extends LinearLayout {

        /* renamed from: b, reason: collision with root package name */
        private static final int[] f2605b = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            p0 t4 = p0.t(context, attributeSet, f2605b);
            setBackgroundDrawable(t4.f(0));
            t4.w();
        }
    }

    /* loaded from: classes.dex */
    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f2587b.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f2587b.notifyDataSetInvalidated();
        }
    }

    /* loaded from: classes.dex */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().show();
                androidx.core.view.b bVar = ActivityChooserView.this.f2596k;
                if (bVar != null) {
                    bVar.j(true);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends View.AccessibilityDelegate {
        c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            e0.w.K0(accessibilityNodeInfo).j0(true);
        }
    }

    /* loaded from: classes.dex */
    class d extends c0 {
        d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.c0
        public l.e b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.c0
        protected boolean c() {
            ActivityChooserView.this.c();
            return true;
        }

        @Override // androidx.appcompat.widget.c0
        protected boolean d() {
            ActivityChooserView.this.a();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f extends BaseAdapter {

        /* renamed from: b, reason: collision with root package name */
        private int f2608b = 4;

        /* renamed from: c, reason: collision with root package name */
        private boolean f2609c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f2610d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2611e;

        f() {
        }

        public int a() {
            throw null;
        }

        public androidx.appcompat.widget.c b() {
            return null;
        }

        public ResolveInfo c() {
            throw null;
        }

        public int d() {
            throw null;
        }

        public boolean e() {
            return this.f2609c;
        }

        public void f(androidx.appcompat.widget.c cVar) {
            ActivityChooserView.this.f2587b.b();
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i4) {
            int itemViewType = getItemViewType(i4);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (this.f2609c) {
                throw null;
            }
            throw null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i4) {
            return i4;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i4) {
            return (this.f2611e && i4 == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i4, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i4);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(g.g.f9147f, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(g.f.S)).setText(ActivityChooserView.this.getContext().getString(g.h.f9164b));
                return inflate;
            }
            if (view == null || view.getId() != g.f.f9140x) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(g.g.f9147f, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(g.f.f9138v);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i4);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(g.f.S)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f2609c && i4 == 0 && this.f2610d) {
                view.setActivated(true);
            } else {
                view.setActivated(false);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        g() {
        }

        private void a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f2600o;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f2593h) {
                activityChooserView.a();
                ActivityChooserView.this.f2587b.c();
                ActivityChooserView.this.f2587b.b();
                throw null;
            }
            if (view != activityChooserView.f2591f) {
                throw new IllegalArgumentException();
            }
            activityChooserView.f2601p = false;
            activityChooserView.d(activityChooserView.f2602q);
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a();
            androidx.core.view.b bVar = ActivityChooserView.this.f2596k;
            if (bVar != null) {
                bVar.j(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i4, long j2) {
            int itemViewType = ((f) adapterView.getAdapter()).getItemViewType(i4);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.d(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (!activityChooserView.f2601p) {
                activityChooserView.f2587b.e();
                ActivityChooserView.this.f2587b.b();
                throw null;
            }
            if (i4 <= 0) {
                return;
            }
            activityChooserView.f2587b.b();
            throw null;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f2593h) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.f2587b.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.f2601p = true;
                activityChooserView2.d(activityChooserView2.f2602q);
            }
            return true;
        }
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f2597l = new a();
        this.f2598m = new b();
        this.f2602q = 4;
        int[] iArr = g.j.E;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        androidx.core.view.x0.g0(this, context, iArr, attributeSet, obtainStyledAttributes, i4, 0);
        this.f2602q = obtainStyledAttributes.getInt(g.j.G, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(g.j.F);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(g.g.f9146e, (ViewGroup) this, true);
        g gVar = new g();
        this.f2588c = gVar;
        View findViewById = findViewById(g.f.f9126j);
        this.f2589d = findViewById;
        this.f2590e = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(g.f.f9134r);
        this.f2593h = frameLayout;
        frameLayout.setOnClickListener(gVar);
        frameLayout.setOnLongClickListener(gVar);
        int i5 = g.f.f9139w;
        this.f2594i = (ImageView) frameLayout.findViewById(i5);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(g.f.f9136t);
        frameLayout2.setOnClickListener(gVar);
        frameLayout2.setAccessibilityDelegate(new c());
        frameLayout2.setOnTouchListener(new d(frameLayout2));
        this.f2591f = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(i5);
        this.f2592g = imageView;
        imageView.setImageDrawable(drawable);
        f fVar = new f();
        this.f2587b = fVar;
        fVar.registerDataSetObserver(new e());
        Resources resources = context.getResources();
        this.f2595j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(g.d.f9081b));
    }

    public boolean a() {
        if (!b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f2598m);
        return true;
    }

    public boolean b() {
        return getListPopupWindow().isShowing();
    }

    public boolean c() {
        if (b() || !this.f2603r) {
            return false;
        }
        this.f2601p = false;
        d(this.f2602q);
        return true;
    }

    void d(int i4) {
        this.f2587b.b();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    void e() {
        if (this.f2587b.getCount() > 0) {
            this.f2591f.setEnabled(true);
        } else {
            this.f2591f.setEnabled(false);
        }
        int a3 = this.f2587b.a();
        int d3 = this.f2587b.d();
        if (a3 == 1 || (a3 > 1 && d3 > 0)) {
            this.f2593h.setVisibility(0);
            ResolveInfo c2 = this.f2587b.c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f2594i.setImageDrawable(c2.loadIcon(packageManager));
            if (this.f2604s != 0) {
                this.f2593h.setContentDescription(getContext().getString(this.f2604s, c2.loadLabel(packageManager)));
            }
        } else {
            this.f2593h.setVisibility(8);
        }
        if (this.f2593h.getVisibility() == 0) {
            this.f2589d.setBackgroundDrawable(this.f2590e);
        } else {
            this.f2589d.setBackgroundDrawable(null);
        }
    }

    public androidx.appcompat.widget.c getDataModel() {
        this.f2587b.b();
        return null;
    }

    ListPopupWindow getListPopupWindow() {
        if (this.f2599n == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.f2599n = listPopupWindow;
            listPopupWindow.setAdapter(this.f2587b);
            this.f2599n.setAnchorView(this);
            this.f2599n.setModal(true);
            this.f2599n.setOnItemClickListener(this.f2588c);
            this.f2599n.setOnDismissListener(this.f2588c);
        }
        return this.f2599n;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2587b.b();
        this.f2603r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2587b.b();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f2598m);
        }
        if (b()) {
            a();
        }
        this.f2603r = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        this.f2589d.layout(0, 0, i6 - i4, i7 - i5);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        View view = this.f2589d;
        if (this.f2593h.getVisibility() != 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i5), 1073741824);
        }
        measureChild(view, i4, i5);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(androidx.appcompat.widget.c cVar) {
        this.f2587b.f(cVar);
        if (b()) {
            a();
            c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i4) {
        this.f2604s = i4;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i4) {
        this.f2592g.setContentDescription(getContext().getString(i4));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f2592g.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i4) {
        this.f2602q = i4;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f2600o = onDismissListener;
    }

    public void setProvider(androidx.core.view.b bVar) {
        this.f2596k = bVar;
    }
}
