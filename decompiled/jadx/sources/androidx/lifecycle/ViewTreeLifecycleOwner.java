package androidx.lifecycle;

import android.view.View;

/* loaded from: classes.dex */
public abstract class ViewTreeLifecycleOwner {
    public static final n a(View view) {
        kotlin.jvm.internal.p.i(view, "<this>");
        return (n) kotlin.sequences.l.C(kotlin.sequences.l.J(kotlin.sequences.l.n(view, new l7.l() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final View invoke(View view2) {
                kotlin.jvm.internal.p.i(view2, "currentView");
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new l7.l() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final n invoke(View view2) {
                kotlin.jvm.internal.p.i(view2, "viewParent");
                Object tag = view2.getTag(t0.a.a);
                if (tag instanceof n) {
                    return (n) tag;
                }
                return null;
            }
        }));
    }

    public static final void b(View view, n nVar) {
        kotlin.jvm.internal.p.i(view, "<this>");
        view.setTag(t0.a.a, nVar);
    }
}
