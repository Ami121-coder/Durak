package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.core.content.res.k;
import androidx.core.graphics.d;
import com.badlogic.gdx.net.HttpStatus;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements TypeEvaluator {
        private d.b[] a;

        a() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d.b[] evaluate(float f4, d.b[] bVarArr, d.b[] bVarArr2) {
            if (!androidx.core.graphics.d.b(bVarArr, bVarArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!androidx.core.graphics.d.b(this.a, bVarArr)) {
                this.a = androidx.core.graphics.d.f(bVarArr);
            }
            for (int i4 = 0; i4 < bVarArr.length; i4++) {
                this.a[i4].h(bVarArr[i4], bVarArr2[i4], f4);
            }
            return this.a;
        }
    }

    private static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f4) {
        return b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.animation.Animator b(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.d.b(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    private static Keyframe c(Keyframe keyframe, float f4) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f4) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f4) : Keyframe.ofObject(f4);
    }

    private static void d(Keyframe[] keyframeArr, float f4, int i4, int i5) {
        float f5 = f4 / ((i5 - i4) + 2);
        while (i4 <= i5) {
            keyframeArr[i4].setFraction(keyframeArr[i4 - 1].getFraction() + f5);
            i4++;
        }
    }

    private static PropertyValuesHolder e(TypedArray typedArray, int i4, int i5, int i6, String str) {
        PropertyValuesHolder ofFloat;
        PropertyValuesHolder ofObject;
        TypedValue peekValue = typedArray.peekValue(i5);
        boolean z4 = peekValue != null;
        int i7 = z4 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i6);
        boolean z5 = peekValue2 != null;
        int i8 = z5 ? peekValue2.type : 0;
        if (i4 == 4) {
            i4 = ((z4 && h(i7)) || (z5 && h(i8))) ? 3 : 0;
        }
        boolean z6 = i4 == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i4 != 2) {
            e a3 = i4 == 3 ? e.a() : null;
            if (z6) {
                if (z4) {
                    float dimension = i7 == 5 ? typedArray.getDimension(i5, 0.0f) : typedArray.getFloat(i5, 0.0f);
                    if (z5) {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension, i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
                    } else {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
                }
                propertyValuesHolder = ofFloat;
            } else if (z4) {
                int dimension2 = i7 == 5 ? (int) typedArray.getDimension(i5, 0.0f) : h(i7) ? typedArray.getColor(i5, 0) : typedArray.getInt(i5, 0);
                if (z5) {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2, i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : h(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0));
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z5) {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : h(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0));
            }
            if (propertyValuesHolder == null || a3 == null) {
                return propertyValuesHolder;
            }
            propertyValuesHolder.setEvaluator(a3);
            return propertyValuesHolder;
        }
        String string = typedArray.getString(i5);
        String string2 = typedArray.getString(i6);
        d.b[] d3 = androidx.core.graphics.d.d(string);
        d.b[] d4 = androidx.core.graphics.d.d(string2);
        if (d3 == null && d4 == null) {
            return null;
        }
        if (d3 == null) {
            if (d4 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), d4);
            }
            return null;
        }
        a aVar = new a();
        if (d4 == null) {
            ofObject = PropertyValuesHolder.ofObject(str, aVar, d3);
        } else {
            if (!androidx.core.graphics.d.b(d3, d4)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            ofObject = PropertyValuesHolder.ofObject(str, aVar, d3, d4);
        }
        return ofObject;
    }

    private static int f(TypedArray typedArray, int i4, int i5) {
        TypedValue peekValue = typedArray.peekValue(i4);
        boolean z4 = peekValue != null;
        int i6 = z4 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i5);
        boolean z5 = peekValue2 != null;
        return ((z4 && h(i6)) || (z5 && h(z5 ? peekValue2.type : 0))) ? 3 : 0;
    }

    private static int g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8270j);
        int i4 = 0;
        TypedValue l4 = k.l(k4, xmlPullParser, "value", 0);
        if (l4 != null && h(l4.type)) {
            i4 = 3;
        }
        k4.recycle();
        return i4;
    }

    private static boolean h(int i4) {
        return i4 >= 28 && i4 <= 31;
    }

    public static Animator i(Context context, int i4) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i4) : j(context, context.getResources(), context.getTheme(), i4);
    }

    public static Animator j(Context context, Resources resources, Resources.Theme theme, int i4) {
        return k(context, resources, theme, i4, 1.0f);
    }

    public static Animator k(Context context, Resources resources, Resources.Theme theme, int i4, float f4) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i4);
                    return a(context, resources, theme, xmlResourceParser, f4);
                } catch (IOException e4) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i4));
                    notFoundException.initCause(e4);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e5) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i4));
                notFoundException2.initCause(e5);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private static ValueAnimator l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f4, XmlPullParser xmlPullParser) {
        TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8267g);
        TypedArray k5 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8271k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        q(valueAnimator, k4, k5, f4, xmlPullParser);
        int h4 = k.h(k4, xmlPullParser, "interpolator", 0, 0);
        if (h4 > 0) {
            valueAnimator.setInterpolator(c.a(context, h4));
        }
        k4.recycle();
        if (k5 != null) {
            k5.recycle();
        }
        return valueAnimator;
    }

    private static Keyframe m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i4, XmlPullParser xmlPullParser) {
        TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8270j);
        float f4 = k.f(k4, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue l4 = k.l(k4, xmlPullParser, "value", 0);
        boolean z4 = l4 != null;
        if (i4 == 4) {
            i4 = (z4 && h(l4.type)) ? 3 : 0;
        }
        Keyframe ofInt = z4 ? i4 != 0 ? (i4 == 1 || i4 == 3) ? Keyframe.ofInt(f4, k.g(k4, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(f4, k.f(k4, xmlPullParser, "value", 0, 0.0f)) : i4 == 0 ? Keyframe.ofFloat(f4) : Keyframe.ofInt(f4);
        int h4 = k.h(k4, xmlPullParser, "interpolator", 1, 0);
        if (h4 > 0) {
            ofInt.setInterpolator(c.a(context, h4));
        }
        k4.recycle();
        return ofInt;
    }

    private static ObjectAnimator n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f4, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        l(context, resources, theme, attributeSet, objectAnimator, f4, xmlPullParser);
        return objectAnimator;
    }

    private static PropertyValuesHolder o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i4) {
        int size;
        PropertyValuesHolder propertyValuesHolder = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i4 == 4) {
                    i4 = g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe m4 = m(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i4, xmlPullParser);
                if (m4 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m4);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), c(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, c(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i5 = 0; i5 < size; i5++) {
                Keyframe keyframe3 = keyframeArr[i5];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i5 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i6 = size - 1;
                        if (i5 == i6) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i7 = i5;
                            for (int i8 = i5 + 1; i8 < i6 && keyframeArr[i8].getFraction() < 0.0f; i8++) {
                                i7 = i8;
                            }
                            d(keyframeArr, keyframeArr[i7 + 1].getFraction() - keyframeArr[i5 - 1].getFraction(), i5, i7);
                        }
                    }
                }
            }
            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i4 == 3) {
                propertyValuesHolder.setEvaluator(e.a());
            }
        }
        return propertyValuesHolder;
    }

    private static PropertyValuesHolder[] p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        int i4;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.getName().equals("propertyValuesHolder")) {
                    TypedArray k4 = k.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8269i);
                    String i5 = k.i(k4, xmlPullParser, "propertyName", 3);
                    int g4 = k.g(k4, xmlPullParser, "valueType", 2, 4);
                    PropertyValuesHolder o2 = o(context, resources, theme, xmlPullParser, i5, g4);
                    if (o2 == null) {
                        o2 = e(k4, g4, 0, 1, i5);
                    }
                    if (o2 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(o2);
                    }
                    k4.recycle();
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i4 = 0; i4 < size; i4++) {
                propertyValuesHolderArr[i4] = (PropertyValuesHolder) arrayList.get(i4);
            }
        }
        return propertyValuesHolderArr;
    }

    private static void q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f4, XmlPullParser xmlPullParser) {
        long g4 = k.g(typedArray, xmlPullParser, "duration", 1, HttpStatus.SC_MULTIPLE_CHOICES);
        long g5 = k.g(typedArray, xmlPullParser, "startOffset", 2, 0);
        int g6 = k.g(typedArray, xmlPullParser, "valueType", 7, 4);
        if (k.j(xmlPullParser, "valueFrom") && k.j(xmlPullParser, "valueTo")) {
            if (g6 == 4) {
                g6 = f(typedArray, 5, 6);
            }
            PropertyValuesHolder e4 = e(typedArray, g6, 5, 6, "");
            if (e4 != null) {
                valueAnimator.setValues(e4);
            }
        }
        valueAnimator.setDuration(g4);
        valueAnimator.setStartDelay(g5);
        valueAnimator.setRepeatCount(k.g(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(k.g(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            r(valueAnimator, typedArray2, g6, f4, xmlPullParser);
        }
    }

    private static void r(ValueAnimator valueAnimator, TypedArray typedArray, int i4, float f4, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String i5 = k.i(typedArray, xmlPullParser, "pathData", 1);
        if (i5 == null) {
            objectAnimator.setPropertyName(k.i(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String i6 = k.i(typedArray, xmlPullParser, "propertyXName", 2);
        String i7 = k.i(typedArray, xmlPullParser, "propertyYName", 3);
        if (i4 != 2) {
        }
        if (i6 != null || i7 != null) {
            s(androidx.core.graphics.d.e(i5), objectAnimator, f4 * 0.5f, i6, i7);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    private static void s(Path path, ObjectAnimator objectAnimator, float f4, String str, String str2) {
        int i4 = 1;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f5 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float f6 = 0.0f;
        do {
            f6 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f6));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f6 / f4)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f7 = f6 / (min - 1);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= min) {
                break;
            }
            pathMeasure2.getPosTan(f5 - ((Float) arrayList.get(i6)).floatValue(), fArr3, null);
            fArr[i5] = fArr3[0];
            fArr2[i5] = fArr3[1];
            f5 += f7;
            int i7 = i6 + 1;
            if (i7 < arrayList.size() && f5 > ((Float) arrayList.get(i7)).floatValue()) {
                pathMeasure2.nextContour();
                i6 = i7;
            }
            i4 = 1;
            i5++;
        }
        PropertyValuesHolder ofFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder ofFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (ofFloat == null) {
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[i4];
            propertyValuesHolderArr[0] = ofFloat2;
            objectAnimator.setValues(propertyValuesHolderArr);
        } else if (ofFloat2 == null) {
            PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[i4];
            propertyValuesHolderArr2[0] = ofFloat;
            objectAnimator.setValues(propertyValuesHolderArr2);
        } else {
            PropertyValuesHolder[] propertyValuesHolderArr3 = new PropertyValuesHolder[2];
            propertyValuesHolderArr3[0] = ofFloat;
            propertyValuesHolderArr3[i4] = ofFloat2;
            objectAnimator.setValues(propertyValuesHolderArr3);
        }
    }
}
