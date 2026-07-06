package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.content.res.h;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* loaded from: classes.dex */
class p {
    private final TextView a;

    /* renamed from: b, reason: collision with root package name */
    private n0 f2958b;

    /* renamed from: c, reason: collision with root package name */
    private n0 f2959c;

    /* renamed from: d, reason: collision with root package name */
    private n0 f2960d;

    /* renamed from: e, reason: collision with root package name */
    private n0 f2961e;

    /* renamed from: f, reason: collision with root package name */
    private n0 f2962f;

    /* renamed from: g, reason: collision with root package name */
    private n0 f2963g;

    /* renamed from: h, reason: collision with root package name */
    private n0 f2964h;

    /* renamed from: i, reason: collision with root package name */
    private final q f2965i;

    /* renamed from: j, reason: collision with root package name */
    private int f2966j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f2967k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f2968l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f2969m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends h.e {
        final /* synthetic */ int a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2970b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f2971c;

        a(int i4, int i5, WeakReference weakReference) {
            this.a = i4;
            this.f2970b = i5;
            this.f2971c = weakReference;
        }

        @Override // androidx.core.content.res.h.e
        /* renamed from: h */
        public void f(int i4) {
        }

        @Override // androidx.core.content.res.h.e
        /* renamed from: i */
        public void g(Typeface typeface) {
            int i4;
            if (Build.VERSION.SDK_INT >= 28 && (i4 = this.a) != -1) {
                typeface = f.a(typeface, i4, (this.f2970b & 2) != 0);
            }
            p.this.n(this.f2971c, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f2973b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Typeface f2974c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f2975d;

        b(TextView textView, Typeface typeface, int i4) {
            this.f2973b = textView;
            this.f2974c = typeface;
            this.f2975d = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2973b.setTypeface(this.f2974c, this.f2975d);
        }
    }

    /* loaded from: classes.dex */
    static class c {
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* loaded from: classes.dex */
    static class d {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* loaded from: classes.dex */
    static class e {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i4, int i5, int i6, int i7) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i4, i5, i6, i7);
        }

        static void c(TextView textView, int[] iArr, int i4) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i4);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f {
        static Typeface a(Typeface typeface, int i4, boolean z4) {
            return Typeface.create(typeface, i4, z4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(TextView textView) {
        this.a = textView;
        this.f2965i = new q(textView);
    }

    private void B(int i4, float f4) {
        this.f2965i.t(i4, f4);
    }

    private void C(Context context, p0 p0Var) {
        String n4;
        this.f2966j = p0Var.j(g.j.X2, this.f2966j);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int j2 = p0Var.j(g.j.a3, -1);
            this.f2967k = j2;
            if (j2 != -1) {
                this.f2966j &= 2;
            }
        }
        int i5 = g.j.Z2;
        if (!p0Var.r(i5) && !p0Var.r(g.j.f9187b3)) {
            int i6 = g.j.W2;
            if (p0Var.r(i6)) {
                this.f2969m = false;
                int j4 = p0Var.j(i6, 1);
                if (j4 == 1) {
                    this.f2968l = Typeface.SANS_SERIF;
                    return;
                } else if (j4 == 2) {
                    this.f2968l = Typeface.SERIF;
                    return;
                } else {
                    if (j4 != 3) {
                        return;
                    }
                    this.f2968l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f2968l = null;
        int i7 = g.j.f9187b3;
        if (p0Var.r(i7)) {
            i5 = i7;
        }
        int i8 = this.f2967k;
        int i9 = this.f2966j;
        if (!context.isRestricted()) {
            try {
                Typeface i10 = p0Var.i(i5, this.f2966j, new a(i8, i9, new WeakReference(this.a)));
                if (i10 != null) {
                    if (i4 < 28 || this.f2967k == -1) {
                        this.f2968l = i10;
                    } else {
                        this.f2968l = f.a(Typeface.create(i10, 0), this.f2967k, (this.f2966j & 2) != 0);
                    }
                }
                this.f2969m = this.f2968l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f2968l != null || (n4 = p0Var.n(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f2967k == -1) {
            this.f2968l = Typeface.create(n4, this.f2966j);
        } else {
            this.f2968l = f.a(Typeface.create(n4, 0), this.f2967k, (this.f2966j & 2) != 0);
        }
    }

    private void a(Drawable drawable, n0 n0Var) {
        if (drawable == null || n0Var == null) {
            return;
        }
        g.i(drawable, n0Var, this.a.getDrawableState());
    }

    private static n0 d(Context context, g gVar, int i4) {
        ColorStateList f4 = gVar.f(context, i4);
        if (f4 == null) {
            return null;
        }
        n0 n0Var = new n0();
        n0Var.f2955d = true;
        n0Var.a = f4;
        return n0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView2 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        n0 n0Var = this.f2964h;
        this.f2958b = n0Var;
        this.f2959c = n0Var;
        this.f2960d = n0Var;
        this.f2961e = n0Var;
        this.f2962f = n0Var;
        this.f2963g = n0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(int i4, float f4) {
        if (a1.f2848c || l()) {
            return;
        }
        B(i4, f4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f2958b != null || this.f2959c != null || this.f2960d != null || this.f2961e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.f2958b);
            a(compoundDrawables[1], this.f2959c);
            a(compoundDrawables[2], this.f2960d);
            a(compoundDrawables[3], this.f2961e);
        }
        if (this.f2962f == null && this.f2963g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f2962f);
        a(compoundDrawablesRelative[2], this.f2963g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f2965i.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f2965i.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f2965i.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f2965i.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] h() {
        return this.f2965i.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f2965i.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        n0 n0Var = this.f2964h;
        if (n0Var != null) {
            return n0Var.a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode k() {
        n0 n0Var = this.f2964h;
        if (n0Var != null) {
            return n0Var.f2953b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return this.f2965i.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m(android.util.AttributeSet r19, int r20) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.p.m(android.util.AttributeSet, int):void");
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f2969m) {
            this.f2968l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f2966j));
                } else {
                    textView.setTypeface(typeface, this.f2966j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(boolean z4, int i4, int i5, int i6, int i7) {
        if (a1.f2848c) {
            return;
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(Context context, int i4) {
        String n4;
        p0 s4 = p0.s(context, i4, g.j.U2);
        int i5 = g.j.d3;
        if (s4.r(i5)) {
            s(s4.a(i5, false));
        }
        int i6 = Build.VERSION.SDK_INT;
        int i7 = g.j.V2;
        if (s4.r(i7) && s4.e(i7, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        C(context, s4);
        if (i6 >= 26) {
            int i8 = g.j.f9191c3;
            if (s4.r(i8) && (n4 = s4.n(i8)) != null) {
                e.d(this.a, n4);
            }
        }
        s4.w();
        Typeface typeface = this.f2968l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.f2966j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        h0.c.f(editorInfo, textView.getText());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z4) {
        this.a.setAllCaps(z4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i4, int i5, int i6, int i7) {
        this.f2965i.p(i4, i5, i6, i7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(int[] iArr, int i4) {
        this.f2965i.q(iArr, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i4) {
        this.f2965i.r(i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList) {
        if (this.f2964h == null) {
            this.f2964h = new n0();
        }
        n0 n0Var = this.f2964h;
        n0Var.a = colorStateList;
        n0Var.f2955d = colorStateList != null;
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(PorterDuff.Mode mode) {
        if (this.f2964h == null) {
            this.f2964h = new n0();
        }
        n0 n0Var = this.f2964h;
        n0Var.f2953b = mode;
        n0Var.f2954c = mode != null;
        z();
    }
}
