package k0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.x0;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.Arrays;

/* loaded from: classes.dex */
public class c {

    /* renamed from: w, reason: collision with root package name */
    private static final Interpolator f12548w = new a();
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private int f12549b;

    /* renamed from: d, reason: collision with root package name */
    private float[] f12551d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f12552e;

    /* renamed from: f, reason: collision with root package name */
    private float[] f12553f;

    /* renamed from: g, reason: collision with root package name */
    private float[] f12554g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f12555h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f12556i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f12557j;

    /* renamed from: k, reason: collision with root package name */
    private int f12558k;

    /* renamed from: l, reason: collision with root package name */
    private VelocityTracker f12559l;

    /* renamed from: m, reason: collision with root package name */
    private float f12560m;

    /* renamed from: n, reason: collision with root package name */
    private float f12561n;

    /* renamed from: o, reason: collision with root package name */
    private int f12562o;

    /* renamed from: p, reason: collision with root package name */
    private int f12563p;

    /* renamed from: q, reason: collision with root package name */
    private OverScroller f12564q;

    /* renamed from: r, reason: collision with root package name */
    private final AbstractC0109c f12565r;

    /* renamed from: s, reason: collision with root package name */
    private View f12566s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f12567t;

    /* renamed from: u, reason: collision with root package name */
    private final ViewGroup f12568u;

    /* renamed from: c, reason: collision with root package name */
    private int f12550c = -1;

    /* renamed from: v, reason: collision with root package name */
    private final Runnable f12569v = new b();

    /* loaded from: classes.dex */
    static class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f4) {
            float f5 = f4 - 1.0f;
            return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.J(0);
        }
    }

    /* renamed from: k0.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0109c {
        public int clampViewPositionHorizontal(View view, int i4, int i5) {
            return 0;
        }

        public int clampViewPositionVertical(View view, int i4, int i5) {
            return 0;
        }

        public int getOrderedChildIndex(int i4) {
            return i4;
        }

        public int getViewHorizontalDragRange(View view) {
            return 0;
        }

        public int getViewVerticalDragRange(View view) {
            return 0;
        }

        public void onEdgeDragStarted(int i4, int i5) {
        }

        public boolean onEdgeLock(int i4) {
            return false;
        }

        public void onEdgeTouched(int i4, int i5) {
        }

        public void onViewCaptured(View view, int i4) {
        }

        public void onViewDragStateChanged(int i4) {
        }

        public void onViewPositionChanged(View view, int i4, int i5, int i6, int i7) {
        }

        public void onViewReleased(View view, float f4, float f5) {
        }

        public abstract boolean tryCaptureView(View view, int i4);
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0109c abstractC0109c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0109c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f12568u = viewGroup;
        this.f12565r = abstractC0109c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f12562o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f12549b = viewConfiguration.getScaledTouchSlop();
        this.f12560m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f12561n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f12564q = new OverScroller(context, f12548w);
    }

    private boolean C(int i4) {
        if (B(i4)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i4 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void F() {
        this.f12559l.computeCurrentVelocity(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, this.f12560m);
        p(g(this.f12559l.getXVelocity(this.f12550c), this.f12561n, this.f12560m), g(this.f12559l.getYVelocity(this.f12550c), this.f12561n, this.f12560m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [k0.c$c] */
    private void G(float f4, float f5, int i4) {
        boolean c2 = c(f4, f5, i4, 1);
        boolean z4 = c2;
        if (c(f5, f4, i4, 4)) {
            z4 = (c2 ? 1 : 0) | 4;
        }
        boolean z5 = z4;
        if (c(f4, f5, i4, 2)) {
            z5 = (z4 ? 1 : 0) | 2;
        }
        ?? r0 = z5;
        if (c(f5, f4, i4, 8)) {
            r0 = (z5 ? 1 : 0) | 8;
        }
        if (r0 != 0) {
            int[] iArr = this.f12556i;
            iArr[i4] = iArr[i4] | r0;
            this.f12565r.onEdgeDragStarted(r0, i4);
        }
    }

    private void H(float f4, float f5, int i4) {
        s(i4);
        float[] fArr = this.f12551d;
        this.f12553f[i4] = f4;
        fArr[i4] = f4;
        float[] fArr2 = this.f12552e;
        this.f12554g[i4] = f5;
        fArr2[i4] = f5;
        this.f12555h[i4] = x((int) f4, (int) f5);
        this.f12558k |= 1 << i4;
    }

    private void I(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i4 = 0; i4 < pointerCount; i4++) {
            int pointerId = motionEvent.getPointerId(i4);
            if (C(pointerId)) {
                float x4 = motionEvent.getX(i4);
                float y4 = motionEvent.getY(i4);
                this.f12553f[pointerId] = x4;
                this.f12554g[pointerId] = y4;
            }
        }
    }

    private boolean c(float f4, float f5, int i4, int i5) {
        float abs = Math.abs(f4);
        float abs2 = Math.abs(f5);
        if ((this.f12555h[i4] & i5) != i5 || (this.f12563p & i5) == 0 || (this.f12557j[i4] & i5) == i5 || (this.f12556i[i4] & i5) == i5) {
            return false;
        }
        int i6 = this.f12549b;
        if (abs <= i6 && abs2 <= i6) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f12565r.onEdgeLock(i5)) {
            return (this.f12556i[i4] & i5) == 0 && abs > ((float) this.f12549b);
        }
        int[] iArr = this.f12557j;
        iArr[i4] = iArr[i4] | i5;
        return false;
    }

    private boolean f(View view, float f4, float f5) {
        if (view == null) {
            return false;
        }
        boolean z4 = this.f12565r.getViewHorizontalDragRange(view) > 0;
        boolean z5 = this.f12565r.getViewVerticalDragRange(view) > 0;
        if (!z4 || !z5) {
            return z4 ? Math.abs(f4) > ((float) this.f12549b) : z5 && Math.abs(f5) > ((float) this.f12549b);
        }
        float f6 = (f4 * f4) + (f5 * f5);
        int i4 = this.f12549b;
        return f6 > ((float) (i4 * i4));
    }

    private float g(float f4, float f5, float f6) {
        float abs = Math.abs(f4);
        if (abs < f5) {
            return 0.0f;
        }
        return abs > f6 ? f4 > 0.0f ? f6 : -f6 : f4;
    }

    private int h(int i4, int i5, int i6) {
        int abs = Math.abs(i4);
        if (abs < i5) {
            return 0;
        }
        return abs > i6 ? i4 > 0 ? i6 : -i6 : i4;
    }

    private void i() {
        float[] fArr = this.f12551d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f12552e, 0.0f);
        Arrays.fill(this.f12553f, 0.0f);
        Arrays.fill(this.f12554g, 0.0f);
        Arrays.fill(this.f12555h, 0);
        Arrays.fill(this.f12556i, 0);
        Arrays.fill(this.f12557j, 0);
        this.f12558k = 0;
    }

    private void j(int i4) {
        if (this.f12551d == null || !B(i4)) {
            return;
        }
        this.f12551d[i4] = 0.0f;
        this.f12552e[i4] = 0.0f;
        this.f12553f[i4] = 0.0f;
        this.f12554g[i4] = 0.0f;
        this.f12555h[i4] = 0;
        this.f12556i[i4] = 0;
        this.f12557j[i4] = 0;
        this.f12558k = (~(1 << i4)) & this.f12558k;
    }

    private int k(int i4, int i5, int i6) {
        if (i4 == 0) {
            return 0;
        }
        int width = this.f12568u.getWidth();
        float f4 = width / 2;
        float q4 = f4 + (q(Math.min(1.0f, Math.abs(i4) / width)) * f4);
        int abs = Math.abs(i5);
        return Math.min(abs > 0 ? Math.round(Math.abs(q4 / abs) * 1000.0f) * 4 : (int) (((Math.abs(i4) / i6) + 1.0f) * 256.0f), 600);
    }

    private int l(View view, int i4, int i5, int i6, int i7) {
        float f4;
        float f5;
        float f6;
        float f7;
        int h4 = h(i6, (int) this.f12561n, (int) this.f12560m);
        int h5 = h(i7, (int) this.f12561n, (int) this.f12560m);
        int abs = Math.abs(i4);
        int abs2 = Math.abs(i5);
        int abs3 = Math.abs(h4);
        int abs4 = Math.abs(h5);
        int i8 = abs3 + abs4;
        int i9 = abs + abs2;
        if (h4 != 0) {
            f4 = abs3;
            f5 = i8;
        } else {
            f4 = abs;
            f5 = i9;
        }
        float f8 = f4 / f5;
        if (h5 != 0) {
            f6 = abs4;
            f7 = i8;
        } else {
            f6 = abs2;
            f7 = i9;
        }
        return (int) ((k(i4, h4, this.f12565r.getViewHorizontalDragRange(view)) * f8) + (k(i5, h5, this.f12565r.getViewVerticalDragRange(view)) * (f6 / f7)));
    }

    public static c n(ViewGroup viewGroup, float f4, AbstractC0109c abstractC0109c) {
        c o2 = o(viewGroup, abstractC0109c);
        o2.f12549b = (int) (o2.f12549b * (1.0f / f4));
        return o2;
    }

    public static c o(ViewGroup viewGroup, AbstractC0109c abstractC0109c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0109c);
    }

    private void p(float f4, float f5) {
        this.f12567t = true;
        this.f12565r.onViewReleased(this.f12566s, f4, f5);
        this.f12567t = false;
        if (this.a == 1) {
            J(0);
        }
    }

    private float q(float f4) {
        return (float) Math.sin((f4 - 0.5f) * 0.47123894f);
    }

    private void r(int i4, int i5, int i6, int i7) {
        int left = this.f12566s.getLeft();
        int top = this.f12566s.getTop();
        if (i6 != 0) {
            i4 = this.f12565r.clampViewPositionHorizontal(this.f12566s, i4, i6);
            x0.S(this.f12566s, i4 - left);
        }
        int i8 = i4;
        if (i7 != 0) {
            i5 = this.f12565r.clampViewPositionVertical(this.f12566s, i5, i7);
            x0.T(this.f12566s, i5 - top);
        }
        int i9 = i5;
        if (i6 == 0 && i7 == 0) {
            return;
        }
        this.f12565r.onViewPositionChanged(this.f12566s, i8, i9, i8 - left, i9 - top);
    }

    private void s(int i4) {
        float[] fArr = this.f12551d;
        if (fArr == null || fArr.length <= i4) {
            int i5 = i4 + 1;
            float[] fArr2 = new float[i5];
            float[] fArr3 = new float[i5];
            float[] fArr4 = new float[i5];
            float[] fArr5 = new float[i5];
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f12552e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f12553f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f12554g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f12555h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f12556i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f12557j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f12551d = fArr2;
            this.f12552e = fArr3;
            this.f12553f = fArr4;
            this.f12554g = fArr5;
            this.f12555h = iArr;
            this.f12556i = iArr2;
            this.f12557j = iArr3;
        }
    }

    private boolean u(int i4, int i5, int i6, int i7) {
        int left = this.f12566s.getLeft();
        int top = this.f12566s.getTop();
        int i8 = i4 - left;
        int i9 = i5 - top;
        if (i8 == 0 && i9 == 0) {
            this.f12564q.abortAnimation();
            J(0);
            return false;
        }
        this.f12564q.startScroll(left, top, i8, i9, l(this.f12566s, i8, i9, i6, i7));
        J(2);
        return true;
    }

    private int x(int i4, int i5) {
        int i6 = i4 < this.f12568u.getLeft() + this.f12562o ? 1 : 0;
        if (i5 < this.f12568u.getTop() + this.f12562o) {
            i6 |= 4;
        }
        if (i4 > this.f12568u.getRight() - this.f12562o) {
            i6 |= 2;
        }
        return i5 > this.f12568u.getBottom() - this.f12562o ? i6 | 8 : i6;
    }

    public boolean A(int i4, int i5) {
        return D(this.f12566s, i4, i5);
    }

    public boolean B(int i4) {
        return ((1 << i4) & this.f12558k) != 0;
    }

    public boolean D(View view, int i4, int i5) {
        return view != null && i4 >= view.getLeft() && i4 < view.getRight() && i5 >= view.getTop() && i5 < view.getBottom();
    }

    public void E(MotionEvent motionEvent) {
        int i4;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f12559l == null) {
            this.f12559l = VelocityTracker.obtain();
        }
        this.f12559l.addMovement(motionEvent);
        int i5 = 0;
        if (actionMasked == 0) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View t4 = t((int) x4, (int) y4);
            H(x4, y4, pointerId);
            P(t4, pointerId);
            int i6 = this.f12555h[pointerId];
            int i7 = this.f12563p;
            if ((i6 & i7) != 0) {
                this.f12565r.onEdgeTouched(i6 & i7, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.a == 1) {
                F();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.a == 1) {
                if (C(this.f12550c)) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f12550c);
                    float x5 = motionEvent.getX(findPointerIndex);
                    float y5 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f12553f;
                    int i8 = this.f12550c;
                    int i9 = (int) (x5 - fArr[i8]);
                    int i10 = (int) (y5 - this.f12554g[i8]);
                    r(this.f12566s.getLeft() + i9, this.f12566s.getTop() + i10, i9, i10);
                    I(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i5 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i5);
                if (C(pointerId2)) {
                    float x6 = motionEvent.getX(i5);
                    float y7 = motionEvent.getY(i5);
                    float f4 = x6 - this.f12551d[pointerId2];
                    float f5 = y7 - this.f12552e[pointerId2];
                    G(f4, f5, pointerId2);
                    if (this.a != 1) {
                        View t5 = t((int) x6, (int) y7);
                        if (f(t5, f4, f5) && P(t5, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i5++;
            }
            I(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.a == 1) {
                p(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x7 = motionEvent.getX(actionIndex);
            float y8 = motionEvent.getY(actionIndex);
            H(x7, y8, pointerId3);
            if (this.a != 0) {
                if (A((int) x7, (int) y8)) {
                    P(this.f12566s, pointerId3);
                    return;
                }
                return;
            } else {
                P(t((int) x7, (int) y8), pointerId3);
                int i11 = this.f12555h[pointerId3];
                int i12 = this.f12563p;
                if ((i11 & i12) != 0) {
                    this.f12565r.onEdgeTouched(i11 & i12, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.a == 1 && pointerId4 == this.f12550c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i5 >= pointerCount2) {
                    i4 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i5);
                if (pointerId5 != this.f12550c) {
                    View t7 = t((int) motionEvent.getX(i5), (int) motionEvent.getY(i5));
                    View view = this.f12566s;
                    if (t7 == view && P(view, pointerId5)) {
                        i4 = this.f12550c;
                        break;
                    }
                }
                i5++;
            }
            if (i4 == -1) {
                F();
            }
        }
        j(pointerId4);
    }

    void J(int i4) {
        this.f12568u.removeCallbacks(this.f12569v);
        if (this.a != i4) {
            this.a = i4;
            this.f12565r.onViewDragStateChanged(i4);
            if (this.a == 0) {
                this.f12566s = null;
            }
        }
    }

    public void K(int i4) {
        this.f12563p = i4;
    }

    public void L(float f4) {
        this.f12561n = f4;
    }

    public boolean M(int i4, int i5) {
        if (this.f12567t) {
            return u(i4, i5, (int) this.f12559l.getXVelocity(this.f12550c), (int) this.f12559l.getYVelocity(this.f12550c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dd, code lost:
    
        if (r12 != r11) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean N(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.c.N(android.view.MotionEvent):boolean");
    }

    public boolean O(View view, int i4, int i5) {
        this.f12566s = view;
        this.f12550c = -1;
        boolean u2 = u(i4, i5, 0, 0);
        if (!u2 && this.a == 0 && this.f12566s != null) {
            this.f12566s = null;
        }
        return u2;
    }

    boolean P(View view, int i4) {
        if (view == this.f12566s && this.f12550c == i4) {
            return true;
        }
        if (view == null || !this.f12565r.tryCaptureView(view, i4)) {
            return false;
        }
        this.f12550c = i4;
        b(view, i4);
        return true;
    }

    public void a() {
        this.f12550c = -1;
        i();
        VelocityTracker velocityTracker = this.f12559l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f12559l = null;
        }
    }

    public void b(View view, int i4) {
        if (view.getParent() == this.f12568u) {
            this.f12566s = view;
            this.f12550c = i4;
            this.f12565r.onViewCaptured(view, i4);
            J(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f12568u + ")");
    }

    public boolean d(int i4) {
        int length = this.f12551d.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (e(i4, i5)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i4, int i5) {
        if (!B(i5)) {
            return false;
        }
        boolean z4 = (i4 & 1) == 1;
        boolean z5 = (i4 & 2) == 2;
        float f4 = this.f12553f[i5] - this.f12551d[i5];
        float f5 = this.f12554g[i5] - this.f12552e[i5];
        if (!z4 || !z5) {
            return z4 ? Math.abs(f4) > ((float) this.f12549b) : z5 && Math.abs(f5) > ((float) this.f12549b);
        }
        float f6 = (f4 * f4) + (f5 * f5);
        int i6 = this.f12549b;
        return f6 > ((float) (i6 * i6));
    }

    public boolean m(boolean z4) {
        if (this.a == 2) {
            boolean computeScrollOffset = this.f12564q.computeScrollOffset();
            int currX = this.f12564q.getCurrX();
            int currY = this.f12564q.getCurrY();
            int left = currX - this.f12566s.getLeft();
            int top = currY - this.f12566s.getTop();
            if (left != 0) {
                x0.S(this.f12566s, left);
            }
            if (top != 0) {
                x0.T(this.f12566s, top);
            }
            if (left != 0 || top != 0) {
                this.f12565r.onViewPositionChanged(this.f12566s, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f12564q.getFinalX() && currY == this.f12564q.getFinalY()) {
                this.f12564q.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z4) {
                    this.f12568u.post(this.f12569v);
                } else {
                    J(0);
                }
            }
        }
        return this.a == 2;
    }

    public View t(int i4, int i5) {
        for (int childCount = this.f12568u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f12568u.getChildAt(this.f12565r.getOrderedChildIndex(childCount));
            if (i4 >= childAt.getLeft() && i4 < childAt.getRight() && i5 >= childAt.getTop() && i5 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f12566s;
    }

    public int w() {
        return this.f12562o;
    }

    public int y() {
        return this.f12549b;
    }

    public int z() {
        return this.a;
    }
}
