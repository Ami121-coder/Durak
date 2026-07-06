package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.app.b0;
import androidx.core.view.t;
import androidx.core.view.x0;
import androidx.customview.view.AbsSavedState;
import com.badlogic.gdx.graphics.GL20;
import e0.w;
import java.util.ArrayList;
import java.util.List;
import k0.c;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    private static final int[] L = {R.attr.colorPrimaryDark};
    static final int[] M = {R.attr.layout_gravity};
    static final boolean N = true;
    private static final boolean O = true;
    private CharSequence A;
    private CharSequence B;
    private Object C;
    private boolean D;
    private Drawable E;
    private Drawable F;
    private Drawable G;
    private Drawable H;
    private final ArrayList I;
    private Rect J;
    private Matrix K;

    /* renamed from: b, reason: collision with root package name */
    private final c f5120b;

    /* renamed from: c, reason: collision with root package name */
    private float f5121c;

    /* renamed from: d, reason: collision with root package name */
    private int f5122d;

    /* renamed from: e, reason: collision with root package name */
    private int f5123e;

    /* renamed from: f, reason: collision with root package name */
    private float f5124f;

    /* renamed from: g, reason: collision with root package name */
    private Paint f5125g;

    /* renamed from: h, reason: collision with root package name */
    private final k0.c f5126h;

    /* renamed from: i, reason: collision with root package name */
    private final k0.c f5127i;

    /* renamed from: j, reason: collision with root package name */
    private final e f5128j;

    /* renamed from: k, reason: collision with root package name */
    private final e f5129k;

    /* renamed from: l, reason: collision with root package name */
    private int f5130l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f5131m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f5132n;

    /* renamed from: o, reason: collision with root package name */
    private int f5133o;

    /* renamed from: p, reason: collision with root package name */
    private int f5134p;

    /* renamed from: q, reason: collision with root package name */
    private int f5135q;

    /* renamed from: r, reason: collision with root package name */
    private int f5136r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f5137s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f5138t;

    /* renamed from: u, reason: collision with root package name */
    private List f5139u;

    /* renamed from: v, reason: collision with root package name */
    private float f5140v;

    /* renamed from: w, reason: collision with root package name */
    private float f5141w;

    /* renamed from: x, reason: collision with root package name */
    private Drawable f5142x;

    /* renamed from: y, reason: collision with root package name */
    private Drawable f5143y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f5144z;

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        float f5145b;

        /* renamed from: c, reason: collision with root package name */
        boolean f5146c;

        /* renamed from: d, reason: collision with root package name */
        int f5147d;

        public LayoutParams(int i4, int i5) {
            super(i4, i5);
            this.a = 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.M);
            this.a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.a = 0;
            this.a = layoutParams.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        int f5148d;

        /* renamed from: e, reason: collision with root package name */
        int f5149e;

        /* renamed from: f, reason: collision with root package name */
        int f5150f;

        /* renamed from: g, reason: collision with root package name */
        int f5151g;

        /* renamed from: h, reason: collision with root package name */
        int f5152h;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i4) {
                return new SavedState[i4];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5148d = 0;
            this.f5148d = parcel.readInt();
            this.f5149e = parcel.readInt();
            this.f5150f = parcel.readInt();
            this.f5151g = parcel.readInt();
            this.f5152h = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f5148d = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i4) {
            super.writeToParcel(parcel, i4);
            parcel.writeInt(this.f5148d);
            parcel.writeInt(this.f5149e);
            parcel.writeInt(this.f5150f);
            parcel.writeInt(this.f5151g);
            parcel.writeInt(this.f5152h);
        }
    }

    /* loaded from: classes.dex */
    class a implements View.OnApplyWindowInsetsListener {
        a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).L(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        private final Rect a = new Rect();

        b() {
        }

        private void c(w wVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                if (DrawerLayout.y(childAt)) {
                    wVar.c(childAt);
                }
            }
        }

        private void d(w wVar, w wVar2) {
            Rect rect = this.a;
            wVar2.m(rect);
            wVar.h0(rect);
            wVar2.n(rect);
            wVar.i0(rect);
            wVar.I0(wVar2.X());
            wVar.x0(wVar2.y());
            wVar.m0(wVar2.q());
            wVar.q0(wVar2.t());
            wVar.r0(wVar2.N());
            wVar.n0(wVar2.L());
            wVar.s0(wVar2.O());
            wVar.t0(wVar2.P());
            wVar.f0(wVar2.I());
            wVar.E0(wVar2.V());
            wVar.w0(wVar2.S());
            wVar.a(wVar2.k());
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View n4 = DrawerLayout.this.n();
            if (n4 == null) {
                return true;
            }
            CharSequence q4 = DrawerLayout.this.q(DrawerLayout.this.r(n4));
            if (q4 == null) {
                return true;
            }
            text.add(q4);
            return true;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            if (DrawerLayout.N) {
                super.onInitializeAccessibilityNodeInfo(view, wVar);
            } else {
                w a02 = w.a0(wVar);
                super.onInitializeAccessibilityNodeInfo(view, a02);
                wVar.F0(view);
                Object E = x0.E(view);
                if (E instanceof View) {
                    wVar.z0((View) E);
                }
                d(wVar, a02);
                a02.c0();
                c(wVar, (ViewGroup) view);
            }
            wVar.m0(DrawerLayout.class.getName());
            wVar.s0(false);
            wVar.t0(false);
            wVar.d0(w.a.f8918e);
            wVar.d0(w.a.f8919f);
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.N || DrawerLayout.y(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    static final class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            if (DrawerLayout.y(view)) {
                return;
            }
            wVar.z0(null);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e extends c.AbstractC0109c {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private k0.c f5154b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f5155c = new a();

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.b();
            }
        }

        e(int i4) {
            this.a = i4;
        }

        private void a() {
            View l4 = DrawerLayout.this.l(this.a == 3 ? 5 : 3);
            if (l4 != null) {
                DrawerLayout.this.d(l4);
            }
        }

        void b() {
            View l4;
            int width;
            int w2 = this.f5154b.w();
            boolean z4 = this.a == 3;
            if (z4) {
                l4 = DrawerLayout.this.l(3);
                width = (l4 != null ? -l4.getWidth() : 0) + w2;
            } else {
                l4 = DrawerLayout.this.l(5);
                width = DrawerLayout.this.getWidth() - w2;
            }
            if (l4 != null) {
                if (((!z4 || l4.getLeft() >= width) && (z4 || l4.getLeft() <= width)) || DrawerLayout.this.p(l4) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) l4.getLayoutParams();
                this.f5154b.O(l4, width, l4.getTop());
                layoutParams.f5146c = true;
                DrawerLayout.this.invalidate();
                a();
                DrawerLayout.this.b();
            }
        }

        public void c() {
            DrawerLayout.this.removeCallbacks(this.f5155c);
        }

        @Override // k0.c.AbstractC0109c
        public int clampViewPositionHorizontal(View view, int i4, int i5) {
            if (DrawerLayout.this.c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i4, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i4, width));
        }

        @Override // k0.c.AbstractC0109c
        public int clampViewPositionVertical(View view, int i4, int i5) {
            return view.getTop();
        }

        public void d(k0.c cVar) {
            this.f5154b = cVar;
        }

        @Override // k0.c.AbstractC0109c
        public int getViewHorizontalDragRange(View view) {
            if (DrawerLayout.this.B(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // k0.c.AbstractC0109c
        public void onEdgeDragStarted(int i4, int i5) {
            View l4 = (i4 & 1) == 1 ? DrawerLayout.this.l(3) : DrawerLayout.this.l(5);
            if (l4 == null || DrawerLayout.this.p(l4) != 0) {
                return;
            }
            this.f5154b.b(l4, i5);
        }

        @Override // k0.c.AbstractC0109c
        public boolean onEdgeLock(int i4) {
            return false;
        }

        @Override // k0.c.AbstractC0109c
        public void onEdgeTouched(int i4, int i5) {
            DrawerLayout.this.postDelayed(this.f5155c, 160L);
        }

        @Override // k0.c.AbstractC0109c
        public void onViewCaptured(View view, int i4) {
            ((LayoutParams) view.getLayoutParams()).f5146c = false;
            a();
        }

        @Override // k0.c.AbstractC0109c
        public void onViewDragStateChanged(int i4) {
            DrawerLayout.this.P(this.a, i4, this.f5154b.v());
        }

        @Override // k0.c.AbstractC0109c
        public void onViewPositionChanged(View view, int i4, int i5, int i6, int i7) {
            float width = (DrawerLayout.this.c(view, 3) ? i4 + r3 : DrawerLayout.this.getWidth() - i4) / view.getWidth();
            DrawerLayout.this.N(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // k0.c.AbstractC0109c
        public void onViewReleased(View view, float f4, float f5) {
            int i4;
            float s4 = DrawerLayout.this.s(view);
            int width = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                i4 = (f4 > 0.0f || (f4 == 0.0f && s4 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f4 < 0.0f || (f4 == 0.0f && s4 > 0.5f)) {
                    width2 -= width;
                }
                i4 = width2;
            }
            this.f5154b.M(i4, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // k0.c.AbstractC0109c
        public boolean tryCaptureView(View view, int i4) {
            return DrawerLayout.this.B(view) && DrawerLayout.this.c(view, this.a) && DrawerLayout.this.p(view) == 0;
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f5120b = new c();
        this.f5123e = -1728053248;
        this.f5125g = new Paint();
        this.f5132n = true;
        this.f5133o = 3;
        this.f5134p = 3;
        this.f5135q = 3;
        this.f5136r = 3;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        setDescendantFocusability(262144);
        float f4 = getResources().getDisplayMetrics().density;
        this.f5122d = (int) ((64.0f * f4) + 0.5f);
        float f5 = 400.0f * f4;
        e eVar = new e(3);
        this.f5128j = eVar;
        e eVar2 = new e(5);
        this.f5129k = eVar2;
        k0.c n4 = k0.c.n(this, 1.0f, eVar);
        this.f5126h = n4;
        n4.K(1);
        n4.L(f5);
        eVar.d(n4);
        k0.c n5 = k0.c.n(this, 1.0f, eVar2);
        this.f5127i = n5;
        n5.K(2);
        n5.L(f5);
        eVar2.d(n5);
        setFocusableInTouchMode(true);
        x0.r0(this, 1);
        x0.i0(this, new b());
        setMotionEventSplittingEnabled(false);
        if (x0.x(this)) {
            setOnApplyWindowInsetsListener(new a());
            setSystemUiVisibility(GL20.GL_INVALID_ENUM);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(L);
            try {
                this.f5142x = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f5121c = f4 * 10.0f;
        this.I = new ArrayList();
    }

    private boolean D(float f4, float f5, View view) {
        if (this.J == null) {
            this.J = new Rect();
        }
        view.getHitRect(this.J);
        return this.J.contains((int) f4, (int) f5);
    }

    private boolean E(Drawable drawable, int i4) {
        if (drawable == null || !androidx.core.graphics.drawable.a.g(drawable)) {
            return false;
        }
        androidx.core.graphics.drawable.a.l(drawable, i4);
        return true;
    }

    private Drawable I() {
        int A = x0.A(this);
        if (A == 0) {
            Drawable drawable = this.E;
            if (drawable != null) {
                E(drawable, A);
                return this.E;
            }
        } else {
            Drawable drawable2 = this.F;
            if (drawable2 != null) {
                E(drawable2, A);
                return this.F;
            }
        }
        return this.G;
    }

    private Drawable J() {
        int A = x0.A(this);
        if (A == 0) {
            Drawable drawable = this.F;
            if (drawable != null) {
                E(drawable, A);
                return this.F;
            }
        } else {
            Drawable drawable2 = this.E;
            if (drawable2 != null) {
                E(drawable2, A);
                return this.E;
            }
        }
        return this.H;
    }

    private void K() {
        if (O) {
            return;
        }
        this.f5143y = I();
        this.f5144z = J();
    }

    private void O(View view, boolean z4) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if ((z4 || B(childAt)) && !(z4 && childAt == view)) {
                x0.r0(childAt, 4);
            } else {
                x0.r0(childAt, 1);
            }
        }
    }

    private boolean k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent t4 = t(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(t4);
            t4.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    private MotionEvent t(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.K == null) {
                this.K = new Matrix();
            }
            matrix.invert(this.K);
            obtain.transform(this.K);
        }
        return obtain;
    }

    static String u(int i4) {
        return (i4 & 3) == 3 ? "LEFT" : (i4 & 5) == 5 ? "RIGHT" : Integer.toHexString(i4);
    }

    private static boolean v(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean w() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            if (((LayoutParams) getChildAt(i4).getLayoutParams()).f5146c) {
                return true;
            }
        }
        return false;
    }

    private boolean x() {
        return n() != null;
    }

    static boolean y(View view) {
        return (x0.y(view) == 4 || x0.y(view) == 2) ? false : true;
    }

    public boolean A(View view) {
        if (B(view)) {
            return (((LayoutParams) view.getLayoutParams()).f5147d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean B(View view) {
        int a3 = t.a(((LayoutParams) view.getLayoutParams()).a, x0.A(view));
        return ((a3 & 3) == 0 && (a3 & 5) == 0) ? false : true;
    }

    public boolean C(View view) {
        if (B(view)) {
            return ((LayoutParams) view.getLayoutParams()).f5145b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void F(View view, float f4) {
        float s4 = s(view);
        float width = view.getWidth();
        int i4 = ((int) (width * f4)) - ((int) (s4 * width));
        if (!c(view, 3)) {
            i4 = -i4;
        }
        view.offsetLeftAndRight(i4);
        N(view, f4);
    }

    public void G(View view) {
        H(view, true);
    }

    public void H(View view, boolean z4) {
        if (!B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f5132n) {
            layoutParams.f5145b = 1.0f;
            layoutParams.f5147d = 1;
            O(view, true);
        } else if (z4) {
            layoutParams.f5147d |= 2;
            if (c(view, 3)) {
                this.f5126h.O(view, 0, view.getTop());
            } else {
                this.f5127i.O(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            F(view, 1.0f);
            P(layoutParams.a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void L(Object obj, boolean z4) {
        this.C = obj;
        this.D = z4;
        setWillNotDraw(!z4 && getBackground() == null);
        requestLayout();
    }

    public void M(int i4, int i5) {
        View l4;
        int a3 = t.a(i5, x0.A(this));
        if (i5 == 3) {
            this.f5133o = i4;
        } else if (i5 == 5) {
            this.f5134p = i4;
        } else if (i5 == 8388611) {
            this.f5135q = i4;
        } else if (i5 == 8388613) {
            this.f5136r = i4;
        }
        if (i4 != 0) {
            (a3 == 3 ? this.f5126h : this.f5127i).a();
        }
        if (i4 != 1) {
            if (i4 == 2 && (l4 = l(a3)) != null) {
                G(l4);
                return;
            }
            return;
        }
        View l5 = l(a3);
        if (l5 != null) {
            d(l5);
        }
    }

    void N(View view, float f4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f4 == layoutParams.f5145b) {
            return;
        }
        layoutParams.f5145b = f4;
        j(view, f4);
    }

    void P(int i4, int i5, View view) {
        int i6;
        int size;
        int z4 = this.f5126h.z();
        int z5 = this.f5127i.z();
        if (z4 == 1 || z5 == 1) {
            i6 = 1;
        } else {
            i6 = 2;
            if (z4 != 2 && z5 != 2) {
                i6 = 0;
            }
        }
        if (view != null && i5 == 0) {
            float f4 = ((LayoutParams) view.getLayoutParams()).f5145b;
            if (f4 == 0.0f) {
                h(view);
            } else if (f4 == 1.0f) {
                i(view);
            }
        }
        if (i6 != this.f5130l) {
            this.f5130l = i6;
            List list = this.f5139u;
            if (list == null || (size = list.size() - 1) < 0) {
                return;
            }
            b0.a(this.f5139u.get(size));
            throw null;
        }
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.f5139u == null) {
            this.f5139u = new ArrayList();
        }
        this.f5139u.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i4, int i5) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (!B(childAt)) {
                this.I.add(childAt);
            } else if (A(childAt)) {
                childAt.addFocusables(arrayList, i4, i5);
                z4 = true;
            }
        }
        if (!z4) {
            int size = this.I.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = (View) this.I.get(i7);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i4, i5);
                }
            }
        }
        this.I.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i4, layoutParams);
        if (m() != null || B(view)) {
            x0.r0(view, 4);
        } else {
            x0.r0(view, 1);
        }
        if (N) {
            return;
        }
        x0.i0(view, this.f5120b);
    }

    void b() {
        if (this.f5138t) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            getChildAt(i4).dispatchTouchEvent(obtain);
        }
        obtain.recycle();
        this.f5138t = true;
    }

    boolean c(View view, int i4) {
        return (r(view) & i4) == i4;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f4 = 0.0f;
        for (int i4 = 0; i4 < childCount; i4++) {
            f4 = Math.max(f4, ((LayoutParams) getChildAt(i4).getLayoutParams()).f5145b);
        }
        this.f5124f = f4;
        boolean m4 = this.f5126h.m(true);
        boolean m5 = this.f5127i.m(true);
        if (m4 || m5) {
            x0.Z(this);
        }
    }

    public void d(View view) {
        e(view, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f5124f <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt = getChildAt(i4);
            if (D(x4, y4, childAt) && !z(childAt) && k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j2) {
        int height = getHeight();
        boolean z4 = z(view);
        int width = getWidth();
        int save = canvas.save();
        int i4 = 0;
        if (z4) {
            int childCount = getChildCount();
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt != view && childAt.getVisibility() == 0 && v(childAt) && B(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i5) {
                            i5 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i5, 0, width, getHeight());
            i4 = i5;
        }
        boolean drawChild = super.drawChild(canvas, view, j2);
        canvas.restoreToCount(save);
        float f4 = this.f5124f;
        if (f4 > 0.0f && z4) {
            this.f5125g.setColor((this.f5123e & 16777215) | (((int) ((((-16777216) & r2) >>> 24) * f4)) << 24));
            canvas.drawRect(i4, 0.0f, width, getHeight(), this.f5125g);
        } else if (this.f5143y != null && c(view, 3)) {
            int intrinsicWidth = this.f5143y.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.f5126h.w(), 1.0f));
            this.f5143y.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f5143y.setAlpha((int) (max * 255.0f));
            this.f5143y.draw(canvas);
        } else if (this.f5144z != null && c(view, 5)) {
            int intrinsicWidth2 = this.f5144z.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f5127i.w(), 1.0f));
            this.f5144z.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f5144z.setAlpha((int) (max2 * 255.0f));
            this.f5144z.draw(canvas);
        }
        return drawChild;
    }

    public void e(View view, boolean z4) {
        if (!B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f5132n) {
            layoutParams.f5145b = 0.0f;
            layoutParams.f5147d = 0;
        } else if (z4) {
            layoutParams.f5147d |= 4;
            if (c(view, 3)) {
                this.f5126h.O(view, -view.getWidth(), view.getTop());
            } else {
                this.f5127i.O(view, getWidth(), view.getTop());
            }
        } else {
            F(view, 0.0f);
            P(layoutParams.a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void f() {
        g(false);
    }

    void g(boolean z4) {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (B(childAt) && (!z4 || layoutParams.f5146c)) {
                z5 |= c(childAt, 3) ? this.f5126h.O(childAt, -childAt.getWidth(), childAt.getTop()) : this.f5127i.O(childAt, getWidth(), childAt.getTop());
                layoutParams.f5146c = false;
            }
        }
        this.f5128j.c();
        this.f5129k.c();
        if (z5) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (O) {
            return this.f5121c;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f5142x;
    }

    void h(View view) {
        View rootView;
        int size;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f5147d & 1) == 1) {
            layoutParams.f5147d = 0;
            List list = this.f5139u;
            if (list != null && (size = list.size() - 1) >= 0) {
                b0.a(this.f5139u.get(size));
                throw null;
            }
            O(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void i(View view) {
        int size;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f5147d & 1) == 0) {
            layoutParams.f5147d = 1;
            List list = this.f5139u;
            if (list != null && (size = list.size() - 1) >= 0) {
                b0.a(this.f5139u.get(size));
                throw null;
            }
            O(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void j(View view, float f4) {
        int size;
        if (this.f5139u == null || r1.size() - 1 < 0) {
            return;
        }
        b0.a(this.f5139u.get(size));
        throw null;
    }

    View l(int i4) {
        int a3 = t.a(i4, x0.A(this)) & 7;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if ((r(childAt) & 7) == a3) {
                return childAt;
            }
        }
        return null;
    }

    View m() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if ((((LayoutParams) childAt.getLayoutParams()).f5147d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    View n() {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (B(childAt) && C(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int o(int i4) {
        int A = x0.A(this);
        if (i4 == 3) {
            int i5 = this.f5133o;
            if (i5 != 3) {
                return i5;
            }
            int i6 = A == 0 ? this.f5135q : this.f5136r;
            if (i6 != 3) {
                return i6;
            }
            return 0;
        }
        if (i4 == 5) {
            int i7 = this.f5134p;
            if (i7 != 3) {
                return i7;
            }
            int i8 = A == 0 ? this.f5136r : this.f5135q;
            if (i8 != 3) {
                return i8;
            }
            return 0;
        }
        if (i4 == 8388611) {
            int i9 = this.f5135q;
            if (i9 != 3) {
                return i9;
            }
            int i10 = A == 0 ? this.f5133o : this.f5134p;
            if (i10 != 3) {
                return i10;
            }
            return 0;
        }
        if (i4 != 8388613) {
            return 0;
        }
        int i11 = this.f5136r;
        if (i11 != 3) {
            return i11;
        }
        int i12 = A == 0 ? this.f5134p : this.f5133o;
        if (i12 != 3) {
            return i12;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5132n = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5132n = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.D || this.f5142x == null) {
            return;
        }
        Object obj = this.C;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f5142x.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f5142x.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 != 3) goto L13;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            k0.c r1 = r6.f5126h
            boolean r1 = r1.N(r7)
            k0.c r2 = r6.f5127i
            boolean r2 = r2.N(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L38
        L1e:
            k0.c r7 = r6.f5126h
            boolean r7 = r7.d(r4)
            if (r7 == 0) goto L38
            androidx.drawerlayout.widget.DrawerLayout$e r7 = r6.f5128j
            r7.c()
            androidx.drawerlayout.widget.DrawerLayout$e r7 = r6.f5129k
            r7.c()
            goto L38
        L31:
            r6.g(r2)
            r6.f5137s = r3
            r6.f5138t = r3
        L38:
            r7 = r3
            goto L64
        L3a:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f5140v = r0
            r6.f5141w = r7
            float r4 = r6.f5124f
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5f
            k0.c r4 = r6.f5126h
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.t(r0, r7)
            if (r7 == 0) goto L5f
            boolean r7 = r6.z(r7)
            if (r7 == 0) goto L5f
            r7 = r2
            goto L60
        L5f:
            r7 = r3
        L60:
            r6.f5137s = r3
            r6.f5138t = r3
        L64:
            if (r1 != 0) goto L74
            if (r7 != 0) goto L74
            boolean r7 = r6.w()
            if (r7 != 0) goto L74
            boolean r7 = r6.f5138t
            if (r7 == 0) goto L73
            goto L74
        L73:
            r2 = r3
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i4, KeyEvent keyEvent) {
        if (i4 != 4 || !x()) {
            return super.onKeyDown(i4, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i4, KeyEvent keyEvent) {
        if (i4 != 4) {
            return super.onKeyUp(i4, keyEvent);
        }
        View n4 = n();
        if (n4 != null && p(n4) == 0) {
            f();
        }
        return n4 != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        float f4;
        int i8;
        boolean z5 = true;
        this.f5131m = true;
        int i9 = i6 - i4;
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z(childAt)) {
                    int i11 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i11, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i11, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f5 = measuredWidth;
                        i8 = (-measuredWidth) + ((int) (layoutParams.f5145b * f5));
                        f4 = (measuredWidth + i8) / f5;
                    } else {
                        float f6 = measuredWidth;
                        f4 = (i9 - r11) / f6;
                        i8 = i9 - ((int) (layoutParams.f5145b * f6));
                    }
                    boolean z6 = f4 != layoutParams.f5145b ? z5 : false;
                    int i12 = layoutParams.a & 112;
                    if (i12 == 16) {
                        int i13 = i7 - i5;
                        int i14 = (i13 - measuredHeight) / 2;
                        int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i14 < i15) {
                            i14 = i15;
                        } else {
                            int i16 = i14 + measuredHeight;
                            int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i16 > i13 - i17) {
                                i14 = (i13 - i17) - measuredHeight;
                            }
                        }
                        childAt.layout(i8, i14, measuredWidth + i8, measuredHeight + i14);
                    } else if (i12 != 80) {
                        int i18 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i8, i18, measuredWidth + i8, measuredHeight + i18);
                    } else {
                        int i19 = i7 - i5;
                        childAt.layout(i8, (i19 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i8, i19 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z6) {
                        N(childAt, f4);
                    }
                    int i20 = layoutParams.f5145b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i20) {
                        childAt.setVisibility(i20);
                    }
                }
            }
            i10++;
            z5 = true;
        }
        this.f5131m = false;
        this.f5132n = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z4 = this.C != null && x0.x(this);
        int A = x0.A(this);
        int childCount = getChildCount();
        boolean z5 = false;
        boolean z6 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z4) {
                    int a3 = t.a(layoutParams.a, A);
                    if (x0.x(childAt)) {
                        WindowInsets windowInsets = (WindowInsets) this.C;
                        if (a3 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (a3 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        WindowInsets windowInsets2 = (WindowInsets) this.C;
                        if (a3 == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), 0, windowInsets2.getSystemWindowInsetBottom());
                        } else if (a3 == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(0, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (z(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!B(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i6 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (O) {
                        float v4 = x0.v(childAt);
                        float f4 = this.f5121c;
                        if (v4 != f4) {
                            x0.p0(childAt, f4);
                        }
                    }
                    int r4 = r(childAt) & 7;
                    boolean z7 = r4 == 3;
                    if ((z7 && z5) || (!z7 && z6)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + u(r4) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z7) {
                        z5 = true;
                    } else {
                        z6 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i4, this.f5122d + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i5, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View l4;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.c());
        int i4 = savedState.f5148d;
        if (i4 != 0 && (l4 = l(i4)) != null) {
            G(l4);
        }
        int i5 = savedState.f5149e;
        if (i5 != 3) {
            M(i5, 3);
        }
        int i6 = savedState.f5150f;
        if (i6 != 3) {
            M(i6, 5);
        }
        int i7 = savedState.f5151g;
        if (i7 != 3) {
            M(i7, 8388611);
        }
        int i8 = savedState.f5152h;
        if (i8 != 3) {
            M(i8, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i4) {
        K();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i4).getLayoutParams();
            int i5 = layoutParams.f5147d;
            boolean z4 = i5 == 1;
            boolean z5 = i5 == 2;
            if (z4 || z5) {
                savedState.f5148d = layoutParams.a;
                break;
            }
        }
        savedState.f5149e = this.f5133o;
        savedState.f5150f = this.f5134p;
        savedState.f5151g = this.f5135q;
        savedState.f5152h = this.f5136r;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        View m4;
        this.f5126h.E(motionEvent);
        this.f5127i.E(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            this.f5140v = x4;
            this.f5141w = y4;
            this.f5137s = false;
            this.f5138t = false;
        } else if (action == 1) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            View t4 = this.f5126h.t((int) x5, (int) y5);
            if (t4 != null && z(t4)) {
                float f4 = x5 - this.f5140v;
                float f5 = y5 - this.f5141w;
                int y7 = this.f5126h.y();
                if ((f4 * f4) + (f5 * f5) < y7 * y7 && (m4 = m()) != null && p(m4) != 2) {
                    z4 = false;
                    g(z4);
                    this.f5137s = false;
                }
            }
            z4 = true;
            g(z4);
            this.f5137s = false;
        } else if (action == 3) {
            g(true);
            this.f5137s = false;
            this.f5138t = false;
        }
        return true;
    }

    public int p(View view) {
        if (B(view)) {
            return o(((LayoutParams) view.getLayoutParams()).a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public CharSequence q(int i4) {
        int a3 = t.a(i4, x0.A(this));
        if (a3 == 3) {
            return this.A;
        }
        if (a3 == 5) {
            return this.B;
        }
        return null;
    }

    int r(View view) {
        return t.a(((LayoutParams) view.getLayoutParams()).a, x0.A(this));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        super.requestDisallowInterceptTouchEvent(z4);
        this.f5137s = z4;
        if (z4) {
            g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f5131m) {
            return;
        }
        super.requestLayout();
    }

    float s(View view) {
        return ((LayoutParams) view.getLayoutParams()).f5145b;
    }

    public void setDrawerElevation(float f4) {
        this.f5121c = f4;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (B(childAt)) {
                x0.p0(childAt, this.f5121c);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        if (dVar != null) {
            a(dVar);
        }
    }

    public void setDrawerLockMode(int i4) {
        M(i4, 3);
        M(i4, 5);
    }

    public void setScrimColor(int i4) {
        this.f5123e = i4;
        invalidate();
    }

    public void setStatusBarBackground(int i4) {
        this.f5142x = i4 != 0 ? androidx.core.content.a.getDrawable(getContext(), i4) : null;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f5142x = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i4) {
        this.f5142x = new ColorDrawable(i4);
        invalidate();
    }

    boolean z(View view) {
        return ((LayoutParams) view.getLayoutParams()).a == 0;
    }
}
