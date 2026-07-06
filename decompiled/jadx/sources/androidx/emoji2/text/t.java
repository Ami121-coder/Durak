package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class t implements Spannable {

    /* renamed from: b, reason: collision with root package name */
    private boolean f5238b = false;

    /* renamed from: c, reason: collision with root package name */
    private Spannable f5239c;

    /* loaded from: classes.dex */
    private static class a {
        static IntStream a(CharSequence charSequence) {
            IntStream chars;
            chars = charSequence.chars();
            return chars;
        }

        static IntStream b(CharSequence charSequence) {
            IntStream codePoints;
            codePoints = charSequence.codePoints();
            return codePoints;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            return charSequence instanceof androidx.core.text.m;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.t.b
        boolean a(CharSequence charSequence) {
            return u.a(charSequence) || (charSequence instanceof androidx.core.text.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(Spannable spannable) {
        this.f5239c = spannable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(CharSequence charSequence) {
        this.f5239c = new SpannableString(charSequence);
    }

    private void a() {
        Spannable spannable = this.f5239c;
        if (!this.f5238b && c().a(spannable)) {
            this.f5239c = new SpannableString(spannable);
        }
        this.f5238b = true;
    }

    static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Spannable b() {
        return this.f5239c;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i4) {
        return this.f5239c.charAt(i4);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f5239c);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f5239c);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5239c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5239c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5239c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i4, int i5, Class cls) {
        return this.f5239c.getSpans(i4, i5, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5239c.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i4, int i5, Class cls) {
        return this.f5239c.nextSpanTransition(i4, i5, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f5239c.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i4, int i5, int i6) {
        a();
        this.f5239c.setSpan(obj, i4, i5, i6);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i4, int i5) {
        return this.f5239c.subSequence(i4, i5);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f5239c.toString();
    }
}
