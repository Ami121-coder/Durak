package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.f0;
import androidx.media3.exoplayer.v2;

/* loaded from: classes.dex */
public interface q extends f0 {

    /* loaded from: classes.dex */
    public interface a extends f0.a {
        void d(q qVar);
    }

    @Override // androidx.media3.exoplayer.source.f0
    boolean b(q1 q1Var);

    long c(long j2, v2 v2Var);

    void discardBuffer(long j2, boolean z4);

    long g(q1.y[] yVarArr, boolean[] zArr, n1.t[] tVarArr, boolean[] zArr2, long j2);

    @Override // androidx.media3.exoplayer.source.f0
    long getBufferedPositionUs();

    @Override // androidx.media3.exoplayer.source.f0
    long getNextLoadPositionUs();

    n1.y getTrackGroups();

    @Override // androidx.media3.exoplayer.source.f0
    boolean isLoading();

    void j(a aVar, long j2);

    void maybeThrowPrepareError();

    long readDiscontinuity();

    @Override // androidx.media3.exoplayer.source.f0
    void reevaluateBuffer(long j2);

    long seekToUs(long j2);
}
