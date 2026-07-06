package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.core.content.res.k;
import androidx.core.graphics.d;
import com.badlogic.gdx.graphics.GL31;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class g extends androidx.vectordrawable.graphics.drawable.f {

    /* renamed from: l, reason: collision with root package name */
    static final PorterDuff.Mode f8285l = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private h f8286c;

    /* renamed from: d, reason: collision with root package name */
    private PorterDuffColorFilter f8287d;

    /* renamed from: e, reason: collision with root package name */
    private ColorFilter f8288e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8289f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f8290g;

    /* renamed from: h, reason: collision with root package name */
    private Drawable.ConstantState f8291h;

    /* renamed from: i, reason: collision with root package name */
    private final float[] f8292i;

    /* renamed from: j, reason: collision with root package name */
    private final Matrix f8293j;

    /* renamed from: k, reason: collision with root package name */
    private final Rect f8294k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends f {
        b() {
        }

        b(b bVar) {
            super(bVar);
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f8319b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.a = androidx.core.graphics.d.d(string2);
            }
            this.f8320c = k.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.j(xmlPullParser, "pathData")) {
                TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8264d);
                f(k4, xmlPullParser);
                k4.recycle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private int[] f8295e;

        /* renamed from: f, reason: collision with root package name */
        androidx.core.content.res.d f8296f;

        /* renamed from: g, reason: collision with root package name */
        float f8297g;

        /* renamed from: h, reason: collision with root package name */
        androidx.core.content.res.d f8298h;

        /* renamed from: i, reason: collision with root package name */
        float f8299i;

        /* renamed from: j, reason: collision with root package name */
        float f8300j;

        /* renamed from: k, reason: collision with root package name */
        float f8301k;

        /* renamed from: l, reason: collision with root package name */
        float f8302l;

        /* renamed from: m, reason: collision with root package name */
        float f8303m;

        /* renamed from: n, reason: collision with root package name */
        Paint.Cap f8304n;

        /* renamed from: o, reason: collision with root package name */
        Paint.Join f8305o;

        /* renamed from: p, reason: collision with root package name */
        float f8306p;

        c() {
            this.f8297g = 0.0f;
            this.f8299i = 1.0f;
            this.f8300j = 1.0f;
            this.f8301k = 0.0f;
            this.f8302l = 1.0f;
            this.f8303m = 0.0f;
            this.f8304n = Paint.Cap.BUTT;
            this.f8305o = Paint.Join.MITER;
            this.f8306p = 4.0f;
        }

        c(c cVar) {
            super(cVar);
            this.f8297g = 0.0f;
            this.f8299i = 1.0f;
            this.f8300j = 1.0f;
            this.f8301k = 0.0f;
            this.f8302l = 1.0f;
            this.f8303m = 0.0f;
            this.f8304n = Paint.Cap.BUTT;
            this.f8305o = Paint.Join.MITER;
            this.f8306p = 4.0f;
            this.f8295e = cVar.f8295e;
            this.f8296f = cVar.f8296f;
            this.f8297g = cVar.f8297g;
            this.f8299i = cVar.f8299i;
            this.f8298h = cVar.f8298h;
            this.f8320c = cVar.f8320c;
            this.f8300j = cVar.f8300j;
            this.f8301k = cVar.f8301k;
            this.f8302l = cVar.f8302l;
            this.f8303m = cVar.f8303m;
            this.f8304n = cVar.f8304n;
            this.f8305o = cVar.f8305o;
            this.f8306p = cVar.f8306p;
        }

        private Paint.Cap e(int i4, Paint.Cap cap) {
            return i4 != 0 ? i4 != 1 ? i4 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join f(int i4, Paint.Join join) {
            return i4 != 0 ? i4 != 1 ? i4 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f8295e = null;
            if (k.j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f8319b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.a = androidx.core.graphics.d.d(string2);
                }
                this.f8298h = k.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f8300j = k.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f8300j);
                this.f8304n = e(k.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f8304n);
                this.f8305o = f(k.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f8305o);
                this.f8306p = k.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f8306p);
                this.f8296f = k.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f8299i = k.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f8299i);
                this.f8297g = k.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f8297g);
                this.f8302l = k.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f8302l);
                this.f8303m = k.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f8303m);
                this.f8301k = k.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f8301k);
                this.f8320c = k.g(typedArray, xmlPullParser, "fillType", 13, this.f8320c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            return this.f8298h.i() || this.f8296f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            return this.f8296f.j(iArr) | this.f8298h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8263c);
            h(k4, xmlPullParser, theme);
            k4.recycle();
        }

        float getFillAlpha() {
            return this.f8300j;
        }

        int getFillColor() {
            return this.f8298h.e();
        }

        float getStrokeAlpha() {
            return this.f8299i;
        }

        int getStrokeColor() {
            return this.f8296f.e();
        }

        float getStrokeWidth() {
            return this.f8297g;
        }

        float getTrimPathEnd() {
            return this.f8302l;
        }

        float getTrimPathOffset() {
            return this.f8303m;
        }

        float getTrimPathStart() {
            return this.f8301k;
        }

        void setFillAlpha(float f4) {
            this.f8300j = f4;
        }

        void setFillColor(int i4) {
            this.f8298h.k(i4);
        }

        void setStrokeAlpha(float f4) {
            this.f8299i = f4;
        }

        void setStrokeColor(int i4) {
            this.f8296f.k(i4);
        }

        void setStrokeWidth(float f4) {
            this.f8297g = f4;
        }

        void setTrimPathEnd(float f4) {
            this.f8302l = f4;
        }

        void setTrimPathOffset(float f4) {
            this.f8303m = f4;
        }

        void setTrimPathStart(float f4) {
            this.f8301k = f4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends e {
        final Matrix a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList f8307b;

        /* renamed from: c, reason: collision with root package name */
        float f8308c;

        /* renamed from: d, reason: collision with root package name */
        private float f8309d;

        /* renamed from: e, reason: collision with root package name */
        private float f8310e;

        /* renamed from: f, reason: collision with root package name */
        private float f8311f;

        /* renamed from: g, reason: collision with root package name */
        private float f8312g;

        /* renamed from: h, reason: collision with root package name */
        private float f8313h;

        /* renamed from: i, reason: collision with root package name */
        private float f8314i;

        /* renamed from: j, reason: collision with root package name */
        final Matrix f8315j;

        /* renamed from: k, reason: collision with root package name */
        int f8316k;

        /* renamed from: l, reason: collision with root package name */
        private int[] f8317l;

        /* renamed from: m, reason: collision with root package name */
        private String f8318m;

        public d() {
            super();
            this.a = new Matrix();
            this.f8307b = new ArrayList();
            this.f8308c = 0.0f;
            this.f8309d = 0.0f;
            this.f8310e = 0.0f;
            this.f8311f = 1.0f;
            this.f8312g = 1.0f;
            this.f8313h = 0.0f;
            this.f8314i = 0.0f;
            this.f8315j = new Matrix();
            this.f8318m = null;
        }

        public d(d dVar, androidx.collection.a aVar) {
            super();
            f bVar;
            this.a = new Matrix();
            this.f8307b = new ArrayList();
            this.f8308c = 0.0f;
            this.f8309d = 0.0f;
            this.f8310e = 0.0f;
            this.f8311f = 1.0f;
            this.f8312g = 1.0f;
            this.f8313h = 0.0f;
            this.f8314i = 0.0f;
            Matrix matrix = new Matrix();
            this.f8315j = matrix;
            this.f8318m = null;
            this.f8308c = dVar.f8308c;
            this.f8309d = dVar.f8309d;
            this.f8310e = dVar.f8310e;
            this.f8311f = dVar.f8311f;
            this.f8312g = dVar.f8312g;
            this.f8313h = dVar.f8313h;
            this.f8314i = dVar.f8314i;
            this.f8317l = dVar.f8317l;
            String str = dVar.f8318m;
            this.f8318m = str;
            this.f8316k = dVar.f8316k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f8315j);
            ArrayList arrayList = dVar.f8307b;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                Object obj = arrayList.get(i4);
                if (obj instanceof d) {
                    this.f8307b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f8307b.add(bVar);
                    Object obj2 = bVar.f8319b;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f8315j.reset();
            this.f8315j.postTranslate(-this.f8309d, -this.f8310e);
            this.f8315j.postScale(this.f8311f, this.f8312g);
            this.f8315j.postRotate(this.f8308c, 0.0f, 0.0f);
            this.f8315j.postTranslate(this.f8313h + this.f8309d, this.f8314i + this.f8310e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f8317l = null;
            this.f8308c = k.f(typedArray, xmlPullParser, "rotation", 5, this.f8308c);
            this.f8309d = typedArray.getFloat(1, this.f8309d);
            this.f8310e = typedArray.getFloat(2, this.f8310e);
            this.f8311f = k.f(typedArray, xmlPullParser, "scaleX", 3, this.f8311f);
            this.f8312g = k.f(typedArray, xmlPullParser, "scaleY", 4, this.f8312g);
            this.f8313h = k.f(typedArray, xmlPullParser, "translateX", 6, this.f8313h);
            this.f8314i = k.f(typedArray, xmlPullParser, "translateY", 7, this.f8314i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f8318m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean a() {
            for (int i4 = 0; i4 < this.f8307b.size(); i4++) {
                if (((e) this.f8307b.get(i4)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.g.e
        public boolean b(int[] iArr) {
            boolean z4 = false;
            for (int i4 = 0; i4 < this.f8307b.size(); i4++) {
                z4 |= ((e) this.f8307b.get(i4)).b(iArr);
            }
            return z4;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8262b);
            e(k4, xmlPullParser);
            k4.recycle();
        }

        public String getGroupName() {
            return this.f8318m;
        }

        public Matrix getLocalMatrix() {
            return this.f8315j;
        }

        public float getPivotX() {
            return this.f8309d;
        }

        public float getPivotY() {
            return this.f8310e;
        }

        public float getRotation() {
            return this.f8308c;
        }

        public float getScaleX() {
            return this.f8311f;
        }

        public float getScaleY() {
            return this.f8312g;
        }

        public float getTranslateX() {
            return this.f8313h;
        }

        public float getTranslateY() {
            return this.f8314i;
        }

        public void setPivotX(float f4) {
            if (f4 != this.f8309d) {
                this.f8309d = f4;
                d();
            }
        }

        public void setPivotY(float f4) {
            if (f4 != this.f8310e) {
                this.f8310e = f4;
                d();
            }
        }

        public void setRotation(float f4) {
            if (f4 != this.f8308c) {
                this.f8308c = f4;
                d();
            }
        }

        public void setScaleX(float f4) {
            if (f4 != this.f8311f) {
                this.f8311f = f4;
                d();
            }
        }

        public void setScaleY(float f4) {
            if (f4 != this.f8312g) {
                this.f8312g = f4;
                d();
            }
        }

        public void setTranslateX(float f4) {
            if (f4 != this.f8313h) {
                this.f8313h = f4;
                d();
            }
        }

        public void setTranslateY(float f4) {
            if (f4 != this.f8314i) {
                this.f8314i = f4;
                d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class f extends e {
        protected d.b[] a;

        /* renamed from: b, reason: collision with root package name */
        String f8319b;

        /* renamed from: c, reason: collision with root package name */
        int f8320c;

        /* renamed from: d, reason: collision with root package name */
        int f8321d;

        public f() {
            super();
            this.a = null;
            this.f8320c = 0;
        }

        public f(f fVar) {
            super();
            this.a = null;
            this.f8320c = 0;
            this.f8319b = fVar.f8319b;
            this.f8321d = fVar.f8321d;
            this.a = androidx.core.graphics.d.f(fVar.a);
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            d.b[] bVarArr = this.a;
            if (bVarArr != null) {
                d.b.i(bVarArr, path);
            }
        }

        public d.b[] getPathData() {
            return this.a;
        }

        public String getPathName() {
            return this.f8319b;
        }

        public void setPathData(d.b[] bVarArr) {
            if (androidx.core.graphics.d.b(this.a, bVarArr)) {
                androidx.core.graphics.d.k(this.a, bVarArr);
            } else {
                this.a = androidx.core.graphics.d.f(bVarArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.vectordrawable.graphics.drawable.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0077g {

        /* renamed from: q, reason: collision with root package name */
        private static final Matrix f8322q = new Matrix();
        private final Path a;

        /* renamed from: b, reason: collision with root package name */
        private final Path f8323b;

        /* renamed from: c, reason: collision with root package name */
        private final Matrix f8324c;

        /* renamed from: d, reason: collision with root package name */
        Paint f8325d;

        /* renamed from: e, reason: collision with root package name */
        Paint f8326e;

        /* renamed from: f, reason: collision with root package name */
        private PathMeasure f8327f;

        /* renamed from: g, reason: collision with root package name */
        private int f8328g;

        /* renamed from: h, reason: collision with root package name */
        final d f8329h;

        /* renamed from: i, reason: collision with root package name */
        float f8330i;

        /* renamed from: j, reason: collision with root package name */
        float f8331j;

        /* renamed from: k, reason: collision with root package name */
        float f8332k;

        /* renamed from: l, reason: collision with root package name */
        float f8333l;

        /* renamed from: m, reason: collision with root package name */
        int f8334m;

        /* renamed from: n, reason: collision with root package name */
        String f8335n;

        /* renamed from: o, reason: collision with root package name */
        Boolean f8336o;

        /* renamed from: p, reason: collision with root package name */
        final androidx.collection.a f8337p;

        public C0077g() {
            this.f8324c = new Matrix();
            this.f8330i = 0.0f;
            this.f8331j = 0.0f;
            this.f8332k = 0.0f;
            this.f8333l = 0.0f;
            this.f8334m = 255;
            this.f8335n = null;
            this.f8336o = null;
            this.f8337p = new androidx.collection.a();
            this.f8329h = new d();
            this.a = new Path();
            this.f8323b = new Path();
        }

        public C0077g(C0077g c0077g) {
            this.f8324c = new Matrix();
            this.f8330i = 0.0f;
            this.f8331j = 0.0f;
            this.f8332k = 0.0f;
            this.f8333l = 0.0f;
            this.f8334m = 255;
            this.f8335n = null;
            this.f8336o = null;
            androidx.collection.a aVar = new androidx.collection.a();
            this.f8337p = aVar;
            this.f8329h = new d(c0077g.f8329h, aVar);
            this.a = new Path(c0077g.a);
            this.f8323b = new Path(c0077g.f8323b);
            this.f8330i = c0077g.f8330i;
            this.f8331j = c0077g.f8331j;
            this.f8332k = c0077g.f8332k;
            this.f8333l = c0077g.f8333l;
            this.f8328g = c0077g.f8328g;
            this.f8334m = c0077g.f8334m;
            this.f8335n = c0077g.f8335n;
            String str = c0077g.f8335n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f8336o = c0077g.f8336o;
        }

        private static float a(float f4, float f5, float f6, float f7) {
            return (f4 * f7) - (f5 * f6);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i4, int i5, ColorFilter colorFilter) {
            dVar.a.set(matrix);
            dVar.a.preConcat(dVar.f8315j);
            canvas.save();
            for (int i6 = 0; i6 < dVar.f8307b.size(); i6++) {
                e eVar = (e) dVar.f8307b.get(i6);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.a, canvas, i4, i5, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i4, i5, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i4, int i5, ColorFilter colorFilter) {
            float f4 = i4 / this.f8332k;
            float f5 = i5 / this.f8333l;
            float min = Math.min(f4, f5);
            Matrix matrix = dVar.a;
            this.f8324c.set(matrix);
            this.f8324c.postScale(f4, f5);
            float e4 = e(matrix);
            if (e4 == 0.0f) {
                return;
            }
            fVar.d(this.a);
            Path path = this.a;
            this.f8323b.reset();
            if (fVar.c()) {
                this.f8323b.setFillType(fVar.f8320c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f8323b.addPath(path, this.f8324c);
                canvas.clipPath(this.f8323b);
                return;
            }
            c cVar = (c) fVar;
            float f6 = cVar.f8301k;
            if (f6 != 0.0f || cVar.f8302l != 1.0f) {
                float f7 = cVar.f8303m;
                float f8 = (f6 + f7) % 1.0f;
                float f9 = (cVar.f8302l + f7) % 1.0f;
                if (this.f8327f == null) {
                    this.f8327f = new PathMeasure();
                }
                this.f8327f.setPath(this.a, false);
                float length = this.f8327f.getLength();
                float f10 = f8 * length;
                float f11 = f9 * length;
                path.reset();
                if (f10 > f11) {
                    this.f8327f.getSegment(f10, length, path, true);
                    this.f8327f.getSegment(0.0f, f11, path, true);
                } else {
                    this.f8327f.getSegment(f10, f11, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f8323b.addPath(path, this.f8324c);
            if (cVar.f8298h.l()) {
                androidx.core.content.res.d dVar2 = cVar.f8298h;
                if (this.f8326e == null) {
                    Paint paint = new Paint(1);
                    this.f8326e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f8326e;
                if (dVar2.h()) {
                    Shader f12 = dVar2.f();
                    f12.setLocalMatrix(this.f8324c);
                    paint2.setShader(f12);
                    paint2.setAlpha(Math.round(cVar.f8300j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(g.a(dVar2.e(), cVar.f8300j));
                }
                paint2.setColorFilter(colorFilter);
                this.f8323b.setFillType(cVar.f8320c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f8323b, paint2);
            }
            if (cVar.f8296f.l()) {
                androidx.core.content.res.d dVar3 = cVar.f8296f;
                if (this.f8325d == null) {
                    Paint paint3 = new Paint(1);
                    this.f8325d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f8325d;
                Paint.Join join = cVar.f8305o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f8304n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f8306p);
                if (dVar3.h()) {
                    Shader f13 = dVar3.f();
                    f13.setLocalMatrix(this.f8324c);
                    paint4.setShader(f13);
                    paint4.setAlpha(Math.round(cVar.f8299i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(g.a(dVar3.e(), cVar.f8299i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f8297g * min * e4);
                canvas.drawPath(this.f8323b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float hypot = (float) Math.hypot(fArr[0], fArr[1]);
            float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float a = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max(hypot, hypot2);
            if (max > 0.0f) {
                return Math.abs(a) / max;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i4, int i5, ColorFilter colorFilter) {
            c(this.f8329h, f8322q, canvas, i4, i5, colorFilter);
        }

        public boolean f() {
            if (this.f8336o == null) {
                this.f8336o = Boolean.valueOf(this.f8329h.a());
            }
            return this.f8336o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f8329h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f8334m;
        }

        public void setAlpha(float f4) {
            setRootAlpha((int) (f4 * 255.0f));
        }

        public void setRootAlpha(int i4) {
            this.f8334m = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class h extends Drawable.ConstantState {
        int a;

        /* renamed from: b, reason: collision with root package name */
        C0077g f8338b;

        /* renamed from: c, reason: collision with root package name */
        ColorStateList f8339c;

        /* renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f8340d;

        /* renamed from: e, reason: collision with root package name */
        boolean f8341e;

        /* renamed from: f, reason: collision with root package name */
        Bitmap f8342f;

        /* renamed from: g, reason: collision with root package name */
        ColorStateList f8343g;

        /* renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f8344h;

        /* renamed from: i, reason: collision with root package name */
        int f8345i;

        /* renamed from: j, reason: collision with root package name */
        boolean f8346j;

        /* renamed from: k, reason: collision with root package name */
        boolean f8347k;

        /* renamed from: l, reason: collision with root package name */
        Paint f8348l;

        public h() {
            this.f8339c = null;
            this.f8340d = g.f8285l;
            this.f8338b = new C0077g();
        }

        public h(h hVar) {
            this.f8339c = null;
            this.f8340d = g.f8285l;
            if (hVar != null) {
                this.a = hVar.a;
                C0077g c0077g = new C0077g(hVar.f8338b);
                this.f8338b = c0077g;
                if (hVar.f8338b.f8326e != null) {
                    c0077g.f8326e = new Paint(hVar.f8338b.f8326e);
                }
                if (hVar.f8338b.f8325d != null) {
                    this.f8338b.f8325d = new Paint(hVar.f8338b.f8325d);
                }
                this.f8339c = hVar.f8339c;
                this.f8340d = hVar.f8340d;
                this.f8341e = hVar.f8341e;
            }
        }

        public boolean a(int i4, int i5) {
            return i4 == this.f8342f.getWidth() && i5 == this.f8342f.getHeight();
        }

        public boolean b() {
            return !this.f8347k && this.f8343g == this.f8339c && this.f8344h == this.f8340d && this.f8346j == this.f8341e && this.f8345i == this.f8338b.getRootAlpha();
        }

        public void c(int i4, int i5) {
            if (this.f8342f == null || !a(i4, i5)) {
                this.f8342f = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                this.f8347k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f8342f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f8348l == null) {
                Paint paint = new Paint();
                this.f8348l = paint;
                paint.setFilterBitmap(true);
            }
            this.f8348l.setAlpha(this.f8338b.getRootAlpha());
            this.f8348l.setColorFilter(colorFilter);
            return this.f8348l;
        }

        public boolean f() {
            return this.f8338b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f8338b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a;
        }

        public boolean h(int[] iArr) {
            boolean g4 = this.f8338b.g(iArr);
            this.f8347k |= g4;
            return g4;
        }

        public void i() {
            this.f8343g = this.f8339c;
            this.f8344h = this.f8340d;
            this.f8345i = this.f8338b.getRootAlpha();
            this.f8346j = this.f8341e;
            this.f8347k = false;
        }

        public void j(int i4, int i5) {
            this.f8342f.eraseColor(0);
            this.f8338b.b(new Canvas(this.f8342f), i4, i5, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new g(this);
        }
    }

    /* loaded from: classes.dex */
    private static class i extends Drawable.ConstantState {
        private final Drawable.ConstantState a;

        public i(Drawable.ConstantState constantState) {
            this.a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g();
            gVar.f8284b = (VectorDrawable) this.a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f8284b = (VectorDrawable) this.a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f8284b = (VectorDrawable) this.a.newDrawable(resources, theme);
            return gVar;
        }
    }

    g() {
        this.f8290g = true;
        this.f8292i = new float[9];
        this.f8293j = new Matrix();
        this.f8294k = new Rect();
        this.f8286c = new h();
    }

    g(h hVar) {
        this.f8290g = true;
        this.f8292i = new float[9];
        this.f8293j = new Matrix();
        this.f8294k = new Rect();
        this.f8286c = hVar;
        this.f8287d = j(this.f8287d, hVar.f8339c, hVar.f8340d);
    }

    static int a(int i4, float f4) {
        return (i4 & 16777215) | (((int) (Color.alpha(i4) * f4)) << 24);
    }

    public static g b(Resources resources, int i4, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            g gVar = new g();
            gVar.f8284b = androidx.core.content.res.h.d(resources, i4, theme);
            gVar.f8291h = new i(gVar.f8284b.getConstantState());
            return gVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i4);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return c(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e4) {
            Log.e("VectorDrawableCompat", "parser error", e4);
            return null;
        } catch (XmlPullParserException e5) {
            Log.e("VectorDrawableCompat", "parser error", e5);
            return null;
        }
    }

    public static g c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        g gVar = new g();
        gVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return gVar;
    }

    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        h hVar = this.f8286c;
        C0077g c0077g = hVar.f8338b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0077g.f8329h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z4 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8307b.add(cVar);
                    if (cVar.getPathName() != null) {
                        c0077g.f8337p.put(cVar.getPathName(), cVar);
                    }
                    hVar.a = cVar.f8321d | hVar.a;
                    z4 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8307b.add(bVar);
                    if (bVar.getPathName() != null) {
                        c0077g.f8337p.put(bVar.getPathName(), bVar);
                    }
                    hVar.a = bVar.f8321d | hVar.a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8307b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        c0077g.f8337p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.a = dVar2.f8316k | hVar.a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z4) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return isAutoMirrored() && androidx.core.graphics.drawable.a.e(this) == 1;
    }

    private static PorterDuff.Mode g(int i4, PorterDuff.Mode mode) {
        if (i4 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i4 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i4 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i4) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        h hVar = this.f8286c;
        C0077g c0077g = hVar.f8338b;
        hVar.f8340d = g(k.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList c2 = k.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (c2 != null) {
            hVar.f8339c = c2;
        }
        hVar.f8341e = k.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f8341e);
        c0077g.f8332k = k.f(typedArray, xmlPullParser, "viewportWidth", 7, c0077g.f8332k);
        float f4 = k.f(typedArray, xmlPullParser, "viewportHeight", 8, c0077g.f8333l);
        c0077g.f8333l = f4;
        if (c0077g.f8332k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f4 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0077g.f8330i = typedArray.getDimension(3, c0077g.f8330i);
        float dimension = typedArray.getDimension(2, c0077g.f8331j);
        c0077g.f8331j = dimension;
        if (c0077g.f8330i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0077g.setAlpha(k.f(typedArray, xmlPullParser, "alpha", 4, c0077g.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c0077g.f8335n = string;
            c0077g.f8337p.put(string, c0077g);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f8284b;
        if (drawable == null) {
            return false;
        }
        androidx.core.graphics.drawable.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object d(String str) {
        return this.f8286c.f8338b.f8337p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f8294k);
        if (this.f8294k.width() <= 0 || this.f8294k.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f8288e;
        if (colorFilter == null) {
            colorFilter = this.f8287d;
        }
        canvas.getMatrix(this.f8293j);
        this.f8293j.getValues(this.f8292i);
        float abs = Math.abs(this.f8292i[0]);
        float abs2 = Math.abs(this.f8292i[4]);
        float abs3 = Math.abs(this.f8292i[1]);
        float abs4 = Math.abs(this.f8292i[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min(GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT, (int) (this.f8294k.width() * abs));
        int min2 = Math.min(GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT, (int) (this.f8294k.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f8294k;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.f8294k.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f8294k.offsetTo(0, 0);
        this.f8286c.c(min, min2);
        if (!this.f8290g) {
            this.f8286c.j(min, min2);
        } else if (!this.f8286c.b()) {
            this.f8286c.j(min, min2);
            this.f8286c.i();
        }
        this.f8286c.d(canvas, colorFilter, this.f8294k);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f8284b;
        return drawable != null ? androidx.core.graphics.drawable.a.c(drawable) : this.f8286c.f8338b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f8284b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f8286c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f8284b;
        return drawable != null ? androidx.core.graphics.drawable.a.d(drawable) : this.f8288e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f8284b != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f8284b.getConstantState());
        }
        this.f8286c.a = getChangingConfigurations();
        return this.f8286c;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f8284b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f8286c.f8338b.f8331j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f8284b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f8286c.f8338b.f8330i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z4) {
        this.f8290g = z4;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.f(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f8286c;
        hVar.f8338b = new C0077g();
        TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.a);
        i(k4, xmlPullParser, theme);
        k4.recycle();
        hVar.a = getChangingConfigurations();
        hVar.f8347k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f8287d = j(this.f8287d, hVar.f8339c, hVar.f8340d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f8284b;
        return drawable != null ? androidx.core.graphics.drawable.a.g(drawable) : this.f8286c.f8341e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f8284b;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.f8286c) != null && (hVar.g() || ((colorStateList = this.f8286c.f8339c) != null && colorStateList.isStateful())));
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f8289f && super.mutate() == this) {
            this.f8286c = new h(this.f8286c);
            this.f8289f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z4;
        PorterDuff.Mode mode;
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f8286c;
        ColorStateList colorStateList = hVar.f8339c;
        if (colorStateList == null || (mode = hVar.f8340d) == null) {
            z4 = false;
        } else {
            this.f8287d = j(this.f8287d, colorStateList, mode);
            invalidateSelf();
            z4 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z4;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i4) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.setAlpha(i4);
        } else if (this.f8286c.f8338b.getRootAlpha() != i4) {
            this.f8286c.f8338b.setRootAlpha(i4);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z4) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.i(drawable, z4);
        } else {
            this.f8286c.f8341e = z4;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i4) {
        super.setChangingConfigurations(i4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i4, PorterDuff.Mode mode) {
        super.setColorFilter(i4, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f8288e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z4) {
        super.setFilterBitmap(z4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f4, float f5) {
        super.setHotspot(f4, f5);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i4, int i5, int i6, int i7) {
        super.setHotspotBounds(i4, i5, i6, i7);
    }

    @Override // androidx.vectordrawable.graphics.drawable.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i4) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.m(drawable, i4);
        } else {
            setTintList(ColorStateList.valueOf(i4));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, colorStateList);
            return;
        }
        h hVar = this.f8286c;
        if (hVar.f8339c != colorStateList) {
            hVar.f8339c = colorStateList;
            this.f8287d = j(this.f8287d, colorStateList, hVar.f8340d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, mode);
            return;
        }
        h hVar = this.f8286c;
        if (hVar.f8340d != mode) {
            hVar.f8340d = mode;
            this.f8287d = j(this.f8287d, hVar.f8339c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        Drawable drawable = this.f8284b;
        return drawable != null ? drawable.setVisible(z4, z5) : super.setVisible(z4, z5);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f8284b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
