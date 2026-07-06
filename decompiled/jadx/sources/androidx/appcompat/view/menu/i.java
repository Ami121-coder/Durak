package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.j;
import androidx.core.view.t;

/* loaded from: classes.dex */
public class i {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final e f2461b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f2462c;

    /* renamed from: d, reason: collision with root package name */
    private final int f2463d;

    /* renamed from: e, reason: collision with root package name */
    private final int f2464e;

    /* renamed from: f, reason: collision with root package name */
    private View f2465f;

    /* renamed from: g, reason: collision with root package name */
    private int f2466g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2467h;

    /* renamed from: i, reason: collision with root package name */
    private j.a f2468i;

    /* renamed from: j, reason: collision with root package name */
    private h f2469j;

    /* renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f2470k;

    /* renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f2471l;

    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z4, int i4) {
        this(context, eVar, view, z4, i4, 0);
    }

    public i(Context context, e eVar, View view, boolean z4, int i4, int i5) {
        this.f2466g = 8388611;
        this.f2471l = new a();
        this.a = context;
        this.f2461b = eVar;
        this.f2465f = view;
        this.f2462c = z4;
        this.f2463d = i4;
        this.f2464e = i5;
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.a.getResources().getDimensionPixelSize(g.d.a) ? new b(this.a, this.f2465f, this.f2463d, this.f2464e, this.f2462c) : new l(this.a, this.f2461b, this.f2465f, this.f2463d, this.f2464e, this.f2462c);
        bVar.e(this.f2461b);
        bVar.r(this.f2471l);
        bVar.m(this.f2465f);
        bVar.c(this.f2468i);
        bVar.o(this.f2467h);
        bVar.p(this.f2466g);
        return bVar;
    }

    private void l(int i4, int i5, boolean z4, boolean z5) {
        h c2 = c();
        c2.s(z5);
        if (z4) {
            if ((t.a(this.f2466g, this.f2465f.getLayoutDirection()) & 7) == 5) {
                i4 -= this.f2465f.getWidth();
            }
            c2.q(i4);
            c2.t(i5);
            int i6 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c2.n(new Rect(i4 - i6, i5 - i6, i4 + i6, i5 + i6));
        }
        c2.show();
    }

    public void b() {
        if (d()) {
            this.f2469j.dismiss();
        }
    }

    public h c() {
        if (this.f2469j == null) {
            this.f2469j = a();
        }
        return this.f2469j;
    }

    public boolean d() {
        h hVar = this.f2469j;
        return hVar != null && hVar.isShowing();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        this.f2469j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2470k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f2465f = view;
    }

    public void g(boolean z4) {
        this.f2467h = z4;
        h hVar = this.f2469j;
        if (hVar != null) {
            hVar.o(z4);
        }
    }

    public void h(int i4) {
        this.f2466g = i4;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f2470k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f2468i = aVar;
        h hVar = this.f2469j;
        if (hVar != null) {
            hVar.c(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f2465f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i4, int i5) {
        if (d()) {
            return true;
        }
        if (this.f2465f == null) {
            return false;
        }
        l(i4, i5, true, true);
        return true;
    }
}
