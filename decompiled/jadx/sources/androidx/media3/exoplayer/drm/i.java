package androidx.media3.exoplayer.drm;

import android.os.Looper;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.h;
import e1.s3;

/* loaded from: classes.dex */
public interface i {
    public static final i a = new a();

    /* loaded from: classes.dex */
    class a implements i {
        a() {
        }

        @Override // androidx.media3.exoplayer.drm.i
        public void a(Looper looper, s3 s3Var) {
        }

        @Override // androidx.media3.exoplayer.drm.i
        public DrmSession b(h.a aVar, androidx.media3.common.a aVar2) {
            if (aVar2.f5730r == null) {
                return null;
            }
            return new l(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // androidx.media3.exoplayer.drm.i
        public int c(androidx.media3.common.a aVar) {
            return aVar.f5730r != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.i
        public /* synthetic */ b d(h.a aVar, androidx.media3.common.a aVar2) {
            return i1.l.a(this, aVar, aVar2);
        }

        @Override // androidx.media3.exoplayer.drm.i
        public /* synthetic */ void prepare() {
            i1.l.b(this);
        }

        @Override // androidx.media3.exoplayer.drm.i
        public /* synthetic */ void release() {
            i1.l.c(this);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        public static final b a = new i1.m();

        void release();
    }

    void a(Looper looper, s3 s3Var);

    DrmSession b(h.a aVar, androidx.media3.common.a aVar2);

    int c(androidx.media3.common.a aVar);

    b d(h.a aVar, androidx.media3.common.a aVar2);

    void prepare();

    void release();
}
