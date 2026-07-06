package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(androidx.versionedparcelable.a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = aVar.p(iconCompat.a, 1);
        iconCompat.f4582c = aVar.j(iconCompat.f4582c, 2);
        iconCompat.f4583d = aVar.r(iconCompat.f4583d, 3);
        iconCompat.f4584e = aVar.p(iconCompat.f4584e, 4);
        iconCompat.f4585f = aVar.p(iconCompat.f4585f, 5);
        iconCompat.f4586g = (ColorStateList) aVar.r(iconCompat.f4586g, 6);
        iconCompat.f4588i = aVar.t(iconCompat.f4588i, 7);
        iconCompat.f4589j = aVar.t(iconCompat.f4589j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(true, true);
        iconCompat.k(aVar.f());
        int i4 = iconCompat.a;
        if (-1 != i4) {
            aVar.F(i4, 1);
        }
        byte[] bArr = iconCompat.f4582c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f4583d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i5 = iconCompat.f4584e;
        if (i5 != 0) {
            aVar.F(i5, 4);
        }
        int i6 = iconCompat.f4585f;
        if (i6 != 0) {
            aVar.F(i6, 5);
        }
        ColorStateList colorStateList = iconCompat.f4586g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f4588i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f4589j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
