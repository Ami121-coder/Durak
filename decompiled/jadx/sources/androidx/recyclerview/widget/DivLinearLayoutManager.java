package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.divs.gallery.DivGalleryAdapter;
import com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper;
import com.yandex.div.core.view2.divs.gallery.ScrollPosition;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div2.DivGallery;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class DivLinearLayoutManager extends LinearLayoutManager implements DivGalleryItemHelper {

    /* renamed from: q, reason: collision with root package name */
    private final BindingContext f7658q;

    /* renamed from: r, reason: collision with root package name */
    private final RecyclerView f7659r;

    /* renamed from: s, reason: collision with root package name */
    private final DivGallery f7660s;

    /* renamed from: t, reason: collision with root package name */
    private final HashSet f7661t;

    /* loaded from: classes.dex */
    public static final class DivRecyclerViewLayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: e, reason: collision with root package name */
        private int f7662e;

        /* renamed from: f, reason: collision with root package name */
        private int f7663f;

        public DivRecyclerViewLayoutParams(int i4, int i5) {
            super(i4, i5);
            this.f7662e = Integer.MAX_VALUE;
            this.f7663f = Integer.MAX_VALUE;
        }

        public DivRecyclerViewLayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7662e = Integer.MAX_VALUE;
            this.f7663f = Integer.MAX_VALUE;
        }

        public DivRecyclerViewLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7662e = Integer.MAX_VALUE;
            this.f7663f = Integer.MAX_VALUE;
        }

        public DivRecyclerViewLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7662e = Integer.MAX_VALUE;
            this.f7663f = Integer.MAX_VALUE;
        }

        public DivRecyclerViewLayoutParams(DivRecyclerViewLayoutParams divRecyclerViewLayoutParams) {
            super((RecyclerView.LayoutParams) divRecyclerViewLayoutParams);
            this.f7662e = Integer.MAX_VALUE;
            this.f7663f = Integer.MAX_VALUE;
            this.f7662e = divRecyclerViewLayoutParams.f7662e;
            this.f7663f = divRecyclerViewLayoutParams.f7663f;
        }

        public DivRecyclerViewLayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7662e = Integer.MAX_VALUE;
            this.f7663f = Integer.MAX_VALUE;
        }

        public DivRecyclerViewLayoutParams(DivLayoutParams divLayoutParams) {
            super((ViewGroup.MarginLayoutParams) divLayoutParams);
            this.f7662e = Integer.MAX_VALUE;
            this.f7663f = Integer.MAX_VALUE;
            this.f7662e = divLayoutParams.getMaxHeight();
            this.f7663f = divLayoutParams.getMaxWidth();
        }

        public final int e() {
            return this.f7662e;
        }

        public final int f() {
            return this.f7663f;
        }
    }

    public DivLinearLayoutManager(BindingContext bindingContext, RecyclerView recyclerView, DivGallery divGallery, int i4) {
        super(recyclerView.getContext(), i4, false);
        this.f7658q = bindingContext;
        this.f7659r = recyclerView;
        this.f7660s = divGallery;
        this.f7661t = new HashSet();
    }

    public View _getChildAt(int i4) {
        return getChildAt(i4);
    }

    public int _getPosition(View view) {
        return getPosition(view);
    }

    public /* synthetic */ void _layoutDecoratedWithMargins(View view, int i4, int i5, int i6, int i7, boolean z4) {
        DivGalleryItemHelper.-CC.b(this, view, i4, i5, i6, i7, z4);
    }

    public /* synthetic */ void a0(int i4) {
        DivGalleryItemHelper.-CC.a(this, i4);
    }

    public /* synthetic */ void b0(RecyclerView recyclerView) {
        DivGalleryItemHelper.-CC.c(this, recyclerView);
    }

    public /* synthetic */ void c0(RecyclerView recyclerView, RecyclerView.t tVar) {
        DivGalleryItemHelper.-CC.d(this, recyclerView, tVar);
    }

    public /* synthetic */ int calcScrollOffset(View view) {
        return DivGalleryItemHelper.-CC.i(this, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof DivRecyclerViewLayoutParams;
    }

    public /* synthetic */ void d0(RecyclerView.x xVar) {
        DivGalleryItemHelper.-CC.e(this, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void detachViewAt(int i4) {
        super.detachViewAt(i4);
        a0(i4);
    }

    public /* synthetic */ void e0(RecyclerView.t tVar) {
        DivGalleryItemHelper.-CC.f(this, tVar);
    }

    public /* synthetic */ void f0(View view) {
        DivGalleryItemHelper.-CC.g(this, view);
    }

    public int firstCompletelyVisibleItemPosition() {
        return p();
    }

    public int firstVisibleItemPosition() {
        return t();
    }

    public /* synthetic */ void g0(int i4) {
        DivGalleryItemHelper.-CC.h(this, i4);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new DivRecyclerViewLayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new DivRecyclerViewLayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof DivRecyclerViewLayoutParams ? new DivRecyclerViewLayoutParams((DivRecyclerViewLayoutParams) layoutParams) : layoutParams instanceof RecyclerView.LayoutParams ? new DivRecyclerViewLayoutParams((RecyclerView.LayoutParams) layoutParams) : layoutParams instanceof DivLayoutParams ? new DivRecyclerViewLayoutParams((DivLayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new DivRecyclerViewLayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new DivRecyclerViewLayoutParams(layoutParams);
    }

    public BindingContext getBindingContext() {
        return this.f7658q;
    }

    /* renamed from: getChildrenToRelayout, reason: merged with bridge method [inline-methods] */
    public HashSet m10getChildrenToRelayout() {
        return this.f7661t;
    }

    public DivGallery getDiv() {
        return this.f7660s;
    }

    public DivItemBuilderResult getItemDiv(int i4) {
        DivGalleryAdapter adapter = getView().getAdapter();
        kotlin.jvm.internal.p.g(adapter, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.gallery.DivGalleryAdapter");
        return (DivItemBuilderResult) a7.r.d0(adapter.getVisibleItems(), i4);
    }

    public int getLayoutManagerOrientation() {
        return getOrientation();
    }

    public RecyclerView getView() {
        return this.f7659r;
    }

    public /* synthetic */ int h0(int i4, int i5, int i6, int i7, int i8, boolean z4) {
        return DivGalleryItemHelper.-CC.j(this, i4, i5, i6, i7, i8, z4);
    }

    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public DivLinearLayoutManager toLayoutManager() {
        return this;
    }

    public /* synthetic */ void instantScroll(int i4, ScrollPosition scrollPosition, int i5) {
        DivGalleryItemHelper.-CC.k(this, i4, scrollPosition, i5);
    }

    public void instantScrollToPosition(int i4, ScrollPosition scrollPosition) {
        DivGalleryItemHelper.-CC.r(this, i4, scrollPosition, 0, 4, (Object) null);
    }

    public void instantScrollToPositionWithOffset(int i4, int i5, ScrollPosition scrollPosition) {
        instantScroll(i4, scrollPosition, i5);
    }

    public int lastCompletelyVisibleItemPosition() {
        return u();
    }

    public int lastVisibleItemPosition() {
        return w();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void layoutDecoratedWithMargins(View view, int i4, int i5, int i6, int i7) {
        DivGalleryItemHelper.-CC.o(this, view, i4, i5, i6, i7, false, 32, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void measureChildWithMargins(View view, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.p.g(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.DivLinearLayoutManager.DivRecyclerViewLayoutParams");
        DivRecyclerViewLayoutParams divRecyclerViewLayoutParams = (DivRecyclerViewLayoutParams) layoutParams;
        Rect itemDecorInsetsForChild = getView().getItemDecorInsetsForChild(view);
        int h02 = h0(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) divRecyclerViewLayoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) divRecyclerViewLayoutParams).rightMargin + i4 + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right, ((ViewGroup.MarginLayoutParams) divRecyclerViewLayoutParams).width, divRecyclerViewLayoutParams.f(), canScrollHorizontally());
        int h03 = h0(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) divRecyclerViewLayoutParams).topMargin + ((ViewGroup.MarginLayoutParams) divRecyclerViewLayoutParams).bottomMargin + i5 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom, ((ViewGroup.MarginLayoutParams) divRecyclerViewLayoutParams).height, divRecyclerViewLayoutParams.e(), canScrollVertically());
        if (shouldMeasureChild(view, h02, h03, divRecyclerViewLayoutParams)) {
            view.measure(h02, h03);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        b0(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.t tVar) {
        super.onDetachedFromWindow(recyclerView, tVar);
        c0(recyclerView, tVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.x xVar) {
        d0(xVar);
        super.onLayoutCompleted(xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void removeAndRecycleAllViews(RecyclerView.t tVar) {
        e0(tVar);
        super.removeAndRecycleAllViews(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void removeView(View view) {
        super.removeView(view);
        f0(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void removeViewAt(int i4) {
        super.removeViewAt(i4);
        g0(i4);
    }

    public void superLayoutDecoratedWithMargins(View view, int i4, int i5, int i6, int i7) {
        super.layoutDecoratedWithMargins(view, i4, i5, i6, i7);
    }

    public /* synthetic */ void trackVisibilityAction(View view, boolean z4) {
        DivGalleryItemHelper.-CC.l(this, view, z4);
    }

    public int width() {
        return getWidth();
    }
}
