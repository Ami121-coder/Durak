package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public abstract class Pf {
    public static final String a(C0297f9 c0297f9) {
        String s4;
        StringBuilder sb = new StringBuilder(Application.s("羅"));
        int i4 = c0297f9.f11271c;
        String str = c0297f9.f11272d;
        byte[] bArr = c0297f9.f11273e;
        if (i4 == 1) {
            s4 = Application.s("嵐");
        } else if (i4 == 2) {
            s4 = Application.s("鸞");
        } else if (i4 == 4) {
            if (str == null) {
                str = Application.s("爛");
            }
            StringBuilder sb2 = new StringBuilder(str);
            if (bArr != null) {
                String str2 = new String(bArr, t7.a.b);
                if (!TextUtils.isEmpty(str2)) {
                    sb2.append(Application.s("蘭"));
                    sb2.append(str2);
                }
            }
            s4 = sb2.toString();
        } else if (i4 == 5) {
            s4 = Application.s("欄");
        } else if (i4 == 7) {
            s4 = Application.s("卵");
        } else if (i4 == 13) {
            s4 = Application.s("亂");
        } else if (i4 == 35) {
            s4 = Application.s("駱");
        } else if (i4 == 40) {
            s4 = Application.s("酪");
        } else if (i4 == 42) {
            s4 = Application.s("落");
        } else if (i4 == 16) {
            s4 = Application.s("珞");
        } else if (i4 == 17) {
            s4 = Application.s("烙");
        } else if (i4 == 20) {
            s4 = Application.s("洛");
        } else if (i4 != 21) {
            switch (i4) {
                case 25:
                    s4 = Application.s("邏");
                    break;
                case 26:
                    s4 = Application.s("裸") + str;
                    break;
                case 27:
                    s4 = Application.s("螺") + str;
                    break;
                default:
                    s4 = Application.s("蘿") + i4;
                    break;
            }
        } else {
            s4 = Application.s("樂");
        }
        sb.append(s4);
        return sb.toString();
    }

    public static final String a(String str, EnumC0222cb enumC0222cb, String str2, String str3) {
        if (!AbstractC0749x9.f12160d.contains(EnumC0222cb.a(enumC0222cb.a))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Application.s("濫"));
        sb.append(enumC0222cb.name());
        if (AbstractC0749x9.f12162f.contains(enumC0222cb) && !TextUtils.isEmpty(str2)) {
            sb.append(Application.s("藍"));
            sb.append(str2);
        }
        if (AbstractC0749x9.f12161e.contains(enumC0222cb) && !TextUtils.isEmpty(str3)) {
            sb.append(Application.s("蘭"));
            sb.append(str3);
        }
        return sb.toString();
    }
}
