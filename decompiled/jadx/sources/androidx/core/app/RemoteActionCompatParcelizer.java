package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.a = (IconCompat) aVar.v(remoteActionCompat.a, 1);
        remoteActionCompat.f4421b = aVar.l(remoteActionCompat.f4421b, 2);
        remoteActionCompat.f4422c = aVar.l(remoteActionCompat.f4422c, 3);
        remoteActionCompat.f4423d = (PendingIntent) aVar.r(remoteActionCompat.f4423d, 4);
        remoteActionCompat.f4424e = aVar.h(remoteActionCompat.f4424e, 5);
        remoteActionCompat.f4425f = aVar.h(remoteActionCompat.f4425f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.a, 1);
        aVar.D(remoteActionCompat.f4421b, 2);
        aVar.D(remoteActionCompat.f4422c, 3);
        aVar.H(remoteActionCompat.f4423d, 4);
        aVar.z(remoteActionCompat.f4424e, 5);
        aVar.z(remoteActionCompat.f4425f, 6);
    }
}
