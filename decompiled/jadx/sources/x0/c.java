package x0;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;
import y0.n0;

/* loaded from: classes.dex */
abstract class c {
    private static final String a = n0.t0(0);

    /* renamed from: b, reason: collision with root package name */
    private static final String f14464b = n0.t0(1);

    /* renamed from: c, reason: collision with root package name */
    private static final String f14465c = n0.t0(2);

    /* renamed from: d, reason: collision with root package name */
    private static final String f14466d = n0.t0(3);

    /* renamed from: e, reason: collision with root package name */
    private static final String f14467e = n0.t0(4);

    public static ArrayList a(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (e eVar : (e[]) spanned.getSpans(0, spanned.length(), e.class)) {
            arrayList.add(b(spanned, eVar, 1, eVar.b()));
        }
        for (g gVar : (g[]) spanned.getSpans(0, spanned.length(), g.class)) {
            arrayList.add(b(spanned, gVar, 2, gVar.b()));
        }
        for (d dVar : (d[]) spanned.getSpans(0, spanned.length(), d.class)) {
            arrayList.add(b(spanned, dVar, 3, null));
        }
        return arrayList;
    }

    private static Bundle b(Spanned spanned, Object obj, int i4, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(a, spanned.getSpanStart(obj));
        bundle2.putInt(f14464b, spanned.getSpanEnd(obj));
        bundle2.putInt(f14465c, spanned.getSpanFlags(obj));
        bundle2.putInt(f14466d, i4);
        if (bundle != null) {
            bundle2.putBundle(f14467e, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i4 = bundle.getInt(a);
        int i5 = bundle.getInt(f14464b);
        int i6 = bundle.getInt(f14465c);
        int i7 = bundle.getInt(f14466d, -1);
        Bundle bundle2 = bundle.getBundle(f14467e);
        if (i7 == 1) {
            spannable.setSpan(e.a((Bundle) y0.a.e(bundle2)), i4, i5, i6);
        } else if (i7 == 2) {
            spannable.setSpan(g.a((Bundle) y0.a.e(bundle2)), i4, i5, i6);
        } else {
            if (i7 != 3) {
                return;
            }
            spannable.setSpan(new d(), i4, i5, i6);
        }
    }
}
