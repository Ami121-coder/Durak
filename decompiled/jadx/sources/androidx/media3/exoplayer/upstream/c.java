package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.Loader;
import b1.f;
import b1.h;
import b1.l;
import java.io.InputStream;
import java.util.Map;
import n1.i;
import y0.n0;

/* loaded from: classes.dex */
public final class c implements Loader.e {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final h f7139b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7140c;

    /* renamed from: d, reason: collision with root package name */
    private final l f7141d;

    /* renamed from: e, reason: collision with root package name */
    private final a f7142e;

    /* renamed from: f, reason: collision with root package name */
    private volatile Object f7143f;

    /* loaded from: classes.dex */
    public interface a {
        Object a(Uri uri, InputStream inputStream);
    }

    public c(androidx.media3.datasource.a aVar, Uri uri, int i4, a aVar2) {
        this(aVar, new h.b().i(uri).b(1).a(), i4, aVar2);
    }

    public c(androidx.media3.datasource.a aVar, h hVar, int i4, a aVar2) {
        this.f7141d = new l(aVar);
        this.f7139b = hVar;
        this.f7140c = i4;
        this.f7142e = aVar2;
        this.a = i.a();
    }

    public long a() {
        return this.f7141d.k();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void b() {
    }

    public Map c() {
        return this.f7141d.m();
    }

    public final Object d() {
        return this.f7143f;
    }

    public Uri e() {
        return this.f7141d.l();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void load() {
        this.f7141d.n();
        f fVar = new f(this.f7141d, this.f7139b);
        try {
            fVar.b();
            this.f7143f = this.f7142e.a((Uri) y0.a.e(this.f7141d.getUri()), fVar);
        } finally {
            n0.l(fVar);
        }
    }
}
