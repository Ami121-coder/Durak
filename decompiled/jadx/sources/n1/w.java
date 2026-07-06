package n1;

import androidx.media3.exoplayer.source.m;
import v0.b0;
import v0.r;

/* loaded from: classes.dex */
public final class w extends m {

    /* renamed from: f, reason: collision with root package name */
    private final r f12848f;

    public w(b0 b0Var, r rVar) {
        super(b0Var);
        this.f12848f = rVar;
    }

    @Override // androidx.media3.exoplayer.source.m, v0.b0
    public b0.c o(int i4, b0.c cVar, long j2) {
        super.o(i4, cVar, j2);
        r rVar = this.f12848f;
        cVar.f13827c = rVar;
        r.h hVar = rVar.f13986b;
        cVar.f13826b = hVar != null ? hVar.f14077h : null;
        return cVar;
    }
}
