package y0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* loaded from: classes.dex */
public class d0 implements d {
    @Override // y0.d
    public j a(Looper looper, Handler.Callback callback) {
        return new e0(new Handler(looper, callback));
    }

    @Override // y0.d
    public void b() {
    }

    @Override // y0.d
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // y0.d
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // y0.d
    public long nanoTime() {
        return System.nanoTime();
    }

    @Override // y0.d
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
