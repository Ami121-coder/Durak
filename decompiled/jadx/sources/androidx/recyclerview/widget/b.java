package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class b implements n {
    private final RecyclerView.Adapter a;

    public b(RecyclerView.Adapter adapter) {
        this.a = adapter;
    }

    @Override // androidx.recyclerview.widget.n
    public void onChanged(int i4, int i5, Object obj) {
        this.a.notifyItemRangeChanged(i4, i5, obj);
    }

    @Override // androidx.recyclerview.widget.n
    public void onInserted(int i4, int i5) {
        this.a.notifyItemRangeInserted(i4, i5);
    }

    @Override // androidx.recyclerview.widget.n
    public void onMoved(int i4, int i5) {
        this.a.notifyItemMoved(i4, i5);
    }

    @Override // androidx.recyclerview.widget.n
    public void onRemoved(int i4, int i5) {
        this.a.notifyItemRangeRemoved(i4, i5);
    }
}
