package x0;

import android.text.Spannable;
import android.text.style.RelativeSizeSpan;

/* loaded from: classes.dex */
public abstract class f {
    public static void a(Spannable spannable, float f4, int i4, int i5, int i6) {
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spannable.getSpans(i4, i5, RelativeSizeSpan.class)) {
            if (spannable.getSpanStart(relativeSizeSpan) <= i4 && spannable.getSpanEnd(relativeSizeSpan) >= i5) {
                f4 *= relativeSizeSpan.getSizeChange();
            }
            c(spannable, relativeSizeSpan, i4, i5, i6);
        }
        spannable.setSpan(new RelativeSizeSpan(f4), i4, i5, i6);
    }

    public static void b(Spannable spannable, Object obj, int i4, int i5, int i6) {
        for (Object obj2 : spannable.getSpans(i4, i5, obj.getClass())) {
            c(spannable, obj2, i4, i5, i6);
        }
        spannable.setSpan(obj, i4, i5, i6);
    }

    private static void c(Spannable spannable, Object obj, int i4, int i5, int i6) {
        if (spannable.getSpanStart(obj) == i4 && spannable.getSpanEnd(obj) == i5 && spannable.getSpanFlags(obj) == i6) {
            spannable.removeSpan(obj);
        }
    }
}
