package y0;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.List;

/* loaded from: classes.dex */
public abstract class i0 {
    public static String a(Uri uri, Uri uri2) {
        if (uri.isOpaque() || uri2.isOpaque()) {
            return uri2.toString();
        }
        String scheme = uri.getScheme();
        String scheme2 = uri2.getScheme();
        if (scheme != null ? !(scheme2 == null || !Ascii.equalsIgnoreCase(scheme, scheme2)) : scheme2 == null) {
            if (n0.c(uri.getAuthority(), uri2.getAuthority())) {
                List<String> pathSegments = uri.getPathSegments();
                List<String> pathSegments2 = uri2.getPathSegments();
                int min = Math.min(pathSegments.size(), pathSegments2.size());
                int i4 = 0;
                for (int i5 = 0; i5 < min && pathSegments.get(i5).equals(pathSegments2.get(i5)); i5++) {
                    i4++;
                }
                StringBuilder sb = new StringBuilder();
                for (int i6 = i4; i6 < pathSegments.size(); i6++) {
                    sb.append("../");
                }
                while (i4 < pathSegments2.size()) {
                    sb.append(pathSegments2.get(i4));
                    if (i4 < pathSegments2.size() - 1) {
                        sb.append("/");
                    }
                    i4++;
                }
                return sb.toString();
            }
        }
        return uri2.toString();
    }

    private static int[] b(String str) {
        int i4;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int indexOf = str.indexOf(35);
        if (indexOf != -1) {
            length = indexOf;
        }
        int indexOf2 = str.indexOf(63);
        if (indexOf2 == -1 || indexOf2 > length) {
            indexOf2 = length;
        }
        int indexOf3 = str.indexOf(47);
        if (indexOf3 == -1 || indexOf3 > indexOf2) {
            indexOf3 = indexOf2;
        }
        int indexOf4 = str.indexOf(58);
        if (indexOf4 > indexOf3) {
            indexOf4 = -1;
        }
        int i5 = indexOf4 + 2;
        if (i5 < indexOf2 && str.charAt(indexOf4 + 1) == '/' && str.charAt(i5) == '/') {
            i4 = str.indexOf(47, indexOf4 + 3);
            if (i4 == -1 || i4 > indexOf2) {
                i4 = indexOf2;
            }
        } else {
            i4 = indexOf4 + 1;
        }
        iArr[0] = indexOf4;
        iArr[1] = i4;
        iArr[2] = indexOf2;
        iArr[3] = length;
        return iArr;
    }

    public static boolean c(String str) {
        return (str == null || b(str)[0] == -1) ? false : true;
    }

    private static String d(StringBuilder sb, int i4, int i5) {
        int i6;
        int i7;
        if (i4 >= i5) {
            return sb.toString();
        }
        if (sb.charAt(i4) == '/') {
            i4++;
        }
        int i8 = i4;
        int i9 = i8;
        while (i8 <= i5) {
            if (i8 == i5) {
                i6 = i8;
            } else if (sb.charAt(i8) == '/') {
                i6 = i8 + 1;
            } else {
                i8++;
            }
            int i10 = i9 + 1;
            if (i8 == i10 && sb.charAt(i9) == '.') {
                sb.delete(i9, i6);
                i5 -= i6 - i9;
            } else {
                if (i8 == i9 + 2 && sb.charAt(i9) == '.' && sb.charAt(i10) == '.') {
                    i7 = sb.lastIndexOf("/", i9 - 2) + 1;
                    int i11 = i7 > i4 ? i7 : i4;
                    sb.delete(i11, i6);
                    i5 -= i6 - i11;
                } else {
                    i7 = i8 + 1;
                }
                i9 = i7;
            }
            i8 = i9;
        }
        return sb.toString();
    }

    public static String e(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] b2 = b(str2);
        if (b2[0] != -1) {
            sb.append(str2);
            d(sb, b2[1], b2[2]);
            return sb.toString();
        }
        int[] b5 = b(str);
        if (b2[3] == 0) {
            sb.append((CharSequence) str, 0, b5[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (b2[2] == 0) {
            sb.append((CharSequence) str, 0, b5[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i4 = b2[1];
        if (i4 != 0) {
            int i5 = b5[0] + 1;
            sb.append((CharSequence) str, 0, i5);
            sb.append(str2);
            return d(sb, b2[1] + i5, i5 + b2[2]);
        }
        if (str2.charAt(i4) == '/') {
            sb.append((CharSequence) str, 0, b5[1]);
            sb.append(str2);
            int i6 = b5[1];
            return d(sb, i6, b2[2] + i6);
        }
        int i7 = b5[0] + 2;
        int i8 = b5[1];
        if (i7 >= i8 || i8 != b5[2]) {
            int lastIndexOf = str.lastIndexOf(47, b5[2] - 1);
            int i9 = lastIndexOf == -1 ? b5[1] : lastIndexOf + 1;
            sb.append((CharSequence) str, 0, i9);
            sb.append(str2);
            return d(sb, b5[1], i9 + b2[2]);
        }
        sb.append((CharSequence) str, 0, i8);
        sb.append('/');
        sb.append(str2);
        int i10 = b5[1];
        return d(sb, i10, b2[2] + i10 + 1);
    }

    public static Uri f(String str, String str2) {
        return Uri.parse(e(str, str2));
    }
}
