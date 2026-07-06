package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.widget.e;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import java.util.Objects;

/* loaded from: classes.dex */
public class MotionLabel extends View implements c {
    private boolean A;
    private float B;
    private float C;
    private float D;
    private Drawable E;
    Matrix F;
    private Bitmap G;
    private BitmapShader H;
    private Matrix I;
    private float J;
    private float K;
    private float L;
    private float M;
    Paint N;
    private int O;
    Rect P;
    Paint Q;
    float R;
    float S;
    float T;
    float U;
    float V;

    /* renamed from: b, reason: collision with root package name */
    TextPaint f3995b;

    /* renamed from: c, reason: collision with root package name */
    Path f3996c;

    /* renamed from: d, reason: collision with root package name */
    private int f3997d;

    /* renamed from: e, reason: collision with root package name */
    private int f3998e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3999f;

    /* renamed from: g, reason: collision with root package name */
    private float f4000g;

    /* renamed from: h, reason: collision with root package name */
    private float f4001h;

    /* renamed from: i, reason: collision with root package name */
    ViewOutlineProvider f4002i;

    /* renamed from: j, reason: collision with root package name */
    RectF f4003j;

    /* renamed from: k, reason: collision with root package name */
    private float f4004k;

    /* renamed from: l, reason: collision with root package name */
    private float f4005l;

    /* renamed from: m, reason: collision with root package name */
    private int f4006m;

    /* renamed from: n, reason: collision with root package name */
    private int f4007n;

    /* renamed from: o, reason: collision with root package name */
    private float f4008o;

    /* renamed from: p, reason: collision with root package name */
    private String f4009p;

    /* renamed from: q, reason: collision with root package name */
    boolean f4010q;

    /* renamed from: r, reason: collision with root package name */
    private Rect f4011r;

    /* renamed from: s, reason: collision with root package name */
    private int f4012s;

    /* renamed from: t, reason: collision with root package name */
    private int f4013t;

    /* renamed from: u, reason: collision with root package name */
    private int f4014u;

    /* renamed from: v, reason: collision with root package name */
    private int f4015v;

    /* renamed from: w, reason: collision with root package name */
    private String f4016w;

    /* renamed from: x, reason: collision with root package name */
    private Layout f4017x;

    /* renamed from: y, reason: collision with root package name */
    private int f4018y;

    /* renamed from: z, reason: collision with root package name */
    private int f4019z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), (Math.min(r3, r4) * MotionLabel.this.f4000g) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.f4001h);
        }
    }

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3995b = new TextPaint();
        this.f3996c = new Path();
        this.f3997d = MeshBuilder.MAX_INDEX;
        this.f3998e = MeshBuilder.MAX_INDEX;
        this.f3999f = false;
        this.f4000g = 0.0f;
        this.f4001h = Float.NaN;
        this.f4004k = 48.0f;
        this.f4005l = Float.NaN;
        this.f4008o = 0.0f;
        this.f4009p = "Hello World";
        this.f4010q = true;
        this.f4011r = new Rect();
        this.f4012s = 1;
        this.f4013t = 1;
        this.f4014u = 1;
        this.f4015v = 1;
        this.f4018y = 8388659;
        this.f4019z = 0;
        this.A = false;
        this.J = Float.NaN;
        this.K = Float.NaN;
        this.L = 0.0f;
        this.M = 0.0f;
        this.N = new Paint();
        this.O = 0;
        this.S = Float.NaN;
        this.T = Float.NaN;
        this.U = Float.NaN;
        this.V = Float.NaN;
        g(context, attributeSet);
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3995b = new TextPaint();
        this.f3996c = new Path();
        this.f3997d = MeshBuilder.MAX_INDEX;
        this.f3998e = MeshBuilder.MAX_INDEX;
        this.f3999f = false;
        this.f4000g = 0.0f;
        this.f4001h = Float.NaN;
        this.f4004k = 48.0f;
        this.f4005l = Float.NaN;
        this.f4008o = 0.0f;
        this.f4009p = "Hello World";
        this.f4010q = true;
        this.f4011r = new Rect();
        this.f4012s = 1;
        this.f4013t = 1;
        this.f4014u = 1;
        this.f4015v = 1;
        this.f4018y = 8388659;
        this.f4019z = 0;
        this.A = false;
        this.J = Float.NaN;
        this.K = Float.NaN;
        this.L = 0.0f;
        this.M = 0.0f;
        this.N = new Paint();
        this.O = 0;
        this.S = Float.NaN;
        this.T = Float.NaN;
        this.U = Float.NaN;
        this.V = Float.NaN;
        g(context, attributeSet);
    }

    private void d(float f4, float f5, float f6, float f7) {
        if (this.I == null) {
            return;
        }
        this.C = f6 - f4;
        this.D = f7 - f5;
        k();
    }

    private void g(Context context, AttributeSet attributeSet) {
        setUpTheme(context);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.q9);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.w9) {
                    setText(obtainStyledAttributes.getText(index));
                } else if (index == e.x9) {
                    this.f4016w = obtainStyledAttributes.getString(index);
                } else if (index == e.B9) {
                    this.f4005l = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f4005l);
                } else if (index == e.r9) {
                    this.f4004k = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f4004k);
                } else if (index == e.t9) {
                    this.f4006m = obtainStyledAttributes.getInt(index, this.f4006m);
                } else if (index == e.s9) {
                    this.f4007n = obtainStyledAttributes.getInt(index, this.f4007n);
                } else if (index == e.u9) {
                    this.f3997d = obtainStyledAttributes.getColor(index, this.f3997d);
                } else if (index == e.z9) {
                    float dimension = obtainStyledAttributes.getDimension(index, this.f4001h);
                    this.f4001h = dimension;
                    setRound(dimension);
                } else if (index == e.A9) {
                    float f4 = obtainStyledAttributes.getFloat(index, this.f4000g);
                    this.f4000g = f4;
                    setRoundPercent(f4);
                } else if (index == e.v9) {
                    setGravity(obtainStyledAttributes.getInt(index, -1));
                } else if (index == e.y9) {
                    this.f4019z = obtainStyledAttributes.getInt(index, 0);
                } else if (index == e.H9) {
                    this.f3998e = obtainStyledAttributes.getInt(index, this.f3998e);
                    this.f3999f = true;
                } else if (index == e.I9) {
                    this.f4008o = obtainStyledAttributes.getDimension(index, this.f4008o);
                    this.f3999f = true;
                } else if (index == e.C9) {
                    this.E = obtainStyledAttributes.getDrawable(index);
                    this.f3999f = true;
                } else if (index == e.D9) {
                    this.S = obtainStyledAttributes.getFloat(index, this.S);
                } else if (index == e.E9) {
                    this.T = obtainStyledAttributes.getFloat(index, this.T);
                } else if (index == e.J9) {
                    this.L = obtainStyledAttributes.getFloat(index, this.L);
                } else if (index == e.K9) {
                    this.M = obtainStyledAttributes.getFloat(index, this.M);
                } else if (index == e.F9) {
                    this.V = obtainStyledAttributes.getFloat(index, this.V);
                } else if (index == e.G9) {
                    this.U = obtainStyledAttributes.getFloat(index, this.U);
                } else if (index == e.M9) {
                    this.J = obtainStyledAttributes.getDimension(index, this.J);
                } else if (index == e.N9) {
                    this.K = obtainStyledAttributes.getDimension(index, this.K);
                } else if (index == e.L9) {
                    this.O = obtainStyledAttributes.getInt(index, this.O);
                }
            }
            obtainStyledAttributes.recycle();
        }
        j();
        i();
    }

    private float getHorizontalOffset() {
        float f4 = Float.isNaN(this.f4005l) ? 1.0f : this.f4004k / this.f4005l;
        TextPaint textPaint = this.f3995b;
        String str = this.f4009p;
        return (((((Float.isNaN(this.C) ? getMeasuredWidth() : this.C) - getPaddingLeft()) - getPaddingRight()) - (f4 * textPaint.measureText(str, 0, str.length()))) * (this.L + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f4 = Float.isNaN(this.f4005l) ? 1.0f : this.f4004k / this.f4005l;
        Paint.FontMetrics fontMetrics = this.f3995b.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.D) ? getMeasuredHeight() : this.D) - getPaddingTop()) - getPaddingBottom();
        float f5 = fontMetrics.descent;
        float f6 = fontMetrics.ascent;
        return (((measuredHeight - ((f5 - f6) * f4)) * (1.0f - this.M)) / 2.0f) - (f4 * f6);
    }

    private void h(String str, int i4, int i5) {
        Typeface typeface;
        if (str != null) {
            typeface = Typeface.create(str, i5);
            if (typeface != null) {
                setTypeface(typeface);
                return;
            }
        } else {
            typeface = null;
        }
        if (i4 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i4 == 2) {
            typeface = Typeface.SERIF;
        } else if (i4 == 3) {
            typeface = Typeface.MONOSPACE;
        }
        if (i5 <= 0) {
            this.f3995b.setFakeBoldText(false);
            this.f3995b.setTextSkewX(0.0f);
            setTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
            setTypeface(defaultFromStyle);
            int i6 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i5;
            this.f3995b.setFakeBoldText((i6 & 1) != 0);
            this.f3995b.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    private void j() {
        if (this.E != null) {
            this.I = new Matrix();
            int intrinsicWidth = this.E.getIntrinsicWidth();
            int intrinsicHeight = this.E.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.K) ? 128 : (int) this.K;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.J) ? 128 : (int) this.J;
            }
            if (this.O != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.G = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.G);
            this.E.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.E.setFilterBitmap(true);
            this.E.draw(canvas);
            if (this.O != 0) {
                this.G = e(this.G, 4);
            }
            Bitmap bitmap = this.G;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.H = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    private void k() {
        float f4 = Float.isNaN(this.S) ? 0.0f : this.S;
        float f5 = Float.isNaN(this.T) ? 0.0f : this.T;
        float f6 = Float.isNaN(this.U) ? 1.0f : this.U;
        float f7 = Float.isNaN(this.V) ? 0.0f : this.V;
        this.I.reset();
        float width = this.G.getWidth();
        float height = this.G.getHeight();
        float f8 = Float.isNaN(this.K) ? this.C : this.K;
        float f9 = Float.isNaN(this.J) ? this.D : this.J;
        float f10 = f6 * (width * f9 < height * f8 ? f8 / width : f9 / height);
        this.I.postScale(f10, f10);
        float f11 = width * f10;
        float f12 = f8 - f11;
        float f13 = f10 * height;
        float f14 = f9 - f13;
        if (!Float.isNaN(this.J)) {
            f14 = this.J / 2.0f;
        }
        if (!Float.isNaN(this.K)) {
            f12 = this.K / 2.0f;
        }
        this.I.postTranslate((((f4 * f12) + f8) - f11) * 0.5f, (((f5 * f14) + f9) - f13) * 0.5f);
        this.I.postRotate(f7, f8 / 2.0f, f9 / 2.0f);
        this.H.setLocalMatrix(this.I);
    }

    private void setUpTheme(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(g.a.f9069v, typedValue, true);
        TextPaint textPaint = this.f3995b;
        int i4 = typedValue.data;
        this.f3997d = i4;
        textPaint.setColor(i4);
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void a(float f4, float f5, float f6, float f7) {
        int i4 = (int) (f4 + 0.5f);
        this.B = f4 - i4;
        int i5 = (int) (f6 + 0.5f);
        int i6 = i5 - i4;
        int i7 = (int) (f7 + 0.5f);
        int i8 = (int) (0.5f + f5);
        int i9 = i7 - i8;
        float f8 = f6 - f4;
        this.C = f8;
        float f9 = f7 - f5;
        this.D = f9;
        d(f4, f5, f6, f7);
        if (getMeasuredHeight() == i9 && getMeasuredWidth() == i6) {
            super.layout(i4, i8, i5, i7);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
            super.layout(i4, i8, i5, i7);
        }
        if (this.A) {
            if (this.P == null) {
                this.Q = new Paint();
                this.P = new Rect();
                this.Q.set(this.f3995b);
                this.R = this.Q.getTextSize();
            }
            this.C = f8;
            this.D = f9;
            Paint paint = this.Q;
            String str = this.f4009p;
            paint.getTextBounds(str, 0, str.length(), this.P);
            float height = this.P.height() * 1.3f;
            float f10 = (f8 - this.f4013t) - this.f4012s;
            float f11 = (f9 - this.f4015v) - this.f4014u;
            float width = this.P.width();
            if (width * f11 > height * f10) {
                this.f3995b.setTextSize((this.R * f10) / width);
            } else {
                this.f3995b.setTextSize((this.R * f11) / height);
            }
            if (this.f3999f || !Float.isNaN(this.f4005l)) {
                f(Float.isNaN(this.f4005l) ? 1.0f : this.f4004k / this.f4005l);
            }
        }
    }

    Bitmap e(Bitmap bitmap, int i4) {
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i5 = 0; i5 < i4 && width >= 32 && height >= 32; i5++) {
            width /= 2;
            height /= 2;
            createScaledBitmap = Bitmap.createScaledBitmap(createScaledBitmap, width, height, true);
        }
        return createScaledBitmap;
    }

    void f(float f4) {
        if (this.f3999f || f4 != 1.0f) {
            this.f3996c.reset();
            String str = this.f4009p;
            int length = str.length();
            this.f3995b.getTextBounds(str, 0, length, this.f4011r);
            this.f3995b.getTextPath(str, 0, length, 0.0f, 0.0f, this.f3996c);
            if (f4 != 1.0f) {
                Log.v("MotionLabel", androidx.constraintlayout.motion.widget.a.a() + " scale " + f4);
                Matrix matrix = new Matrix();
                matrix.postScale(f4, f4);
                this.f3996c.transform(matrix);
            }
            Rect rect = this.f4011r;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.f4010q = false;
        }
    }

    public float getRound() {
        return this.f4001h;
    }

    public float getRoundPercent() {
        return this.f4000g;
    }

    public float getScaleFromTextSize() {
        return this.f4005l;
    }

    public float getTextBackgroundPanX() {
        return this.S;
    }

    public float getTextBackgroundPanY() {
        return this.T;
    }

    public float getTextBackgroundRotate() {
        return this.V;
    }

    public float getTextBackgroundZoom() {
        return this.U;
    }

    public int getTextOutlineColor() {
        return this.f3998e;
    }

    public float getTextPanX() {
        return this.L;
    }

    public float getTextPanY() {
        return this.M;
    }

    public float getTextureHeight() {
        return this.J;
    }

    public float getTextureWidth() {
        return this.K;
    }

    public Typeface getTypeface() {
        return this.f3995b.getTypeface();
    }

    void i() {
        this.f4012s = getPaddingLeft();
        this.f4013t = getPaddingRight();
        this.f4014u = getPaddingTop();
        this.f4015v = getPaddingBottom();
        h(this.f4016w, this.f4007n, this.f4006m);
        this.f3995b.setColor(this.f3997d);
        this.f3995b.setStrokeWidth(this.f4008o);
        this.f3995b.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f3995b.setFlags(128);
        setTextSize(this.f4004k);
        this.f3995b.setAntiAlias(true);
    }

    @Override // android.view.View
    public void layout(int i4, int i5, int i6, int i7) {
        super.layout(i4, i5, i6, i7);
        boolean isNaN = Float.isNaN(this.f4005l);
        float f4 = isNaN ? 1.0f : this.f4004k / this.f4005l;
        this.C = i6 - i4;
        this.D = i7 - i5;
        if (this.A) {
            if (this.P == null) {
                this.Q = new Paint();
                this.P = new Rect();
                this.Q.set(this.f3995b);
                this.R = this.Q.getTextSize();
            }
            Paint paint = this.Q;
            String str = this.f4009p;
            paint.getTextBounds(str, 0, str.length(), this.P);
            int width = this.P.width();
            int height = (int) (this.P.height() * 1.3f);
            float f5 = (this.C - this.f4013t) - this.f4012s;
            float f6 = (this.D - this.f4015v) - this.f4014u;
            if (isNaN) {
                float f7 = width;
                float f8 = height;
                if (f7 * f6 > f8 * f5) {
                    this.f3995b.setTextSize((this.R * f5) / f7);
                } else {
                    this.f3995b.setTextSize((this.R * f6) / f8);
                }
            } else {
                float f9 = width;
                float f10 = height;
                f4 = f9 * f6 > f10 * f5 ? f5 / f9 : f6 / f10;
            }
        }
        if (this.f3999f || !isNaN) {
            d(i4, i5, i6, i7);
            f(f4);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f4 = Float.isNaN(this.f4005l) ? 1.0f : this.f4004k / this.f4005l;
        super.onDraw(canvas);
        if (!this.f3999f && f4 == 1.0f) {
            canvas.drawText(this.f4009p, this.B + this.f4012s + getHorizontalOffset(), this.f4014u + getVerticalOffset(), this.f3995b);
            return;
        }
        if (this.f4010q) {
            f(f4);
        }
        if (this.F == null) {
            this.F = new Matrix();
        }
        if (!this.f3999f) {
            float horizontalOffset = this.f4012s + getHorizontalOffset();
            float verticalOffset = this.f4014u + getVerticalOffset();
            this.F.reset();
            this.F.preTranslate(horizontalOffset, verticalOffset);
            this.f3996c.transform(this.F);
            this.f3995b.setColor(this.f3997d);
            this.f3995b.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f3995b.setStrokeWidth(this.f4008o);
            canvas.drawPath(this.f3996c, this.f3995b);
            this.F.reset();
            this.F.preTranslate(-horizontalOffset, -verticalOffset);
            this.f3996c.transform(this.F);
            return;
        }
        this.N.set(this.f3995b);
        this.F.reset();
        float horizontalOffset2 = this.f4012s + getHorizontalOffset();
        float verticalOffset2 = this.f4014u + getVerticalOffset();
        this.F.postTranslate(horizontalOffset2, verticalOffset2);
        this.F.preScale(f4, f4);
        this.f3996c.transform(this.F);
        if (this.H != null) {
            this.f3995b.setFilterBitmap(true);
            this.f3995b.setShader(this.H);
        } else {
            this.f3995b.setColor(this.f3997d);
        }
        this.f3995b.setStyle(Paint.Style.FILL);
        this.f3995b.setStrokeWidth(this.f4008o);
        canvas.drawPath(this.f3996c, this.f3995b);
        if (this.H != null) {
            this.f3995b.setShader(null);
        }
        this.f3995b.setColor(this.f3998e);
        this.f3995b.setStyle(Paint.Style.STROKE);
        this.f3995b.setStrokeWidth(this.f4008o);
        canvas.drawPath(this.f3996c, this.f3995b);
        this.F.reset();
        this.F.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.f3996c.transform(this.F);
        this.f3995b.set(this.N);
    }

    @Override // android.view.View
    protected void onMeasure(int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i4);
        int size2 = View.MeasureSpec.getSize(i5);
        this.A = false;
        this.f4012s = getPaddingLeft();
        this.f4013t = getPaddingRight();
        this.f4014u = getPaddingTop();
        this.f4015v = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.f3995b;
            String str = this.f4009p;
            textPaint.getTextBounds(str, 0, str.length(), this.f4011r);
            if (mode != 1073741824) {
                size = (int) (this.f4011r.width() + 0.99999f);
            }
            size += this.f4012s + this.f4013t;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.f3995b.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f4014u + this.f4015v + fontMetricsInt;
            }
        } else if (this.f4019z != 0) {
            this.A = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i4) {
        if ((i4 & 8388615) == 0) {
            i4 |= 8388611;
        }
        if ((i4 & 112) == 0) {
            i4 |= 48;
        }
        if (i4 != this.f4018y) {
            invalidate();
        }
        this.f4018y = i4;
        int i5 = i4 & 112;
        if (i5 == 48) {
            this.M = -1.0f;
        } else if (i5 != 80) {
            this.M = 0.0f;
        } else {
            this.M = 1.0f;
        }
        int i6 = i4 & 8388615;
        if (i6 != 3) {
            if (i6 != 5) {
                if (i6 != 8388611) {
                    if (i6 != 8388613) {
                        this.L = 0.0f;
                        return;
                    }
                }
            }
            this.L = 1.0f;
            return;
        }
        this.L = -1.0f;
    }

    public void setRound(float f4) {
        if (Float.isNaN(f4)) {
            this.f4001h = f4;
            float f5 = this.f4000g;
            this.f4000g = -1.0f;
            setRoundPercent(f5);
            return;
        }
        boolean z4 = this.f4001h != f4;
        this.f4001h = f4;
        if (f4 != 0.0f) {
            if (this.f3996c == null) {
                this.f3996c = new Path();
            }
            if (this.f4003j == null) {
                this.f4003j = new RectF();
            }
            if (this.f4002i == null) {
                b bVar = new b();
                this.f4002i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f4003j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3996c.reset();
            Path path = this.f3996c;
            RectF rectF = this.f4003j;
            float f6 = this.f4001h;
            path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f4) {
        boolean z4 = this.f4000g != f4;
        this.f4000g = f4;
        if (f4 != 0.0f) {
            if (this.f3996c == null) {
                this.f3996c = new Path();
            }
            if (this.f4003j == null) {
                this.f4003j = new RectF();
            }
            if (this.f4002i == null) {
                a aVar = new a();
                this.f4002i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f4000g) / 2.0f;
            this.f4003j.set(0.0f, 0.0f, width, height);
            this.f3996c.reset();
            this.f3996c.addRoundRect(this.f4003j, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f4) {
        this.f4005l = f4;
    }

    public void setText(CharSequence charSequence) {
        this.f4009p = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f4) {
        this.S = f4;
        k();
        invalidate();
    }

    public void setTextBackgroundPanY(float f4) {
        this.T = f4;
        k();
        invalidate();
    }

    public void setTextBackgroundRotate(float f4) {
        this.V = f4;
        k();
        invalidate();
    }

    public void setTextBackgroundZoom(float f4) {
        this.U = f4;
        k();
        invalidate();
    }

    public void setTextFillColor(int i4) {
        this.f3997d = i4;
        invalidate();
    }

    public void setTextOutlineColor(int i4) {
        this.f3998e = i4;
        this.f3999f = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f4) {
        this.f4008o = f4;
        this.f3999f = true;
        if (Float.isNaN(f4)) {
            this.f4008o = 1.0f;
            this.f3999f = false;
        }
        invalidate();
    }

    public void setTextPanX(float f4) {
        this.L = f4;
        invalidate();
    }

    public void setTextPanY(float f4) {
        this.M = f4;
        invalidate();
    }

    public void setTextSize(float f4) {
        this.f4004k = f4;
        TextPaint textPaint = this.f3995b;
        if (!Float.isNaN(this.f4005l)) {
            f4 = this.f4005l;
        }
        textPaint.setTextSize(f4);
        f(Float.isNaN(this.f4005l) ? 1.0f : this.f4004k / this.f4005l);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f4) {
        this.J = f4;
        k();
        invalidate();
    }

    public void setTextureWidth(float f4) {
        this.K = f4;
        k();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (Objects.equals(this.f3995b.getTypeface(), typeface)) {
            return;
        }
        this.f3995b.setTypeface(typeface);
        if (this.f4017x != null) {
            this.f4017x = null;
            requestLayout();
            invalidate();
        }
    }
}
