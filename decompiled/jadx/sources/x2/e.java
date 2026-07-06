package x2;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import x0.a;
import x0.f;
import y0.b0;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
public abstract class e {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f14520b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c, reason: collision with root package name */
    private static final Map f14521c;

    /* renamed from: d, reason: collision with root package name */
    private static final Map f14522d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: c, reason: collision with root package name */
        private static final Comparator f14523c = new f();
        private final c a;

        /* renamed from: b, reason: collision with root package name */
        private final int f14524b;

        private b(c cVar, int i4) {
            this.a = cVar;
            this.f14524b = i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(b bVar, b bVar2) {
            return Integer.compare(bVar.a.f14525b, bVar2.a.f14525b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14525b;

        /* renamed from: c, reason: collision with root package name */
        public final String f14526c;

        /* renamed from: d, reason: collision with root package name */
        public final Set f14527d;

        private c(String str, int i4, String str2, Set set) {
            this.f14525b = i4;
            this.a = str;
            this.f14526c = str2;
            this.f14527d = set;
        }

        public static c a(String str, int i4) {
            String str2;
            String trim = str.trim();
            y0.a.a(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] Z0 = n0.Z0(trim, "\\.");
            String str3 = Z0[0];
            HashSet hashSet = new HashSet();
            for (int i5 = 1; i5 < Z0.length; i5++) {
                hashSet.add(Z0[i5]);
            }
            return new c(str3, i4, str2, hashSet);
        }

        public static c b() {
            return new c("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d implements Comparable {

        /* renamed from: b, reason: collision with root package name */
        public final int f14528b;

        /* renamed from: c, reason: collision with root package name */
        public final x2.c f14529c;

        public d(int i4, x2.c cVar) {
            this.f14528b = i4;
            this.f14529c = cVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f14528b, dVar.f14528b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x2.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0144e {

        /* renamed from: c, reason: collision with root package name */
        public CharSequence f14531c;
        public long a = 0;

        /* renamed from: b, reason: collision with root package name */
        public long f14530b = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f14532d = 2;

        /* renamed from: e, reason: collision with root package name */
        public float f14533e = -3.4028235E38f;

        /* renamed from: f, reason: collision with root package name */
        public int f14534f = 1;

        /* renamed from: g, reason: collision with root package name */
        public int f14535g = 0;

        /* renamed from: h, reason: collision with root package name */
        public float f14536h = -3.4028235E38f;

        /* renamed from: i, reason: collision with root package name */
        public int f14537i = RecyclerView.UNDEFINED_DURATION;

        /* renamed from: j, reason: collision with root package name */
        public float f14538j = 1.0f;

        /* renamed from: k, reason: collision with root package name */
        public int f14539k = RecyclerView.UNDEFINED_DURATION;

        private static float b(float f4, int i4) {
            if (f4 == -3.4028235E38f || i4 != 0 || (f4 >= 0.0f && f4 <= 1.0f)) {
                return f4 != -3.4028235E38f ? f4 : i4 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        private static Layout.Alignment c(int i4) {
            if (i4 != 1) {
                if (i4 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i4 != 3) {
                    if (i4 != 4) {
                        if (i4 != 5) {
                            n.h("WebvttCueParser", "Unknown textAlignment: " + i4);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float d(int i4, float f4) {
            if (i4 == 0) {
                return 1.0f - f4;
            }
            if (i4 == 1) {
                return f4 <= 0.5f ? f4 * 2.0f : (1.0f - f4) * 2.0f;
            }
            if (i4 == 2) {
                return f4;
            }
            throw new IllegalStateException(String.valueOf(i4));
        }

        private static float e(int i4) {
            if (i4 != 4) {
                return i4 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int f(int i4) {
            if (i4 == 1) {
                return 0;
            }
            if (i4 == 3) {
                return 2;
            }
            if (i4 != 4) {
                return i4 != 5 ? 1 : 2;
            }
            return 0;
        }

        public x2.d a() {
            return new x2.d(g().a(), this.a, this.f14530b);
        }

        public a.b g() {
            float f4 = this.f14536h;
            if (f4 == -3.4028235E38f) {
                f4 = e(this.f14532d);
            }
            int i4 = this.f14537i;
            if (i4 == Integer.MIN_VALUE) {
                i4 = f(this.f14532d);
            }
            a.b r4 = new a.b().p(c(this.f14532d)).h(b(this.f14533e, this.f14534f), this.f14534f).i(this.f14535g).k(f4).l(i4).n(Math.min(this.f14538j, d(i4, f4))).r(this.f14539k);
            CharSequence charSequence = this.f14531c;
            if (charSequence != null) {
                r4.o(charSequence);
            }
            return r4;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f14521c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f14522d = Collections.unmodifiableMap(hashMap2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set set, int i4, int i5) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f14521c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i4, i5, 33);
            } else {
                Map map2 = f14522d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i4, i5, 33);
                }
            }
        }
    }

    private static void b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3309:
                if (str.equals("gt")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3464:
                if (str.equals("lt")) {
                    c2 = 1;
                    break;
                }
                break;
            case 96708:
                if (str.equals("amp")) {
                    c2 = 2;
                    break;
                }
                break;
            case 3374865:
                if (str.equals("nbsp")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                spannableStringBuilder.append('>');
                return;
            case 1:
                spannableStringBuilder.append('<');
                return;
            case 2:
                spannableStringBuilder.append('&');
                return;
            case 3:
                spannableStringBuilder.append(' ');
                return;
            default:
                n.h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                return;
        }
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List list, List list2) {
        int i4 = i(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f14523c);
        int i5 = cVar.f14525b;
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            if ("rt".equals(((b) arrayList.get(i7)).a.a)) {
                b bVar = (b) arrayList.get(i7);
                int g4 = g(i(list2, str, bVar.a), i4, 1);
                int i8 = bVar.a.f14525b - i6;
                int i9 = bVar.f14524b - i6;
                CharSequence subSequence = spannableStringBuilder.subSequence(i8, i9);
                spannableStringBuilder.delete(i8, i9);
                spannableStringBuilder.setSpan(new x0.e(subSequence.toString(), g4), i5, i8, 33);
                i6 += subSequence.length();
                i5 = i8;
            }
        }
    }

    private static void d(String str, c cVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i4 = cVar.f14525b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.a;
        str2.hashCode();
        char c2 = 65535;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c2 = 0;
                    break;
                }
                break;
            case 98:
                if (str2.equals("b")) {
                    c2 = 1;
                    break;
                }
                break;
            case 99:
                if (str2.equals("c")) {
                    c2 = 2;
                    break;
                }
                break;
            case 105:
                if (str2.equals("i")) {
                    c2 = 3;
                    break;
                }
                break;
            case 117:
                if (str2.equals("u")) {
                    c2 = 4;
                    break;
                }
                break;
            case 118:
                if (str2.equals("v")) {
                    c2 = 5;
                    break;
                }
                break;
            case 3314158:
                if (str2.equals("lang")) {
                    c2 = 6;
                    break;
                }
                break;
            case 3511770:
                if (str2.equals("ruby")) {
                    c2 = 7;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 5:
            case 6:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i4, length, 33);
                break;
            case 2:
                a(spannableStringBuilder, cVar.f14527d, i4, length);
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
                break;
            case 7:
                c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List h4 = h(list2, str, cVar);
        for (int i5 = 0; i5 < h4.size(); i5++) {
            e(spannableStringBuilder, ((d) h4.get(i5)).f14529c, i4, length);
        }
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, x2.c cVar, int i4, int i5) {
        if (cVar == null) {
            return;
        }
        if (cVar.i() != -1) {
            f.b(spannableStringBuilder, new StyleSpan(cVar.i()), i4, i5, 33);
        }
        if (cVar.l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i4, i5, 33);
        }
        if (cVar.m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, 33);
        }
        if (cVar.k()) {
            f.b(spannableStringBuilder, new ForegroundColorSpan(cVar.c()), i4, i5, 33);
        }
        if (cVar.j()) {
            f.b(spannableStringBuilder, new BackgroundColorSpan(cVar.a()), i4, i5, 33);
        }
        if (cVar.d() != null) {
            f.b(spannableStringBuilder, new TypefaceSpan(cVar.d()), i4, i5, 33);
        }
        int f4 = cVar.f();
        if (f4 == 1) {
            f.b(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.e(), true), i4, i5, 33);
        } else if (f4 == 2) {
            f.b(spannableStringBuilder, new RelativeSizeSpan(cVar.e()), i4, i5, 33);
        } else if (f4 == 3) {
            f.b(spannableStringBuilder, new RelativeSizeSpan(cVar.e() / 100.0f), i4, i5, 33);
        }
        if (cVar.b()) {
            spannableStringBuilder.setSpan(new x0.d(), i4, i5, 33);
        }
    }

    private static int f(String str, int i4) {
        int indexOf = str.indexOf(62, i4);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    private static int g(int i4, int i5, int i6) {
        if (i4 != -1) {
            return i4;
        }
        if (i5 != -1) {
            return i5;
        }
        if (i6 != -1) {
            return i6;
        }
        throw new IllegalArgumentException();
    }

    private static List h(List list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            x2.c cVar2 = (x2.c) list.get(i4);
            int h4 = cVar2.h(str, cVar.a, cVar.f14527d, cVar.f14526c);
            if (h4 > 0) {
                arrayList.add(new d(h4, cVar2));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int i(List list, String str, c cVar) {
        List h4 = h(list, str, cVar);
        for (int i4 = 0; i4 < h4.size(); i4++) {
            x2.c cVar2 = ((d) h4.get(i4)).f14529c;
            if (cVar2.g() != -1) {
                return cVar2.g();
            }
        }
        return -1;
    }

    private static String j(String str) {
        String trim = str.trim();
        y0.a.a(!trim.isEmpty());
        return n0.a1(trim, "[ \\.]")[0];
    }

    private static boolean k(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 98:
                if (str.equals("b")) {
                    c2 = 0;
                    break;
                }
                break;
            case 99:
                if (str.equals("c")) {
                    c2 = 1;
                    break;
                }
                break;
            case 105:
                if (str.equals("i")) {
                    c2 = 2;
                    break;
                }
                break;
            case 117:
                if (str.equals("u")) {
                    c2 = 3;
                    break;
                }
                break;
            case 118:
                if (str.equals("v")) {
                    c2 = 4;
                    break;
                }
                break;
            case 3650:
                if (str.equals("rt")) {
                    c2 = 5;
                    break;
                }
                break;
            case 3314158:
                if (str.equals("lang")) {
                    c2 = 6;
                    break;
                }
                break;
            case 3511770:
                if (str.equals("ruby")) {
                    c2 = 7;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public static x0.a l(CharSequence charSequence) {
        C0144e c0144e = new C0144e();
        c0144e.f14531c = charSequence;
        return c0144e.g().a();
    }

    private static x2.d m(String str, Matcher matcher, b0 b0Var, List list) {
        C0144e c0144e = new C0144e();
        try {
            c0144e.a = h.c((String) y0.a.e(matcher.group(1)));
            c0144e.f14530b = h.c((String) y0.a.e(matcher.group(2)));
            p((String) y0.a.e(matcher.group(3)), c0144e);
            StringBuilder sb = new StringBuilder();
            String s4 = b0Var.s();
            while (!TextUtils.isEmpty(s4)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(s4.trim());
                s4 = b0Var.s();
            }
            c0144e.f14531c = q(str, sb.toString(), list);
            return c0144e.a();
        } catch (NumberFormatException unused) {
            n.h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    public static x2.d n(b0 b0Var, List list) {
        String s4 = b0Var.s();
        if (s4 == null) {
            return null;
        }
        Pattern pattern = a;
        Matcher matcher = pattern.matcher(s4);
        if (matcher.matches()) {
            return m(null, matcher, b0Var, list);
        }
        String s5 = b0Var.s();
        if (s5 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(s5);
        if (matcher2.matches()) {
            return m(s4.trim(), matcher2, b0Var, list);
        }
        return null;
    }

    static a.b o(String str) {
        C0144e c0144e = new C0144e();
        p(str, c0144e);
        return c0144e.g();
    }

    private static void p(String str, C0144e c0144e) {
        Matcher matcher = f14520b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) y0.a.e(matcher.group(1));
            String str3 = (String) y0.a.e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    s(str3, c0144e);
                } else if ("align".equals(str2)) {
                    c0144e.f14532d = v(str3);
                } else if ("position".equals(str2)) {
                    u(str3, c0144e);
                } else if ("size".equals(str2)) {
                    c0144e.f14538j = h.b(str3);
                } else if ("vertical".equals(str2)) {
                    c0144e.f14539k = w(str3);
                } else {
                    n.h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                n.h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    static SpannedString q(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (i4 < str2.length()) {
            char charAt = str2.charAt(i4);
            if (charAt == '&') {
                i4++;
                int indexOf = str2.indexOf(59, i4);
                int indexOf2 = str2.indexOf(32, i4);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    b(str2.substring(i4, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i4 = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i4++;
            } else {
                int i5 = i4 + 1;
                if (i5 < str2.length()) {
                    boolean z4 = str2.charAt(i5) == '/';
                    i5 = f(str2, i5);
                    int i6 = i5 - 2;
                    boolean z5 = str2.charAt(i6) == '/';
                    int i7 = i4 + (z4 ? 2 : 1);
                    if (!z5) {
                        i6 = i5 - 1;
                    }
                    String substring = str2.substring(i7, i6);
                    if (!substring.trim().isEmpty()) {
                        String j2 = j(substring);
                        if (k(j2)) {
                            if (!z4) {
                                if (!z5) {
                                    arrayDeque.push(c.a(substring, spannableStringBuilder.length()));
                                }
                            }
                            while (!arrayDeque.isEmpty()) {
                                c cVar = (c) arrayDeque.pop();
                                d(str, cVar, arrayList, spannableStringBuilder, list);
                                if (arrayDeque.isEmpty()) {
                                    arrayList.clear();
                                } else {
                                    arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                }
                                if (cVar.a.equals(j2)) {
                                    break;
                                }
                            }
                        }
                    }
                }
                i4 = i5;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, c.b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int r(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 1;
                    break;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    c2 = 2;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 0;
            default:
                n.h("WebvttCueParser", "Invalid anchor value: " + str);
                return RecyclerView.UNDEFINED_DURATION;
        }
    }

    private static void s(String str, C0144e c0144e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c0144e.f14535g = r(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            c0144e.f14533e = h.b(str);
            c0144e.f14534f = 0;
        } else {
            c0144e.f14533e = Integer.parseInt(str);
            c0144e.f14534f = 1;
        }
    }

    private static int t(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1842484672:
                if (str.equals("line-left")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1276788989:
                if (str.equals("line-right")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 3;
                    break;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    c2 = 4;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 5:
                return 0;
            case 1:
            case 3:
                return 1;
            case 2:
            case 4:
                return 2;
            default:
                n.h("WebvttCueParser", "Invalid anchor value: " + str);
                return RecyclerView.UNDEFINED_DURATION;
        }
    }

    private static void u(String str, C0144e c0144e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c0144e.f14537i = t(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        c0144e.f14536h = h.b(str);
    }

    private static int v(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 1;
                    break;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    c2 = 2;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c2 = 3;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c2 = 4;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 1;
            default:
                n.h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    private static int w(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        n.h("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return RecyclerView.UNDEFINED_DURATION;
    }
}
