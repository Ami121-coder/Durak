package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.text.Regex;

/* renamed from: io.appmetrica.analytics.impl.w8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0723w8 implements InterfaceC0443l2 {
    public final int a = 5;

    /* renamed from: b, reason: collision with root package name */
    public final int f12122b = 100;

    /* renamed from: c, reason: collision with root package name */
    public final int f12123c = 255;

    /* renamed from: d, reason: collision with root package name */
    public final int f12124d = 2;

    /* renamed from: e, reason: collision with root package name */
    public final int f12125e = 63;

    /* renamed from: f, reason: collision with root package name */
    public final int f12126f = 1;

    /* renamed from: g, reason: collision with root package name */
    public final int f12127g = 2;

    /* renamed from: h, reason: collision with root package name */
    public final int f12128h = 1;

    /* renamed from: i, reason: collision with root package name */
    public final int f12129i = 64;

    /* renamed from: j, reason: collision with root package name */
    public final Regex f12130j = new Regex(Application.s("\ufd90"));

    /* renamed from: k, reason: collision with root package name */
    public final Regex f12131k = new Regex(Application.s("\ufd91"));

    /* renamed from: l, reason: collision with root package name */
    public final List f12132l = a7.r.m(new String[]{Application.s("ﶔ"), Application.s("ﶕ"), Application.s("ﶖ"), Application.s("ﶗ"), Application.s("ﶘ"), Application.s("ﶙ"), Application.s("ﶚ"), Application.s("ﶛ"), Application.s("ﶜ"), Application.s("ﶝ"), Application.s("ﶞ"), Application.s("ﶟ"), Application.s("ﶠ"), Application.s("ﶡ"), Application.s("ﶢ"), Application.s("ﶣ"), Application.s("ﶤ"), Application.s("ﶒ"), Application.s("ﶓ")});

    /* renamed from: m, reason: collision with root package name */
    public final String f12133m = Application.s("ﶥ");

    /* renamed from: n, reason: collision with root package name */
    public final String f12134n = Application.s("ﶦ");

    /* renamed from: o, reason: collision with root package name */
    public final String f12135o = Application.s("ﶧ");

    @Override // io.appmetrica.analytics.impl.InterfaceC0443l2
    public final String a(String str) {
        Character j12;
        String lowerCase = new Regex(Application.s("ﶨ")).d(kotlin.text.g.a1(str).toString(), "").toLowerCase(Locale.ROOT);
        int i02 = kotlin.text.g.i0(lowerCase, '@', 0, false, 6, (Object) null);
        if (i02 == -1) {
            return null;
        }
        String substring = lowerCase.substring(0, i02);
        String substring2 = lowerCase.substring(i02 + 1);
        int length = substring.length();
        if (length >= this.f12128h && length <= this.f12129i) {
            List C0 = kotlin.text.g.C0(substring, new char[]{'.'}, false, 0, 6, (Object) null);
            if (!(C0 instanceof Collection) || !C0.isEmpty()) {
                Iterator it = C0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str2 = (String) it.next();
                    int length2 = str2.length();
                    if (length2 < this.f12128h) {
                        break;
                    }
                    Character h12 = kotlin.text.g.h1(str2);
                    if (h12 == null || h12.charValue() != '\"' || (j12 = kotlin.text.g.j1(str2)) == null || j12.charValue() != '\"' || length2 <= 2) {
                        if (!this.f12130j.c(str2)) {
                            break;
                        }
                    } else {
                        int i4 = 1;
                        while (true) {
                            int i5 = i4 + 2;
                            if (i5 >= str2.length()) {
                                break;
                            }
                            char charAt = str2.charAt(i4);
                            if (charAt < ' ' || charAt == '\"' || charAt > '~') {
                                break;
                            }
                            if (charAt == '\\') {
                                if (i5 == str2.length()) {
                                    break;
                                }
                                i4++;
                                if (str2.charAt(i4) < ' ') {
                                    break;
                                }
                            }
                            i4++;
                        }
                    }
                }
            }
            if (substring2.length() <= this.f12123c) {
                List D0 = kotlin.text.g.D0(substring2, new String[]{Application.s("ﶩ")}, false, 0, 6, (Object) null);
                if (D0.size() >= this.f12124d) {
                    List T = a7.r.T(D0, 1);
                    if (!(T instanceof Collection) || !T.isEmpty()) {
                        Iterator it2 = T.iterator();
                        while (it2.hasNext()) {
                            if (!b((String) it2.next())) {
                                break;
                            }
                        }
                    }
                    String str3 = (String) a7.r.l0(D0);
                    if (str3.length() >= this.f12127g && b(str3)) {
                        for (int i6 = 0; i6 < str3.length(); i6++) {
                            if (!Character.isDigit(str3.charAt(i6))) {
                                String J = kotlin.text.g.J(substring2, this.f12135o, this.f12134n, false, 4, (Object) null);
                                t7.d b2 = Regex.b(this.f12131k, J, 0, 2, (Object) null);
                                if (b2 != null) {
                                    List b5 = b2.b();
                                    String str4 = (String) b5.get(1);
                                    String str5 = (String) b5.get(2);
                                    if (str5.length() <= 0 ? str4.length() > 0 : this.f12132l.contains(str5)) {
                                        J = this.f12133m;
                                    }
                                }
                                if (kotlin.jvm.internal.p.e(J, this.f12133m)) {
                                    substring = kotlin.text.g.J(substring, Application.s("ﶩ"), Application.s("ﶪ"), false, 4, (Object) null);
                                } else if (kotlin.jvm.internal.p.e(J, this.f12134n)) {
                                    substring = kotlin.text.g.J(substring, Application.s("ﶩ"), "", false, 4, (Object) null);
                                }
                                int length3 = substring.length();
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= length3) {
                                        break;
                                    }
                                    if (substring.charAt(i7) == '+') {
                                        substring = substring.substring(0, i7);
                                        break;
                                    }
                                    i7++;
                                }
                                String str6 = substring + '@' + J;
                                if (str6.length() < this.a || str6.length() > this.f12122b) {
                                    return null;
                                }
                                return str6;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean b(String str) {
        if (str.length() > this.f12125e || str.length() < this.f12126f || !Character.isLetterOrDigit(kotlin.text.g.g1(str)) || !Character.isLetterOrDigit(kotlin.text.g.i1(str))) {
            return false;
        }
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (!Character.isLetterOrDigit(charAt) && charAt != '-') {
                return false;
            }
        }
        return true;
    }
}
