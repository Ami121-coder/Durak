package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* loaded from: classes.dex */
class e {
    private final CheckedTextView a;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f2865b = null;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f2866c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2867d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2868e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2869f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(CheckedTextView checkedTextView) {
        this.a = checkedTextView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        Drawable a = androidx.core.widget.b.a(this.a);
        if (a != null) {
            if (this.f2867d || this.f2868e) {
                Drawable mutate = androidx.core.graphics.drawable.a.q(a).mutate();
                if (this.f2867d) {
                    androidx.core.graphics.drawable.a.n(mutate, this.f2865b);
                }
                if (this.f2868e) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f2866c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.a.getDrawableState());
                }
                this.a.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f2865b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode c() {
        return this.f2866c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005e A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:9:0x0056, B:11:0x005e, B:12:0x0067, B:14:0x006f, B:21:0x003b, B:23:0x0043, B:25:0x0049), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006f A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:9:0x0056, B:11:0x005e, B:12:0x0067, B:14:0x006f, B:21:0x003b, B:23:0x0043, B:25:0x0049), top: B:2:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.CheckedTextView r0 = r9.a
            android.content.Context r0 = r0.getContext()
            int[] r3 = g.j.R0
            r8 = 0
            androidx.appcompat.widget.p0 r0 = androidx.appcompat.widget.p0.u(r0, r10, r3, r11, r8)
            android.widget.CheckedTextView r1 = r9.a
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.q()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.x0.g0(r1, r2, r3, r4, r5, r6, r7)
            int r10 = g.j.T0     // Catch: java.lang.Throwable -> L39
            boolean r11 = r0.r(r10)     // Catch: java.lang.Throwable -> L39
            if (r11 == 0) goto L3b
            int r10 = r0.m(r10, r8)     // Catch: java.lang.Throwable -> L39
            if (r10 == 0) goto L3b
            android.widget.CheckedTextView r11 = r9.a     // Catch: java.lang.Throwable -> L39 android.content.res.Resources.NotFoundException -> L3b
            android.content.Context r1 = r11.getContext()     // Catch: java.lang.Throwable -> L39 android.content.res.Resources.NotFoundException -> L3b
            android.graphics.drawable.Drawable r10 = h.a.b(r1, r10)     // Catch: java.lang.Throwable -> L39 android.content.res.Resources.NotFoundException -> L3b
            r11.setCheckMarkDrawable(r10)     // Catch: java.lang.Throwable -> L39 android.content.res.Resources.NotFoundException -> L3b
            goto L56
        L39:
            r10 = move-exception
            goto L82
        L3b:
            int r10 = g.j.S0     // Catch: java.lang.Throwable -> L39
            boolean r11 = r0.r(r10)     // Catch: java.lang.Throwable -> L39
            if (r11 == 0) goto L56
            int r10 = r0.m(r10, r8)     // Catch: java.lang.Throwable -> L39
            if (r10 == 0) goto L56
            android.widget.CheckedTextView r11 = r9.a     // Catch: java.lang.Throwable -> L39
            android.content.Context r1 = r11.getContext()     // Catch: java.lang.Throwable -> L39
            android.graphics.drawable.Drawable r10 = h.a.b(r1, r10)     // Catch: java.lang.Throwable -> L39
            r11.setCheckMarkDrawable(r10)     // Catch: java.lang.Throwable -> L39
        L56:
            int r10 = g.j.U0     // Catch: java.lang.Throwable -> L39
            boolean r11 = r0.r(r10)     // Catch: java.lang.Throwable -> L39
            if (r11 == 0) goto L67
            android.widget.CheckedTextView r11 = r9.a     // Catch: java.lang.Throwable -> L39
            android.content.res.ColorStateList r10 = r0.c(r10)     // Catch: java.lang.Throwable -> L39
            androidx.core.widget.b.b(r11, r10)     // Catch: java.lang.Throwable -> L39
        L67:
            int r10 = g.j.V0     // Catch: java.lang.Throwable -> L39
            boolean r11 = r0.r(r10)     // Catch: java.lang.Throwable -> L39
            if (r11 == 0) goto L7e
            android.widget.CheckedTextView r11 = r9.a     // Catch: java.lang.Throwable -> L39
            r1 = -1
            int r10 = r0.j(r10, r1)     // Catch: java.lang.Throwable -> L39
            r1 = 0
            android.graphics.PorterDuff$Mode r10 = androidx.appcompat.widget.z.d(r10, r1)     // Catch: java.lang.Throwable -> L39
            androidx.core.widget.b.c(r11, r10)     // Catch: java.lang.Throwable -> L39
        L7e:
            r0.w()
            return
        L82:
            r0.w()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.e.d(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        if (this.f2869f) {
            this.f2869f = false;
        } else {
            this.f2869f = true;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(ColorStateList colorStateList) {
        this.f2865b = colorStateList;
        this.f2867d = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(PorterDuff.Mode mode) {
        this.f2866c = mode;
        this.f2868e = true;
        a();
    }
}
