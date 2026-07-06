package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.q1;

/* loaded from: classes.dex */
public interface f0 {

    /* loaded from: classes.dex */
    public interface a {
        void e(f0 f0Var);
    }

    boolean b(q1 q1Var);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j2);
}
