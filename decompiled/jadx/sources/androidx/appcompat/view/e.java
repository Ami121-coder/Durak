package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class e extends b implements e.a {

    /* renamed from: d, reason: collision with root package name */
    private Context f2263d;

    /* renamed from: e, reason: collision with root package name */
    private ActionBarContextView f2264e;

    /* renamed from: f, reason: collision with root package name */
    private b.a f2265f;

    /* renamed from: g, reason: collision with root package name */
    private WeakReference f2266g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2267h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2268i;

    /* renamed from: j, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f2269j;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z4) {
        this.f2263d = context;
        this.f2264e = actionBarContextView;
        this.f2265f = aVar;
        androidx.appcompat.view.menu.e T = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).T(1);
        this.f2269j = T;
        T.S(this);
        this.f2268i = z4;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f2265f.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f2264e.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f2267h) {
            return;
        }
        this.f2267h = true;
        this.f2265f.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f2266g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f2269j;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f2264e.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f2264e.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f2264e.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f2265f.d(this, this.f2269j);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f2264e.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f2264e.setCustomView(view);
        this.f2266g = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i4) {
        o(this.f2263d.getString(i4));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f2264e.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i4) {
        r(this.f2263d.getString(i4));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f2264e.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z4) {
        super.s(z4);
        this.f2264e.setTitleOptional(z4);
    }
}
