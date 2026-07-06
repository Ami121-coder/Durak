package i1;

import androidx.media3.exoplayer.drm.DrmSession;

/* loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static void a(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.d(null);
        }
        if (drmSession != null) {
            drmSession.f(null);
        }
    }
}
