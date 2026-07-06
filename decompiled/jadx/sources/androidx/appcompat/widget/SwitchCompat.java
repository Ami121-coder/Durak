package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.emoji2.text.f;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    private static final Property T = new a(Float.class, "thumbPos");
    private static final int[] U = {R.attr.state_checked};
    float A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private boolean I;
    private final TextPaint J;
    private ColorStateList K;
    private Layout L;
    private Layout M;
    private TransformationMethod N;
    ObjectAnimator O;
    private final p P;
    private i Q;
    private b R;
    private final Rect S;

    /* renamed from: b, reason: collision with root package name */
    private Drawable f2756b;

    /* renamed from: c, reason: collision with root package name */
    private ColorStateList f2757c;

    /* renamed from: d, reason: collision with root package name */
    private PorterDuff.Mode f2758d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2759e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2760f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f2761g;

    /* renamed from: h, reason: collision with root package name */
    private ColorStateList f2762h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f2763i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f2764j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2765k;

    /* renamed from: l, reason: collision with root package name */
    private int f2766l;

    /* renamed from: m, reason: collision with root package name */
    private int f2767m;

    /* renamed from: n, reason: collision with root package name */
    private int f2768n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f2769o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f2770p;

    /* renamed from: q, reason: collision with root package name */
    private CharSequence f2771q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f2772r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f2773s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f2774t;

    /* renamed from: u, reason: collision with root package name */
    private int f2775u;

    /* renamed from: v, reason: collision with root package name */
    private int f2776v;

    /* renamed from: w, reason: collision with root package name */
    private float f2777w;

    /* renamed from: x, reason: collision with root package name */
    private float f2778x;

    /* renamed from: y, reason: collision with root package name */
    private VelocityTracker f2779y;

    /* renamed from: z, reason: collision with root package name */
    private int f2780z;

    /* loaded from: classes.dex */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.A);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f4) {
            switchCompat.setThumbPosition(f4.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends f.AbstractC0034f {
        private final Reference a;

        b(SwitchCompat switchCompat) {
            this.a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.f.AbstractC0034f
        public void a(Throwable th) {
            SwitchCompat switchCompat = (SwitchCompat) this.a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.f.AbstractC0034f
        public void b() {
            SwitchCompat switchCompat = (SwitchCompat) this.a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a.K);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f2757c = null;
        this.f2758d = null;
        this.f2759e = false;
        this.f2760f = false;
        this.f2762h = null;
        this.f2763i = null;
        this.f2764j = false;
        this.f2765k = false;
        this.f2779y = VelocityTracker.obtain();
        this.I = true;
        this.S = new Rect();
        l0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.J = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = g.j.F2;
        p0 u2 = p0.u(context, attributeSet, iArr, i4, 0);
        androidx.core.view.x0.g0(this, context, iArr, attributeSet, u2.q(), i4, 0);
        Drawable f4 = u2.f(g.j.I2);
        this.f2756b = f4;
        if (f4 != null) {
            f4.setCallback(this);
        }
        Drawable f5 = u2.f(g.j.R2);
        this.f2761g = f5;
        if (f5 != null) {
            f5.setCallback(this);
        }
        setTextOnInternal(u2.o(g.j.G2));
        setTextOffInternal(u2.o(g.j.H2));
        this.f2774t = u2.a(g.j.J2, true);
        this.f2766l = u2.e(g.j.O2, 0);
        this.f2767m = u2.e(g.j.L2, 0);
        this.f2768n = u2.e(g.j.M2, 0);
        this.f2769o = u2.a(g.j.K2, false);
        ColorStateList c2 = u2.c(g.j.P2);
        if (c2 != null) {
            this.f2757c = c2;
            this.f2759e = true;
        }
        PorterDuff.Mode d3 = z.d(u2.j(g.j.Q2, -1), null);
        if (this.f2758d != d3) {
            this.f2758d = d3;
            this.f2760f = true;
        }
        if (this.f2759e || this.f2760f) {
            b();
        }
        ColorStateList c4 = u2.c(g.j.S2);
        if (c4 != null) {
            this.f2762h = c4;
            this.f2764j = true;
        }
        PorterDuff.Mode d4 = z.d(u2.j(g.j.T2, -1), null);
        if (this.f2763i != d4) {
            this.f2763i = d4;
            this.f2765k = true;
        }
        if (this.f2764j || this.f2765k) {
            c();
        }
        int m4 = u2.m(g.j.N2, 0);
        if (m4 != 0) {
            m(context, m4);
        }
        p pVar = new p(this);
        this.P = pVar;
        pVar.m(attributeSet, i4);
        u2.w();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2776v = viewConfiguration.getScaledTouchSlop();
        this.f2780z = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i4);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private void a(boolean z4) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) T, z4 ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.setDuration(250L);
        this.O.setAutoCancel(true);
        this.O.start();
    }

    private void b() {
        Drawable drawable = this.f2756b;
        if (drawable != null) {
            if (this.f2759e || this.f2760f) {
                Drawable mutate = androidx.core.graphics.drawable.a.q(drawable).mutate();
                this.f2756b = mutate;
                if (this.f2759e) {
                    androidx.core.graphics.drawable.a.n(mutate, this.f2757c);
                }
                if (this.f2760f) {
                    androidx.core.graphics.drawable.a.o(this.f2756b, this.f2758d);
                }
                if (this.f2756b.isStateful()) {
                    this.f2756b.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f2761g;
        if (drawable != null) {
            if (this.f2764j || this.f2765k) {
                Drawable mutate = androidx.core.graphics.drawable.a.q(drawable).mutate();
                this.f2761g = mutate;
                if (this.f2764j) {
                    androidx.core.graphics.drawable.a.n(mutate, this.f2762h);
                }
                if (this.f2765k) {
                    androidx.core.graphics.drawable.a.o(this.f2761g, this.f2763i);
                }
                if (this.f2761g.isStateful()) {
                    this.f2761g.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.O;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    private static float f(float f4, float f5, float f6) {
        return f4 < f5 ? f5 : f4 > f6 ? f6 : f4;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod f4 = getEmojiTextViewHelper().f(this.N);
        return f4 != null ? f4.getTransformation(charSequence, this) : charSequence;
    }

    private i getEmojiTextViewHelper() {
        if (this.Q == null) {
            this.Q = new i(this);
        }
        return this.Q;
    }

    private boolean getTargetCheckedState() {
        return this.A > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((a1.b(this) ? 1.0f - this.A : this.A) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f2761g;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.S;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f2756b;
        Rect c2 = drawable2 != null ? z.c(drawable2) : z.f3034c;
        return ((((this.B - this.D) - rect.left) - rect.right) - c2.left) - c2.right;
    }

    private boolean h(float f4, float f5) {
        if (this.f2756b == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f2756b.getPadding(this.S);
        int i4 = this.F;
        int i5 = this.f2776v;
        int i6 = i4 - i5;
        int i7 = (this.E + thumbOffset) - i5;
        int i8 = this.D + i7;
        Rect rect = this.S;
        return f4 > ((float) i7) && f4 < ((float) (((i8 + rect.left) + rect.right) + i5)) && f5 > ((float) i6) && f5 < ((float) (this.H + i5));
    }

    private Layout i(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.J, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f2772r;
            if (charSequence == null) {
                charSequence = getResources().getString(g.h.f9165c);
            }
            androidx.core.view.x0.A0(this, charSequence);
        }
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f2770p;
            if (charSequence == null) {
                charSequence = getResources().getString(g.h.f9166d);
            }
            androidx.core.view.x0.A0(this, charSequence);
        }
    }

    private void o(int i4, int i5) {
        n(i4 != 1 ? i4 != 2 ? i4 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i5);
    }

    private void p() {
        if (this.R == null && this.Q.b() && androidx.emoji2.text.f.i()) {
            androidx.emoji2.text.f c2 = androidx.emoji2.text.f.c();
            int e4 = c2.e();
            if (e4 == 3 || e4 == 0) {
                b bVar = new b(this);
                this.R = bVar;
                c2.t(bVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.f2775u = 0;
        boolean z4 = true;
        boolean z5 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z5) {
            this.f2779y.computeCurrentVelocity(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
            float xVelocity = this.f2779y.getXVelocity();
            if (Math.abs(xVelocity) <= this.f2780z) {
                z4 = getTargetCheckedState();
            } else if (!a1.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z4 = false;
            }
        } else {
            z4 = isChecked;
        }
        if (z4 != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z4);
        e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f2772r = charSequence;
        this.f2773s = g(charSequence);
        this.M = null;
        if (this.f2774t) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f2770p = charSequence;
        this.f2771q = g(charSequence);
        this.L = null;
        if (this.f2774t) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i4;
        int i5;
        Rect rect = this.S;
        int i6 = this.E;
        int i7 = this.F;
        int i8 = this.G;
        int i9 = this.H;
        int thumbOffset = getThumbOffset() + i6;
        Drawable drawable = this.f2756b;
        Rect c2 = drawable != null ? z.c(drawable) : z.f3034c;
        Drawable drawable2 = this.f2761g;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i10 = rect.left;
            thumbOffset += i10;
            if (c2 != null) {
                int i11 = c2.left;
                if (i11 > i10) {
                    i6 += i11 - i10;
                }
                int i12 = c2.top;
                int i13 = rect.top;
                i4 = i12 > i13 ? (i12 - i13) + i7 : i7;
                int i14 = c2.right;
                int i15 = rect.right;
                if (i14 > i15) {
                    i8 -= i14 - i15;
                }
                int i16 = c2.bottom;
                int i17 = rect.bottom;
                if (i16 > i17) {
                    i5 = i9 - (i16 - i17);
                    this.f2761g.setBounds(i6, i4, i8, i5);
                }
            } else {
                i4 = i7;
            }
            i5 = i9;
            this.f2761g.setBounds(i6, i4, i8, i5);
        }
        Drawable drawable3 = this.f2756b;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i18 = thumbOffset - rect.left;
            int i19 = thumbOffset + this.D + rect.right;
            this.f2756b.setBounds(i18, i7, i19, i9);
            Drawable background = getBackground();
            if (background != null) {
                androidx.core.graphics.drawable.a.k(background, i18, i7, i19, i9);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f4, float f5) {
        super.drawableHotspotChanged(f4, f5);
        Drawable drawable = this.f2756b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, f4, f5);
        }
        Drawable drawable2 = this.f2761g;
        if (drawable2 != null) {
            androidx.core.graphics.drawable.a.j(drawable2, f4, f5);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2756b;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f2761g;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!a1.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.B;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f2768n : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (a1.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.B;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f2768n : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.j.o(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f2774t;
    }

    public boolean getSplitTrack() {
        return this.f2769o;
    }

    public int getSwitchMinWidth() {
        return this.f2767m;
    }

    public int getSwitchPadding() {
        return this.f2768n;
    }

    public CharSequence getTextOff() {
        return this.f2772r;
    }

    public CharSequence getTextOn() {
        return this.f2770p;
    }

    public Drawable getThumbDrawable() {
        return this.f2756b;
    }

    protected final float getThumbPosition() {
        return this.A;
    }

    public int getThumbTextPadding() {
        return this.f2766l;
    }

    public ColorStateList getThumbTintList() {
        return this.f2757c;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f2758d;
    }

    public Drawable getTrackDrawable() {
        return this.f2761g;
    }

    public ColorStateList getTrackTintList() {
        return this.f2762h;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f2763i;
    }

    void j() {
        setTextOnInternal(this.f2770p);
        setTextOffInternal(this.f2772r);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2756b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2761g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.O;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.O.end();
        this.O = null;
    }

    public void m(Context context, int i4) {
        p0 s4 = p0.s(context, i4, g.j.U2);
        ColorStateList c2 = s4.c(g.j.Y2);
        if (c2 != null) {
            this.K = c2;
        } else {
            this.K = getTextColors();
        }
        int e4 = s4.e(g.j.V2, 0);
        if (e4 != 0) {
            float f4 = e4;
            if (f4 != this.J.getTextSize()) {
                this.J.setTextSize(f4);
                requestLayout();
            }
        }
        o(s4.j(g.j.W2, -1), s4.j(g.j.X2, -1));
        if (s4.a(g.j.d3, false)) {
            this.N = new k.a(getContext());
        } else {
            this.N = null;
        }
        setTextOnInternal(this.f2770p);
        setTextOffInternal(this.f2772r);
        s4.w();
    }

    public void n(Typeface typeface, int i4) {
        if (i4 <= 0) {
            this.J.setFakeBoldText(false);
            this.J.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i4) : Typeface.create(typeface, i4);
            setSwitchTypeface(defaultFromStyle);
            int i5 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i4;
            this.J.setFakeBoldText((i5 & 1) != 0);
            this.J.setTextSkewX((i5 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i4) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i4 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, U);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.S;
        Drawable drawable = this.f2761g;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i4 = this.F;
        int i5 = this.H;
        int i6 = i4 + rect.top;
        int i7 = i5 - rect.bottom;
        Drawable drawable2 = this.f2756b;
        if (drawable != null) {
            if (!this.f2769o || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect c2 = z.c(drawable2);
                drawable2.copyBounds(rect);
                rect.left += c2.left;
                rect.right -= c2.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.L : this.M;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.K;
            if (colorStateList != null) {
                this.J.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.J.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i6 + i7) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f2770p : this.f2772r;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int i8;
        int width;
        int i9;
        int i10;
        int i11;
        int i12;
        super.onLayout(z4, i4, i5, i6, i7);
        int i13 = 0;
        if (this.f2756b != null) {
            Rect rect = this.S;
            Drawable drawable = this.f2761g;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect c2 = z.c(this.f2756b);
            i8 = Math.max(0, c2.left - rect.left);
            i13 = Math.max(0, c2.right - rect.right);
        } else {
            i8 = 0;
        }
        if (a1.b(this)) {
            i9 = getPaddingLeft() + i8;
            width = ((this.B + i9) - i8) - i13;
        } else {
            width = (getWidth() - getPaddingRight()) - i13;
            i9 = (width - this.B) + i8 + i13;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i10 = this.C;
            i11 = paddingTop - (i10 / 2);
        } else {
            if (gravity == 80) {
                i12 = getHeight() - getPaddingBottom();
                i11 = i12 - this.C;
                this.E = i9;
                this.F = i11;
                this.H = i12;
                this.G = width;
            }
            i11 = getPaddingTop();
            i10 = this.C;
        }
        i12 = i10 + i11;
        this.E = i9;
        this.F = i11;
        this.H = i12;
        this.G = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        if (this.f2774t) {
            if (this.L == null) {
                this.L = i(this.f2771q);
            }
            if (this.M == null) {
                this.M = i(this.f2773s);
            }
        }
        Rect rect = this.S;
        Drawable drawable = this.f2756b;
        int i8 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i6 = (this.f2756b.getIntrinsicWidth() - rect.left) - rect.right;
            i7 = this.f2756b.getIntrinsicHeight();
        } else {
            i6 = 0;
            i7 = 0;
        }
        this.D = Math.max(this.f2774t ? Math.max(this.L.getWidth(), this.M.getWidth()) + (this.f2766l * 2) : 0, i6);
        Drawable drawable2 = this.f2761g;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i8 = this.f2761g.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i9 = rect.left;
        int i10 = rect.right;
        Drawable drawable3 = this.f2756b;
        if (drawable3 != null) {
            Rect c2 = z.c(drawable3);
            i9 = Math.max(i9, c2.left);
            i10 = Math.max(i10, c2.right);
        }
        int max = this.I ? Math.max(this.f2767m, (this.D * 2) + i9 + i10) : this.f2767m;
        int max2 = Math.max(i8, i7);
        this.B = max;
        this.C = max2;
        super.onMeasure(i4, i5);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f2770p : this.f2772r;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r0 != 3) goto L44;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.f2779y
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L9d
            r2 = 2
            if (r0 == r1) goto L89
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L89
            goto Lb7
        L16:
            int r0 = r6.f2775u
            if (r0 == r1) goto L55
            if (r0 == r2) goto L1e
            goto Lb7
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f2777w
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L32
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3b
        L32:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L38
            r2 = r3
            goto L3b
        L38:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = r0
        L3b:
            boolean r0 = androidx.appcompat.widget.a1.b(r6)
            if (r0 == 0) goto L42
            float r2 = -r2
        L42:
            float r0 = r6.A
            float r0 = r0 + r2
            float r0 = f(r0, r4, r3)
            float r2 = r6.A
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L54
            r6.f2777w = r7
            r6.setThumbPosition(r0)
        L54:
            return r1
        L55:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f2777w
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f2776v
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7b
            float r4 = r6.f2778x
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f2776v
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb7
        L7b:
            r6.f2775u = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f2777w = r0
            r6.f2778x = r3
            return r1
        L89:
            int r0 = r6.f2775u
            if (r0 != r2) goto L94
            r6.q(r7)
            super.onTouchEvent(r7)
            return r1
        L94:
            r0 = 0
            r6.f2775u = r0
            android.view.VelocityTracker r0 = r6.f2779y
            r0.clear()
            goto Lb7
        L9d:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb7
            boolean r3 = r6.h(r0, r2)
            if (r3 == 0) goto Lb7
            r6.f2775u = r1
            r6.f2777w = r0
            r6.f2778x = r2
        Lb7:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().d(z4);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        super.setChecked(z4);
        boolean isChecked = isChecked();
        if (isChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            a(isChecked);
        } else {
            d();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.j.p(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        getEmojiTextViewHelper().e(z4);
        setTextOnInternal(this.f2770p);
        setTextOffInternal(this.f2772r);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z4) {
        this.I = z4;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z4) {
        if (this.f2774t != z4) {
            this.f2774t = z4;
            requestLayout();
            if (z4) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z4) {
        this.f2769o = z4;
        invalidate();
    }

    public void setSwitchMinWidth(int i4) {
        this.f2767m = i4;
        requestLayout();
    }

    public void setSwitchPadding(int i4) {
        this.f2768n = i4;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.J.getTypeface() == null || this.J.getTypeface().equals(typeface)) && (this.J.getTypeface() != null || typeface == null)) {
            return;
        }
        this.J.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2756b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2756b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f4) {
        this.A = f4;
        invalidate();
    }

    public void setThumbResource(int i4) {
        setThumbDrawable(h.a.b(getContext(), i4));
    }

    public void setThumbTextPadding(int i4) {
        this.f2766l = i4;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f2757c = colorStateList;
        this.f2759e = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f2758d = mode;
        this.f2760f = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2761g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2761g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i4) {
        setTrackDrawable(h.a.b(getContext(), i4));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f2762h = colorStateList;
        this.f2764j = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f2763i = mode;
        this.f2765k = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2756b || drawable == this.f2761g;
    }
}
