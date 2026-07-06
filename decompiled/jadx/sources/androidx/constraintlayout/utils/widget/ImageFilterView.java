package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.e;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: b, reason: collision with root package name */
    private c f3957b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3958c;

    /* renamed from: d, reason: collision with root package name */
    private Drawable f3959d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f3960e;

    /* renamed from: f, reason: collision with root package name */
    private float f3961f;

    /* renamed from: g, reason: collision with root package name */
    private float f3962g;

    /* renamed from: h, reason: collision with root package name */
    private float f3963h;

    /* renamed from: i, reason: collision with root package name */
    private Path f3964i;

    /* renamed from: j, reason: collision with root package name */
    ViewOutlineProvider f3965j;

    /* renamed from: k, reason: collision with root package name */
    RectF f3966k;

    /* renamed from: l, reason: collision with root package name */
    Drawable[] f3967l;

    /* renamed from: m, reason: collision with root package name */
    LayerDrawable f3968m;

    /* renamed from: n, reason: collision with root package name */
    float f3969n;

    /* renamed from: o, reason: collision with root package name */
    float f3970o;

    /* renamed from: p, reason: collision with root package name */
    float f3971p;

    /* renamed from: q, reason: collision with root package name */
    float f3972q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), (Math.min(r3, r4) * ImageFilterView.this.f3962g) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f3963h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        float[] a = new float[20];

        /* renamed from: b, reason: collision with root package name */
        ColorMatrix f3973b = new ColorMatrix();

        /* renamed from: c, reason: collision with root package name */
        ColorMatrix f3974c = new ColorMatrix();

        /* renamed from: d, reason: collision with root package name */
        float f3975d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        float f3976e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        float f3977f = 1.0f;

        /* renamed from: g, reason: collision with root package name */
        float f3978g = 1.0f;

        private void a(float f4) {
            float[] fArr = this.a;
            fArr[0] = f4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f4;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f4;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void b(float f4) {
            float f5 = 1.0f - f4;
            float f6 = 0.2999f * f5;
            float f7 = 0.587f * f5;
            float f8 = f5 * 0.114f;
            float[] fArr = this.a;
            fArr[0] = f6 + f4;
            fArr[1] = f7;
            fArr[2] = f8;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f6;
            fArr[6] = f7 + f4;
            fArr[7] = f8;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f6;
            fArr[11] = f7;
            fArr[12] = f8 + f4;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void d(float f4) {
            float log;
            float f5;
            if (f4 <= 0.0f) {
                f4 = 0.01f;
            }
            float f6 = (5000.0f / f4) / 100.0f;
            if (f6 > 66.0f) {
                double d3 = f6 - 60.0f;
                f5 = ((float) Math.pow(d3, -0.13320475816726685d)) * 329.69873f;
                log = ((float) Math.pow(d3, 0.07551485300064087d)) * 288.12216f;
            } else {
                log = (((float) Math.log(f6)) * 99.4708f) - 161.11957f;
                f5 = 255.0f;
            }
            float log2 = f6 < 66.0f ? f6 > 19.0f ? (((float) Math.log(f6 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float min = Math.min(255.0f, Math.max(f5, 0.0f));
            float min2 = Math.min(255.0f, Math.max(log, 0.0f));
            float min3 = Math.min(255.0f, Math.max(log2, 0.0f));
            float log3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float log4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float min5 = Math.min(255.0f, Math.max(log3, 0.0f));
            float min6 = min3 / Math.min(255.0f, Math.max(log4, 0.0f));
            float[] fArr = this.a;
            fArr[0] = min / min4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = min2 / min5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = min6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c(ImageView imageView) {
            boolean z4;
            this.f3973b.reset();
            float f4 = this.f3976e;
            boolean z5 = true;
            if (f4 != 1.0f) {
                b(f4);
                this.f3973b.set(this.a);
                z4 = true;
            } else {
                z4 = false;
            }
            float f5 = this.f3977f;
            if (f5 != 1.0f) {
                this.f3974c.setScale(f5, f5, f5, 1.0f);
                this.f3973b.postConcat(this.f3974c);
                z4 = true;
            }
            float f6 = this.f3978g;
            if (f6 != 1.0f) {
                d(f6);
                this.f3974c.set(this.a);
                this.f3973b.postConcat(this.f3974c);
                z4 = true;
            }
            float f7 = this.f3975d;
            if (f7 != 1.0f) {
                a(f7);
                this.f3974c.set(this.a);
                this.f3973b.postConcat(this.f3974c);
            } else {
                z5 = z4;
            }
            if (z5) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f3973b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3957b = new c();
        this.f3958c = true;
        this.f3959d = null;
        this.f3960e = null;
        this.f3961f = 0.0f;
        this.f3962g = 0.0f;
        this.f3963h = Float.NaN;
        this.f3967l = new Drawable[2];
        this.f3969n = Float.NaN;
        this.f3970o = Float.NaN;
        this.f3971p = Float.NaN;
        this.f3972q = Float.NaN;
        e(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3957b = new c();
        this.f3958c = true;
        this.f3959d = null;
        this.f3960e = null;
        this.f3961f = 0.0f;
        this.f3962g = 0.0f;
        this.f3963h = Float.NaN;
        this.f3967l = new Drawable[2];
        this.f3969n = Float.NaN;
        this.f3970o = Float.NaN;
        this.f3971p = Float.NaN;
        this.f3972q = Float.NaN;
        e(context, attributeSet);
    }

    private void e(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.y5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f3959d = obtainStyledAttributes.getDrawable(e.z5);
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == e.C5) {
                    this.f3961f = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == e.L5) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.K5) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.B5) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.A5) {
                    setBrightness(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.I5) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == e.J5) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == e.H5) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f3958c));
                } else if (index == e.D5) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f3969n));
                } else if (index == e.E5) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f3970o));
                } else if (index == e.F5) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.f3972q));
                } else if (index == e.G5) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f3971p));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f3960e = drawable;
            if (this.f3959d == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f3960e = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f3967l;
                    Drawable mutate = drawable2.mutate();
                    this.f3960e = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f3967l;
            Drawable mutate2 = getDrawable().mutate();
            this.f3960e = mutate2;
            drawableArr2[0] = mutate2;
            this.f3967l[1] = this.f3959d.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f3967l);
            this.f3968m = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f3961f * 255.0f));
            if (!this.f3958c) {
                this.f3968m.getDrawable(0).setAlpha((int) ((1.0f - this.f3961f) * 255.0f));
            }
            super.setImageDrawable(this.f3968m);
        }
    }

    private void f() {
        if (Float.isNaN(this.f3969n) && Float.isNaN(this.f3970o) && Float.isNaN(this.f3971p) && Float.isNaN(this.f3972q)) {
            return;
        }
        float f4 = Float.isNaN(this.f3969n) ? 0.0f : this.f3969n;
        float f5 = Float.isNaN(this.f3970o) ? 0.0f : this.f3970o;
        float f6 = Float.isNaN(this.f3971p) ? 1.0f : this.f3971p;
        float f7 = Float.isNaN(this.f3972q) ? 0.0f : this.f3972q;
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

    private void g() {
        if (Float.isNaN(this.f3969n) && Float.isNaN(this.f3970o) && Float.isNaN(this.f3971p) && Float.isNaN(this.f3972q)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            f();
        }
    }

    private void setOverlay(boolean z4) {
        this.f3958c = z4;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f3957b.f3975d;
    }

    public float getContrast() {
        return this.f3957b.f3977f;
    }

    public float getCrossfade() {
        return this.f3961f;
    }

    public float getImagePanX() {
        return this.f3969n;
    }

    public float getImagePanY() {
        return this.f3970o;
    }

    public float getImageRotate() {
        return this.f3972q;
    }

    public float getImageZoom() {
        return this.f3971p;
    }

    public float getRound() {
        return this.f3963h;
    }

    public float getRoundPercent() {
        return this.f3962g;
    }

    public float getSaturation() {
        return this.f3957b.f3976e;
    }

    public float getWarmth() {
        return this.f3957b.f3978g;
    }

    @Override // android.view.View
    public void layout(int i4, int i5, int i6, int i7) {
        super.layout(i4, i5, i6, i7);
        f();
    }

    public void setAltImageDrawable(Drawable drawable) {
        Drawable mutate = drawable.mutate();
        this.f3959d = mutate;
        Drawable[] drawableArr = this.f3967l;
        drawableArr[0] = this.f3960e;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3967l);
        this.f3968m = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3961f);
    }

    public void setAltImageResource(int i4) {
        Drawable b2 = h.a.b(getContext(), i4);
        this.f3959d = b2;
        setAltImageDrawable(b2);
    }

    public void setBrightness(float f4) {
        c cVar = this.f3957b;
        cVar.f3975d = f4;
        cVar.c(this);
    }

    public void setContrast(float f4) {
        c cVar = this.f3957b;
        cVar.f3977f = f4;
        cVar.c(this);
    }

    public void setCrossfade(float f4) {
        this.f3961f = f4;
        if (this.f3967l != null) {
            if (!this.f3958c) {
                this.f3968m.getDrawable(0).setAlpha((int) ((1.0f - this.f3961f) * 255.0f));
            }
            this.f3968m.getDrawable(1).setAlpha((int) (this.f3961f * 255.0f));
            super.setImageDrawable(this.f3968m);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f3959d == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f3960e = mutate;
        Drawable[] drawableArr = this.f3967l;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f3959d;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3967l);
        this.f3968m = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3961f);
    }

    public void setImagePanX(float f4) {
        this.f3969n = f4;
        g();
    }

    public void setImagePanY(float f4) {
        this.f3970o = f4;
        g();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i4) {
        if (this.f3959d == null) {
            super.setImageResource(i4);
            return;
        }
        Drawable mutate = h.a.b(getContext(), i4).mutate();
        this.f3960e = mutate;
        Drawable[] drawableArr = this.f3967l;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f3959d;
        LayerDrawable layerDrawable = new LayerDrawable(this.f3967l);
        this.f3968m = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f3961f);
    }

    public void setImageRotate(float f4) {
        this.f3972q = f4;
        g();
    }

    public void setImageZoom(float f4) {
        this.f3971p = f4;
        g();
    }

    public void setRound(float f4) {
        if (Float.isNaN(f4)) {
            this.f3963h = f4;
            float f5 = this.f3962g;
            this.f3962g = -1.0f;
            setRoundPercent(f5);
            return;
        }
        boolean z4 = this.f3963h != f4;
        this.f3963h = f4;
        if (f4 != 0.0f) {
            if (this.f3964i == null) {
                this.f3964i = new Path();
            }
            if (this.f3966k == null) {
                this.f3966k = new RectF();
            }
            if (this.f3965j == null) {
                b bVar = new b();
                this.f3965j = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f3966k.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3964i.reset();
            Path path = this.f3964i;
            RectF rectF = this.f3966k;
            float f6 = this.f3963h;
            path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f4) {
        boolean z4 = this.f3962g != f4;
        this.f3962g = f4;
        if (f4 != 0.0f) {
            if (this.f3964i == null) {
                this.f3964i = new Path();
            }
            if (this.f3966k == null) {
                this.f3966k = new RectF();
            }
            if (this.f3965j == null) {
                a aVar = new a();
                this.f3965j = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f3962g) / 2.0f;
            this.f3966k.set(0.0f, 0.0f, width, height);
            this.f3964i.reset();
            this.f3964i.addRoundRect(this.f3966k, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z4) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f4) {
        c cVar = this.f3957b;
        cVar.f3976e = f4;
        cVar.c(this);
    }

    public void setWarmth(float f4) {
        c cVar = this.f3957b;
        cVar.f3978g = f4;
        cVar.c(this);
    }
}
