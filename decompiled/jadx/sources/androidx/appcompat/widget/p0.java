package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.h;

/* loaded from: classes.dex */
public class p0 {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final TypedArray f2977b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f2978c;

    private p0(Context context, TypedArray typedArray) {
        this.a = context;
        this.f2977b = typedArray;
    }

    public static p0 s(Context context, int i4, int[] iArr) {
        return new p0(context, context.obtainStyledAttributes(i4, iArr));
    }

    public static p0 t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new p0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static p0 u(Context context, AttributeSet attributeSet, int[] iArr, int i4, int i5) {
        return new p0(context, context.obtainStyledAttributes(attributeSet, iArr, i4, i5));
    }

    public boolean a(int i4, boolean z4) {
        return this.f2977b.getBoolean(i4, z4);
    }

    public int b(int i4, int i5) {
        return this.f2977b.getColor(i4, i5);
    }

    public ColorStateList c(int i4) {
        int resourceId;
        ColorStateList a;
        return (!this.f2977b.hasValue(i4) || (resourceId = this.f2977b.getResourceId(i4, 0)) == 0 || (a = h.a.a(this.a, resourceId)) == null) ? this.f2977b.getColorStateList(i4) : a;
    }

    public int d(int i4, int i5) {
        return this.f2977b.getDimensionPixelOffset(i4, i5);
    }

    public int e(int i4, int i5) {
        return this.f2977b.getDimensionPixelSize(i4, i5);
    }

    public Drawable f(int i4) {
        int resourceId;
        return (!this.f2977b.hasValue(i4) || (resourceId = this.f2977b.getResourceId(i4, 0)) == 0) ? this.f2977b.getDrawable(i4) : h.a.b(this.a, resourceId);
    }

    public Drawable g(int i4) {
        int resourceId;
        if (!this.f2977b.hasValue(i4) || (resourceId = this.f2977b.getResourceId(i4, 0)) == 0) {
            return null;
        }
        return g.b().d(this.a, resourceId, true);
    }

    public float h(int i4, float f4) {
        return this.f2977b.getFloat(i4, f4);
    }

    public Typeface i(int i4, int i5, h.e eVar) {
        int resourceId = this.f2977b.getResourceId(i4, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2978c == null) {
            this.f2978c = new TypedValue();
        }
        return androidx.core.content.res.h.g(this.a, resourceId, this.f2978c, i5, eVar);
    }

    public int j(int i4, int i5) {
        return this.f2977b.getInt(i4, i5);
    }

    public int k(int i4, int i5) {
        return this.f2977b.getInteger(i4, i5);
    }

    public int l(int i4, int i5) {
        return this.f2977b.getLayoutDimension(i4, i5);
    }

    public int m(int i4, int i5) {
        return this.f2977b.getResourceId(i4, i5);
    }

    public String n(int i4) {
        return this.f2977b.getString(i4);
    }

    public CharSequence o(int i4) {
        return this.f2977b.getText(i4);
    }

    public CharSequence[] p(int i4) {
        return this.f2977b.getTextArray(i4);
    }

    public TypedArray q() {
        return this.f2977b;
    }

    public boolean r(int i4) {
        return this.f2977b.hasValue(i4);
    }

    public TypedValue v(int i4) {
        return this.f2977b.peekValue(i4);
    }

    public void w() {
        this.f2977b.recycle();
    }
}
