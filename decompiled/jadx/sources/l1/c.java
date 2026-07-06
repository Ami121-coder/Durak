package l1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Metadata;
import androidx.media3.exoplayer.n;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.r2;
import androidx.media3.exoplayer.source.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public final class c extends n implements Handler.Callback {
    private long A;
    private Metadata B;
    private long C;

    /* renamed from: s, reason: collision with root package name */
    private final a f12655s;

    /* renamed from: t, reason: collision with root package name */
    private final b f12656t;

    /* renamed from: u, reason: collision with root package name */
    private final Handler f12657u;

    /* renamed from: v, reason: collision with root package name */
    private final e2.b f12658v;

    /* renamed from: w, reason: collision with root package name */
    private final boolean f12659w;

    /* renamed from: x, reason: collision with root package name */
    private e2.a f12660x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f12661y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f12662z;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.a);
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z4) {
        super(5);
        this.f12656t = (b) y0.a.e(bVar);
        this.f12657u = looper == null ? null : n0.y(looper, this);
        this.f12655s = (a) y0.a.e(aVar);
        this.f12659w = z4;
        this.f12658v = new e2.b();
        this.C = -9223372036854775807L;
    }

    private void a0(Metadata metadata, List list) {
        for (int i4 = 0; i4 < metadata.e(); i4++) {
            androidx.media3.common.a q4 = metadata.d(i4).q();
            if (q4 == null || !this.f12655s.a(q4)) {
                list.add(metadata.d(i4));
            } else {
                e2.a b2 = this.f12655s.b(q4);
                byte[] bArr = (byte[]) y0.a.e(metadata.d(i4).t());
                this.f12658v.g();
                this.f12658v.p(bArr.length);
                ((ByteBuffer) n0.h(this.f12658v.f6053e)).put(bArr);
                this.f12658v.q();
                Metadata a = b2.a(this.f12658v);
                if (a != null) {
                    a0(a, list);
                }
            }
        }
    }

    private long b0(long j2) {
        y0.a.g(j2 != -9223372036854775807L);
        y0.a.g(this.C != -9223372036854775807L);
        return j2 - this.C;
    }

    private void c0(Metadata metadata) {
        Handler handler = this.f12657u;
        if (handler != null) {
            handler.obtainMessage(1, metadata).sendToTarget();
        } else {
            d0(metadata);
        }
    }

    private void d0(Metadata metadata) {
        this.f12656t.q(metadata);
    }

    private boolean e0(long j2) {
        boolean z4;
        Metadata metadata = this.B;
        if (metadata == null || (!this.f12659w && metadata.f5682c > b0(j2))) {
            z4 = false;
        } else {
            c0(this.B);
            this.B = null;
            z4 = true;
        }
        if (this.f12661y && this.B == null) {
            this.f12662z = true;
        }
        return z4;
    }

    private void f0() {
        if (this.f12661y || this.B != null) {
            return;
        }
        this.f12658v.g();
        n1 G = G();
        int X = X(G, this.f12658v, 0);
        if (X != -4) {
            if (X == -5) {
                this.A = ((androidx.media3.common.a) y0.a.e(G.f6694b)).f5731s;
                return;
            }
            return;
        }
        if (this.f12658v.j()) {
            this.f12661y = true;
            return;
        }
        if (this.f12658v.f6055g >= I()) {
            e2.b bVar = this.f12658v;
            bVar.f9005k = this.A;
            bVar.q();
            Metadata a = ((e2.a) n0.h(this.f12660x)).a(this.f12658v);
            if (a != null) {
                ArrayList arrayList = new ArrayList(a.e());
                a0(a, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.B = new Metadata(b0(this.f12658v.f6055g), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.n
    protected void M() {
        this.B = null;
        this.f12660x = null;
        this.C = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.n
    protected void P(long j2, boolean z4) {
        this.B = null;
        this.f12661y = false;
        this.f12662z = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void V(androidx.media3.common.a[] aVarArr, long j2, long j4, r.b bVar) {
        this.f12660x = this.f12655s.b(aVarArr[0]);
        Metadata metadata = this.B;
        if (metadata != null) {
            this.B = metadata.c((metadata.f5682c + this.C) - j4);
        }
        this.C = j4;
    }

    @Override // androidx.media3.exoplayer.s2
    public int a(androidx.media3.common.a aVar) {
        if (this.f12655s.a(aVar)) {
            return r2.a(aVar.K == 0 ? 4 : 2);
        }
        return r2.a(0);
    }

    @Override // androidx.media3.exoplayer.q2
    public void e(long j2, long j4) {
        boolean z4 = true;
        while (z4) {
            f0();
            z4 = e0(j2);
        }
    }

    @Override // androidx.media3.exoplayer.q2, androidx.media3.exoplayer.s2
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        d0((Metadata) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isEnded() {
        return this.f12662z;
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isReady() {
        return true;
    }
}
