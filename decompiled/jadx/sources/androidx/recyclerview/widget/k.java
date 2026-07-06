package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
class k {

    /* renamed from: b, reason: collision with root package name */
    int f7946b;

    /* renamed from: c, reason: collision with root package name */
    int f7947c;

    /* renamed from: d, reason: collision with root package name */
    int f7948d;

    /* renamed from: e, reason: collision with root package name */
    int f7949e;

    /* renamed from: h, reason: collision with root package name */
    boolean f7952h;

    /* renamed from: i, reason: collision with root package name */
    boolean f7953i;
    boolean a = true;

    /* renamed from: f, reason: collision with root package name */
    int f7950f = 0;

    /* renamed from: g, reason: collision with root package name */
    int f7951g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(RecyclerView.x xVar) {
        int i4 = this.f7947c;
        return i4 >= 0 && i4 < xVar.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View b(RecyclerView.t tVar) {
        View o2 = tVar.o(this.f7947c);
        this.f7947c += this.f7948d;
        return o2;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f7946b + ", mCurrentPosition=" + this.f7947c + ", mItemDirection=" + this.f7948d + ", mLayoutDirection=" + this.f7949e + ", mStartLine=" + this.f7950f + ", mEndLine=" + this.f7951g + '}';
    }
}
