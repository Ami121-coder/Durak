package androidx.activity;

import android.view.View;

/* loaded from: classes.dex */
public abstract class ViewTreeOnBackPressedDispatcherOwner {
    public static final x a(View view) {
        kotlin.jvm.internal.p.i(view, "<this>");
        return (x) kotlin.sequences.l.C(kotlin.sequences.l.J(kotlin.sequences.l.n(view, new l7.l() { // from class: androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final View invoke(View view2) {
                kotlin.jvm.internal.p.i(view2, "it");
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new l7.l() { // from class: androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final x invoke(View view2) {
                kotlin.jvm.internal.p.i(view2, "it");
                Object tag = view2.getTag(y.f2051b);
                if (tag instanceof x) {
                    return (x) tag;
                }
                return null;
            }
        }));
    }

    public static final void b(View view, x xVar) {
        kotlin.jvm.internal.p.i(view, "<this>");
        kotlin.jvm.internal.p.i(xVar, "onBackPressedDispatcherOwner");
        view.setTag(y.f2051b, xVar);
    }
}
