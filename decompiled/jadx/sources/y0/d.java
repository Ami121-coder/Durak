package y0;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public interface d {
    public static final d a = new d0();

    j a(Looper looper, Handler.Callback callback);

    void b();

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();

    long uptimeMillis();
}
