package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.e0;

/* loaded from: classes.dex */
final class l extends h implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, j, View.OnKeyListener {

    /* renamed from: w, reason: collision with root package name */
    private static final int f2473w = g.g.f9156o;

    /* renamed from: c, reason: collision with root package name */
    private final Context f2474c;

    /* renamed from: d, reason: collision with root package name */
    private final e f2475d;

    /* renamed from: e, reason: collision with root package name */
    private final d f2476e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f2477f;

    /* renamed from: g, reason: collision with root package name */
    private final int f2478g;

    /* renamed from: h, reason: collision with root package name */
    private final int f2479h;

    /* renamed from: i, reason: collision with root package name */
    private final int f2480i;

    /* renamed from: j, reason: collision with root package name */
    final e0 f2481j;

    /* renamed from: m, reason: collision with root package name */
    private PopupWindow.OnDismissListener f2484m;

    /* renamed from: n, reason: collision with root package name */
    private View f2485n;

    /* renamed from: o, reason: collision with root package name */
    View f2486o;

    /* renamed from: p, reason: collision with root package name */
    private j.a f2487p;

    /* renamed from: q, reason: collision with root package name */
    ViewTreeObserver f2488q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f2489r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f2490s;

    /* renamed from: t, reason: collision with root package name */
    private int f2491t;

    /* renamed from: v, reason: collision with root package name */
    private boolean f2493v;

    /* renamed from: k, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f2482k = new a();

    /* renamed from: l, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f2483l = new b();

    /* renamed from: u, reason: collision with root package name */
    private int f2492u = 0;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.isShowing() || l.this.f2481j.isModal()) {
                return;
            }
            View view = l.this.f2486o;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f2481j.show();
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f2488q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f2488q = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f2488q.removeGlobalOnLayoutListener(lVar.f2482k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, e eVar, View view, int i4, int i5, boolean z4) {
        this.f2474c = context;
        this.f2475d = eVar;
        this.f2477f = z4;
        this.f2476e = new d(eVar, LayoutInflater.from(context), z4, f2473w);
        this.f2479h = i4;
        this.f2480i = i5;
        Resources resources = context.getResources();
        this.f2478g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(g.d.f9081b));
        this.f2485n = view;
        this.f2481j = new e0(context, null, i4, i5);
        eVar.c(this, context);
    }

    private boolean w() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.f2489r || (view = this.f2485n) == null) {
            return false;
        }
        this.f2486o = view;
        this.f2481j.setOnDismissListener(this);
        this.f2481j.setOnItemClickListener(this);
        this.f2481j.setModal(true);
        View view2 = this.f2486o;
        boolean z4 = this.f2488q == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f2488q = viewTreeObserver;
        if (z4) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f2482k);
        }
        view2.addOnAttachStateChangeListener(this.f2483l);
        this.f2481j.setAnchorView(view2);
        this.f2481j.setDropDownGravity(this.f2492u);
        if (!this.f2490s) {
            this.f2491t = h.l(this.f2476e, null, this.f2474c, this.f2478g);
            this.f2490s = true;
        }
        this.f2481j.setContentWidth(this.f2491t);
        this.f2481j.setInputMethodMode(2);
        this.f2481j.setEpicenterBounds(k());
        this.f2481j.show();
        ListView listView = this.f2481j.getListView();
        listView.setOnKeyListener(this);
        if (this.f2493v && this.f2475d.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f2474c).inflate(g.g.f9155n, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f2475d.x());
            }
            frameLayout.setEnabled(false);
            listView.addHeaderView(frameLayout, null, false);
        }
        this.f2481j.setAdapter(this.f2476e);
        this.f2481j.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z4) {
        if (eVar != this.f2475d) {
            return;
        }
        dismiss();
        j.a aVar = this.f2487p;
        if (aVar != null) {
            aVar.a(eVar, z4);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(j.a aVar) {
        this.f2487p = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f2474c, mVar, this.f2486o, this.f2477f, this.f2479h, this.f2480i);
            iVar.j(this.f2487p);
            iVar.g(h.u(mVar));
            iVar.i(this.f2484m);
            this.f2484m = null;
            this.f2475d.e(false);
            int horizontalOffset = this.f2481j.getHorizontalOffset();
            int verticalOffset = this.f2481j.getVerticalOffset();
            if ((Gravity.getAbsoluteGravity(this.f2492u, this.f2485n.getLayoutDirection()) & 7) == 5) {
                horizontalOffset += this.f2485n.getWidth();
            }
            if (iVar.n(horizontalOffset, verticalOffset)) {
                j.a aVar = this.f2487p;
                if (aVar == null) {
                    return true;
                }
                aVar.b(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // l.e
    public void dismiss() {
        if (isShowing()) {
            this.f2481j.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void e(e eVar) {
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z4) {
        this.f2490s = false;
        d dVar = this.f2476e;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        return false;
    }

    @Override // l.e
    public ListView getListView() {
        return this.f2481j.getListView();
    }

    @Override // l.e
    public boolean isShowing() {
        return !this.f2489r && this.f2481j.isShowing();
    }

    @Override // androidx.appcompat.view.menu.h
    public void m(View view) {
        this.f2485n = view;
    }

    @Override // androidx.appcompat.view.menu.h
    public void o(boolean z4) {
        this.f2476e.d(z4);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f2489r = true;
        this.f2475d.close();
        ViewTreeObserver viewTreeObserver = this.f2488q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2488q = this.f2486o.getViewTreeObserver();
            }
            this.f2488q.removeGlobalOnLayoutListener(this.f2482k);
            this.f2488q = null;
        }
        this.f2486o.removeOnAttachStateChangeListener(this.f2483l);
        PopupWindow.OnDismissListener onDismissListener = this.f2484m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(int i4) {
        this.f2492u = i4;
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(int i4) {
        this.f2481j.setHorizontalOffset(i4);
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f2484m = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(boolean z4) {
        this.f2493v = z4;
    }

    @Override // l.e
    public void show() {
        if (!w()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i4) {
        this.f2481j.setVerticalOffset(i4);
    }
}
