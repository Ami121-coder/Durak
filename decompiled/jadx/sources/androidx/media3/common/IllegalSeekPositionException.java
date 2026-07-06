package androidx.media3.common;

import v0.b0;

/* loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final b0 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(b0 b0Var, int i4, long j2) {
        this.timeline = b0Var;
        this.windowIndex = i4;
        this.positionMs = j2;
    }
}
