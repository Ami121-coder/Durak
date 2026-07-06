package io.appmetrica.analytics.coreutils.internal;

import a7.j;
import android.content.ContentValues;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import l7.l;

/* loaded from: classes4.dex */
public final class StringUtils {
    public static final String COMMA = Application.s("\uf5c1");
    public static final String PROCESS_POSTFIX_DELIMITER = Application.s("\uf5c2");
    public static final String UNDEFINED = Application.s("\uf5c3");
    public static final String EMPTY = "";

    public static String capitalize(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        char charAt = str.charAt(0);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        return Character.toUpperCase(charAt) + str.substring(1);
    }

    public static int compare(String str, String str2) {
        if (str == null) {
            return str2 == null ? 0 : -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }

    public static String contentValuesToString(ContentValues contentValues) {
        return contentValues == null ? Application.s("\uf5b8") : contentValues.toString();
    }

    public static String correctIllFormedString(String str) {
        return new String(str.getBytes(StandardCharsets.UTF_8));
    }

    public static String emptyIfNull(String str) {
        return ifIsNullToDef(str, "");
    }

    public static boolean equalsNullSafety(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static String formatSha1(byte[] bArr) {
        return toHexString(bArr).toUpperCase(Locale.US).replaceAll(Application.s("\uf5b9"), Application.s("\uf5ba"));
    }

    public static byte[] getUTF8Bytes(String str) {
        if (str != null) {
            try {
                return str.getBytes(Application.s("\uf5bb"));
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }

    public static byte[][] getUTF8Bytes(List<String> list) {
        byte[][] bArr = new byte[0];
        if (list != null) {
            bArr = new byte[list.size()];
            for (int i4 = 0; i4 < list.size(); i4++) {
                bArr[i4] = getUTF8Bytes(list.get(i4));
            }
        }
        return bArr;
    }

    public static int getUtf8BytesLength(String str) {
        return getUTF8Bytes(str).length;
    }

    public static byte[] hexToBytes(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException(Application.s("\uf5bc"));
        }
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i4 = 0; i4 < length; i4 += 2) {
            bArr[i4 / 2] = (byte) (Character.digit(str.charAt(i4 + 1), 16) + (Character.digit(str.charAt(i4), 16) << 4));
        }
        return bArr;
    }

    public static String ifIsEmptyToDef(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static String ifIsNullToDef(String str, String str2) {
        return str == null ? str2 : str;
    }

    public static byte[] stringToBytesForProtobuf(String str) {
        return str == null ? new byte[0] : str.getBytes();
    }

    public static String throwableToString(Throwable th) {
        return th.getClass().getName() + Application.s("\uf5bd") + th.getMessage() + Application.s("\uf5be") + j.X(th.getStackTrace(), Application.s("\uf5be"), "", "", -1, Application.s("\uf5bf"), (l) null);
    }

    public static String toHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String s4 = Application.s("\uf5c0");
            sb.append(s4.charAt((b2 & 240) >> 4));
            sb.append(s4.charAt(b2 & 15));
        }
        return sb.toString();
    }

    public static final String wrapFeatures(String... strArr) {
        return TextUtils.join(Application.s("\uf5c1"), strArr);
    }
}
