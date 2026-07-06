package q1;

import androidx.media3.exoplayer.source.r;
import java.util.List;
import o1.m;
import y0.n;

/* loaded from: classes.dex */
public interface y extends b0 {

    /* loaded from: classes.dex */
    public static final class a {
        public final v0.c0 a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f13241b;

        /* renamed from: c, reason: collision with root package name */
        public final int f13242c;

        public a(v0.c0 c0Var, int... iArr) {
            this(c0Var, iArr, 0);
        }

        public a(v0.c0 c0Var, int[] iArr, int i4) {
            if (iArr.length == 0) {
                n.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.a = c0Var;
            this.f13241b = iArr;
            this.f13242c = i4;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        y[] a(a[] aVarArr, r1.e eVar, r.b bVar, v0.b0 b0Var);
    }

    boolean a(int i4, long j2);

    int c();

    void d(long j2, long j4, long j5, List list, m[] mVarArr);

    void disable();

    boolean g(int i4, long j2);

    void h(float f4);

    Object i();

    void j();

    void m(boolean z4);

    void n();

    boolean o(long j2, o1.e eVar, List list);

    int p(long j2, List list);

    int q();

    androidx.media3.common.a r();

    int s();

    void t();
}
