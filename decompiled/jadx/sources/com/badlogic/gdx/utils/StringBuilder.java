package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.Arrays;

/* loaded from: classes.dex */
public class StringBuilder implements Appendable, CharSequence {
    static final int INITIAL_CAPACITY = 16;
    private static final char[] digits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    public char[] chars;
    public int length;

    public StringBuilder() {
        this.chars = new char[16];
    }

    public StringBuilder(int i4) {
        if (i4 < 0) {
            throw new NegativeArraySizeException();
        }
        this.chars = new char[i4];
    }

    public StringBuilder(StringBuilder stringBuilder) {
        int i4 = stringBuilder.length;
        this.length = i4;
        char[] cArr = new char[i4 + 16];
        this.chars = cArr;
        System.arraycopy(stringBuilder.chars, 0, cArr, 0, i4);
    }

    public StringBuilder(CharSequence charSequence) {
        this(charSequence.toString());
    }

    public StringBuilder(String str) {
        int length = str.length();
        this.length = length;
        char[] cArr = new char[length + 16];
        this.chars = cArr;
        str.getChars(0, length, cArr, 0);
    }

    private void enlargeBuffer(int i4) {
        char[] cArr = this.chars;
        int length = (cArr.length >> 1) + cArr.length + 2;
        if (i4 <= length) {
            i4 = length;
        }
        char[] cArr2 = new char[i4];
        System.arraycopy(cArr, 0, cArr2, 0, this.length);
        this.chars = cArr2;
    }

    private void move(int i4, int i5) {
        char[] cArr = this.chars;
        int length = cArr.length;
        int i6 = this.length;
        if (length - i6 >= i4) {
            System.arraycopy(cArr, i5, cArr, i4 + i5, i6 - i5);
            return;
        }
        int i7 = i6 + i4;
        int length2 = (cArr.length << 1) + 2;
        if (i7 <= length2) {
            i7 = length2;
        }
        char[] cArr2 = new char[i7];
        System.arraycopy(cArr, 0, cArr2, 0, i5);
        System.arraycopy(this.chars, i5, cArr2, i4 + i5, this.length - i5);
        this.chars = cArr2;
    }

    public static int numChars(int i4, int i5) {
        int i6 = i4 < 0 ? 2 : 1;
        while (true) {
            i4 /= i5;
            if (i4 == 0) {
                return i6;
            }
            i6++;
        }
    }

    public static int numChars(long j2, int i4) {
        int i5 = j2 < 0 ? 2 : 1;
        while (true) {
            j2 /= i4;
            if (j2 == 0) {
                return i5;
            }
            i5++;
        }
    }

    @Override // java.lang.Appendable
    public StringBuilder append(char c2) {
        append0(c2);
        return this;
    }

    public StringBuilder append(double d3) {
        append0(Double.toString(d3));
        return this;
    }

    public StringBuilder append(float f4) {
        append0(Float.toString(f4));
        return this;
    }

    public StringBuilder append(int i4) {
        return append(i4, 0);
    }

    public StringBuilder append(int i4, int i5) {
        return append(i4, i5, '0');
    }

    public StringBuilder append(int i4, int i5, char c2) {
        if (i4 == Integer.MIN_VALUE) {
            append0(Application.s("\u0e79"));
            return this;
        }
        if (i4 < 0) {
            append0('-');
            i4 = -i4;
        }
        if (i5 > 1) {
            for (int numChars = i5 - numChars(i4, 10); numChars > 0; numChars--) {
                append(c2);
            }
        }
        if (i4 >= 10000) {
            if (i4 >= 1000000000) {
                append0(digits[(int) ((i4 % 10000000000L) / 1000000000)]);
            }
            if (i4 >= 100000000) {
                append0(digits[(i4 % 1000000000) / 100000000]);
            }
            if (i4 >= 10000000) {
                append0(digits[(i4 % 100000000) / 10000000]);
            }
            if (i4 >= 1000000) {
                append0(digits[(i4 % 10000000) / 1000000]);
            }
            if (i4 >= 100000) {
                append0(digits[(i4 % 1000000) / 100000]);
            }
            append0(digits[(i4 % 100000) / AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND]);
        }
        if (i4 >= 1000) {
            append0(digits[(i4 % AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND) / AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT]);
        }
        if (i4 >= 100) {
            append0(digits[(i4 % AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT) / 100]);
        }
        if (i4 >= 10) {
            append0(digits[(i4 % 100) / 10]);
        }
        append0(digits[i4 % 10]);
        return this;
    }

    public StringBuilder append(long j2) {
        return append(j2, 0);
    }

    public StringBuilder append(long j2, int i4) {
        return append(j2, i4, '0');
    }

    public StringBuilder append(long j2, int i4, char c2) {
        if (j2 == Long.MIN_VALUE) {
            append0(Application.s("\u0e7a"));
            return this;
        }
        if (j2 < 0) {
            append0('-');
            j2 = -j2;
        }
        if (i4 > 1) {
            for (int numChars = i4 - numChars(j2, 10); numChars > 0; numChars--) {
                append(c2);
            }
        }
        if (j2 >= 10000) {
            if (j2 >= 1000000000000000000L) {
                append0(digits[(int) ((j2 % 1.0E19d) / 1.0E18d)]);
            }
            if (j2 >= 100000000000000000L) {
                append0(digits[(int) ((j2 % 1000000000000000000L) / 100000000000000000L)]);
            }
            if (j2 >= 10000000000000000L) {
                append0(digits[(int) ((j2 % 100000000000000000L) / 10000000000000000L)]);
            }
            if (j2 >= 1000000000000000L) {
                append0(digits[(int) ((j2 % 10000000000000000L) / 1000000000000000L)]);
            }
            if (j2 >= 100000000000000L) {
                append0(digits[(int) ((j2 % 1000000000000000L) / 100000000000000L)]);
            }
            if (j2 >= 10000000000000L) {
                append0(digits[(int) ((j2 % 100000000000000L) / 10000000000000L)]);
            }
            if (j2 >= 1000000000000L) {
                append0(digits[(int) ((j2 % 10000000000000L) / 1000000000000L)]);
            }
            if (j2 >= 100000000000L) {
                append0(digits[(int) ((j2 % 1000000000000L) / 100000000000L)]);
            }
            if (j2 >= 10000000000L) {
                append0(digits[(int) ((j2 % 100000000000L) / 10000000000L)]);
            }
            if (j2 >= 1000000000) {
                append0(digits[(int) ((j2 % 10000000000L) / 1000000000)]);
            }
            if (j2 >= 100000000) {
                append0(digits[(int) ((j2 % 1000000000) / 100000000)]);
            }
            if (j2 >= 10000000) {
                append0(digits[(int) ((j2 % 100000000) / 10000000)]);
            }
            if (j2 >= 1000000) {
                append0(digits[(int) ((j2 % 10000000) / 1000000)]);
            }
            if (j2 >= 100000) {
                append0(digits[(int) ((j2 % 1000000) / 100000)]);
            }
            append0(digits[(int) ((j2 % 100000) / 10000)]);
        }
        if (j2 >= 1000) {
            append0(digits[(int) ((j2 % 10000) / 1000)]);
        }
        if (j2 >= 100) {
            append0(digits[(int) ((j2 % 1000) / 100)]);
        }
        if (j2 >= 10) {
            append0(digits[(int) ((j2 % 100) / 10)]);
        }
        append0(digits[(int) (j2 % 10)]);
        return this;
    }

    public StringBuilder append(StringBuilder stringBuilder) {
        if (stringBuilder == null) {
            appendNull();
        } else {
            append0(stringBuilder.chars, 0, stringBuilder.length);
        }
        return this;
    }

    public StringBuilder append(StringBuilder stringBuilder, int i4, int i5) {
        if (stringBuilder == null) {
            appendNull();
        } else {
            append0(stringBuilder.chars, i4, i5);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public StringBuilder append(CharSequence charSequence) {
        if (charSequence == null) {
            appendNull();
        } else if (charSequence instanceof StringBuilder) {
            StringBuilder stringBuilder = (StringBuilder) charSequence;
            append0(stringBuilder.chars, 0, stringBuilder.length);
        } else {
            append0(charSequence.toString());
        }
        return this;
    }

    @Override // java.lang.Appendable
    public StringBuilder append(CharSequence charSequence, int i4, int i5) {
        append0(charSequence, i4, i5);
        return this;
    }

    public StringBuilder append(Object obj) {
        if (obj == null) {
            appendNull();
        } else {
            append0(obj.toString());
        }
        return this;
    }

    public StringBuilder append(String str) {
        append0(str);
        return this;
    }

    public StringBuilder append(String str, String str2) {
        if (this.length > 0) {
            append0(str2);
        }
        append0(str);
        return this;
    }

    public StringBuilder append(boolean z4) {
        append0(z4 ? Application.s("\u0e7b") : Application.s("\u0e7c"));
        return this;
    }

    public StringBuilder append(char[] cArr) {
        append0(cArr);
        return this;
    }

    public StringBuilder append(char[] cArr, int i4, int i5) {
        append0(cArr, i4, i5);
        return this;
    }

    final void append0(char c2) {
        int i4 = this.length;
        if (i4 == this.chars.length) {
            enlargeBuffer(i4 + 1);
        }
        char[] cArr = this.chars;
        int i5 = this.length;
        this.length = i5 + 1;
        cArr[i5] = c2;
    }

    final void append0(CharSequence charSequence, int i4, int i5) {
        if (charSequence == null) {
            charSequence = Application.s("\u0e7d");
        }
        if (i4 < 0 || i5 < 0 || i4 > i5 || i5 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        append0(charSequence.subSequence(i4, i5).toString());
    }

    final void append0(String str) {
        if (str == null) {
            appendNull();
            return;
        }
        int length = str.length();
        int i4 = this.length + length;
        if (i4 > this.chars.length) {
            enlargeBuffer(i4);
        }
        str.getChars(0, length, this.chars, this.length);
        this.length = i4;
    }

    final void append0(char[] cArr) {
        int length = this.length + cArr.length;
        if (length > this.chars.length) {
            enlargeBuffer(length);
        }
        System.arraycopy(cArr, 0, this.chars, this.length, cArr.length);
        this.length = length;
    }

    final void append0(char[] cArr, int i4, int i5) {
        if (i4 > cArr.length || i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(Application.s("\u0e7f") + i4);
        }
        if (i5 < 0 || cArr.length - i4 < i5) {
            throw new ArrayIndexOutOfBoundsException(Application.s("\u0e7e") + i5);
        }
        int i6 = this.length + i5;
        if (i6 > this.chars.length) {
            enlargeBuffer(i6);
        }
        System.arraycopy(cArr, i4, this.chars, this.length, i5);
        this.length = i6;
    }

    public StringBuilder appendCodePoint(int i4) {
        append0(Character.toChars(i4));
        return this;
    }

    public StringBuilder appendLine(String str) {
        append0(str);
        append0('\n');
        return this;
    }

    final void appendNull() {
        int i4 = this.length + 4;
        if (i4 > this.chars.length) {
            enlargeBuffer(i4);
        }
        char[] cArr = this.chars;
        int i5 = this.length;
        int i6 = i5 + 1;
        this.length = i6;
        cArr[i5] = 'n';
        int i7 = i5 + 2;
        this.length = i7;
        cArr[i6] = 'u';
        int i8 = i5 + 3;
        this.length = i8;
        cArr[i7] = 'l';
        this.length = i5 + 4;
        cArr[i8] = 'l';
    }

    public int capacity() {
        return this.chars.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i4) {
        if (i4 < 0 || i4 >= this.length) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        return this.chars[i4];
    }

    public void clear() {
        this.length = 0;
    }

    public int codePointAt(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.length)) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        return Character.codePointAt(this.chars, i4, i5);
    }

    public int codePointBefore(int i4) {
        if (i4 < 1 || i4 > this.length) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        return Character.codePointBefore(this.chars, i4);
    }

    public int codePointCount(int i4, int i5) {
        if (i4 < 0 || i5 > this.length || i4 > i5) {
            throw new StringIndexOutOfBoundsException();
        }
        return Character.codePointCount(this.chars, i4, i5 - i4);
    }

    public boolean contains(String str) {
        return indexOf(str, 0) != -1;
    }

    public boolean containsIgnoreCase(String str) {
        return indexOfIgnoreCase(str, 0) != -1;
    }

    public StringBuilder delete(int i4, int i5) {
        delete0(i4, i5);
        return this;
    }

    final void delete0(int i4, int i5) {
        if (i4 >= 0) {
            int i6 = this.length;
            if (i5 > i6) {
                i5 = i6;
            }
            if (i5 == i4) {
                return;
            }
            if (i5 > i4) {
                int i7 = i6 - i5;
                if (i7 >= 0) {
                    char[] cArr = this.chars;
                    System.arraycopy(cArr, i5, cArr, i4, i7);
                }
                this.length -= i5 - i4;
                return;
            }
        }
        throw new StringIndexOutOfBoundsException();
    }

    public StringBuilder deleteCharAt(int i4) {
        deleteCharAt0(i4);
        return this;
    }

    final void deleteCharAt0(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.length)) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        int i6 = (i5 - i4) - 1;
        if (i6 > 0) {
            char[] cArr = this.chars;
            System.arraycopy(cArr, i4 + 1, cArr, i4, i6);
        }
        this.length--;
    }

    public void ensureCapacity(int i4) {
        char[] cArr = this.chars;
        if (i4 > cArr.length) {
            int length = (cArr.length << 1) + 2;
            if (length > i4) {
                i4 = length;
            }
            enlargeBuffer(i4);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StringBuilder stringBuilder = (StringBuilder) obj;
        int i4 = this.length;
        if (i4 != stringBuilder.length) {
            return false;
        }
        char[] cArr = this.chars;
        char[] cArr2 = stringBuilder.chars;
        for (int i5 = 0; i5 < i4; i5++) {
            if (cArr[i5] != cArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    public boolean equalsIgnoreCase(@Null StringBuilder stringBuilder) {
        int i4;
        if (this == stringBuilder) {
            return true;
        }
        if (stringBuilder == null || (i4 = this.length) != stringBuilder.length) {
            return false;
        }
        char[] cArr = this.chars;
        char[] cArr2 = stringBuilder.chars;
        for (int i5 = 0; i5 < i4; i5++) {
            char c2 = cArr[i5];
            char upperCase = Character.toUpperCase(cArr2[i5]);
            if (c2 != upperCase && c2 != Character.toLowerCase(upperCase)) {
                return false;
            }
        }
        return true;
    }

    public boolean equalsIgnoreCase(@Null String str) {
        int i4;
        if (str == null || (i4 = this.length) != str.length()) {
            return false;
        }
        char[] cArr = this.chars;
        for (int i5 = 0; i5 < i4; i5++) {
            char c2 = cArr[i5];
            char upperCase = Character.toUpperCase(str.charAt(i5));
            if (c2 != upperCase && c2 != Character.toLowerCase(upperCase)) {
                return false;
            }
        }
        return true;
    }

    public void getChars(int i4, int i5, char[] cArr, int i6) {
        int i7 = this.length;
        if (i4 > i7 || i5 > i7 || i4 > i5) {
            throw new StringIndexOutOfBoundsException();
        }
        System.arraycopy(this.chars, i4, cArr, i6, i5 - i4);
    }

    final char[] getValue() {
        return this.chars;
    }

    public int hashCode() {
        int i4 = this.length + 31;
        for (int i5 = 0; i5 < this.length; i5++) {
            i4 = (i4 * 31) + this.chars[i5];
        }
        return i4;
    }

    public int indexOf(String str) {
        return indexOf(str, 0);
    }

    public int indexOf(String str, int i4) {
        if (i4 < 0) {
            i4 = 0;
        }
        int length = str.length();
        if (length == 0) {
            int i5 = this.length;
            return (i4 < i5 || i4 == 0) ? i4 : i5;
        }
        int i6 = this.length - length;
        if (i4 > i6) {
            return -1;
        }
        char charAt = str.charAt(0);
        while (i4 <= i6) {
            if (this.chars[i4] == charAt) {
                int i7 = i4;
                int i8 = 0;
                do {
                    i8++;
                    if (i8 >= length) {
                        break;
                    }
                    i7++;
                } while (this.chars[i7] == str.charAt(i8));
                if (i8 == length) {
                    return i4;
                }
            }
            i4++;
        }
        return -1;
    }

    public int indexOfIgnoreCase(String str, int i4) {
        char c2;
        char upperCase;
        if (i4 < 0) {
            i4 = 0;
        }
        int length = str.length();
        if (length == 0) {
            int i5 = this.length;
            return (i4 < i5 || i4 == 0) ? i4 : i5;
        }
        int i6 = this.length - length;
        if (i4 > i6) {
            return -1;
        }
        char upperCase2 = Character.toUpperCase(str.charAt(0));
        char lowerCase = Character.toLowerCase(upperCase2);
        while (i4 <= i6) {
            char c4 = this.chars[i4];
            if (c4 == upperCase2 || c4 == lowerCase) {
                int i7 = i4;
                int i8 = 0;
                while (true) {
                    i8++;
                    if (i8 >= length || ((c2 = this.chars[(i7 = i7 + 1)]) != (upperCase = Character.toUpperCase(str.charAt(i8))) && c2 != Character.toLowerCase(upperCase))) {
                        break;
                    }
                }
                if (i8 == length) {
                    return i4;
                }
            }
            i4++;
        }
        return -1;
    }

    public StringBuilder insert(int i4, char c2) {
        insert0(i4, c2);
        return this;
    }

    public StringBuilder insert(int i4, double d3) {
        insert0(i4, Double.toString(d3));
        return this;
    }

    public StringBuilder insert(int i4, float f4) {
        insert0(i4, Float.toString(f4));
        return this;
    }

    public StringBuilder insert(int i4, int i5) {
        insert0(i4, Integer.toString(i5));
        return this;
    }

    public StringBuilder insert(int i4, long j2) {
        insert0(i4, Long.toString(j2));
        return this;
    }

    public StringBuilder insert(int i4, CharSequence charSequence) {
        insert0(i4, charSequence == null ? Application.s("\u0e7d") : charSequence.toString());
        return this;
    }

    public StringBuilder insert(int i4, CharSequence charSequence, int i5, int i6) {
        insert0(i4, charSequence, i5, i6);
        return this;
    }

    public StringBuilder insert(int i4, Object obj) {
        insert0(i4, obj == null ? Application.s("\u0e7d") : obj.toString());
        return this;
    }

    public StringBuilder insert(int i4, String str) {
        insert0(i4, str);
        return this;
    }

    public StringBuilder insert(int i4, boolean z4) {
        insert0(i4, z4 ? Application.s("\u0e7b") : Application.s("\u0e7c"));
        return this;
    }

    public StringBuilder insert(int i4, char[] cArr) {
        insert0(i4, cArr);
        return this;
    }

    public StringBuilder insert(int i4, char[] cArr, int i5, int i6) {
        insert0(i4, cArr, i5, i6);
        return this;
    }

    final void insert0(int i4, char c2) {
        if (i4 < 0 || i4 > this.length) {
            throw new ArrayIndexOutOfBoundsException(i4);
        }
        move(1, i4);
        this.chars[i4] = c2;
        this.length++;
    }

    final void insert0(int i4, CharSequence charSequence, int i5, int i6) {
        if (charSequence == null) {
            charSequence = Application.s("\u0e7d");
        }
        if (i4 < 0 || i4 > this.length || i5 < 0 || i6 < 0 || i5 > i6 || i6 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        insert0(i4, charSequence.subSequence(i5, i6).toString());
    }

    final void insert0(int i4, String str) {
        if (i4 < 0 || i4 > this.length) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        if (str == null) {
            str = Application.s("\u0e7d");
        }
        int length = str.length();
        if (length != 0) {
            move(length, i4);
            str.getChars(0, length, this.chars, i4);
            this.length += length;
        }
    }

    final void insert0(int i4, char[] cArr) {
        if (i4 < 0 || i4 > this.length) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        if (cArr.length != 0) {
            move(cArr.length, i4);
            System.arraycopy(cArr, 0, cArr, i4, cArr.length);
            this.length += cArr.length;
        }
    }

    final void insert0(int i4, char[] cArr, int i5, int i6) {
        if (i4 < 0 || i4 > i6) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        if (i5 >= 0 && i6 >= 0 && i6 <= cArr.length - i5) {
            if (i6 != 0) {
                move(i6, i4);
                System.arraycopy(cArr, i5, this.chars, i4, i6);
                this.length += i6;
                return;
            }
            return;
        }
        throw new StringIndexOutOfBoundsException(Application.s("\u0e80") + i5 + Application.s("ກ") + i6 + Application.s("ຂ") + cArr.length);
    }

    public boolean isEmpty() {
        return this.length == 0;
    }

    public int lastIndexOf(String str) {
        return lastIndexOf(str, this.length);
    }

    public int lastIndexOf(String str, int i4) {
        int length = str.length();
        int i5 = this.length;
        if (length > i5 || i4 < 0) {
            return -1;
        }
        if (length <= 0) {
            return i4 < i5 ? i4 : i5;
        }
        if (i4 > i5 - length) {
            i4 = i5 - length;
        }
        char charAt = str.charAt(0);
        while (i4 >= 0) {
            if (this.chars[i4] == charAt) {
                int i6 = i4;
                int i7 = 0;
                do {
                    i7++;
                    if (i7 >= length) {
                        break;
                    }
                    i6++;
                } while (this.chars[i6] == str.charAt(i7));
                if (i7 == length) {
                    return i4;
                }
                i4--;
            } else {
                i4--;
            }
        }
        return -1;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.length;
    }

    public boolean notEmpty() {
        return this.length != 0;
    }

    public int offsetByCodePoints(int i4, int i5) {
        return Character.offsetByCodePoints(this.chars, 0, this.length, i4, i5);
    }

    public StringBuilder replace(char c2, String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 != this.length) {
            if (this.chars[i4] == c2) {
                replace0(i4, i4 + 1, str);
                i4 += length;
            } else {
                i4++;
            }
        }
        return this;
    }

    public StringBuilder replace(int i4, int i5, String str) {
        replace0(i4, i5, str);
        return this;
    }

    public StringBuilder replace(String str, String str2) {
        int length = str.length();
        int length2 = str2.length();
        int i4 = 0;
        while (true) {
            int indexOf = indexOf(str, i4);
            if (indexOf == -1) {
                return this;
            }
            replace0(indexOf, indexOf + length, str2);
            i4 = indexOf + length2;
        }
    }

    final void replace0(int i4, int i5, String str) {
        if (i4 >= 0) {
            int i6 = this.length;
            if (i5 > i6) {
                i5 = i6;
            }
            if (i5 > i4) {
                int length = str.length();
                int i7 = (i5 - i4) - length;
                if (i7 > 0) {
                    char[] cArr = this.chars;
                    System.arraycopy(cArr, i5, cArr, i4 + length, this.length - i5);
                } else if (i7 < 0) {
                    move(-i7, i5);
                }
                str.getChars(0, length, this.chars, i4);
                this.length -= i7;
                return;
            }
            if (i4 == i5) {
                str.getClass();
                insert0(i4, str);
                return;
            }
        }
        throw new StringIndexOutOfBoundsException();
    }

    public StringBuilder reverse() {
        reverse0();
        return this;
    }

    final void reverse0() {
        int i4;
        int i5 = this.length;
        if (i5 < 2) {
            return;
        }
        int i6 = i5 - 1;
        char[] cArr = this.chars;
        char c2 = cArr[0];
        char c4 = cArr[i6];
        int i7 = i5 / 2;
        int i8 = 0;
        boolean z4 = true;
        boolean z5 = true;
        while (i8 < i7) {
            char[] cArr2 = this.chars;
            int i9 = i8 + 1;
            char c5 = cArr2[i9];
            int i10 = i6 - 1;
            char c6 = cArr2[i10];
            boolean z6 = z4 && c5 >= 56320 && c5 <= 57343 && c2 >= 55296 && c2 <= 56319;
            if (z6 && this.length < 3) {
                return;
            }
            if (z6 == (z5 && c6 >= 55296 && c6 <= 56319 && c4 >= 56320 && c4 <= 57343)) {
                if (z6) {
                    cArr2[i6] = c5;
                    cArr2[i10] = c2;
                    cArr2[i8] = c6;
                    cArr2[i9] = c4;
                    char c7 = cArr2[i8 + 2];
                    c4 = cArr2[i6 - 2];
                    i6--;
                    c2 = c7;
                    i8 = i9;
                } else {
                    cArr2[i6] = c2;
                    cArr2[i8] = c4;
                    c2 = c5;
                    c4 = c6;
                }
                i4 = 1;
                z4 = true;
            } else if (z6) {
                cArr2[i6] = c5;
                cArr2[i8] = c4;
                c4 = c6;
                i4 = 1;
                z4 = false;
            } else {
                cArr2[i6] = c2;
                cArr2[i8] = c6;
                c2 = c5;
                i4 = 1;
                z4 = true;
                z5 = false;
                i8 += i4;
                i6--;
            }
            z5 = true;
            i8 += i4;
            i6--;
        }
        if ((this.length & 1) == 1) {
            if (z4 && z5) {
                return;
            }
            char[] cArr3 = this.chars;
            if (!z4) {
                c4 = c2;
            }
            cArr3[i6] = c4;
        }
    }

    public void setCharAt(int i4, char c2) {
        if (i4 < 0 || i4 >= this.length) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        this.chars[i4] = c2;
    }

    public void setLength(int i4) {
        if (i4 < 0) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        char[] cArr = this.chars;
        if (i4 > cArr.length) {
            enlargeBuffer(i4);
        } else {
            int i5 = this.length;
            if (i5 < i4) {
                Arrays.fill(cArr, i5, i4, (char) 0);
            }
        }
        this.length = i4;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i4, int i5) {
        return substring(i4, i5);
    }

    public String substring(int i4) {
        int i5;
        if (i4 < 0 || i4 > (i5 = this.length)) {
            throw new StringIndexOutOfBoundsException(i4);
        }
        return i4 == i5 ? "" : new String(this.chars, i4, i5 - i4);
    }

    public String substring(int i4, int i5) {
        if (i4 < 0 || i4 > i5 || i5 > this.length) {
            throw new StringIndexOutOfBoundsException();
        }
        return i4 == i5 ? "" : new String(this.chars, i4, i5 - i4);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        int i4 = this.length;
        return i4 == 0 ? "" : new String(this.chars, 0, i4);
    }

    public String toStringAndClear() {
        String stringBuilder = toString();
        clear();
        return stringBuilder;
    }

    public void trimToSize() {
        int i4 = this.length;
        char[] cArr = this.chars;
        if (i4 < cArr.length) {
            char[] cArr2 = new char[i4];
            System.arraycopy(cArr, 0, cArr2, 0, i4);
            this.chars = cArr2;
        }
    }
}
