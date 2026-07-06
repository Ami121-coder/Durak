package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class k {
    public static boolean a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i4, boolean z4) {
        return !j(xmlPullParser, str) ? z4 : typedArray.getBoolean(i4, z4);
    }

    public static int b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i4, int i5) {
        return !j(xmlPullParser, str) ? i5 : typedArray.getColor(i4, i5);
    }

    public static ColorStateList c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i4) {
        if (!j(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i4, typedValue);
        int i5 = typedValue.type;
        if (i5 != 2) {
            return (i5 < 28 || i5 > 31) ? c.d(typedArray.getResources(), typedArray.getResourceId(i4, 0), theme) : d(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i4 + ": " + typedValue);
    }

    private static ColorStateList d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    public static d e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i4, int i5) {
        if (j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i4, typedValue);
            int i6 = typedValue.type;
            if (i6 >= 28 && i6 <= 31) {
                return d.b(typedValue.data);
            }
            d g4 = d.g(typedArray.getResources(), typedArray.getResourceId(i4, 0), theme);
            if (g4 != null) {
                return g4;
            }
        }
        return d.b(i5);
    }

    public static float f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i4, float f4) {
        return !j(xmlPullParser, str) ? f4 : typedArray.getFloat(i4, f4);
    }

    public static int g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i4, int i5) {
        return !j(xmlPullParser, str) ? i5 : typedArray.getInt(i4, i5);
    }

    public static int h(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i4, int i5) {
        return !j(xmlPullParser, str) ? i5 : typedArray.getResourceId(i4, i5);
    }

    public static String i(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i4) {
        if (j(xmlPullParser, str)) {
            return typedArray.getString(i4);
        }
        return null;
    }

    public static boolean j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static TypedArray k(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static TypedValue l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i4) {
        if (j(xmlPullParser, str)) {
            return typedArray.peekValue(i4);
        }
        return null;
    }
}
