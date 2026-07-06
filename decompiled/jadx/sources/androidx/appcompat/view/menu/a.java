package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class a implements j {

    /* renamed from: b, reason: collision with root package name */
    protected Context f2346b;

    /* renamed from: c, reason: collision with root package name */
    protected Context f2347c;

    /* renamed from: d, reason: collision with root package name */
    protected e f2348d;

    /* renamed from: e, reason: collision with root package name */
    protected LayoutInflater f2349e;

    /* renamed from: f, reason: collision with root package name */
    protected LayoutInflater f2350f;

    /* renamed from: g, reason: collision with root package name */
    private j.a f2351g;

    /* renamed from: h, reason: collision with root package name */
    private int f2352h;

    /* renamed from: i, reason: collision with root package name */
    private int f2353i;

    /* renamed from: j, reason: collision with root package name */
    protected k f2354j;

    /* renamed from: k, reason: collision with root package name */
    private int f2355k;

    public a(Context context, int i4, int i5) {
        this.f2346b = context;
        this.f2349e = LayoutInflater.from(context);
        this.f2352h = i4;
        this.f2353i = i5;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z4) {
        j.a aVar = this.f2351g;
        if (aVar != null) {
            aVar.a(eVar, z4);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean b(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(j.a aVar) {
        this.f2351g = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.j
    public boolean d(m mVar) {
        j.a aVar = this.f2351g;
        m mVar2 = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            mVar2 = this.f2348d;
        }
        return aVar.b(mVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z4) {
        ViewGroup viewGroup = (ViewGroup) this.f2354j;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f2348d;
        int i4 = 0;
        if (eVar != null) {
            eVar.r();
            ArrayList E = this.f2348d.E();
            int size = E.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                g gVar = (g) E.get(i6);
                if (r(i5, gVar)) {
                    View childAt = viewGroup.getChildAt(i5);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View o2 = o(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        o2.setPressed(false);
                        o2.jumpDrawablesToCurrentState();
                    }
                    if (o2 != childAt) {
                        j(o2, i5);
                    }
                    i5++;
                }
            }
            i4 = i5;
        }
        while (i4 < viewGroup.getChildCount()) {
            if (!m(viewGroup, i4)) {
                i4++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean h(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        this.f2347c = context;
        this.f2350f = LayoutInflater.from(context);
        this.f2348d = eVar;
    }

    protected void j(View view, int i4) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f2354j).addView(view, i4);
    }

    public abstract void k(g gVar, k.a aVar);

    public k.a l(ViewGroup viewGroup) {
        return (k.a) this.f2349e.inflate(this.f2353i, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean m(ViewGroup viewGroup, int i4) {
        viewGroup.removeViewAt(i4);
        return true;
    }

    public j.a n() {
        return this.f2351g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View o(g gVar, View view, ViewGroup viewGroup) {
        k.a l4 = view instanceof k.a ? (k.a) view : l(viewGroup);
        k(gVar, l4);
        return (View) l4;
    }

    public k p(ViewGroup viewGroup) {
        if (this.f2354j == null) {
            k kVar = (k) this.f2349e.inflate(this.f2352h, viewGroup, false);
            this.f2354j = kVar;
            kVar.a(this.f2348d);
            f(true);
        }
        return this.f2354j;
    }

    public void q(int i4) {
        this.f2355k = i4;
    }

    public abstract boolean r(int i4, g gVar);
}
