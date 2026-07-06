package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.w;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements l3.a {
    @Override // l3.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public n create(Context context) {
        kotlin.jvm.internal.p.i(context, "context");
        androidx.startup.a e4 = androidx.startup.a.e(context);
        kotlin.jvm.internal.p.h(e4, "getInstance(context)");
        if (!e4.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        i.a(context);
        w.b bVar = w.f5629j;
        bVar.b(context);
        return bVar.a();
    }

    @Override // l3.a
    public List dependencies() {
        return a7.r.j();
    }
}
