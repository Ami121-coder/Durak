package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.badlogic.gdx.net.HttpStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends RecyclerView.n implements RecyclerView.r {
    private static final int[] D = {R.attr.state_pressed};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.OnScrollListener C;
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7906b;

    /* renamed from: c, reason: collision with root package name */
    final StateListDrawable f7907c;

    /* renamed from: d, reason: collision with root package name */
    final Drawable f7908d;

    /* renamed from: e, reason: collision with root package name */
    private final int f7909e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7910f;

    /* renamed from: g, reason: collision with root package name */
    private final StateListDrawable f7911g;

    /* renamed from: h, reason: collision with root package name */
    private final Drawable f7912h;

    /* renamed from: i, reason: collision with root package name */
    private final int f7913i;

    /* renamed from: j, reason: collision with root package name */
    private final int f7914j;

    /* renamed from: k, reason: collision with root package name */
    int f7915k;

    /* renamed from: l, reason: collision with root package name */
    int f7916l;

    /* renamed from: m, reason: collision with root package name */
    float f7917m;

    /* renamed from: n, reason: collision with root package name */
    int f7918n;

    /* renamed from: o, reason: collision with root package name */
    int f7919o;

    /* renamed from: p, reason: collision with root package name */
    float f7920p;

    /* renamed from: s, reason: collision with root package name */
    private RecyclerView f7923s;

    /* renamed from: z, reason: collision with root package name */
    final ValueAnimator f7930z;

    /* renamed from: q, reason: collision with root package name */
    private int f7921q = 0;

    /* renamed from: r, reason: collision with root package name */
    private int f7922r = 0;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7924t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7925u = false;

    /* renamed from: v, reason: collision with root package name */
    private int f7926v = 0;

    /* renamed from: w, reason: collision with root package name */
    private int f7927w = 0;

    /* renamed from: x, reason: collision with root package name */
    private final int[] f7928x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    private final int[] f7929y = new int[2];

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.k(HttpStatus.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /* loaded from: classes.dex */
    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i4, int i5) {
            i.this.v(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* loaded from: classes.dex */
    private class c extends AnimatorListenerAdapter {
        private boolean a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                this.a = false;
                return;
            }
            if (((Float) i.this.f7930z.getAnimatedValue()).floatValue() == 0.0f) {
                i iVar = i.this;
                iVar.A = 0;
                iVar.s(0);
            } else {
                i iVar2 = i.this;
                iVar2.A = 2;
                iVar2.p();
            }
        }
    }

    /* loaded from: classes.dex */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            i.this.f7907c.setAlpha(floatValue);
            i.this.f7908d.setAlpha(floatValue);
            i.this.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i4, int i5, int i6) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f7930z = ofFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f7907c = stateListDrawable;
        this.f7908d = drawable;
        this.f7911g = stateListDrawable2;
        this.f7912h = drawable2;
        this.f7909e = Math.max(i4, stateListDrawable.getIntrinsicWidth());
        this.f7910f = Math.max(i4, drawable.getIntrinsicWidth());
        this.f7913i = Math.max(i4, stateListDrawable2.getIntrinsicWidth());
        this.f7914j = Math.max(i4, drawable2.getIntrinsicWidth());
        this.a = i5;
        this.f7906b = i6;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        d(recyclerView);
    }

    private void e() {
        this.f7923s.removeCallbacks(this.B);
    }

    private void f() {
        this.f7923s.removeItemDecoration(this);
        this.f7923s.removeOnItemTouchListener(this);
        this.f7923s.removeOnScrollListener(this.C);
        e();
    }

    private void g(Canvas canvas) {
        int i4 = this.f7922r;
        int i5 = this.f7913i;
        int i6 = this.f7919o;
        int i7 = this.f7918n;
        this.f7911g.setBounds(0, 0, i7, i5);
        this.f7912h.setBounds(0, 0, this.f7921q, this.f7914j);
        canvas.translate(0.0f, i4 - i5);
        this.f7912h.draw(canvas);
        canvas.translate(i6 - (i7 / 2), 0.0f);
        this.f7911g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    private void h(Canvas canvas) {
        int i4 = this.f7921q;
        int i5 = this.f7909e;
        int i6 = i4 - i5;
        int i7 = this.f7916l;
        int i8 = this.f7915k;
        int i9 = i7 - (i8 / 2);
        this.f7907c.setBounds(0, 0, i5, i8);
        this.f7908d.setBounds(0, 0, this.f7910f, this.f7922r);
        if (!m()) {
            canvas.translate(i6, 0.0f);
            this.f7908d.draw(canvas);
            canvas.translate(0.0f, i9);
            this.f7907c.draw(canvas);
            canvas.translate(-i6, -i9);
            return;
        }
        this.f7908d.draw(canvas);
        canvas.translate(this.f7909e, i9);
        canvas.scale(-1.0f, 1.0f);
        this.f7907c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f7909e, -i9);
    }

    private int[] i() {
        int[] iArr = this.f7929y;
        int i4 = this.f7906b;
        iArr[0] = i4;
        iArr[1] = this.f7921q - i4;
        return iArr;
    }

    private int[] j() {
        int[] iArr = this.f7928x;
        int i4 = this.f7906b;
        iArr[0] = i4;
        iArr[1] = this.f7922r - i4;
        return iArr;
    }

    private void l(float f4) {
        int[] i4 = i();
        float max = Math.max(i4[0], Math.min(i4[1], f4));
        if (Math.abs(this.f7919o - max) < 2.0f) {
            return;
        }
        int r4 = r(this.f7920p, max, i4, this.f7923s.computeHorizontalScrollRange(), this.f7923s.computeHorizontalScrollOffset(), this.f7921q);
        if (r4 != 0) {
            this.f7923s.scrollBy(r4, 0);
        }
        this.f7920p = max;
    }

    private boolean m() {
        return x0.A(this.f7923s) == 1;
    }

    private void q(int i4) {
        e();
        this.f7923s.postDelayed(this.B, i4);
    }

    private int r(float f4, float f5, int[] iArr, int i4, int i5, int i6) {
        int i7 = iArr[1] - iArr[0];
        if (i7 == 0) {
            return 0;
        }
        int i8 = i4 - i6;
        int i9 = (int) (((f5 - f4) / i7) * i8);
        int i10 = i5 + i9;
        if (i10 >= i8 || i10 < 0) {
            return 0;
        }
        return i9;
    }

    private void t() {
        this.f7923s.addItemDecoration(this);
        this.f7923s.addOnItemTouchListener(this);
        this.f7923s.addOnScrollListener(this.C);
    }

    private void w(float f4) {
        int[] j2 = j();
        float max = Math.max(j2[0], Math.min(j2[1], f4));
        if (Math.abs(this.f7916l - max) < 2.0f) {
            return;
        }
        int r4 = r(this.f7917m, max, j2, this.f7923s.computeVerticalScrollRange(), this.f7923s.computeVerticalScrollOffset(), this.f7922r);
        if (r4 != 0) {
            this.f7923s.scrollBy(0, r4);
        }
        this.f7917m = max;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f7926v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean o2 = o(motionEvent.getX(), motionEvent.getY());
            boolean n4 = n(motionEvent.getX(), motionEvent.getY());
            if (o2 || n4) {
                if (n4) {
                    this.f7927w = 1;
                    this.f7920p = (int) motionEvent.getX();
                } else if (o2) {
                    this.f7927w = 2;
                    this.f7917m = (int) motionEvent.getY();
                }
                s(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f7926v == 2) {
            this.f7917m = 0.0f;
            this.f7920p = 0.0f;
            s(1);
            this.f7927w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f7926v == 2) {
            u();
            if (this.f7927w == 1) {
                l(motionEvent.getX());
            }
            if (this.f7927w == 2) {
                w(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i4 = this.f7926v;
        if (i4 == 1) {
            boolean o2 = o(motionEvent.getX(), motionEvent.getY());
            boolean n4 = n(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!o2 && !n4) {
                return false;
            }
            if (n4) {
                this.f7927w = 1;
                this.f7920p = (int) motionEvent.getX();
            } else if (o2) {
                this.f7927w = 2;
                this.f7917m = (int) motionEvent.getY();
            }
            s(2);
        } else if (i4 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void c(boolean z4) {
    }

    public void d(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f7923s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            f();
        }
        this.f7923s = recyclerView;
        if (recyclerView != null) {
            t();
        }
    }

    void k(int i4) {
        int i5 = this.A;
        if (i5 == 1) {
            this.f7930z.cancel();
        } else if (i5 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f7930z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f7930z.setDuration(i4);
        this.f7930z.start();
    }

    boolean n(float f4, float f5) {
        if (f5 >= this.f7922r - this.f7913i) {
            int i4 = this.f7919o;
            int i5 = this.f7918n;
            if (f4 >= i4 - (i5 / 2) && f4 <= i4 + (i5 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean o(float f4, float f5) {
        if (!m() ? f4 >= this.f7921q - this.f7909e : f4 <= this.f7909e) {
            int i4 = this.f7916l;
            int i5 = this.f7915k;
            if (f5 >= i4 - (i5 / 2) && f5 <= i4 + (i5 / 2)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        if (this.f7921q != this.f7923s.getWidth() || this.f7922r != this.f7923s.getHeight()) {
            this.f7921q = this.f7923s.getWidth();
            this.f7922r = this.f7923s.getHeight();
            s(0);
        } else if (this.A != 0) {
            if (this.f7924t) {
                h(canvas);
            }
            if (this.f7925u) {
                g(canvas);
            }
        }
    }

    void p() {
        this.f7923s.invalidate();
    }

    void s(int i4) {
        if (i4 == 2 && this.f7926v != 2) {
            this.f7907c.setState(D);
            e();
        }
        if (i4 == 0) {
            p();
        } else {
            u();
        }
        if (this.f7926v == 2 && i4 != 2) {
            this.f7907c.setState(E);
            q(1200);
        } else if (i4 == 1) {
            q(1500);
        }
        this.f7926v = i4;
    }

    public void u() {
        int i4 = this.A;
        if (i4 != 0) {
            if (i4 != 3) {
                return;
            } else {
                this.f7930z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f7930z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f7930z.setDuration(500L);
        this.f7930z.setStartDelay(0L);
        this.f7930z.start();
    }

    void v(int i4, int i5) {
        int computeVerticalScrollRange = this.f7923s.computeVerticalScrollRange();
        int i6 = this.f7922r;
        this.f7924t = computeVerticalScrollRange - i6 > 0 && i6 >= this.a;
        int computeHorizontalScrollRange = this.f7923s.computeHorizontalScrollRange();
        int i7 = this.f7921q;
        boolean z4 = computeHorizontalScrollRange - i7 > 0 && i7 >= this.a;
        this.f7925u = z4;
        boolean z5 = this.f7924t;
        if (!z5 && !z4) {
            if (this.f7926v != 0) {
                s(0);
                return;
            }
            return;
        }
        if (z5) {
            float f4 = i6;
            this.f7916l = (int) ((f4 * (i5 + (f4 / 2.0f))) / computeVerticalScrollRange);
            this.f7915k = Math.min(i6, (i6 * i6) / computeVerticalScrollRange);
        }
        if (this.f7925u) {
            float f5 = i7;
            this.f7919o = (int) ((f5 * (i4 + (f5 / 2.0f))) / computeHorizontalScrollRange);
            this.f7918n = Math.min(i7, (i7 * i7) / computeHorizontalScrollRange);
        }
        int i8 = this.f7926v;
        if (i8 == 0 || i8 == 1) {
            s(1);
        }
    }
}
