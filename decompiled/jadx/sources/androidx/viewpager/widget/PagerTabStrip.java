package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    private boolean A;
    private boolean B;
    private int C;
    private boolean D;
    private float E;
    private float F;
    private int G;

    /* renamed from: r, reason: collision with root package name */
    private int f8360r;

    /* renamed from: s, reason: collision with root package name */
    private int f8361s;

    /* renamed from: t, reason: collision with root package name */
    private int f8362t;

    /* renamed from: u, reason: collision with root package name */
    private int f8363u;

    /* renamed from: v, reason: collision with root package name */
    private int f8364v;

    /* renamed from: w, reason: collision with root package name */
    private int f8365w;

    /* renamed from: x, reason: collision with root package name */
    private final Paint f8366x;

    /* renamed from: y, reason: collision with root package name */
    private final Rect f8367y;

    /* renamed from: z, reason: collision with root package name */
    private int f8368z;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerTabStrip.this.f8373b.setCurrentItem(r2.getCurrentItem() - 1);
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f8373b;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f8366x = paint;
        this.f8367y = new Rect();
        this.f8368z = 255;
        this.A = false;
        this.B = false;
        int i4 = this.f8386o;
        this.f8360r = i4;
        paint.setColor(i4);
        float f4 = context.getResources().getDisplayMetrics().density;
        this.f8361s = (int) ((3.0f * f4) + 0.5f);
        this.f8362t = (int) ((6.0f * f4) + 0.5f);
        this.f8363u = (int) (64.0f * f4);
        this.f8365w = (int) ((16.0f * f4) + 0.5f);
        this.C = (int) ((1.0f * f4) + 0.5f);
        this.f8364v = (int) ((f4 * 32.0f) + 0.5f);
        this.G = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f8374c.setFocusable(true);
        this.f8374c.setOnClickListener(new a());
        this.f8376e.setFocusable(true);
        this.f8376e.setOnClickListener(new b());
        if (getBackground() == null) {
            this.A = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void d(int i4, float f4, boolean z4) {
        Rect rect = this.f8367y;
        int height = getHeight();
        int left = this.f8375d.getLeft() - this.f8365w;
        int right = this.f8375d.getRight() + this.f8365w;
        int i5 = height - this.f8361s;
        rect.set(left, i5, right, height);
        super.d(i4, f4, z4);
        this.f8368z = (int) (Math.abs(f4 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f8375d.getLeft() - this.f8365w, i5, this.f8375d.getRight() + this.f8365w, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f8364v);
    }

    public int getTabIndicatorColor() {
        return this.f8360r;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f8375d.getLeft() - this.f8365w;
        int right = this.f8375d.getRight() + this.f8365w;
        int i4 = height - this.f8361s;
        this.f8366x.setColor((this.f8368z << 24) | (this.f8360r & 16777215));
        float f4 = height;
        canvas.drawRect(left, i4, right, f4, this.f8366x);
        if (this.A) {
            this.f8366x.setColor((this.f8360r & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.C, getWidth() - getPaddingRight(), f4, this.f8366x);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.D) {
            return false;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        if (action == 0) {
            this.E = x4;
            this.F = y4;
            this.D = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x4 - this.E) > this.G || Math.abs(y4 - this.F) > this.G)) {
                this.D = true;
            }
        } else if (x4 < this.f8375d.getLeft() - this.f8365w) {
            ViewPager viewPager = this.f8373b;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x4 > this.f8375d.getRight() + this.f8365w) {
            ViewPager viewPager2 = this.f8373b;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i4) {
        super.setBackgroundColor(i4);
        if (this.B) {
            return;
        }
        this.A = (i4 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.B) {
            return;
        }
        this.A = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        if (this.B) {
            return;
        }
        this.A = i4 == 0;
    }

    public void setDrawFullUnderline(boolean z4) {
        this.A = z4;
        this.B = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i4, int i5, int i6, int i7) {
        int i8 = this.f8362t;
        if (i7 < i8) {
            i7 = i8;
        }
        super.setPadding(i4, i5, i6, i7);
    }

    public void setTabIndicatorColor(int i4) {
        this.f8360r = i4;
        this.f8366x.setColor(i4);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i4) {
        setTabIndicatorColor(androidx.core.content.a.getColor(getContext(), i4));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i4) {
        int i5 = this.f8363u;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setTextSpacing(i4);
    }
}
