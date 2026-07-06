package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import e0.w;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: q, reason: collision with root package name */
    boolean f7664q;

    /* renamed from: r, reason: collision with root package name */
    int f7665r;

    /* renamed from: s, reason: collision with root package name */
    int[] f7666s;

    /* renamed from: t, reason: collision with root package name */
    View[] f7667t;

    /* renamed from: u, reason: collision with root package name */
    final SparseIntArray f7668u;

    /* renamed from: v, reason: collision with root package name */
    final SparseIntArray f7669v;

    /* renamed from: w, reason: collision with root package name */
    b f7670w;

    /* renamed from: x, reason: collision with root package name */
    final Rect f7671x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f7672y;

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: e, reason: collision with root package name */
        int f7673e;

        /* renamed from: f, reason: collision with root package name */
        int f7674f;

        public LayoutParams(int i4, int i5) {
            super(i4, i5);
            this.f7673e = -1;
            this.f7674f = 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7673e = -1;
            this.f7674f = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7673e = -1;
            this.f7674f = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7673e = -1;
            this.f7674f = 0;
        }

        public int e() {
            return this.f7673e;
        }

        public int f() {
            return this.f7674f;
        }
    }

    /* loaded from: classes.dex */
    public static final class a extends b {
        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int e(int i4, int i5) {
            return i4 % i5;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int f(int i4) {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        final SparseIntArray a = new SparseIntArray();

        /* renamed from: b, reason: collision with root package name */
        final SparseIntArray f7675b = new SparseIntArray();

        /* renamed from: c, reason: collision with root package name */
        private boolean f7676c = false;

        /* renamed from: d, reason: collision with root package name */
        private boolean f7677d = false;

        static int a(SparseIntArray sparseIntArray, int i4) {
            int size = sparseIntArray.size() - 1;
            int i5 = 0;
            while (i5 <= size) {
                int i6 = (i5 + size) >>> 1;
                if (sparseIntArray.keyAt(i6) < i4) {
                    i5 = i6 + 1;
                } else {
                    size = i6 - 1;
                }
            }
            int i7 = i5 - 1;
            if (i7 < 0 || i7 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i7);
        }

        int b(int i4, int i5) {
            if (!this.f7677d) {
                return d(i4, i5);
            }
            int i6 = this.f7675b.get(i4, -1);
            if (i6 != -1) {
                return i6;
            }
            int d3 = d(i4, i5);
            this.f7675b.put(i4, d3);
            return d3;
        }

        int c(int i4, int i5) {
            if (!this.f7676c) {
                return e(i4, i5);
            }
            int i6 = this.a.get(i4, -1);
            if (i6 != -1) {
                return i6;
            }
            int e4 = e(i4, i5);
            this.a.put(i4, e4);
            return e4;
        }

        public int d(int i4, int i5) {
            int i6;
            int i7;
            int i8;
            int a;
            if (!this.f7677d || (a = a(this.f7675b, i4)) == -1) {
                i6 = 0;
                i7 = 0;
                i8 = 0;
            } else {
                i6 = this.f7675b.get(a);
                i7 = a + 1;
                i8 = c(a, i5) + f(a);
                if (i8 == i5) {
                    i6++;
                    i8 = 0;
                }
            }
            int f4 = f(i4);
            while (i7 < i4) {
                int f5 = f(i7);
                i8 += f5;
                if (i8 == i5) {
                    i6++;
                    i8 = 0;
                } else if (i8 > i5) {
                    i6++;
                    i8 = f5;
                }
                i7++;
            }
            return i8 + f4 > i5 ? i6 + 1 : i6;
        }

        public abstract int e(int i4, int i5);

        public abstract int f(int i4);

        public void g() {
            this.f7675b.clear();
        }

        public void h() {
            this.a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        super(context, attributeSet, i4, i5);
        this.f7664q = false;
        this.f7665r = -1;
        this.f7668u = new SparseIntArray();
        this.f7669v = new SparseIntArray();
        this.f7670w = new a();
        this.f7671x = new Rect();
        setSpanCount(RecyclerView.o.getProperties(context, attributeSet, i4, i5).f7740b);
    }

    private void a0(RecyclerView.t tVar, RecyclerView.x xVar, int i4, boolean z4) {
        int i5;
        int i6;
        int i7;
        int i8 = 0;
        if (z4) {
            i7 = 1;
            i6 = i4;
            i5 = 0;
        } else {
            i5 = i4 - 1;
            i6 = -1;
            i7 = -1;
        }
        while (i5 != i6) {
            View view = this.f7667t[i5];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int m02 = m0(tVar, xVar, getPosition(view));
            layoutParams.f7674f = m02;
            layoutParams.f7673e = i8;
            i8 += m02;
            i5 += i7;
        }
    }

    private void b0() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i4).getLayoutParams();
            int a3 = layoutParams.a();
            this.f7668u.put(a3, layoutParams.f());
            this.f7669v.put(a3, layoutParams.e());
        }
    }

    private void c0(int i4) {
        this.f7666s = d0(this.f7666s, this.f7665r, i4);
    }

    static int[] d0(int[] iArr, int i4, int i5) {
        int i6;
        if (iArr == null || iArr.length != i4 + 1 || iArr[iArr.length - 1] != i5) {
            iArr = new int[i4 + 1];
        }
        int i7 = 0;
        iArr[0] = 0;
        int i8 = i5 / i4;
        int i9 = i5 % i4;
        int i10 = 0;
        for (int i11 = 1; i11 <= i4; i11++) {
            i7 += i9;
            if (i7 <= 0 || i4 - i7 >= i9) {
                i6 = i8;
            } else {
                i6 = i8 + 1;
                i7 -= i4;
            }
            i10 += i6;
            iArr[i11] = i10;
        }
        return iArr;
    }

    private void e0() {
        this.f7668u.clear();
        this.f7669v.clear();
    }

    private int f0(RecyclerView.x xVar) {
        if (getChildCount() != 0 && xVar.b() != 0) {
            n();
            boolean H = H();
            View s4 = s(!H, true);
            View r4 = r(!H, true);
            if (s4 != null && r4 != null) {
                int b2 = this.f7670w.b(getPosition(s4), this.f7665r);
                int b5 = this.f7670w.b(getPosition(r4), this.f7665r);
                int max = this.f7682f ? Math.max(0, ((this.f7670w.b(xVar.b() - 1, this.f7665r) + 1) - Math.max(b2, b5)) - 1) : Math.max(0, Math.min(b2, b5));
                if (H) {
                    return Math.round((max * (Math.abs(this.f7679c.d(r4) - this.f7679c.g(s4)) / ((this.f7670w.b(getPosition(r4), this.f7665r) - this.f7670w.b(getPosition(s4), this.f7665r)) + 1))) + (this.f7679c.n() - this.f7679c.g(s4)));
                }
                return max;
            }
        }
        return 0;
    }

    private int g0(RecyclerView.x xVar) {
        if (getChildCount() != 0 && xVar.b() != 0) {
            n();
            View s4 = s(!H(), true);
            View r4 = r(!H(), true);
            if (s4 != null && r4 != null) {
                if (!H()) {
                    return this.f7670w.b(xVar.b() - 1, this.f7665r) + 1;
                }
                int d3 = this.f7679c.d(r4) - this.f7679c.g(s4);
                int b2 = this.f7670w.b(getPosition(s4), this.f7665r);
                return (int) ((d3 / ((this.f7670w.b(getPosition(r4), this.f7665r) - b2) + 1)) * (this.f7670w.b(xVar.b() - 1, this.f7665r) + 1));
            }
        }
        return 0;
    }

    private void h0(RecyclerView.t tVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i4) {
        boolean z4 = i4 == 1;
        int l02 = l0(tVar, xVar, aVar.f7696b);
        if (z4) {
            while (l02 > 0) {
                int i5 = aVar.f7696b;
                if (i5 <= 0) {
                    return;
                }
                int i6 = i5 - 1;
                aVar.f7696b = i6;
                l02 = l0(tVar, xVar, i6);
            }
            return;
        }
        int b2 = xVar.b() - 1;
        int i7 = aVar.f7696b;
        while (i7 < b2) {
            int i8 = i7 + 1;
            int l03 = l0(tVar, xVar, i8);
            if (l03 <= l02) {
                break;
            }
            i7 = i8;
            l02 = l03;
        }
        aVar.f7696b = i7;
    }

    private void i0() {
        View[] viewArr = this.f7667t;
        if (viewArr == null || viewArr.length != this.f7665r) {
            this.f7667t = new View[this.f7665r];
        }
    }

    private int k0(RecyclerView.t tVar, RecyclerView.x xVar, int i4) {
        if (!xVar.e()) {
            return this.f7670w.b(i4, this.f7665r);
        }
        int f4 = tVar.f(i4);
        if (f4 != -1) {
            return this.f7670w.b(f4, this.f7665r);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i4);
        return 0;
    }

    private int l0(RecyclerView.t tVar, RecyclerView.x xVar, int i4) {
        if (!xVar.e()) {
            return this.f7670w.c(i4, this.f7665r);
        }
        int i5 = this.f7669v.get(i4, -1);
        if (i5 != -1) {
            return i5;
        }
        int f4 = tVar.f(i4);
        if (f4 != -1) {
            return this.f7670w.c(f4, this.f7665r);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 0;
    }

    private int m0(RecyclerView.t tVar, RecyclerView.x xVar, int i4) {
        if (!xVar.e()) {
            return this.f7670w.f(i4);
        }
        int i5 = this.f7668u.get(i4, -1);
        if (i5 != -1) {
            return i5;
        }
        int f4 = tVar.f(i4);
        if (f4 != -1) {
            return this.f7670w.f(f4);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 1;
    }

    private void n0(float f4, int i4) {
        c0(Math.max(Math.round(f4 * this.f7665r), i4));
    }

    private void o0(View view, int i4, boolean z4) {
        int i5;
        int i6;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f7719b;
        int i7 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i8 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int j02 = j0(layoutParams.f7673e, layoutParams.f7674f);
        if (this.a == 1) {
            i6 = RecyclerView.o.getChildMeasureSpec(j02, i4, i8, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            i5 = RecyclerView.o.getChildMeasureSpec(this.f7679c.o(), getHeightMode(), i7, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int childMeasureSpec = RecyclerView.o.getChildMeasureSpec(j02, i4, i7, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(this.f7679c.o(), getWidthMode(), i8, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            i5 = childMeasureSpec;
            i6 = childMeasureSpec2;
        }
        p0(view, i6, i5, z4);
    }

    private void p0(View view, int i4, int i5, boolean z4) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z4 ? shouldReMeasureChild(view, i4, i5, layoutParams) : shouldMeasureChild(view, i4, i5, layoutParams)) {
            view.measure(i4, i5);
        }
    }

    private void q0() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        c0(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View B(RecyclerView.t tVar, RecyclerView.x xVar, boolean z4, boolean z5) {
        int i4;
        int i5;
        int childCount = getChildCount();
        int i6 = 1;
        if (z5) {
            i5 = getChildCount() - 1;
            i4 = -1;
            i6 = -1;
        } else {
            i4 = childCount;
            i5 = 0;
        }
        int b2 = xVar.b();
        n();
        int n4 = this.f7679c.n();
        int i7 = this.f7679c.i();
        View view = null;
        View view2 = null;
        while (i5 != i4) {
            View childAt = getChildAt(i5);
            int position = getPosition(childAt);
            if (position >= 0 && position < b2 && l0(tVar, xVar, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f7679c.g(childAt) < i7 && this.f7679c.d(childAt) >= n4) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i5 += i6;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
    
        r21.f7700b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void I(androidx.recyclerview.widget.RecyclerView.t r18, androidx.recyclerview.widget.RecyclerView.x r19, androidx.recyclerview.widget.LinearLayoutManager.c r20, androidx.recyclerview.widget.LinearLayoutManager.b r21) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.I(androidx.recyclerview.widget.RecyclerView$t, androidx.recyclerview.widget.RecyclerView$x, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void K(RecyclerView.t tVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i4) {
        super.K(tVar, xVar, aVar, i4);
        q0();
        if (xVar.b() > 0 && !xVar.e()) {
            h0(tVar, xVar, aVar, i4);
        }
        i0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void R(boolean z4) {
        if (z4) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.R(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return this.f7672y ? f0(xVar) : super.computeHorizontalScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return this.f7672y ? g0(xVar) : super.computeHorizontalScrollRange(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return this.f7672y ? f0(xVar) : super.computeVerticalScrollOffset(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return this.f7672y ? g0(xVar) : super.computeVerticalScrollRange(xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.a == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getColumnCountForAccessibility(RecyclerView.t tVar, RecyclerView.x xVar) {
        if (this.a == 1) {
            return this.f7665r;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return k0(tVar, xVar, xVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getRowCountForAccessibility(RecyclerView.t tVar, RecyclerView.x xVar) {
        if (this.a == 0) {
            return this.f7665r;
        }
        if (xVar.b() < 1) {
            return 0;
        }
        return k0(tVar, xVar, xVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void h(RecyclerView.x xVar, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int i4 = this.f7665r;
        for (int i5 = 0; i5 < this.f7665r && cVar.c(xVar) && i4 > 0; i5++) {
            int i6 = cVar.f7705d;
            cVar2.a(i6, Math.max(0, cVar.f7708g));
            i4 -= this.f7670w.f(i6);
            cVar.f7705d += cVar.f7706e;
        }
    }

    int j0(int i4, int i5) {
        if (this.a != 1 || !isLayoutRTL()) {
            int[] iArr = this.f7666s;
            return iArr[i5 + i4] - iArr[i4];
        }
        int[] iArr2 = this.f7666s;
        int i6 = this.f7665r;
        return iArr2[i6 - i4] - iArr2[(i6 - i4) - i5];
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d1, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f1, code lost:
    
        if (r13 == (r2 > r7)) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.t r26, androidx.recyclerview.widget.RecyclerView.x r27) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$t, androidx.recyclerview.widget.RecyclerView$x):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityNodeInfo(RecyclerView.t tVar, RecyclerView.x xVar, e0.w wVar) {
        super.onInitializeAccessibilityNodeInfo(tVar, xVar, wVar);
        wVar.m0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.t tVar, RecyclerView.x xVar, View view, e0.w wVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, wVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int k02 = k0(tVar, xVar, layoutParams2.a());
        if (this.a == 0) {
            wVar.p0(w.f.a(layoutParams2.e(), layoutParams2.f(), k02, 1, false, false));
        } else {
            wVar.p0(w.f.a(k02, 1, layoutParams2.e(), layoutParams2.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsAdded(RecyclerView recyclerView, int i4, int i5) {
        this.f7670w.h();
        this.f7670w.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f7670w.h();
        this.f7670w.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsMoved(RecyclerView recyclerView, int i4, int i5, int i6) {
        this.f7670w.h();
        this.f7670w.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsRemoved(RecyclerView recyclerView, int i4, int i5) {
        this.f7670w.h();
        this.f7670w.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsUpdated(RecyclerView recyclerView, int i4, int i5, Object obj) {
        this.f7670w.h();
        this.f7670w.g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutChildren(RecyclerView.t tVar, RecyclerView.x xVar) {
        if (xVar.e()) {
            b0();
        }
        super.onLayoutChildren(tVar, xVar);
        e0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.f7664q = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int scrollHorizontallyBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        q0();
        i0();
        return super.scrollHorizontallyBy(i4, tVar, xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int scrollVerticallyBy(int i4, RecyclerView.t tVar, RecyclerView.x xVar) {
        q0();
        i0();
        return super.scrollVerticallyBy(i4, tVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void setMeasuredDimension(Rect rect, int i4, int i5) {
        int chooseSize;
        int chooseSize2;
        if (this.f7666s == null) {
            super.setMeasuredDimension(rect, i4, i5);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.a == 1) {
            chooseSize2 = RecyclerView.o.chooseSize(i5, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f7666s;
            chooseSize = RecyclerView.o.chooseSize(i4, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            chooseSize = RecyclerView.o.chooseSize(i4, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f7666s;
            chooseSize2 = RecyclerView.o.chooseSize(i5, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    public void setSpanCount(int i4) {
        if (i4 == this.f7665r) {
            return;
        }
        this.f7664q = true;
        if (i4 >= 1) {
            this.f7665r = i4;
            this.f7670w.h();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i4);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean supportsPredictiveItemAnimations() {
        return this.f7688l == null && !this.f7664q;
    }
}
