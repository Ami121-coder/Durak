package m1;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.c;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes.dex */
public final class c implements c.a {
    private final c.a a;

    /* renamed from: b, reason: collision with root package name */
    private final List f12689b;

    public c(c.a aVar, List list) {
        this.a = aVar;
        this.f12689b = list;
    }

    @Override // androidx.media3.exoplayer.upstream.c.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(Uri uri, InputStream inputStream) {
        b bVar = (b) this.a.a(uri, inputStream);
        List list = this.f12689b;
        return (list == null || list.isEmpty()) ? bVar : (b) bVar.a(this.f12689b);
    }
}
