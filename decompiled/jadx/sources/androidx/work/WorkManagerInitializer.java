package androidx.work;

import android.content.Context;
import androidx.work.a;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements l3.a {
    private static final String a = k.f("WrkMgrInitializer");

    @Override // l3.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public r create(Context context) {
        k.c().a(a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        r.e(context, new a.b().a());
        return r.d(context);
    }

    @Override // l3.a
    public List dependencies() {
        return Collections.emptyList();
    }
}
