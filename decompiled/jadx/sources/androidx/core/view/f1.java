package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class f1 {
    private final WeakReference a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        final /* synthetic */ g1 a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4650b;

        a(g1 g1Var, View view) {
            this.a = g1Var;
            this.f4650b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a.a(this.f4650b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.b(this.f4650b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.a.c(this.f4650b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f1(View view) {
        this.a = new WeakReference(view);
    }

    private void i(View view, g1 g1Var) {
        if (g1Var != null) {
            view.animate().setListener(new a(g1Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public f1 b(float f4) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().alpha(f4);
        }
        return this;
    }

    public void c() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public f1 f(long j2) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setDuration(j2);
        }
        return this;
    }

    public f1 g(Interpolator interpolator) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public f1 h(g1 g1Var) {
        View view = (View) this.a.get();
        if (view != null) {
            i(view, g1Var);
        }
        return this;
    }

    public f1 j(long j2) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setStartDelay(j2);
        }
        return this;
    }

    public f1 k(final i1 i1Var) {
        final View view = (View) this.a.get();
        if (view != null) {
            view.animate().setUpdateListener(i1Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.e1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    i1.this.a(view);
                }
            } : null);
        }
        return this;
    }

    public void l() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public f1 m(float f4) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().translationY(f4);
        }
        return this;
    }
}
