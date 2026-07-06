package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* loaded from: classes.dex */
public abstract class l0 {
    private static final ThreadLocal a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    static final int[] f2935b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    static final int[] f2936c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    static final int[] f2937d = {R.attr.state_activated};

    /* renamed from: e, reason: collision with root package name */
    static final int[] f2938e = {R.attr.state_pressed};

    /* renamed from: f, reason: collision with root package name */
    static final int[] f2939f = {R.attr.state_checked};

    /* renamed from: g, reason: collision with root package name */
    static final int[] f2940g = {R.attr.state_selected};

    /* renamed from: h, reason: collision with root package name */
    static final int[] f2941h = {-16842919, -16842908};

    /* renamed from: i, reason: collision with root package name */
    static final int[] f2942i = new int[0];

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f2943j = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(g.j.A0);
        try {
            if (!obtainStyledAttributes.hasValue(g.j.F0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i4) {
        ColorStateList e4 = e(context, i4);
        if (e4 != null && e4.isStateful()) {
            return e4.getColorForState(f2935b, e4.getDefaultColor());
        }
        TypedValue f4 = f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, f4, true);
        return d(context, i4, f4.getFloat());
    }

    public static int c(Context context, int i4) {
        int[] iArr = f2943j;
        iArr[0] = i4;
        p0 t4 = p0.t(context, null, iArr);
        try {
            return t4.b(0, 0);
        } finally {
            t4.w();
        }
    }

    static int d(Context context, int i4, float f4) {
        return androidx.core.graphics.a.g(c(context, i4), Math.round(Color.alpha(r0) * f4));
    }

    public static ColorStateList e(Context context, int i4) {
        int[] iArr = f2943j;
        iArr[0] = i4;
        p0 t4 = p0.t(context, null, iArr);
        try {
            return t4.c(0);
        } finally {
            t4.w();
        }
    }

    private static TypedValue f() {
        ThreadLocal threadLocal = a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
