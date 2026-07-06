package androidx.transition;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.x0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h extends ViewGroup implements e {

    /* renamed from: b, reason: collision with root package name */
    ViewGroup f8215b;

    /* renamed from: c, reason: collision with root package name */
    View f8216c;

    /* renamed from: d, reason: collision with root package name */
    final View f8217d;

    /* renamed from: e, reason: collision with root package name */
    int f8218e;

    /* renamed from: f, reason: collision with root package name */
    private Matrix f8219f;

    /* renamed from: g, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f8220g;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            x0.Z(h.this);
            h hVar = h.this;
            ViewGroup viewGroup = hVar.f8215b;
            if (viewGroup == null || (view = hVar.f8216c) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            x0.Z(h.this.f8215b);
            h hVar2 = h.this;
            hVar2.f8215b = null;
            hVar2.f8216c = null;
            return true;
        }
    }

    h(View view) {
        super(view.getContext());
        this.f8220g = new a();
        this.f8217d = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h b(View view, ViewGroup viewGroup, Matrix matrix) {
        int i4;
        f fVar;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        f b2 = f.b(viewGroup);
        h e4 = e(view);
        if (e4 == null || (fVar = (f) e4.getParent()) == b2) {
            i4 = 0;
        } else {
            i4 = e4.f8218e;
            fVar.removeView(e4);
            e4 = null;
        }
        if (e4 == null) {
            if (matrix == null) {
                matrix = new Matrix();
                c(view, viewGroup, matrix);
            }
            e4 = new h(view);
            e4.h(matrix);
            if (b2 == null) {
                b2 = new f(viewGroup);
            } else {
                b2.g();
            }
            d(viewGroup, b2);
            d(viewGroup, e4);
            b2.a(e4);
            e4.f8218e = i4;
        } else if (matrix != null) {
            e4.h(matrix);
        }
        e4.f8218e++;
        return e4;
    }

    static void c(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        b0.j(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        b0.k(viewGroup, matrix);
    }

    static void d(View view, View view2) {
        b0.g(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    static h e(View view) {
        return (h) view.getTag(n3.e.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(View view) {
        h e4 = e(view);
        if (e4 != null) {
            int i4 = e4.f8218e - 1;
            e4.f8218e = i4;
            if (i4 <= 0) {
                ((f) e4.getParent()).removeView(e4);
            }
        }
    }

    static void g(View view, h hVar) {
        view.setTag(n3.e.a, hVar);
    }

    @Override // androidx.transition.e
    public void a(ViewGroup viewGroup, View view) {
        this.f8215b = viewGroup;
        this.f8216c = view;
    }

    void h(Matrix matrix) {
        this.f8219f = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g(this.f8217d, this);
        this.f8217d.getViewTreeObserver().addOnPreDrawListener(this.f8220g);
        b0.i(this.f8217d, 4);
        if (this.f8217d.getParent() != null) {
            ((View) this.f8217d.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f8217d.getViewTreeObserver().removeOnPreDrawListener(this.f8220g);
        b0.i(this.f8217d, 0);
        g(this.f8217d, null);
        if (this.f8217d.getParent() != null) {
            ((View) this.f8217d.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b.a(canvas, true);
        canvas.setMatrix(this.f8219f);
        b0.i(this.f8217d, 0);
        this.f8217d.invalidate();
        b0.i(this.f8217d, 4);
        drawChild(canvas, this.f8217d, getDrawingTime());
        b.a(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
    }

    @Override // android.view.View, androidx.transition.e
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        if (e(this.f8217d) == this) {
            b0.i(this.f8217d, i4 == 0 ? 4 : 0);
        }
    }
}
