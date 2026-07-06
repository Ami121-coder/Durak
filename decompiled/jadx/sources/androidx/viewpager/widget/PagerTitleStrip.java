package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.widget.j;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.e
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: p, reason: collision with root package name */
    private static final int[] f8371p = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* renamed from: q, reason: collision with root package name */
    private static final int[] f8372q = {R.attr.textAllCaps};

    /* renamed from: b, reason: collision with root package name */
    ViewPager f8373b;

    /* renamed from: c, reason: collision with root package name */
    TextView f8374c;

    /* renamed from: d, reason: collision with root package name */
    TextView f8375d;

    /* renamed from: e, reason: collision with root package name */
    TextView f8376e;

    /* renamed from: f, reason: collision with root package name */
    private int f8377f;

    /* renamed from: g, reason: collision with root package name */
    float f8378g;

    /* renamed from: h, reason: collision with root package name */
    private int f8379h;

    /* renamed from: i, reason: collision with root package name */
    private int f8380i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8381j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8382k;

    /* renamed from: l, reason: collision with root package name */
    private final a f8383l;

    /* renamed from: m, reason: collision with root package name */
    private WeakReference f8384m;

    /* renamed from: n, reason: collision with root package name */
    private int f8385n;

    /* renamed from: o, reason: collision with root package name */
    int f8386o;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends DataSetObserver implements ViewPager.i, ViewPager.h {
        private int a;

        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            PagerTitleStrip.this.b(aVar, aVar2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.c(pagerTitleStrip.f8373b.getCurrentItem(), PagerTitleStrip.this.f8373b.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f4 = pagerTitleStrip2.f8378g;
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            pagerTitleStrip2.d(pagerTitleStrip2.f8373b.getCurrentItem(), f4, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i4) {
            this.a = i4;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i4, float f4, int i5) {
            if (f4 > 0.5f) {
                i4++;
            }
            PagerTitleStrip.this.d(i4, f4, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i4) {
            if (this.a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.c(pagerTitleStrip.f8373b.getCurrentItem(), PagerTitleStrip.this.f8373b.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f4 = pagerTitleStrip2.f8378g;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                pagerTitleStrip2.d(pagerTitleStrip2.f8373b.getCurrentItem(), f4, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends SingleLineTransformationMethod {
        private Locale a;

        b(Context context) {
            this.a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.a);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8377f = -1;
        this.f8378g = -1.0f;
        this.f8383l = new a();
        TextView textView = new TextView(context);
        this.f8374c = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f8375d = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f8376e = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8371p);
        boolean z4 = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            j.m(this.f8374c, resourceId);
            j.m(this.f8375d, resourceId);
            j.m(this.f8376e, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            a(0, dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f8374c.setTextColor(color);
            this.f8375d.setTextColor(color);
            this.f8376e.setTextColor(color);
        }
        this.f8380i = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f8386o = this.f8375d.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextView textView4 = this.f8374c;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.f8375d.setEllipsize(truncateAt);
        this.f8376e.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f8372q);
            z4 = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        if (z4) {
            setSingleLineAllCaps(this.f8374c);
            setSingleLineAllCaps(this.f8375d);
            setSingleLineAllCaps(this.f8376e);
        } else {
            this.f8374c.setSingleLine();
            this.f8375d.setSingleLine();
            this.f8376e.setSingleLine();
        }
        this.f8379h = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new b(textView.getContext()));
    }

    public void a(int i4, float f4) {
        this.f8374c.setTextSize(i4, f4);
        this.f8375d.setTextSize(i4, f4);
        this.f8376e.setTextSize(i4, f4);
    }

    void b(androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
        if (aVar != null) {
            aVar.unregisterDataSetObserver(this.f8383l);
            this.f8384m = null;
        }
        if (aVar2 != null) {
            aVar2.registerDataSetObserver(this.f8383l);
            this.f8384m = new WeakReference(aVar2);
        }
        ViewPager viewPager = this.f8373b;
        if (viewPager != null) {
            this.f8377f = -1;
            this.f8378g = -1.0f;
            c(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    void c(int i4, androidx.viewpager.widget.a aVar) {
        int count = aVar != null ? aVar.getCount() : 0;
        this.f8381j = true;
        CharSequence charSequence = null;
        this.f8374c.setText((i4 < 1 || aVar == null) ? null : aVar.getPageTitle(i4 - 1));
        this.f8375d.setText((aVar == null || i4 >= count) ? null : aVar.getPageTitle(i4));
        int i5 = i4 + 1;
        if (i5 < count && aVar != null) {
            charSequence = aVar.getPageTitle(i5);
        }
        this.f8376e.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), RecyclerView.UNDEFINED_DURATION);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), RecyclerView.UNDEFINED_DURATION);
        this.f8374c.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f8375d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f8376e.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f8377f = i4;
        if (!this.f8382k) {
            d(i4, this.f8378g, false);
        }
        this.f8381j = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i4, float f4, boolean z4) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (i4 != this.f8377f) {
            c(i4, this.f8373b.getAdapter());
        } else if (!z4 && f4 == this.f8378g) {
            return;
        }
        this.f8382k = true;
        int measuredWidth = this.f8374c.getMeasuredWidth();
        int measuredWidth2 = this.f8375d.getMeasuredWidth();
        int measuredWidth3 = this.f8376e.getMeasuredWidth();
        int i9 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i10 = paddingRight + i9;
        int i11 = (width - (paddingLeft + i9)) - i10;
        float f5 = 0.5f + f4;
        if (f5 > 1.0f) {
            f5 -= 1.0f;
        }
        int i12 = ((width - i10) - ((int) (i11 * f5))) - i9;
        int i13 = measuredWidth2 + i12;
        int baseline = this.f8374c.getBaseline();
        int baseline2 = this.f8375d.getBaseline();
        int baseline3 = this.f8376e.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i14 = max - baseline;
        int i15 = max - baseline2;
        int i16 = max - baseline3;
        int max2 = Math.max(Math.max(this.f8374c.getMeasuredHeight() + i14, this.f8375d.getMeasuredHeight() + i15), this.f8376e.getMeasuredHeight() + i16);
        int i17 = this.f8380i & 112;
        if (i17 == 16) {
            i5 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else {
            if (i17 != 80) {
                i6 = i14 + paddingTop;
                i7 = i15 + paddingTop;
                i8 = paddingTop + i16;
                TextView textView = this.f8375d;
                textView.layout(i12, i7, i13, textView.getMeasuredHeight() + i7);
                int min = Math.min(paddingLeft, (i12 - this.f8379h) - measuredWidth);
                TextView textView2 = this.f8374c;
                textView2.layout(min, i6, measuredWidth + min, textView2.getMeasuredHeight() + i6);
                int max3 = Math.max((width - paddingRight) - measuredWidth3, i13 + this.f8379h);
                TextView textView3 = this.f8376e;
                textView3.layout(max3, i8, max3 + measuredWidth3, textView3.getMeasuredHeight() + i8);
                this.f8378g = f4;
                this.f8382k = false;
            }
            i5 = (height - paddingBottom) - max2;
        }
        i6 = i14 + i5;
        i7 = i15 + i5;
        i8 = i5 + i16;
        TextView textView4 = this.f8375d;
        textView4.layout(i12, i7, i13, textView4.getMeasuredHeight() + i7);
        int min2 = Math.min(paddingLeft, (i12 - this.f8379h) - measuredWidth);
        TextView textView22 = this.f8374c;
        textView22.layout(min2, i6, measuredWidth + min2, textView22.getMeasuredHeight() + i6);
        int max32 = Math.max((width - paddingRight) - measuredWidth3, i13 + this.f8379h);
        TextView textView32 = this.f8376e;
        textView32.layout(max32, i8, max32 + measuredWidth3, textView32.getMeasuredHeight() + i8);
        this.f8378g = f4;
        this.f8382k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f8379h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        viewPager.setInternalPageChangeListener(this.f8383l);
        viewPager.addOnAdapterChangeListener(this.f8383l);
        this.f8373b = viewPager;
        WeakReference weakReference = this.f8384m;
        b(weakReference != null ? (androidx.viewpager.widget.a) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f8373b;
        if (viewPager != null) {
            b(viewPager.getAdapter(), null);
            this.f8373b.setInternalPageChangeListener(null);
            this.f8373b.removeOnAdapterChangeListener(this.f8383l);
            this.f8373b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        if (this.f8373b != null) {
            float f4 = this.f8378g;
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            d(this.f8377f, f4, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int max;
        if (View.MeasureSpec.getMode(i4) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i4);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, (int) (size * 0.2f), -2);
        this.f8374c.measure(childMeasureSpec2, childMeasureSpec);
        this.f8375d.measure(childMeasureSpec2, childMeasureSpec);
        this.f8376e.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i5) == 1073741824) {
            max = View.MeasureSpec.getSize(i5);
        } else {
            max = Math.max(getMinHeight(), this.f8375d.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(max, i5, this.f8375d.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f8381j) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i4) {
        this.f8380i = i4;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f4) {
        int i4 = ((int) (f4 * 255.0f)) & 255;
        this.f8385n = i4;
        int i5 = (i4 << 24) | (this.f8386o & 16777215);
        this.f8374c.setTextColor(i5);
        this.f8376e.setTextColor(i5);
    }

    public void setTextColor(int i4) {
        this.f8386o = i4;
        this.f8375d.setTextColor(i4);
        int i5 = (this.f8385n << 24) | (this.f8386o & 16777215);
        this.f8374c.setTextColor(i5);
        this.f8376e.setTextColor(i5);
    }

    public void setTextSpacing(int i4) {
        this.f8379h = i4;
        requestLayout();
    }
}
