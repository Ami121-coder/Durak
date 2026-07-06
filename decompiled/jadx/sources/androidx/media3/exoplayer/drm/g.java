package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.datasource.a;
import androidx.media3.datasource.c;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import java.util.Map;
import v0.r;
import y0.n0;

/* loaded from: classes.dex */
public final class g implements i1.o {
    private final Object a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private r.f f6439b;

    /* renamed from: c, reason: collision with root package name */
    private i f6440c;

    /* renamed from: d, reason: collision with root package name */
    private a.InterfaceC0050a f6441d;

    /* renamed from: e, reason: collision with root package name */
    private String f6442e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.upstream.b f6443f;

    private i b(r.f fVar) {
        a.InterfaceC0050a interfaceC0050a = this.f6441d;
        if (interfaceC0050a == null) {
            interfaceC0050a = new c.b().b(this.f6442e);
        }
        Uri uri = fVar.f14033c;
        o oVar = new o(uri == null ? null : uri.toString(), fVar.f14038h, interfaceC0050a);
        UnmodifiableIterator it = fVar.f14035e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            oVar.e((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager.b e4 = new DefaultDrmSessionManager.b().f(fVar.a, n.f6450d).c(fVar.f14036f).d(fVar.f14037g).e(Ints.toArray(fVar.f14040j));
        androidx.media3.exoplayer.upstream.b bVar = this.f6443f;
        if (bVar != null) {
            e4.b(bVar);
        }
        DefaultDrmSessionManager a = e4.a(oVar);
        a.E(0, fVar.c());
        return a;
    }

    @Override // i1.o
    public i a(r rVar) {
        i iVar;
        y0.a.e(rVar.f13986b);
        r.f fVar = rVar.f13986b.f14072c;
        if (fVar == null) {
            return i.a;
        }
        synchronized (this.a) {
            try {
                if (!n0.c(fVar, this.f6439b)) {
                    this.f6439b = fVar;
                    this.f6440c = b(fVar);
                }
                iVar = (i) y0.a.e(this.f6440c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }
}
