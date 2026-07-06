package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {
        final int[] a;

        /* renamed from: b, reason: collision with root package name */
        final float[] f4552b;

        a(int i4, int i5) {
            this.a = new int[]{i4, i5};
            this.f4552b = new float[]{0.0f, 1.0f};
        }

        a(int i4, int i5, int i6) {
            this.a = new int[]{i4, i5, i6};
            this.f4552b = new float[]{0.0f, 0.5f, 1.0f};
        }

        a(List list, List list2) {
            int size = list.size();
            this.a = new int[size];
            this.f4552b = new float[size];
            for (int i4 = 0; i4 < size; i4++) {
                this.a[i4] = ((Integer) list.get(i4)).intValue();
                this.f4552b[i4] = ((Float) list2.get(i4)).floatValue();
            }
        }
    }

    private static a a(a aVar, int i4, int i5, boolean z4, int i6) {
        return aVar != null ? aVar : z4 ? new a(i4, i6, i5) : new a(i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray k4 = k.k(resources, theme, attributeSet, x.d.A);
        float f4 = k.f(k4, xmlPullParser, "startX", x.d.J, 0.0f);
        float f5 = k.f(k4, xmlPullParser, "startY", x.d.K, 0.0f);
        float f6 = k.f(k4, xmlPullParser, "endX", x.d.L, 0.0f);
        float f7 = k.f(k4, xmlPullParser, "endY", x.d.M, 0.0f);
        float f8 = k.f(k4, xmlPullParser, "centerX", x.d.E, 0.0f);
        float f9 = k.f(k4, xmlPullParser, "centerY", x.d.F, 0.0f);
        int g4 = k.g(k4, xmlPullParser, "type", x.d.D, 0);
        int b2 = k.b(k4, xmlPullParser, "startColor", x.d.B, 0);
        boolean j2 = k.j(xmlPullParser, "centerColor");
        int b5 = k.b(k4, xmlPullParser, "centerColor", x.d.I, 0);
        int b6 = k.b(k4, xmlPullParser, "endColor", x.d.C, 0);
        int g5 = k.g(k4, xmlPullParser, "tileMode", x.d.H, 0);
        float f10 = k.f(k4, xmlPullParser, "gradientRadius", x.d.G, 0.0f);
        k4.recycle();
        a a3 = a(c(resources, xmlPullParser, attributeSet, theme), b2, b6, j2, b5);
        if (g4 != 1) {
            return g4 != 2 ? new LinearGradient(f4, f5, f6, f7, a3.a, a3.f4552b, d(g5)) : new SweepGradient(f8, f9, a3.a, a3.f4552b);
        }
        if (f10 > 0.0f) {
            return new RadialGradient(f8, f9, f10, a3.a, a3.f4552b, d(g5));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r10.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static androidx.core.content.res.f.a c(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) {
        /*
            int r0 = r10.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r10.next()
            if (r3 == r1) goto L81
            int r5 = r10.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L81
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r10.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = x.d.N
            android.content.res.TypedArray r3 = androidx.core.content.res.k.k(r9, r12, r11, r3)
            int r5 = x.d.O
            boolean r6 = r3.hasValue(r5)
            int r7 = x.d.P
            boolean r8 = r3.hasValue(r7)
            if (r6 == 0) goto L66
            if (r8 == 0) goto L66
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            r6 = 0
            float r6 = r3.getFloat(r7, r6)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L66:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r10 = r10.getPositionDescription()
            r11.append(r10)
            java.lang.String r10 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L81:
            int r9 = r4.size()
            if (r9 <= 0) goto L8d
            androidx.core.content.res.f$a r9 = new androidx.core.content.res.f$a
            r9.<init>(r4, r2)
            return r9
        L8d:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.f.c(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):androidx.core.content.res.f$a");
    }

    private static Shader.TileMode d(int i4) {
        return i4 != 1 ? i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }
}
