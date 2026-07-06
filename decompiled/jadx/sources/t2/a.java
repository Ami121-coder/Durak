package t2;

import android.text.TextUtils;
import com.google.common.base.Ascii;

/* loaded from: classes.dex */
final class a {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13692b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13693c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13694d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13695e;

    private a(int i4, int i5, int i6, int i7, int i8) {
        this.a = i4;
        this.f13692b = i5;
        this.f13693c = i6;
        this.f13694d = i7;
        this.f13695e = i8;
    }

    public static a a(String str) {
        char c2;
        y0.a.a(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < split.length; i8++) {
            String lowerCase = Ascii.toLowerCase(split[i8].trim());
            lowerCase.hashCode();
            switch (lowerCase.hashCode()) {
                case 100571:
                    if (lowerCase.equals("end")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3556653:
                    if (lowerCase.equals("text")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 109757538:
                    if (lowerCase.equals("start")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 109780401:
                    if (lowerCase.equals("style")) {
                        c2 = 3;
                        break;
                    }
                    break;
            }
            c2 = 65535;
            switch (c2) {
                case 0:
                    i5 = i8;
                    break;
                case 1:
                    i7 = i8;
                    break;
                case 2:
                    i4 = i8;
                    break;
                case 3:
                    i6 = i8;
                    break;
            }
        }
        if (i4 == -1 || i5 == -1 || i7 == -1) {
            return null;
        }
        return new a(i4, i5, i6, i7, split.length);
    }
}
