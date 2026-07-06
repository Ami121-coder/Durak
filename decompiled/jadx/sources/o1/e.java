package o1;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.Loader;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class e implements Loader.e {
    public final long a = n1.i.a();

    /* renamed from: b, reason: collision with root package name */
    public final b1.h f12960b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12961c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.common.a f12962d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12963e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f12964f;

    /* renamed from: g, reason: collision with root package name */
    public final long f12965g;

    /* renamed from: h, reason: collision with root package name */
    public final long f12966h;

    /* renamed from: i, reason: collision with root package name */
    protected final b1.l f12967i;

    public e(androidx.media3.datasource.a aVar, b1.h hVar, int i4, androidx.media3.common.a aVar2, int i5, Object obj, long j2, long j4) {
        this.f12967i = new b1.l(aVar);
        this.f12960b = (b1.h) y0.a.e(hVar);
        this.f12961c = i4;
        this.f12962d = aVar2;
        this.f12963e = i5;
        this.f12964f = obj;
        this.f12965g = j2;
        this.f12966h = j4;
    }

    public final long a() {
        return this.f12967i.k();
    }

    public final Map c() {
        return this.f12967i.m();
    }

    public final Uri d() {
        return this.f12967i.l();
    }
}
