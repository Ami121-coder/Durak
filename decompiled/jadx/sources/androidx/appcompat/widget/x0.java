package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.b1;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class x0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: l, reason: collision with root package name */
    private static x0 f3015l;

    /* renamed from: m, reason: collision with root package name */
    private static x0 f3016m;

    /* renamed from: b, reason: collision with root package name */
    private final View f3017b;

    /* renamed from: c, reason: collision with root package name */
    private final CharSequence f3018c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3019d;

    /* renamed from: e, reason: collision with root package name */
    private final Runnable f3020e = new Runnable() { // from class: androidx.appcompat.widget.v0
        @Override // java.lang.Runnable
        public final void run() {
            x0.this.e();
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f3021f = new Runnable() { // from class: androidx.appcompat.widget.w0
        @Override // java.lang.Runnable
        public final void run() {
            x0.this.d();
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private int f3022g;

    /* renamed from: h, reason: collision with root package name */
    private int f3023h;

    /* renamed from: i, reason: collision with root package name */
    private y0 f3024i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3025j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3026k;

    private x0(View view, CharSequence charSequence) {
        this.f3017b = view;
        this.f3018c = charSequence;
        this.f3019d = b1.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f3017b.removeCallbacks(this.f3020e);
    }

    private void c() {
        this.f3026k = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.f3017b.postDelayed(this.f3020e, ViewConfiguration.getLongPressTimeout());
    }

    private static void g(x0 x0Var) {
        x0 x0Var2 = f3015l;
        if (x0Var2 != null) {
            x0Var2.b();
        }
        f3015l = x0Var;
        if (x0Var != null) {
            x0Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        x0 x0Var = f3015l;
        if (x0Var != null && x0Var.f3017b == view) {
            g(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new x0(view, charSequence);
            return;
        }
        x0 x0Var2 = f3016m;
        if (x0Var2 != null && x0Var2.f3017b == view) {
            x0Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean j(MotionEvent motionEvent) {
        int x4 = (int) motionEvent.getX();
        int y4 = (int) motionEvent.getY();
        if (!this.f3026k && Math.abs(x4 - this.f3022g) <= this.f3019d && Math.abs(y4 - this.f3023h) <= this.f3019d) {
            return false;
        }
        this.f3022g = x4;
        this.f3023h = y4;
        this.f3026k = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        if (f3016m == this) {
            f3016m = null;
            y0 y0Var = this.f3024i;
            if (y0Var != null) {
                y0Var.c();
                this.f3024i = null;
                c();
                this.f3017b.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f3015l == this) {
            g(null);
        }
        this.f3017b.removeCallbacks(this.f3021f);
    }

    void i(boolean z4) {
        long longPressTimeout;
        long j2;
        long j4;
        if (this.f3017b.isAttachedToWindow()) {
            g(null);
            x0 x0Var = f3016m;
            if (x0Var != null) {
                x0Var.d();
            }
            f3016m = this;
            this.f3025j = z4;
            y0 y0Var = new y0(this.f3017b.getContext());
            this.f3024i = y0Var;
            y0Var.e(this.f3017b, this.f3022g, this.f3023h, this.f3025j, this.f3018c);
            this.f3017b.addOnAttachStateChangeListener(this);
            if (this.f3025j) {
                j4 = 2500;
            } else {
                if ((androidx.core.view.x0.J(this.f3017b) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 15000;
                }
                j4 = j2 - longPressTimeout;
            }
            this.f3017b.removeCallbacks(this.f3021f);
            this.f3017b.postDelayed(this.f3021f, j4);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f3024i != null && this.f3025j) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f3017b.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f3017b.isEnabled() && this.f3024i == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f3022g = view.getWidth() / 2;
        this.f3023h = view.getHeight() / 2;
        i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
