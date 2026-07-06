package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: i, reason: collision with root package name */
    private static g0 f2894i;
    private WeakHashMap a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.collection.h f2896b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.collection.i f2897c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakHashMap f2898d = new WeakHashMap(0);

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f2899e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2900f;

    /* renamed from: g, reason: collision with root package name */
    private f f2901g;

    /* renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f2893h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    private static final c f2895j = new c(6);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.g0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return i.a.l(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e4) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e4);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.g0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.b.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e4) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e4);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends androidx.collection.g {
        public c(int i4) {
            super(i4);
        }

        private static int b(int i4, PorterDuff.Mode mode) {
            return ((i4 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter c(int i4, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) get(Integer.valueOf(b(i4, mode)));
        }

        PorterDuffColorFilter d(int i4, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) put(Integer.valueOf(b(i4, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.g0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    j.a.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e4) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e4);
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* loaded from: classes.dex */
    public interface f {
        Drawable a(g0 g0Var, Context context, int i4);

        ColorStateList b(Context context, int i4);

        boolean c(Context context, int i4, Drawable drawable);

        PorterDuff.Mode d(int i4);

        boolean e(Context context, int i4, Drawable drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.g0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.g.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e4) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e4);
                return null;
            }
        }
    }

    private void a(String str, e eVar) {
        if (this.f2896b == null) {
            this.f2896b = new androidx.collection.h();
        }
        this.f2896b.put(str, eVar);
    }

    private synchronized boolean b(Context context, long j2, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            androidx.collection.f fVar = (androidx.collection.f) this.f2898d.get(context);
            if (fVar == null) {
                fVar = new androidx.collection.f();
                this.f2898d.put(context, fVar);
            }
            fVar.j(j2, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c(Context context, int i4, ColorStateList colorStateList) {
        if (this.a == null) {
            this.a = new WeakHashMap();
        }
        androidx.collection.i iVar = (androidx.collection.i) this.a.get(context);
        if (iVar == null) {
            iVar = new androidx.collection.i();
            this.a.put(context, iVar);
        }
        iVar.b(i4, colorStateList);
    }

    private void d(Context context) {
        if (this.f2900f) {
            return;
        }
        this.f2900f = true;
        Drawable j2 = j(context, j.b.a);
        if (j2 == null || !q(j2)) {
            this.f2900f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable f(Context context, int i4) {
        if (this.f2899e == null) {
            this.f2899e = new TypedValue();
        }
        TypedValue typedValue = this.f2899e;
        context.getResources().getValue(i4, typedValue, true);
        long e4 = e(typedValue);
        Drawable i5 = i(context, e4);
        if (i5 != null) {
            return i5;
        }
        f fVar = this.f2901g;
        Drawable a3 = fVar == null ? null : fVar.a(this, context, i4);
        if (a3 != null) {
            a3.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, e4, a3);
        }
        return a3;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized g0 h() {
        g0 g0Var;
        synchronized (g0.class) {
            try {
                if (f2894i == null) {
                    g0 g0Var2 = new g0();
                    f2894i = g0Var2;
                    p(g0Var2);
                }
                g0Var = f2894i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return g0Var;
    }

    private synchronized Drawable i(Context context, long j2) {
        androidx.collection.f fVar = (androidx.collection.f) this.f2898d.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) fVar.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.k(j2);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter l(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter c2;
        synchronized (g0.class) {
            c cVar = f2895j;
            c2 = cVar.c(i4, mode);
            if (c2 == null) {
                c2 = new PorterDuffColorFilter(i4, mode);
                cVar.d(i4, mode, c2);
            }
        }
        return c2;
    }

    private ColorStateList n(Context context, int i4) {
        androidx.collection.i iVar;
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null || (iVar = (androidx.collection.i) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) iVar.f(i4);
    }

    private static void p(g0 g0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            g0Var.a("vector", new g());
            g0Var.a("animated-vector", new b());
            g0Var.a("animated-selector", new a());
            g0Var.a("drawable", new d());
        }
    }

    private static boolean q(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.g) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable r(Context context, int i4) {
        int next;
        androidx.collection.h hVar = this.f2896b;
        if (hVar == null || hVar.isEmpty()) {
            return null;
        }
        androidx.collection.i iVar = this.f2897c;
        if (iVar != null) {
            String str = (String) iVar.f(i4);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f2896b.get(str) == null)) {
                return null;
            }
        } else {
            this.f2897c = new androidx.collection.i();
        }
        if (this.f2899e == null) {
            this.f2899e = new TypedValue();
        }
        TypedValue typedValue = this.f2899e;
        Resources resources = context.getResources();
        resources.getValue(i4, typedValue, true);
        long e4 = e(typedValue);
        Drawable i5 = i(context, e4);
        if (i5 != null) {
            return i5;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i4);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f2897c.b(i4, name);
                e eVar = (e) this.f2896b.get(name);
                if (eVar != null) {
                    i5 = eVar.a(context, xml, asAttributeSet, context.getTheme());
                }
                if (i5 != null) {
                    i5.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, e4, i5);
                }
            } catch (Exception e5) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e5);
            }
        }
        if (i5 == null) {
            this.f2897c.b(i4, "appcompat_skip_skip");
        }
        return i5;
    }

    private Drawable v(Context context, int i4, boolean z4, Drawable drawable) {
        ColorStateList m4 = m(context, i4);
        if (m4 != null) {
            Drawable q4 = androidx.core.graphics.drawable.a.q(drawable.mutate());
            androidx.core.graphics.drawable.a.n(q4, m4);
            PorterDuff.Mode o2 = o(i4);
            if (o2 == null) {
                return q4;
            }
            androidx.core.graphics.drawable.a.o(q4, o2);
            return q4;
        }
        f fVar = this.f2901g;
        if ((fVar == null || !fVar.e(context, i4, drawable)) && !x(context, i4, drawable) && z4) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void w(Drawable drawable, n0 n0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z4 = n0Var.f2955d;
        if (z4 || n0Var.f2954c) {
            drawable.setColorFilter(g(z4 ? n0Var.a : null, n0Var.f2954c ? n0Var.f2953b : f2893h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized Drawable j(Context context, int i4) {
        return k(context, i4, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable k(Context context, int i4, boolean z4) {
        Drawable r4;
        try {
            d(context);
            r4 = r(context, i4);
            if (r4 == null) {
                r4 = f(context, i4);
            }
            if (r4 == null) {
                r4 = androidx.core.content.a.getDrawable(context, i4);
            }
            if (r4 != null) {
                r4 = v(context, i4, z4, r4);
            }
            if (r4 != null) {
                z.a(r4);
            }
        } catch (Throwable th) {
            throw th;
        }
        return r4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList m(Context context, int i4) {
        ColorStateList n4;
        n4 = n(context, i4);
        if (n4 == null) {
            f fVar = this.f2901g;
            n4 = fVar == null ? null : fVar.b(context, i4);
            if (n4 != null) {
                c(context, i4, n4);
            }
        }
        return n4;
    }

    PorterDuff.Mode o(int i4) {
        f fVar = this.f2901g;
        if (fVar == null) {
            return null;
        }
        return fVar.d(i4);
    }

    public synchronized void s(Context context) {
        androidx.collection.f fVar = (androidx.collection.f) this.f2898d.get(context);
        if (fVar != null) {
            fVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable t(Context context, z0 z0Var, int i4) {
        try {
            Drawable r4 = r(context, i4);
            if (r4 == null) {
                r4 = z0Var.a(i4);
            }
            if (r4 == null) {
                return null;
            }
            return v(context, i4, false, r4);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void u(f fVar) {
        this.f2901g = fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x(Context context, int i4, Drawable drawable) {
        f fVar = this.f2901g;
        return fVar != null && fVar.c(context, i4, drawable);
    }
}
