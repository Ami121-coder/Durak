package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.e;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: e, reason: collision with root package name */
    private ImageFilterView.c f3941e;

    /* renamed from: f, reason: collision with root package name */
    private float f3942f;

    /* renamed from: g, reason: collision with root package name */
    private float f3943g;

    /* renamed from: h, reason: collision with root package name */
    private float f3944h;

    /* renamed from: i, reason: collision with root package name */
    private Path f3945i;

    /* renamed from: j, reason: collision with root package name */
    ViewOutlineProvider f3946j;

    /* renamed from: k, reason: collision with root package name */
    RectF f3947k;

    /* renamed from: l, reason: collision with root package name */
    Drawable[] f3948l;

    /* renamed from: m, reason: collision with root package name */
    LayerDrawable f3949m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3950n;

    /* renamed from: o, reason: collision with root package name */
    private Drawable f3951o;

    /* renamed from: p, reason: collision with root package name */
    private Drawable f3952p;

    /* renamed from: q, reason: collision with root package name */
    private float f3953q;

    /* renamed from: r, reason: collision with root package name */
    private float f3954r;

    /* renamed from: s, reason: collision with root package name */
    private float f3955s;

    /* renamed from: t, reason: collision with root package name */
    private float f3956t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.f3943g) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f3944h);
        }
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3941e = new ImageFilterView.c();
        this.f3942f = 0.0f;
        this.f3943g = 0.0f;
        this.f3944h = Float.NaN;
        this.f3948l = new Drawable[2];
        this.f3950n = true;
        this.f3951o = null;
        this.f3952p = null;
        this.f3953q = Float.NaN;
        this.f3954r = Float.NaN;
        this.f3955s = Float.NaN;
        this.f3956t = Float.NaN;
        c(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3941e = new ImageFilterView.c();
        this.f3942f = 0.0f;
        this.f3943g = 0.0f;
        this.f3944h = Float.NaN;
        this.f3948l = new Drawable[2];
        this.f3950n = true;
        this.f3951o = null;
        this.f3952p = null;
        this.f3953q = Float.NaN;
        this.f3954r = Float.NaN;
        this.f3955s = Float.NaN;
        this.f3956t = Float.NaN;
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.y5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f3951o = obtainStyledAttributes.getDrawable(e.z5);
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.C5) {
                    this.f3942f = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == e.L5) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.K5) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.B5) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.I5) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == e.J5) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.H5) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f3950n));
                } else if (index == e.D5) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f3953q));
                } else if (index == e.E5) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f3954r));
                } else if (index == e.F5) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.f3956t));
                } else if (index == e.G5) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f3955s));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f3952p = drawable;
            if (this.f3951o == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f3952p = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f3948l;
                    Drawable mutate = drawable2.mutate();
                    this.f3952p = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f3948l;
            Drawable mutate2 = getDrawable().mutate();
            this.f3952p = mutate2;
            drawableArr2[0] = mutate2;
            this.f3948l[1] = this.f3951o.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f3948l);
            this.f3949m = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f3942f * 255.0f));
            if (!this.f3950n) {
                this.f3949m.getDrawable(0).setAlpha((int) ((1.0f - this.f3942f) * 255.0f));
            }
            super.setImageDrawable(this.f3949m);
        }
    }

    private void d() {
        if (Float.isNaN(this.f3953q) && Float.isNaN(this.f3954r) && Float.isNaN(this.f3955s) && Float.isNaN(this.f3956t)) {
            return;
        }
        float f4 = Float.isNaN(this.f3953q) ? 0.0f : this.f3953q;
        float f5 = Float.isNaN(this.f3954r) ? 0.0f : this.f3954r;
        float f6 = Float.isNaN(this.f3955s) ? 1.0f : this.f3955s;
        float f7 = Float.isNaN(this.f3956t) ? 0.0f : this.f3956t;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f8 = f6 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f8, f8);
        float f9 = intrinsicWidth * f8;
        float f10 = f8 * intrinsicHeight;
        matrix.postTranslate((((f4 * (width - f9)) + width) - f9) * 0.5f, (((f5 * (height - f10)) + height) - f10) * 0.5f);
        matrix.postRotate(f7, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private void e() {
        if (Float.isNaN(this.f3953q) && Float.isNaN(this.f3954r) && Float.isNaN(this.f3955s) && Float.isNaN(this.f3956t)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            d();
        }
    }

    private void setOverlay(boolean z4) {
        this.f3950n = z4;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f3941e.f3977f;
    }

    public float getCrossfade() {
        return this.f3942f;
    }

    public float getImagePanX() {
        return this.f3953q;
    }

    public float getImagePanY() {
        return this.f3954r;
    }

    public float getImageRotate() {
        return this.f3956t;
    }

    public float getImageZoom() {
        return this.f3955s;
    }

    public float getRound() {
        return this.f3944h;
    }

    public float getRoundPercent() {
        return this.f3943g;
    }

    public float getSaturation() {
        return this.f3941e.f3976e;
    }

    public float getWarmth() {
        return this.f3941e.f3978g;
    }

    @Override // android.view.View
    public void layout(int i4, int i5, int i6, int i7) {
        super.layout(i4, i5, i6, i7);
        d();
    }

    public void setAltImageResource(int i4) {
        Drawable mutate = h.a.b(getContext(), i4).mutate();
        this.f3951o = mutate;
        Drawable[] drawableArr = this.f3948l;
        drawableArr[0] = this.f3952p;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3948l);
        this.f3949m = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3942f);
    }

    public void setBrightness(float f4) {
        ImageFilterView.c cVar = this.f3941e;
        cVar.f3975d = f4;
        cVar.c(this);
    }

    public void setContrast(float f4) {
        ImageFilterView.c cVar = this.f3941e;
        cVar.f3977f = f4;
        cVar.c(this);
    }

    public void setCrossfade(float f4) {
        this.f3942f = f4;
        if (this.f3948l != null) {
            if (!this.f3950n) {
                this.f3949m.getDrawable(0).setAlpha((int) ((1.0f - this.f3942f) * 255.0f));
            }
            this.f3949m.getDrawable(1).setAlpha((int) (this.f3942f * 255.0f));
            super.setImageDrawable(this.f3949m);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f3951o == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f3952p = mutate;
        Drawable[] drawableArr = this.f3948l;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f3951o;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3948l);
        this.f3949m = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3942f);
    }

    public void setImagePanX(float f4) {
        this.f3953q = f4;
        e();
    }

    public void setImagePanY(float f4) {
        this.f3954r = f4;
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i4) {
        if (this.f3951o == null) {
            super.setImageResource(i4);
            return;
        }
        Drawable mutate = h.a.b(getContext(), i4).mutate();
        this.f3952p = mutate;
        Drawable[] drawableArr = this.f3948l;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f3951o;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3948l);
        this.f3949m = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3942f);
    }

    public void setImageRotate(float f4) {
        this.f3956t = f4;
        e();
    }

    public void setImageZoom(float f4) {
        this.f3955s = f4;
        e();
    }

    public void setRound(float f4) {
        if (Float.isNaN(f4)) {
            this.f3944h = f4;
            float f5 = this.f3943g;
            this.f3943g = -1.0f;
            setRoundPercent(f5);
            return;
        }
        boolean z4 = this.f3944h != f4;
        this.f3944h = f4;
        if (f4 != 0.0f) {
            if (this.f3945i == null) {
                this.f3945i = new Path();
            }
            if (this.f3947k == null) {
                this.f3947k = new RectF();
            }
            if (this.f3946j == null) {
                b bVar = new b();
                this.f3946j = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f3947k.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3945i.reset();
            Path path = this.f3945i;
            RectF rectF = this.f3947k;
            float f6 = this.f3944h;
            path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f4) {
        boolean z4 = this.f3943g != f4;
        this.f3943g = f4;
        if (f4 != 0.0f) {
            if (this.f3945i == null) {
                this.f3945i = new Path();
            }
            if (this.f3947k == null) {
                this.f3947k = new RectF();
            }
            if (this.f3946j == null) {
                a aVar = new a();
                this.f3946j = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f3943g) / 2.0f;
            this.f3947k.set(0.0f, 0.0f, width, height);
            this.f3945i.reset();
            this.f3945i.addRoundRect(this.f3947k, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f4) {
        ImageFilterView.c cVar = this.f3941e;
        cVar.f3976e = f4;
        cVar.c(this);
    }

    public void setWarmth(float f4) {
        ImageFilterView.c cVar = this.f3941e;
        cVar.f3978g = f4;
        cVar.c(this);
    }
}
