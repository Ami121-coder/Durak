package androidx.media3.exoplayer;

import androidx.media3.exoplayer.p1;
import androidx.media3.exoplayer.source.r;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import e1.s3;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class r implements p1 {
    private final r1.h a;

    /* renamed from: b, reason: collision with root package name */
    private final long f6785b;

    /* renamed from: c, reason: collision with root package name */
    private final long f6786c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6787d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6788e;

    /* renamed from: f, reason: collision with root package name */
    private final int f6789f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f6790g;

    /* renamed from: h, reason: collision with root package name */
    private final long f6791h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f6792i;

    /* renamed from: j, reason: collision with root package name */
    private final HashMap f6793j;

    /* renamed from: k, reason: collision with root package name */
    private long f6794k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        public boolean a;

        /* renamed from: b, reason: collision with root package name */
        public int f6795b;

        private b() {
        }
    }

    public r() {
        this(new r1.h(true, MeshBuilder.MAX_VERTICES), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected r(r1.h hVar, int i4, int i5, int i6, int i7, int i8, boolean z4, int i9, boolean z5) {
        j(i6, 0, "bufferForPlaybackMs", "0");
        j(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        j(i4, i6, "minBufferMs", "bufferForPlaybackMs");
        j(i4, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        j(i5, i4, "maxBufferMs", "minBufferMs");
        j(i9, 0, "backBufferDurationMs", "0");
        this.a = hVar;
        this.f6785b = y0.n0.G0(i4);
        this.f6786c = y0.n0.G0(i5);
        this.f6787d = y0.n0.G0(i6);
        this.f6788e = y0.n0.G0(i7);
        this.f6789f = i8;
        this.f6790g = z4;
        this.f6791h = y0.n0.G0(i9);
        this.f6792i = z5;
        this.f6793j = new HashMap();
        this.f6794k = -1L;
    }

    private static void j(int i4, int i5, String str, String str2) {
        y0.a.b(i4 >= i5, str + " cannot be less than " + str2);
    }

    private static int m(int i4) {
        switch (i4) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    private void n(s3 s3Var) {
        if (this.f6793j.remove(s3Var) != null) {
            p();
        }
    }

    private void o(s3 s3Var) {
        b bVar = (b) y0.a.e((b) this.f6793j.get(s3Var));
        int i4 = this.f6789f;
        if (i4 == -1) {
            i4 = 13107200;
        }
        bVar.f6795b = i4;
        bVar.a = false;
    }

    private void p() {
        if (this.f6793j.isEmpty()) {
            this.a.g();
        } else {
            this.a.h(l());
        }
    }

    @Override // androidx.media3.exoplayer.p1
    public boolean a(p1.a aVar) {
        long f02 = y0.n0.f0(aVar.f6752e, aVar.f6753f);
        long j2 = aVar.f6755h ? this.f6788e : this.f6787d;
        long j4 = aVar.f6756i;
        if (j4 != -9223372036854775807L) {
            j2 = Math.min(j4 / 2, j2);
        }
        return j2 <= 0 || f02 >= j2 || (!this.f6790g && this.a.f() >= l());
    }

    @Override // androidx.media3.exoplayer.p1
    public long b(s3 s3Var) {
        return this.f6791h;
    }

    @Override // androidx.media3.exoplayer.p1
    public void c(s3 s3Var) {
        n(s3Var);
        if (this.f6793j.isEmpty()) {
            this.f6794k = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.p1
    public r1.b d() {
        return this.a;
    }

    @Override // androidx.media3.exoplayer.p1
    public void e(s3 s3Var, v0.b0 b0Var, r.b bVar, q2[] q2VarArr, n1.y yVar, q1.y[] yVarArr) {
        b bVar2 = (b) y0.a.e((b) this.f6793j.get(s3Var));
        int i4 = this.f6789f;
        if (i4 == -1) {
            i4 = k(q2VarArr, yVarArr);
        }
        bVar2.f6795b = i4;
        p();
    }

    @Override // androidx.media3.exoplayer.p1
    public boolean f(p1.a aVar) {
        b bVar = (b) y0.a.e((b) this.f6793j.get(aVar.a));
        boolean z4 = true;
        boolean z5 = this.a.f() >= l();
        long j2 = this.f6785b;
        float f4 = aVar.f6753f;
        if (f4 > 1.0f) {
            j2 = Math.min(y0.n0.a0(j2, f4), this.f6786c);
        }
        long max = Math.max(j2, 500000L);
        long j4 = aVar.f6752e;
        if (j4 < max) {
            if (!this.f6790g && z5) {
                z4 = false;
            }
            bVar.a = z4;
            if (!z4 && j4 < 500000) {
                y0.n.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j4 >= this.f6786c || z5) {
            bVar.a = false;
        }
        return bVar.a;
    }

    @Override // androidx.media3.exoplayer.p1
    public boolean g(s3 s3Var) {
        return this.f6792i;
    }

    @Override // androidx.media3.exoplayer.p1
    public void h(s3 s3Var) {
        long id = Thread.currentThread().getId();
        long j2 = this.f6794k;
        y0.a.h(j2 == -1 || j2 == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f6794k = id;
        if (!this.f6793j.containsKey(s3Var)) {
            this.f6793j.put(s3Var, new b());
        }
        o(s3Var);
    }

    @Override // androidx.media3.exoplayer.p1
    public void i(s3 s3Var) {
        n(s3Var);
    }

    protected int k(q2[] q2VarArr, q1.y[] yVarArr) {
        int i4 = 0;
        for (int i5 = 0; i5 < q2VarArr.length; i5++) {
            if (yVarArr[i5] != null) {
                i4 += m(q2VarArr[i5].c());
            }
        }
        return Math.max(13107200, i4);
    }

    int l() {
        Iterator it = this.f6793j.values().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 += ((b) it.next()).f6795b;
        }
        return i4;
    }
}
