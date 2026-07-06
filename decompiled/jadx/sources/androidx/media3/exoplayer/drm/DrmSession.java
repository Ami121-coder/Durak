package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.h;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public interface DrmSession {

    /* loaded from: classes.dex */
    public static class DrmSessionException extends IOException {
        public final int errorCode;

        public DrmSessionException(Throwable th, int i4) {
            super(th);
            this.errorCode = i4;
        }
    }

    UUID a();

    boolean b();

    d1.b c();

    void d(h.a aVar);

    Map e();

    void f(h.a aVar);

    boolean g(String str);

    DrmSessionException getError();

    int getState();
}
