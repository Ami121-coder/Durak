package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import kotlin.text.Regex;

/* loaded from: classes4.dex */
public final class Be implements InterfaceC0443l2 {
    public final int a = 10;

    /* renamed from: b, reason: collision with root package name */
    public final int f10000b = 13;

    /* renamed from: c, reason: collision with root package name */
    public final Regex f10001c = new Regex(Application.s("\uf6f3"));

    @Override // io.appmetrica.analytics.impl.InterfaceC0443l2
    public final String a(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char charAt = str.charAt(i4);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        int length2 = sb2.length();
        Character h12 = kotlin.text.g.h1(str);
        Character h13 = kotlin.text.g.h1(sb2);
        if (length2 < this.a || length2 > this.f10000b || ((h13 != null && h13.charValue() == '0') || !this.f10001c.c(str))) {
            return null;
        }
        String s4 = Application.s("\uf6f4");
        if (length2 == 10 && (h12 == null || h12.charValue() != '+')) {
            return s4.concat(sb2);
        }
        if (length2 == 11) {
            if (h12 != null && h12.charValue() == '+' && h13 != null && h13.charValue() == '8') {
                return null;
            }
            if (h13 != null && h13.charValue() == '8') {
                return s4 + sb2.substring(1);
            }
        }
        if (length2 < 12 || h12 == null || h12.charValue() != '+' || h13 == null || h13.charValue() != '7') {
            return sb2;
        }
        return null;
    }
}
