package v2;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;
import x0.d;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
abstract class f {
    public static void a(Spannable spannable, int i4, int i5, g gVar, c cVar, Map map, int i6) {
        c e4;
        g f4;
        int i7;
        if (gVar.l() != -1) {
            spannable.setSpan(new StyleSpan(gVar.l()), i4, i5, 33);
        }
        if (gVar.s()) {
            spannable.setSpan(new StrikethroughSpan(), i4, i5, 33);
        }
        if (gVar.t()) {
            spannable.setSpan(new UnderlineSpan(), i4, i5, 33);
        }
        if (gVar.q()) {
            x0.f.b(spannable, new ForegroundColorSpan(gVar.c()), i4, i5, 33);
        }
        if (gVar.p()) {
            x0.f.b(spannable, new BackgroundColorSpan(gVar.b()), i4, i5, 33);
        }
        if (gVar.d() != null) {
            x0.f.b(spannable, new TypefaceSpan(gVar.d()), i4, i5, 33);
        }
        if (gVar.o() != null) {
            b bVar = (b) y0.a.e(gVar.o());
            int i8 = bVar.a;
            if (i8 == -1) {
                i8 = (i6 == 2 || i6 == 1) ? 3 : 1;
                i7 = 1;
            } else {
                i7 = bVar.f14292b;
            }
            int i9 = bVar.f14293c;
            if (i9 == -2) {
                i9 = 1;
            }
            x0.f.b(spannable, new x0.g(i8, i7, i9), i4, i5, 33);
        }
        int j2 = gVar.j();
        if (j2 == 2) {
            c d3 = d(cVar, map);
            if (d3 != null && (e4 = e(d3, map)) != null) {
                if (e4.g() != 1 || e4.f(0).f14294b == null) {
                    n.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) n0.h(e4.f(0).f14294b);
                    g f5 = f(e4.f14298f, e4.l(), map);
                    int i10 = f5 != null ? f5.i() : -1;
                    if (i10 == -1 && (f4 = f(d3.f14298f, d3.l(), map)) != null) {
                        i10 = f4.i();
                    }
                    spannable.setSpan(new x0.e(str, i10), i4, i5, 33);
                }
            }
        } else if (j2 == 3 || j2 == 4) {
            spannable.setSpan(new a(), i4, i5, 33);
        }
        if (gVar.n()) {
            x0.f.b(spannable, new d(), i4, i5, 33);
        }
        int f6 = gVar.f();
        if (f6 == 1) {
            x0.f.b(spannable, new AbsoluteSizeSpan((int) gVar.e(), true), i4, i5, 33);
        } else if (f6 == 2) {
            x0.f.b(spannable, new RelativeSizeSpan(gVar.e()), i4, i5, 33);
        } else {
            if (f6 != 3) {
                return;
            }
            x0.f.a(spannable, gVar.e() / 100.0f, i4, i5, 33);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    private static c d(c cVar, Map map) {
        while (cVar != null) {
            g f4 = f(cVar.f14298f, cVar.l(), map);
            if (f4 != null && f4.j() == 1) {
                return cVar;
            }
            cVar = cVar.f14302j;
        }
        return null;
    }

    private static c e(c cVar, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(cVar);
        while (!arrayDeque.isEmpty()) {
            c cVar2 = (c) arrayDeque.pop();
            g f4 = f(cVar2.f14298f, cVar2.l(), map);
            if (f4 != null && f4.j() == 3) {
                return cVar2;
            }
            for (int g4 = cVar2.g() - 1; g4 >= 0; g4--) {
                arrayDeque.push(cVar2.f(g4));
            }
        }
        return null;
    }

    public static g f(g gVar, String[] strArr, Map map) {
        int i4 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i4 < length) {
                    gVar2.a((g) map.get(strArr[i4]));
                    i4++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return gVar.a((g) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i4 < length2) {
                    gVar.a((g) map.get(strArr[i4]));
                    i4++;
                }
            }
        }
        return gVar;
    }
}
