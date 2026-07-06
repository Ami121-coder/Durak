package s3;

import android.os.Handler;
import android.os.Looper;
import androidx.work.p;

/* loaded from: classes.dex */
public class a implements p {
    private final Handler a = androidx.core.os.h.a(Looper.getMainLooper());

    @Override // androidx.work.p
    public void a(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }

    @Override // androidx.work.p
    public void b(long j2, Runnable runnable) {
        this.a.postDelayed(runnable, j2);
    }
}
