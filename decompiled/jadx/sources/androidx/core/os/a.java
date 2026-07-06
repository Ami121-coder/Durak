package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a {
    public static final a a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final int f4607b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f4608c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f4609d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f4610e;

    /* renamed from: androidx.core.os.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0023a {
        public static final C0023a a = new C0023a();

        private C0023a() {
        }

        public final int a(int i4) {
            return SdkExtensions.getExtensionVersion(i4);
        }
    }

    static {
        int i4 = Build.VERSION.SDK_INT;
        f4607b = i4 >= 30 ? C0023a.a.a(30) : 0;
        f4608c = i4 >= 30 ? C0023a.a.a(31) : 0;
        f4609d = i4 >= 30 ? C0023a.a.a(33) : 0;
        f4610e = i4 >= 30 ? C0023a.a.a(1000000) : 0;
    }

    private a() {
    }

    public static final boolean a(String str, String str2) {
        kotlin.jvm.internal.p.i(str, "codename");
        kotlin.jvm.internal.p.i(str2, "buildCodename");
        if (kotlin.jvm.internal.p.e("REL", str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        kotlin.jvm.internal.p.h(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = str.toUpperCase(locale);
        kotlin.jvm.internal.p.h(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 31) {
            if (i4 >= 30) {
                String str = Build.VERSION.CODENAME;
                kotlin.jvm.internal.p.h(str, "CODENAME");
                if (a("S", str)) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean c() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 34) {
            if (i4 >= 33) {
                String str = Build.VERSION.CODENAME;
                kotlin.jvm.internal.p.h(str, "CODENAME");
                if (a("UpsideDownCake", str)) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean d() {
        if (Build.VERSION.SDK_INT >= 34) {
            String str = Build.VERSION.CODENAME;
            kotlin.jvm.internal.p.h(str, "CODENAME");
            if (a("VanillaIceCream", str)) {
                return true;
            }
        }
        return false;
    }
}
