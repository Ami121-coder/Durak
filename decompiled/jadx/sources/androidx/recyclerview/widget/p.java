package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class p {
    protected final RecyclerView.o a;

    /* renamed from: b, reason: collision with root package name */
    private int f7954b;

    /* renamed from: c, reason: collision with root package name */
    final Rect f7955c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends p {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.p
        public int d(View view) {
            return this.a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int e(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int f(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int g(View view) {
            return this.a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int h() {
            return this.a.getWidth();
        }

        @Override // androidx.recyclerview.widget.p
        public int i() {
            return this.a.getWidth() - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.p
        public int j() {
            return this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.p
        public int l() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.p
        public int m() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.p
        public int n() {
            return this.a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.p
        public int o() {
            return (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.p
        public int q(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f7955c);
            return this.f7955c.right;
        }

        @Override // androidx.recyclerview.widget.p
        public int r(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f7955c);
            return this.f7955c.left;
        }

        @Override // androidx.recyclerview.widget.p
        public void s(int i4) {
            this.a.offsetChildrenHorizontal(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends p {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.p
        public int d(View view) {
            return this.a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int e(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int f(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int g(View view) {
            return this.a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int h() {
            return this.a.getHeight();
        }

        @Override // androidx.recyclerview.widget.p
        public int i() {
            return this.a.getHeight() - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.p
        public int j() {
            return this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.p
        public int l() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.p
        public int m() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.p
        public int n() {
            return this.a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.p
        public int o() {
            return (this.a.getHeight() - this.a.getPaddingTop()) - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.p
        public int q(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f7955c);
            return this.f7955c.bottom;
        }

        @Override // androidx.recyclerview.widget.p
        public int r(View view) {
            this.a.getTransformedBoundingBox(view, true, this.f7955c);
            return this.f7955c.top;
        }

        @Override // androidx.recyclerview.widget.p
        public void s(int i4) {
            this.a.offsetChildrenVertical(i4);
        }
    }

    private p(RecyclerView.o oVar) {
        this.f7954b = RecyclerView.UNDEFINED_DURATION;
        this.f7955c = new Rect();
        this.a = oVar;
    }

    /* synthetic */ p(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }

    public static p a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static p b(RecyclerView.o oVar, int i4) {
        if (i4 == 0) {
            return a(oVar);
        }
        if (i4 == 1) {
            return c(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static p c(RecyclerView.o oVar) {
        return new b(oVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public RecyclerView.o k() {
        return this.a;
    }

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public int p() {
        if (Integer.MIN_VALUE == this.f7954b) {
            return 0;
        }
        return o() - this.f7954b;
    }

    public abstract int q(View view);

    public abstract int r(View view);

    public abstract void s(int i4);

    public void t() {
        this.f7954b = o();
    }
}
