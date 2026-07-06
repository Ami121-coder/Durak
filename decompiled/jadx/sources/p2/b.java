package p2;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import y0.a;
import y0.c;

/* loaded from: classes.dex */
public final class b {
    public e a(long j2, byte[] bArr, int i4, int i5) {
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, i4, i5);
        obtain.setDataPosition(0);
        Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
        obtain.recycle();
        return new e(c.a(new a(), (ArrayList) a.e(readBundle.getParcelableArrayList("c"))), j2, readBundle.getLong("d"));
    }
}
