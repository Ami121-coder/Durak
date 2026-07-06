package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.e0;
import androidx.core.view.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class b extends h implements j, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int C = g.g.f9148g;
    private PopupWindow.OnDismissListener A;
    boolean B;

    /* renamed from: c, reason: collision with root package name */
    private final Context f2356c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2357d;

    /* renamed from: e, reason: collision with root package name */
    private final int f2358e;

    /* renamed from: f, reason: collision with root package name */
    private final int f2359f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f2360g;

    /* renamed from: h, reason: collision with root package name */
    final Handler f2361h;

    /* renamed from: p, reason: collision with root package name */
    private View f2369p;

    /* renamed from: q, reason: collision with root package name */
    View f2370q;

    /* renamed from: s, reason: collision with root package name */
    private boolean f2372s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2373t;

    /* renamed from: u, reason: collision with root package name */
    private int f2374u;

    /* renamed from: v, reason: collision with root package name */
    private int f2375v;

    /* renamed from: x, reason: collision with root package name */
    private boolean f2377x;

    /* renamed from: y, reason: collision with root package name */
    private j.a f2378y;

    /* renamed from: z, reason: collision with root package name */
    ViewTreeObserver f2379z;

    /* renamed from: i, reason: collision with root package name */
    private final List f2362i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    final List f2363j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f2364k = new a();

    /* renamed from: l, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f2365l = new ViewOnAttachStateChangeListenerC0006b();

    /* renamed from: m, reason: collision with root package name */
    private final d0 f2366m = new c();

    /* renamed from: n, reason: collision with root package name */
    private int f2367n = 0;

    /* renamed from: o, reason: collision with root package name */
    private int f2368o = 0;

    /* renamed from: w, reason: collision with root package name */
    private boolean f2376w = false;

    /* renamed from: r, reason: collision with root package name */
    private int f2371r = A();

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.isShowing() || b.this.f2363j.size() <= 0 || ((d) b.this.f2363j.get(0)).a.isModal()) {
                return;
            }
            View view = b.this.f2370q;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator it = b.this.f2363j.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a.show();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class ViewOnAttachStateChangeListenerC0006b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0006b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.f2379z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.f2379z = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.f2379z.removeGlobalOnLayoutListener(bVar.f2364k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* loaded from: classes.dex */
    class c implements d0 {

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f2383b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ MenuItem f2384c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ e f2385d;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f2383b = dVar;
                this.f2384c = menuItem;
                this.f2385d = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f2383b;
                if (dVar != null) {
                    b.this.B = true;
                    dVar.f2387b.e(false);
                    b.this.B = false;
                }
                if (this.f2384c.isEnabled() && this.f2384c.hasSubMenu()) {
                    this.f2385d.M(this.f2384c, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.d0
        public void a(e eVar, MenuItem menuItem) {
            b.this.f2361h.removeCallbacksAndMessages(null);
            int size = b.this.f2363j.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    i4 = -1;
                    break;
                } else if (eVar == ((d) b.this.f2363j.get(i4)).f2387b) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 == -1) {
                return;
            }
            int i5 = i4 + 1;
            b.this.f2361h.postAtTime(new a(i5 < b.this.f2363j.size() ? (d) b.this.f2363j.get(i5) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.d0
        public void f(e eVar, MenuItem menuItem) {
            b.this.f2361h.removeCallbacksAndMessages(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {
        public final e0 a;

        /* renamed from: b, reason: collision with root package name */
        public final e f2387b;

        /* renamed from: c, reason: collision with root package name */
        public final int f2388c;

        public d(e0 e0Var, e eVar, int i4) {
            this.a = e0Var;
            this.f2387b = eVar;
            this.f2388c = i4;
        }

        public ListView a() {
            return this.a.getListView();
        }
    }

    public b(Context context, View view, int i4, int i5, boolean z4) {
        this.f2356c = context;
        this.f2369p = view;
        this.f2358e = i4;
        this.f2359f = i5;
        this.f2360g = z4;
        Resources resources = context.getResources();
        this.f2357d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(g.d.f9081b));
        this.f2361h = new Handler();
    }

    private int A() {
        return this.f2369p.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int B(int i4) {
        List list = this.f2363j;
        ListView a3 = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        a3.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f2370q.getWindowVisibleDisplayFrame(rect);
        return this.f2371r == 1 ? (iArr[0] + a3.getWidth()) + i4 > rect.right ? 0 : 1 : iArr[0] - i4 < 0 ? 1 : 0;
    }

    private void C(e eVar) {
        d dVar;
        View view;
        int i4;
        int i5;
        int i6;
        LayoutInflater from = LayoutInflater.from(this.f2356c);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, from, this.f2360g, C);
        if (!isShowing() && this.f2376w) {
            dVar2.d(true);
        } else if (isShowing()) {
            dVar2.d(h.u(eVar));
        }
        int l4 = h.l(dVar2, null, this.f2356c, this.f2357d);
        e0 w2 = w();
        w2.setAdapter(dVar2);
        w2.setContentWidth(l4);
        w2.setDropDownGravity(this.f2368o);
        if (this.f2363j.size() > 0) {
            List list = this.f2363j;
            dVar = (d) list.get(list.size() - 1);
            view = z(dVar, eVar);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            w2.n(false);
            w2.k(null);
            int B = B(l4);
            boolean z4 = B == 1;
            this.f2371r = B;
            if (Build.VERSION.SDK_INT >= 26) {
                w2.setAnchorView(view);
                i5 = 0;
                i4 = 0;
            } else {
                int[] iArr = new int[2];
                this.f2369p.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f2368o & 7) == 5) {
                    iArr[0] = iArr[0] + this.f2369p.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i4 = iArr2[0] - iArr[0];
                i5 = iArr2[1] - iArr[1];
            }
            if ((this.f2368o & 5) == 5) {
                if (!z4) {
                    l4 = view.getWidth();
                    i6 = i4 - l4;
                }
                i6 = i4 + l4;
            } else {
                if (z4) {
                    l4 = view.getWidth();
                    i6 = i4 + l4;
                }
                i6 = i4 - l4;
            }
            w2.setHorizontalOffset(i6);
            w2.setOverlapAnchor(true);
            w2.setVerticalOffset(i5);
        } else {
            if (this.f2372s) {
                w2.setHorizontalOffset(this.f2374u);
            }
            if (this.f2373t) {
                w2.setVerticalOffset(this.f2375v);
            }
            w2.setEpicenterBounds(k());
        }
        this.f2363j.add(new d(w2, eVar, this.f2371r));
        w2.show();
        ListView listView = w2.getListView();
        listView.setOnKeyListener(this);
        if (dVar == null && this.f2377x && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(g.g.f9155n, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            listView.addHeaderView(frameLayout, null, false);
            w2.show();
        }
    }

    private e0 w() {
        e0 e0Var = new e0(this.f2356c, null, this.f2358e, this.f2359f);
        e0Var.m(this.f2366m);
        e0Var.setOnItemClickListener(this);
        e0Var.setOnDismissListener(this);
        e0Var.setAnchorView(this.f2369p);
        e0Var.setDropDownGravity(this.f2368o);
        e0Var.setModal(true);
        e0Var.setInputMethodMode(2);
        return e0Var;
    }

    private int x(e eVar) {
        int size = this.f2363j.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (eVar == ((d) this.f2363j.get(i4)).f2387b) {
                return i4;
            }
        }
        return -1;
    }

    private MenuItem y(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItem item = eVar.getItem(i4);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View z(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int i4;
        int firstVisiblePosition;
        MenuItem y4 = y(dVar.f2387b, eVar);
        if (y4 == null) {
            return null;
        }
        ListView a3 = dVar.a();
        ListAdapter adapter = a3.getAdapter();
        int i5 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i4 = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            i4 = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i5 >= count) {
                i5 = -1;
                break;
            }
            if (y4 == dVar2.getItem(i5)) {
                break;
            }
            i5++;
        }
        if (i5 != -1 && (firstVisiblePosition = (i5 + i4) - a3.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a3.getChildCount()) {
            return a3.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z4) {
        int x4 = x(eVar);
        if (x4 < 0) {
            return;
        }
        int i4 = x4 + 1;
        if (i4 < this.f2363j.size()) {
            ((d) this.f2363j.get(i4)).f2387b.e(false);
        }
        d dVar = (d) this.f2363j.remove(x4);
        dVar.f2387b.P(this);
        if (this.B) {
            dVar.a.l(null);
            dVar.a.setAnimationStyle(0);
        }
        dVar.a.dismiss();
        int size = this.f2363j.size();
        if (size > 0) {
            this.f2371r = ((d) this.f2363j.get(size - 1)).f2388c;
        } else {
            this.f2371r = A();
        }
        if (size != 0) {
            if (z4) {
                ((d) this.f2363j.get(0)).f2387b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f2378y;
        if (aVar != null) {
            aVar.a(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f2379z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f2379z.removeGlobalOnLayoutListener(this.f2364k);
            }
            this.f2379z = null;
        }
        this.f2370q.removeOnAttachStateChangeListener(this.f2365l);
        this.A.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(j.a aVar) {
        this.f2378y = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(m mVar) {
        for (d dVar : this.f2363j) {
            if (mVar == dVar.f2387b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        e(mVar);
        j.a aVar = this.f2378y;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // l.e
    public void dismiss() {
        int size = this.f2363j.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f2363j.toArray(new d[size]);
            for (int i4 = size - 1; i4 >= 0; i4--) {
                d dVar = dVarArr[i4];
                if (dVar.a.isShowing()) {
                    dVar.a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void e(e eVar) {
        eVar.c(this, this.f2356c);
        if (isShowing()) {
            C(eVar);
        } else {
            this.f2362i.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z4) {
        Iterator it = this.f2363j.iterator();
        while (it.hasNext()) {
            h.v(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        return false;
    }

    @Override // l.e
    public ListView getListView() {
        if (this.f2363j.isEmpty()) {
            return null;
        }
        return ((d) this.f2363j.get(r0.size() - 1)).a();
    }

    @Override // l.e
    public boolean isShowing() {
        return this.f2363j.size() > 0 && ((d) this.f2363j.get(0)).a.isShowing();
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void m(View view) {
        if (this.f2369p != view) {
            this.f2369p = view;
            this.f2368o = t.a(this.f2367n, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void o(boolean z4) {
        this.f2376w = z4;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f2363j.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.f2363j.get(i4);
            if (!dVar.a.isShowing()) {
                break;
            } else {
                i4++;
            }
        }
        if (dVar != null) {
            dVar.f2387b.e(false);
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
        if (this.f2367n != i4) {
            this.f2367n = i4;
            this.f2368o = t.a(i4, this.f2369p.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(int i4) {
        this.f2372s = true;
        this.f2374u = i4;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(boolean z4) {
        this.f2377x = z4;
    }

    @Override // l.e
    public void show() {
        if (isShowing()) {
            return;
        }
        Iterator it = this.f2362i.iterator();
        while (it.hasNext()) {
            C((e) it.next());
        }
        this.f2362i.clear();
        View view = this.f2369p;
        this.f2370q = view;
        if (view != null) {
            boolean z4 = this.f2379z == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f2379z = viewTreeObserver;
            if (z4) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2364k);
            }
            this.f2370q.addOnAttachStateChangeListener(this.f2365l);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i4) {
        this.f2373t = true;
        this.f2375v = i4;
    }
}
