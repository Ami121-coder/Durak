package s3;

import androidx.lifecycle.s;
import androidx.work.m;

/* loaded from: classes.dex */
public class c implements m {

    /* renamed from: c, reason: collision with root package name */
    private final s f13564c = new s();

    /* renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.a f13565d = androidx.work.impl.utils.futures.a.s();

    public c() {
        a(m.f8665b);
    }

    public void a(m.b bVar) {
        this.f13564c.l(bVar);
        if (bVar instanceof m.b.c) {
            this.f13565d.o((m.b.c) bVar);
        } else if (bVar instanceof m.b.a) {
            this.f13565d.p(((m.b.a) bVar).a());
        }
    }
}
