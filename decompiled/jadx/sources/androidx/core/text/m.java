package androidx.core.text;

import android.os.Build;
import android.os.LocaleList;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class m implements Spannable {

    /* loaded from: classes.dex */
    public static final class a {
        private final TextPaint a;

        /* renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f4625b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4626c;

        /* renamed from: d, reason: collision with root package name */
        private final int f4627d;

        /* renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f4628e;

        /* renamed from: androidx.core.text.m$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0025a {
            private final TextPaint a;

            /* renamed from: c, reason: collision with root package name */
            private int f4630c = 1;

            /* renamed from: d, reason: collision with root package name */
            private int f4631d = 1;

            /* renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f4629b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0025a(TextPaint textPaint) {
                this.a = textPaint;
            }

            public a a() {
                return new a(this.a, this.f4629b, this.f4630c, this.f4631d);
            }

            public C0025a b(int i4) {
                this.f4630c = i4;
                return this;
            }

            public C0025a c(int i4) {
                this.f4631d = i4;
                return this;
            }

            public C0025a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f4629b = textDirectionHeuristic;
                return this;
            }
        }

        public a(PrecomputedText.Params params) {
            TextPaint textPaint;
            TextDirectionHeuristic textDirection;
            int breakStrategy;
            int hyphenationFrequency;
            textPaint = params.getTextPaint();
            this.a = textPaint;
            textDirection = params.getTextDirection();
            this.f4625b = textDirection;
            breakStrategy = params.getBreakStrategy();
            this.f4626c = breakStrategy;
            hyphenationFrequency = params.getHyphenationFrequency();
            this.f4627d = hyphenationFrequency;
            this.f4628e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i4, int i5) {
            PrecomputedText.Params.Builder breakStrategy;
            PrecomputedText.Params.Builder hyphenationFrequency;
            PrecomputedText.Params.Builder textDirection;
            PrecomputedText.Params build;
            if (Build.VERSION.SDK_INT >= 29) {
                breakStrategy = c.a(textPaint).setBreakStrategy(i4);
                hyphenationFrequency = breakStrategy.setHyphenationFrequency(i5);
                textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
                build = textDirection.build();
                this.f4628e = build;
            } else {
                this.f4628e = null;
            }
            this.a = textPaint;
            this.f4625b = textDirectionHeuristic;
            this.f4626c = i4;
            this.f4627d = i5;
        }

        public boolean a(a aVar) {
            LocaleList textLocales;
            LocaleList textLocales2;
            boolean equals;
            int i4 = Build.VERSION.SDK_INT;
            if (this.f4626c != aVar.b() || this.f4627d != aVar.c() || this.a.getTextSize() != aVar.e().getTextSize() || this.a.getTextScaleX() != aVar.e().getTextScaleX() || this.a.getTextSkewX() != aVar.e().getTextSkewX() || this.a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i4 >= 24) {
                textLocales = this.a.getTextLocales();
                textLocales2 = aVar.e().getTextLocales();
                equals = textLocales.equals(textLocales2);
                if (!equals) {
                    return false;
                }
            } else if (!this.a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            return this.a.getTypeface() == null ? aVar.e().getTypeface() == null : this.a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f4626c;
        }

        public int c() {
            return this.f4627d;
        }

        public TextDirectionHeuristic d() {
            return this.f4625b;
        }

        public TextPaint e() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f4625b == aVar.d();
        }

        public int hashCode() {
            LocaleList textLocales;
            if (Build.VERSION.SDK_INT < 24) {
                return d0.b.b(Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Float.valueOf(this.a.getLetterSpacing()), Integer.valueOf(this.a.getFlags()), this.a.getTextLocale(), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.f4625b, Integer.valueOf(this.f4626c), Integer.valueOf(this.f4627d));
            }
            Float valueOf = Float.valueOf(this.a.getTextSize());
            Float valueOf2 = Float.valueOf(this.a.getTextScaleX());
            Float valueOf3 = Float.valueOf(this.a.getTextSkewX());
            Float valueOf4 = Float.valueOf(this.a.getLetterSpacing());
            Integer valueOf5 = Integer.valueOf(this.a.getFlags());
            textLocales = this.a.getTextLocales();
            return d0.b.b(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, textLocales, this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.f4625b, Integer.valueOf(this.f4626c), Integer.valueOf(this.f4627d));
        }

        public String toString() {
            String fontVariationSettings;
            LocaleList textLocales;
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.a.getTextSize());
            sb.append(", textScaleX=" + this.a.getTextScaleX());
            sb.append(", textSkewX=" + this.a.getTextSkewX());
            int i4 = Build.VERSION.SDK_INT;
            sb.append(", letterSpacing=" + this.a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.a.isElegantTextHeight());
            if (i4 >= 24) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(", textLocale=");
                textLocales = this.a.getTextLocales();
                sb2.append(textLocales);
                sb.append(sb2.toString());
            } else {
                sb.append(", textLocale=" + this.a.getTextLocale());
            }
            sb.append(", typeface=" + this.a.getTypeface());
            if (i4 >= 26) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(", variationSettings=");
                fontVariationSettings = this.a.getFontVariationSettings();
                sb3.append(fontVariationSettings);
                sb.append(sb3.toString());
            }
            sb.append(", textDir=" + this.f4625b);
            sb.append(", breakStrategy=" + this.f4626c);
            sb.append(", hyphenationFrequency=" + this.f4627d);
            sb.append("}");
            return sb.toString();
        }
    }
}
