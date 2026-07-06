package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.text.MessageFormat;
import java.util.Locale;

/* loaded from: classes.dex */
class TextFormatter {
    private StringBuilder buffer = new StringBuilder();
    private MessageFormat messageFormat;

    public TextFormatter(Locale locale, boolean z4) {
        if (z4) {
            this.messageFormat = new MessageFormat("", locale);
        }
    }

    private String replaceEscapeChars(String str) {
        int i4 = 0;
        this.buffer.setLength(0);
        int length = str.length();
        boolean z4 = false;
        while (i4 < length) {
            char charAt = str.charAt(i4);
            if (charAt == '\'') {
                this.buffer.append(Application.s("\u0e83"));
                z4 = true;
            } else if (charAt == '{') {
                int i5 = i4 + 1;
                while (i5 < length && str.charAt(i5) == '{') {
                    i5++;
                }
                int i6 = i5 - i4;
                int i7 = i6 / 2;
                if (i7 > 0) {
                    this.buffer.append('\'');
                    do {
                        this.buffer.append('{');
                        i7--;
                    } while (i7 > 0);
                    this.buffer.append('\'');
                    z4 = true;
                }
                if (i6 % 2 != 0) {
                    this.buffer.append('{');
                }
                i4 = i5 - 1;
            } else {
                this.buffer.append(charAt);
            }
            i4++;
        }
        return z4 ? this.buffer.toString() : str;
    }

    private String simpleFormat(String str, Object... objArr) {
        this.buffer.setLength(0);
        int length = str.length();
        int i4 = 0;
        boolean z4 = false;
        int i5 = -1;
        while (i4 < length) {
            char charAt = str.charAt(i4);
            if (i5 < 0) {
                if (charAt == '{') {
                    int i6 = i4 + 1;
                    if (i6 >= length || str.charAt(i6) != '{') {
                        i5 = 0;
                    } else {
                        this.buffer.append(charAt);
                        i4 = i6;
                    }
                    z4 = true;
                } else {
                    this.buffer.append(charAt);
                }
            } else if (charAt == '}') {
                if (i5 >= objArr.length) {
                    throw new IllegalArgumentException(Application.s("ຆ") + i5);
                }
                if (str.charAt(i4 - 1) == '{') {
                    throw new IllegalArgumentException(Application.s("\u0e85"));
                }
                Object obj = objArr[i5];
                if (obj == null) {
                    this.buffer.append(Application.s("ຄ"));
                } else {
                    this.buffer.append(obj.toString());
                }
                i5 = -1;
            } else {
                if (charAt < '0' || charAt > '9') {
                    throw new IllegalArgumentException(Application.s("ງ") + charAt + Application.s("ຈ"));
                }
                i5 = (i5 * 10) + (charAt - '0');
            }
            i4++;
        }
        if (i5 < 0) {
            return z4 ? this.buffer.toString() : str;
        }
        throw new IllegalArgumentException(Application.s("ຉ"));
    }

    public String format(String str, Object... objArr) {
        MessageFormat messageFormat = this.messageFormat;
        if (messageFormat == null) {
            return simpleFormat(str, objArr);
        }
        messageFormat.applyPattern(replaceEscapeChars(str));
        return this.messageFormat.format(objArr);
    }
}
