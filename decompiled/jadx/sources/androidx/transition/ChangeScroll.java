package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class ChangeScroll extends Transition {

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f8116b = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void p(t tVar) {
        tVar.a.put("android:changeScroll:x", Integer.valueOf(tVar.f8247b.getScrollX()));
        tVar.a.put("android:changeScroll:y", Integer.valueOf(tVar.f8247b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(t tVar) {
        p(tVar);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(t tVar) {
        p(tVar);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, t tVar, t tVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (tVar == null || tVar2 == null) {
            return null;
        }
        View view = tVar2.f8247b;
        int intValue = ((Integer) tVar.a.get("android:changeScroll:x")).intValue();
        int intValue2 = ((Integer) tVar2.a.get("android:changeScroll:x")).intValue();
        int intValue3 = ((Integer) tVar.a.get("android:changeScroll:y")).intValue();
        int intValue4 = ((Integer) tVar2.a.get("android:changeScroll:y")).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            objectAnimator = ObjectAnimator.ofInt(view, "scrollX", intValue, intValue2);
        } else {
            objectAnimator = null;
        }
        if (intValue3 != intValue4) {
            view.setScrollY(intValue3);
            objectAnimator2 = ObjectAnimator.ofInt(view, "scrollY", intValue3, intValue4);
        }
        return s.c(objectAnimator, objectAnimator2);
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return f8116b;
    }
}
