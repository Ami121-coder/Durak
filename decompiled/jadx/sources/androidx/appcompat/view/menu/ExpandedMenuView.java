package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.p0;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements e.b, k, AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f2326d = {R.attr.background, R.attr.divider};

    /* renamed from: b, reason: collision with root package name */
    private e f2327b;

    /* renamed from: c, reason: collision with root package name */
    private int f2328c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        p0 u2 = p0.u(context, attributeSet, f2326d, i4, 0);
        if (u2.r(0)) {
            setBackgroundDrawable(u2.f(0));
        }
        if (u2.r(1)) {
            setDivider(u2.f(1));
        }
        u2.w();
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(e eVar) {
        this.f2327b = eVar;
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean c(g gVar) {
        return this.f2327b.M(gVar, 0);
    }

    public int getWindowAnimations() {
        return this.f2328c;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i4, long j2) {
        c((g) getAdapter().getItem(i4));
    }
}
