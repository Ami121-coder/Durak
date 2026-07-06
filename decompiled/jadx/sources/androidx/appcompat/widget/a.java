package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.f1;
import androidx.core.view.g1;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: b, reason: collision with root package name */
    protected final C0007a f2819b;

    /* renamed from: c, reason: collision with root package name */
    protected final Context f2820c;

    /* renamed from: d, reason: collision with root package name */
    protected ActionMenuView f2821d;

    /* renamed from: e, reason: collision with root package name */
    protected ActionMenuPresenter f2822e;

    /* renamed from: f, reason: collision with root package name */
    protected int f2823f;

    /* renamed from: g, reason: collision with root package name */
    protected f1 f2824g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2825h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2826i;

    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    protected class C0007a implements g1 {
        private boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        int f2827b;

        protected C0007a() {
        }

        @Override // androidx.core.view.g1
        public void a(View view) {
            this.a = true;
        }

        @Override // androidx.core.view.g1
        public void b(View view) {
            if (this.a) {
                return;
            }
            a aVar = a.this;
            aVar.f2824g = null;
            a.super.setVisibility(this.f2827b);
        }

        @Override // androidx.core.view.g1
        public void c(View view) {
            a.super.setVisibility(0);
            this.a = false;
        }

        public C0007a d(f1 f1Var, int i4) {
            a.this.f2824g = f1Var;
            this.f2827b = i4;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f2819b = new C0007a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(g.a.a, typedValue, true) || typedValue.resourceId == 0) {
            this.f2820c = context;
        } else {
            this.f2820c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int d(int i4, int i5, boolean z4) {
        return z4 ? i4 - i5 : i4 + i5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int c(View view, int i4, int i5, int i6) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i4, RecyclerView.UNDEFINED_DURATION), i5);
        return Math.max(0, (i4 - view.getMeasuredWidth()) - i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(View view, int i4, int i5, int i6, boolean z4) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = i5 + ((i6 - measuredHeight) / 2);
        if (z4) {
            view.layout(i4 - measuredWidth, i7, i4, measuredHeight + i7);
        } else {
            view.layout(i4, i7, i4 + measuredWidth, measuredHeight + i7);
        }
        return z4 ? -measuredWidth : measuredWidth;
    }

    public f1 f(int i4, long j2) {
        f1 f1Var = this.f2824g;
        if (f1Var != null) {
            f1Var.c();
        }
        if (i4 != 0) {
            f1 b2 = androidx.core.view.x0.d(this).b(0.0f);
            b2.f(j2);
            b2.h(this.f2819b.d(b2, i4));
            return b2;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        f1 b5 = androidx.core.view.x0.d(this).b(1.0f);
        b5.f(j2);
        b5.h(this.f2819b.d(b5, i4));
        return b5;
    }

    public int getAnimatedVisibility() {
        return this.f2824g != null ? this.f2819b.f2827b : getVisibility();
    }

    public int getContentHeight() {
        return this.f2823f;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, g.j.a, g.a.f9050c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(g.j.f9221j, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f2822e;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.G(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2826i = false;
        }
        if (!this.f2826i) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f2826i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2826i = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2825h = false;
        }
        if (!this.f2825h) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f2825h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2825h = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i4);

    @Override // android.view.View
    public void setVisibility(int i4) {
        if (i4 != getVisibility()) {
            f1 f1Var = this.f2824g;
            if (f1Var != null) {
                f1Var.c();
            }
            super.setVisibility(i4);
        }
    }
}
