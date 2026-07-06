package d;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public final class a {
    private final Set a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f8865b;

    public final void a(b bVar) {
        p.i(bVar, "listener");
        Context context = this.f8865b;
        if (context != null) {
            bVar.a(context);
        }
        this.a.add(bVar);
    }

    public final void b() {
        this.f8865b = null;
    }

    public final void c(Context context) {
        p.i(context, "context");
        this.f8865b = context;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }

    public final Context d() {
        return this.f8865b;
    }

    public final void e(b bVar) {
        p.i(bVar, "listener");
        this.a.remove(bVar);
    }
}
