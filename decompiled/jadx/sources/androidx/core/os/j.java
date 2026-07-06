package androidx.core.os;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
final class j implements k {

    /* renamed from: c, reason: collision with root package name */
    private static final Locale[] f4616c = new Locale[0];

    /* renamed from: d, reason: collision with root package name */
    private static final Locale f4617d = new Locale("en", "XA");

    /* renamed from: e, reason: collision with root package name */
    private static final Locale f4618e = new Locale("ar", "XB");

    /* renamed from: f, reason: collision with root package name */
    private static final Locale f4619f = i.b("en-Latn");
    private final Locale[] a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4620b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.a = f4616c;
            this.f4620b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < localeArr.length; i4++) {
            Locale locale = localeArr[i4];
            if (locale == null) {
                throw new NullPointerException("list[" + i4 + "] is null");
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                b(sb, locale2);
                if (i4 < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f4620b = sb.toString();
    }

    static void b(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb.append('-');
        sb.append(locale.getCountry());
    }

    @Override // androidx.core.os.k
    public String a() {
        return this.f4620b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        Locale[] localeArr = ((j) obj).a;
        if (this.a.length != localeArr.length) {
            return false;
        }
        int i4 = 0;
        while (true) {
            Locale[] localeArr2 = this.a;
            if (i4 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i4].equals(localeArr[i4])) {
                return false;
            }
            i4++;
        }
    }

    @Override // androidx.core.os.k
    public Locale get(int i4) {
        if (i4 >= 0) {
            Locale[] localeArr = this.a;
            if (i4 < localeArr.length) {
                return localeArr[i4];
            }
        }
        return null;
    }

    @Override // androidx.core.os.k
    public Object getLocaleList() {
        return null;
    }

    public int hashCode() {
        int i4 = 1;
        for (Locale locale : this.a) {
            i4 = (i4 * 31) + locale.hashCode();
        }
        return i4;
    }

    @Override // androidx.core.os.k
    public boolean isEmpty() {
        return this.a.length == 0;
    }

    @Override // androidx.core.os.k
    public int size() {
        return this.a.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i4 = 0;
        while (true) {
            Locale[] localeArr = this.a;
            if (i4 >= localeArr.length) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(localeArr[i4]);
            if (i4 < this.a.length - 1) {
                sb.append(',');
            }
            i4++;
        }
    }
}
