package j0;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.ViewKt;
import java.util.Iterator;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public abstract class a {
    private static final int a = c.f12519b;

    /* renamed from: b, reason: collision with root package name */
    private static final int f12518b = c.a;

    public static final void a(View view) {
        p.i(view, "<this>");
        Iterator it = ViewKt.a(view).iterator();
        while (it.hasNext()) {
            c((View) it.next()).a();
        }
    }

    public static final void b(ViewGroup viewGroup) {
        p.i(viewGroup, "<this>");
        Iterator it = ViewGroupKt.b(viewGroup).iterator();
        while (it.hasNext()) {
            c((View) it.next()).a();
        }
    }

    private static final b c(View view) {
        int i4 = a;
        b bVar = (b) view.getTag(i4);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        view.setTag(i4, bVar2);
        return bVar2;
    }

    public static final void d(View view, boolean z4) {
        p.i(view, "<this>");
        view.setTag(f12518b, Boolean.valueOf(z4));
    }
}
