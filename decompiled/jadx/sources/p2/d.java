package p2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import y0.c;

/* loaded from: classes.dex */
public final class d {
    public byte[] a(List list, long j2) {
        ArrayList<? extends Parcelable> b2 = c.b(list, new c());
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", b2);
        bundle.putLong("d", j2);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }
}
