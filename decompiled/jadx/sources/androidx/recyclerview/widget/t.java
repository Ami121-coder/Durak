package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class t extends RecyclerView.l {

    /* renamed from: g, reason: collision with root package name */
    boolean f7956g = true;

    public final void A(RecyclerView.b0 b0Var) {
        I(b0Var);
        h(b0Var);
    }

    public final void B(RecyclerView.b0 b0Var) {
        J(b0Var);
    }

    public final void C(RecyclerView.b0 b0Var, boolean z4) {
        K(b0Var, z4);
        h(b0Var);
    }

    public final void D(RecyclerView.b0 b0Var, boolean z4) {
        L(b0Var, z4);
    }

    public final void E(RecyclerView.b0 b0Var) {
        M(b0Var);
        h(b0Var);
    }

    public final void F(RecyclerView.b0 b0Var) {
        N(b0Var);
    }

    public final void G(RecyclerView.b0 b0Var) {
        O(b0Var);
        h(b0Var);
    }

    public final void H(RecyclerView.b0 b0Var) {
        P(b0Var);
    }

    public void I(RecyclerView.b0 b0Var) {
    }

    public void J(RecyclerView.b0 b0Var) {
    }

    public void K(RecyclerView.b0 b0Var, boolean z4) {
    }

    public void L(RecyclerView.b0 b0Var, boolean z4) {
    }

    public void M(RecyclerView.b0 b0Var) {
    }

    public void N(RecyclerView.b0 b0Var) {
    }

    public void O(RecyclerView.b0 b0Var) {
    }

    public void P(RecyclerView.b0 b0Var) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean a(RecyclerView.b0 b0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2) {
        int i4;
        int i5;
        return (bVar == null || ((i4 = bVar.a) == (i5 = bVar2.a) && bVar.f7737b == bVar2.f7737b)) ? w(b0Var) : y(b0Var, i4, bVar.f7737b, i5, bVar2.f7737b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean b(RecyclerView.b0 b0Var, RecyclerView.b0 b0Var2, RecyclerView.l.b bVar, RecyclerView.l.b bVar2) {
        int i4;
        int i5;
        int i6 = bVar.a;
        int i7 = bVar.f7737b;
        if (b0Var2.shouldIgnore()) {
            int i8 = bVar.a;
            i5 = bVar.f7737b;
            i4 = i8;
        } else {
            i4 = bVar2.a;
            i5 = bVar2.f7737b;
        }
        return x(b0Var, b0Var2, i6, i7, i4, i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean c(RecyclerView.b0 b0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2) {
        int i4 = bVar.a;
        int i5 = bVar.f7737b;
        View view = b0Var.itemView;
        int left = bVar2 == null ? view.getLeft() : bVar2.a;
        int top = bVar2 == null ? view.getTop() : bVar2.f7737b;
        if (b0Var.isRemoved() || (i4 == left && i5 == top)) {
            return z(b0Var);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return y(b0Var, i4, i5, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean d(RecyclerView.b0 b0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2) {
        int i4 = bVar.a;
        int i5 = bVar2.a;
        if (i4 != i5 || bVar.f7737b != bVar2.f7737b) {
            return y(b0Var, i4, bVar.f7737b, i5, bVar2.f7737b);
        }
        E(b0Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean f(RecyclerView.b0 b0Var) {
        return !this.f7956g || b0Var.isInvalid();
    }

    public abstract boolean w(RecyclerView.b0 b0Var);

    public abstract boolean x(RecyclerView.b0 b0Var, RecyclerView.b0 b0Var2, int i4, int i5, int i6, int i7);

    public abstract boolean y(RecyclerView.b0 b0Var, int i4, int i5, int i6, int i7);

    public abstract boolean z(RecyclerView.b0 b0Var);
}
