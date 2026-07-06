package androidx.media3.exoplayer.drm;

/* loaded from: classes.dex */
public final class UnsupportedDrmException extends Exception {
    public final int reason;

    public UnsupportedDrmException(int i4) {
        this.reason = i4;
    }

    public UnsupportedDrmException(int i4, Exception exc) {
        super(exc);
        this.reason = i4;
    }
}
