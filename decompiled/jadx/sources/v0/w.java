package v0;

import android.view.TextureView;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import com.google.common.base.Objects;
import java.util.List;
import v0.o;
import y0.n0;

/* loaded from: classes.dex */
public interface w {

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: b, reason: collision with root package name */
        public static final b f14114b = new a().e();

        /* renamed from: c, reason: collision with root package name */
        private static final String f14115c = n0.t0(0);
        private final o a;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: b, reason: collision with root package name */
            private static final int[] f14116b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
            private final o.b a = new o.b();

            public a a(int i4) {
                this.a.a(i4);
                return this;
            }

            public a b(b bVar) {
                this.a.b(bVar.a);
                return this;
            }

            public a c(int... iArr) {
                this.a.c(iArr);
                return this;
            }

            public a d(int i4, boolean z4) {
                this.a.d(i4, z4);
                return this;
            }

            public b e() {
                return new b(this.a.e());
            }
        }

        private b(o oVar) {
            this.a = oVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        private final o a;

        public c(o oVar) {
            this.a = oVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.a.equals(((c) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void D(e0 e0Var);

        void E(int i4, boolean z4);

        void F(androidx.media3.common.b bVar);

        void H(w wVar, c cVar);

        void I(b0 b0Var, int i4);

        void P(int i4);

        void T(l lVar);

        void V(PlaybackException playbackException);

        void X(e eVar, e eVar2, int i4);

        void Y(r rVar, int i4);

        void Z(b bVar);

        void j(v vVar);

        void onCues(List list);

        void onIsLoadingChanged(boolean z4);

        void onIsPlayingChanged(boolean z4);

        void onPlayWhenReadyChanged(boolean z4, int i4);

        void onPlaybackStateChanged(int i4);

        void onPlaybackSuppressionReasonChanged(int i4);

        void onPlayerError(PlaybackException playbackException);

        void onPlayerStateChanged(boolean z4, int i4);

        void onRenderedFirstFrame();

        void onSkipSilenceEnabledChanged(boolean z4);

        void onSurfaceSizeChanged(int i4, int i5);

        void onVideoSizeChanged(h0 h0Var);

        void onVolumeChanged(float f4);

        void q(Metadata metadata);

        void u(x0.b bVar);

        void x(boolean z4);
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: k, reason: collision with root package name */
        static final String f14117k = n0.t0(0);

        /* renamed from: l, reason: collision with root package name */
        private static final String f14118l = n0.t0(1);

        /* renamed from: m, reason: collision with root package name */
        static final String f14119m = n0.t0(2);

        /* renamed from: n, reason: collision with root package name */
        static final String f14120n = n0.t0(3);

        /* renamed from: o, reason: collision with root package name */
        static final String f14121o = n0.t0(4);

        /* renamed from: p, reason: collision with root package name */
        private static final String f14122p = n0.t0(5);

        /* renamed from: q, reason: collision with root package name */
        private static final String f14123q = n0.t0(6);
        public final Object a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14124b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14125c;

        /* renamed from: d, reason: collision with root package name */
        public final r f14126d;

        /* renamed from: e, reason: collision with root package name */
        public final Object f14127e;

        /* renamed from: f, reason: collision with root package name */
        public final int f14128f;

        /* renamed from: g, reason: collision with root package name */
        public final long f14129g;

        /* renamed from: h, reason: collision with root package name */
        public final long f14130h;

        /* renamed from: i, reason: collision with root package name */
        public final int f14131i;

        /* renamed from: j, reason: collision with root package name */
        public final int f14132j;

        public e(Object obj, int i4, r rVar, Object obj2, int i5, long j2, long j4, int i6, int i7) {
            this.a = obj;
            this.f14124b = i4;
            this.f14125c = i4;
            this.f14126d = rVar;
            this.f14127e = obj2;
            this.f14128f = i5;
            this.f14129g = j2;
            this.f14130h = j4;
            this.f14131i = i6;
            this.f14132j = i7;
        }

        public boolean a(e eVar) {
            return this.f14125c == eVar.f14125c && this.f14128f == eVar.f14128f && this.f14129g == eVar.f14129g && this.f14130h == eVar.f14130h && this.f14131i == eVar.f14131i && this.f14132j == eVar.f14132j && Objects.equal(this.f14126d, eVar.f14126d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return a(eVar) && Objects.equal(this.a, eVar.a) && Objects.equal(this.f14127e, eVar.f14127e);
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{this.a, Integer.valueOf(this.f14125c), this.f14126d, this.f14127e, Integer.valueOf(this.f14128f), Long.valueOf(this.f14129g), Long.valueOf(this.f14130h), Integer.valueOf(this.f14131i), Integer.valueOf(this.f14132j)});
        }
    }

    long a();

    void b(d dVar);

    PlaybackException c();

    void d(boolean z4);

    e0 e();

    boolean f();

    int g();

    long getCurrentPosition();

    long getDuration();

    float getVolume();

    boolean h();

    int i();

    boolean isPlaying();

    boolean isPlayingAd();

    b0 j();

    void k(TextureView textureView);

    boolean l();

    int m();

    boolean n();

    int o();

    long p();

    void prepare();

    boolean q();

    int s();

    void setVolume(float f4);

    void stop();

    int t();

    int u();

    boolean v();

    void w(d dVar);

    boolean x();
}
