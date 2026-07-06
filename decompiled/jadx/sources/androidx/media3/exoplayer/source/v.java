package androidx.media3.exoplayer.source;

import android.net.Uri;
import e1.s3;
import java.util.Map;
import v1.l0;

/* loaded from: classes.dex */
public interface v {

    /* loaded from: classes.dex */
    public interface a {
        v a(s3 s3Var);
    }

    void a();

    void b(v0.i iVar, Uri uri, Map map, long j2, long j4, v1.t tVar);

    long c();

    int d(l0 l0Var);

    void release();

    void seek(long j2, long j4);
}
