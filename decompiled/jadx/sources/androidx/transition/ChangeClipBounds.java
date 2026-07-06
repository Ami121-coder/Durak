package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.x0;

/* loaded from: classes.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f8111b = {"android:clipBounds:clip"};

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ View a;

        a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            x0.o0(this.a, null);
        }
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void p(t tVar) {
        View view = tVar.f8247b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect t4 = x0.t(view);
        tVar.a.put("android:clipBounds:clip", t4);
        if (t4 == null) {
            tVar.a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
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
        if (tVar == null || tVar2 == null || !tVar.a.containsKey("android:clipBounds:clip") || !tVar2.a.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) tVar.a.get("android:clipBounds:clip");
        Rect rect2 = (Rect) tVar2.a.get("android:clipBounds:clip");
        boolean z4 = rect2 == null;
        if (rect == null && rect2 == null) {
            return null;
        }
        if (rect == null) {
            rect = (Rect) tVar.a.get("android:clipBounds:bounds");
        } else if (rect2 == null) {
            rect2 = (Rect) tVar2.a.get("android:clipBounds:bounds");
        }
        if (rect.equals(rect2)) {
            return null;
        }
        x0.o0(tVar2.f8247b, rect);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(tVar2.f8247b, (Property<View, V>) b0.f8187c, new n(new Rect()), rect, rect2);
        if (z4) {
            ofObject.addListener(new a(tVar2.f8247b));
        }
        return ofObject;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return f8111b;
    }
}
