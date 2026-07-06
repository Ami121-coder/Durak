package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
final class r implements k {
    private final LocaleList a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(Object obj) {
        this.a = q.a(obj);
    }

    @Override // androidx.core.os.k
    public String a() {
        String languageTags;
        languageTags = this.a.toLanguageTags();
        return languageTags;
    }

    public boolean equals(Object obj) {
        boolean equals;
        equals = this.a.equals(((k) obj).getLocaleList());
        return equals;
    }

    @Override // androidx.core.os.k
    public Locale get(int i4) {
        Locale locale;
        locale = this.a.get(i4);
        return locale;
    }

    @Override // androidx.core.os.k
    public Object getLocaleList() {
        return this.a;
    }

    public int hashCode() {
        int hashCode;
        hashCode = this.a.hashCode();
        return hashCode;
    }

    @Override // androidx.core.os.k
    public boolean isEmpty() {
        boolean isEmpty;
        isEmpty = this.a.isEmpty();
        return isEmpty;
    }

    @Override // androidx.core.os.k
    public int size() {
        int size;
        size = this.a.size();
        return size;
    }

    public String toString() {
        String localeList;
        localeList = this.a.toString();
        return localeList;
    }
}
