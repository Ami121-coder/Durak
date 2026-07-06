package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    Context f2389b;

    /* renamed from: c, reason: collision with root package name */
    LayoutInflater f2390c;

    /* renamed from: d, reason: collision with root package name */
    e f2391d;

    /* renamed from: e, reason: collision with root package name */
    ExpandedMenuView f2392e;

    /* renamed from: f, reason: collision with root package name */
    int f2393f;

    /* renamed from: g, reason: collision with root package name */
    int f2394g;

    /* renamed from: h, reason: collision with root package name */
    int f2395h;

    /* renamed from: i, reason: collision with root package name */
    private j.a f2396i;

    /* renamed from: j, reason: collision with root package name */
    a f2397j;

    /* loaded from: classes.dex */
    private class a extends BaseAdapter {

        /* renamed from: b, reason: collision with root package name */
        private int f2398b = -1;

        public a() {
            a();
        }

        void a() {
            g v4 = c.this.f2391d.v();
            if (v4 != null) {
                ArrayList z4 = c.this.f2391d.z();
                int size = z4.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (((g) z4.get(i4)) == v4) {
                        this.f2398b = i4;
                        return;
                    }
                }
            }
            this.f2398b = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i4) {
            ArrayList z4 = c.this.f2391d.z();
            int i5 = i4 + c.this.f2393f;
            int i6 = this.f2398b;
            if (i6 >= 0 && i5 >= i6) {
                i5++;
            }
            return (g) z4.get(i5);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f2391d.z().size() - c.this.f2393f;
            return this.f2398b < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i4) {
            return i4;
        }

        @Override // android.widget.Adapter
        public View getView(int i4, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f2390c.inflate(cVar.f2395h, viewGroup, false);
            }
            ((k.a) view).c(getItem(i4), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(int i4, int i5) {
        this.f2395h = i4;
        this.f2394g = i5;
    }

    public c(Context context, int i4) {
        this(i4, 0);
        this.f2389b = context;
        this.f2390c = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z4) {
        j.a aVar = this.f2396i;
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
        this.f2396i = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f2396i;
        if (aVar == null) {
            return true;
        }
        aVar.b(mVar);
        return true;
    }

    public ListAdapter e() {
        if (this.f2397j == null) {
            this.f2397j = new a();
        }
        return this.f2397j;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z4) {
        a aVar = this.f2397j;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean h(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        if (this.f2394g != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f2394g);
            this.f2389b = contextThemeWrapper;
            this.f2390c = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f2389b != null) {
            this.f2389b = context;
            if (this.f2390c == null) {
                this.f2390c = LayoutInflater.from(context);
            }
        }
        this.f2391d = eVar;
        a aVar = this.f2397j;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public k j(ViewGroup viewGroup) {
        if (this.f2392e == null) {
            this.f2392e = (ExpandedMenuView) this.f2390c.inflate(g.g.f9150i, viewGroup, false);
            if (this.f2397j == null) {
                this.f2397j = new a();
            }
            this.f2392e.setAdapter((ListAdapter) this.f2397j);
            this.f2392e.setOnItemClickListener(this);
        }
        return this.f2392e;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i4, long j2) {
        this.f2391d.N(this.f2397j.getItem(i4), this, 0);
    }
}
