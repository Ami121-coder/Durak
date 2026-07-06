package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d extends BaseAdapter {

    /* renamed from: b, reason: collision with root package name */
    e f2400b;

    /* renamed from: c, reason: collision with root package name */
    private int f2401c = -1;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2402d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f2403e;

    /* renamed from: f, reason: collision with root package name */
    private final LayoutInflater f2404f;

    /* renamed from: g, reason: collision with root package name */
    private final int f2405g;

    public d(e eVar, LayoutInflater layoutInflater, boolean z4, int i4) {
        this.f2403e = z4;
        this.f2404f = layoutInflater;
        this.f2400b = eVar;
        this.f2405g = i4;
        a();
    }

    void a() {
        g v4 = this.f2400b.v();
        if (v4 != null) {
            ArrayList z4 = this.f2400b.z();
            int size = z4.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (((g) z4.get(i4)) == v4) {
                    this.f2401c = i4;
                    return;
                }
            }
        }
        this.f2401c = -1;
    }

    public e b() {
        return this.f2400b;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i4) {
        ArrayList z4 = this.f2403e ? this.f2400b.z() : this.f2400b.E();
        int i5 = this.f2401c;
        if (i5 >= 0 && i4 >= i5) {
            i4++;
        }
        return (g) z4.get(i4);
    }

    public void d(boolean z4) {
        this.f2402d = z4;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2401c < 0 ? (this.f2403e ? this.f2400b.z() : this.f2400b.E()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i4) {
        return i4;
    }

    @Override // android.widget.Adapter
    public View getView(int i4, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f2404f.inflate(this.f2405g, viewGroup, false);
        }
        int groupId = getItem(i4).getGroupId();
        int i5 = i4 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f2400b.G() && groupId != (i5 >= 0 ? getItem(i5).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f2402d) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i4), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
