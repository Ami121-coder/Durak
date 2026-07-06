package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import androidx.media3.exoplayer.mediacodec.b;
import androidx.media3.exoplayer.mediacodec.h;
import androidx.media3.exoplayer.mediacodec.q;
import v0.u;
import y0.n0;

/* loaded from: classes.dex */
public final class g implements h.b {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private int f6655b = 0;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6656c = true;

    public g(Context context) {
        this.a = context;
    }

    private boolean b() {
        int i4 = n0.a;
        if (i4 >= 31) {
            return true;
        }
        Context context = this.a;
        return context != null && i4 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // androidx.media3.exoplayer.mediacodec.h.b
    public h a(h.a aVar) {
        int i4;
        if (n0.a < 23 || !((i4 = this.f6655b) == 1 || (i4 == 0 && b()))) {
            return new q.b().a(aVar);
        }
        int i5 = u.i(aVar.f6658c.f5726n);
        y0.n.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + n0.n0(i5));
        b.C0058b c0058b = new b.C0058b(i5);
        c0058b.e(this.f6656c);
        return c0058b.a(aVar);
    }
}
