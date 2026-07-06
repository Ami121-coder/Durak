package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.Transition;

/* loaded from: classes.dex */
abstract class v {

    /* loaded from: classes.dex */
    private static class a extends AnimatorListenerAdapter implements Transition.f {
        private final View a;

        /* renamed from: b, reason: collision with root package name */
        private final View f8252b;

        /* renamed from: c, reason: collision with root package name */
        private final int f8253c;

        /* renamed from: d, reason: collision with root package name */
        private final int f8254d;

        /* renamed from: e, reason: collision with root package name */
        private int[] f8255e;

        /* renamed from: f, reason: collision with root package name */
        private float f8256f;

        /* renamed from: g, reason: collision with root package name */
        private float f8257g;

        /* renamed from: h, reason: collision with root package name */
        private final float f8258h;

        /* renamed from: i, reason: collision with root package name */
        private final float f8259i;

        a(View view, View view2, int i4, int i5, float f4, float f5) {
            this.f8252b = view;
            this.a = view2;
            this.f8253c = i4 - Math.round(view.getTranslationX());
            this.f8254d = i5 - Math.round(view.getTranslationY());
            this.f8258h = f4;
            this.f8259i = f5;
            int i6 = n3.e.f12913f;
            int[] iArr = (int[]) view2.getTag(i6);
            this.f8255e = iArr;
            if (iArr != null) {
                view2.setTag(i6, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f8255e == null) {
                this.f8255e = new int[2];
            }
            this.f8255e[0] = Math.round(this.f8253c + this.f8252b.getTranslationX());
            this.f8255e[1] = Math.round(this.f8254d + this.f8252b.getTranslationY());
            this.a.setTag(n3.e.f12913f, this.f8255e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f8256f = this.f8252b.getTranslationX();
            this.f8257g = this.f8252b.getTranslationY();
            this.f8252b.setTranslationX(this.f8258h);
            this.f8252b.setTranslationY(this.f8259i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f8252b.setTranslationX(this.f8256f);
            this.f8252b.setTranslationY(this.f8257g);
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionCancel(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionEnd(Transition transition) {
            this.f8252b.setTranslationX(this.f8258h);
            this.f8252b.setTranslationY(this.f8259i);
            transition.removeListener(this);
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionPause(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionResume(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Animator a(View view, t tVar, int i4, int i5, float f4, float f5, float f6, float f7, TimeInterpolator timeInterpolator, Transition transition) {
        float f8;
        float f9;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) tVar.f8247b.getTag(n3.e.f12913f)) != null) {
            f8 = (r7[0] - i4) + translationX;
            f9 = (r7[1] - i5) + translationY;
        } else {
            f8 = f4;
            f9 = f5;
        }
        int round = Math.round(f8 - translationX) + i4;
        int round2 = i5 + Math.round(f9 - translationY);
        view.setTranslationX(f8);
        view.setTranslationY(f9);
        if (f8 == f6 && f9 == f7) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f8, f6), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f9, f7));
        a aVar = new a(view, tVar.f8247b, round, round2, translationX, translationY);
        transition.addListener(aVar);
        ofPropertyValuesHolder.addListener(aVar);
        androidx.transition.a.a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }
}
