package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.emoji2.text.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e implements f.e {

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f5162b = new ThreadLocal();
    private final TextPaint a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e() {
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal threadLocal = f5162b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.f.e
    public boolean a(CharSequence charSequence, int i4, int i5, int i6) {
        StringBuilder b2 = b();
        b2.setLength(0);
        while (i4 < i5) {
            b2.append(charSequence.charAt(i4));
            i4++;
        }
        return androidx.core.graphics.c.a(this.a, b2.toString());
    }
}
